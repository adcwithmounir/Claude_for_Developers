from pathlib import Path

import anthropic

client = anthropic.Anthropic()
GYM = Path("gym.md").read_text().splitlines()


def get_classes(coach):
    return "\n".join(x for x in GYM if x.startswith("class") and coach in x)


def find_coaches(sport):
    return "\n".join(x for x in GYM if x.startswith("coach") and sport in x)


def tool(name, description, field):
    return {
        "name": name,
        "description": description,
        "input_schema": {
            "type": "object",
            "properties": {field: {"type": "string"}},
            "required": [field],
        },
    }


TOOLS = [
    tool("get_classes", "The classes of one coach today: hour and sport.", "coach"),
    tool("find_coaches", "All the coaches who can teach one sport.", "sport"),
]
SYSTEM = """You plan the classes of a gym. Use your tools, and never guess.
A coach can teach only one class at the same hour.
At the end, write one short line for each class, in plain text."""


def run(call):
    if call.name == "get_classes":
        return get_classes(call.input["coach"])
    return find_coaches(call.input["sport"])


def agent(name, goal):
    file = Path(f"agent-{name}.txt")
    if not file.exists():
        log = f"goal: {goal}\n"
        history = [{"role": "user", "content": goal}]
        for turn in range(1, 11):
            answer = client.messages.create(
                model="claude-haiku-5-5",
                max_tokens=4000,
                system=SYSTEM,
                tools=TOOLS,
                messages=history,
            )
            history.append({"role": "assistant", "content": answer.content})
            calls = [b for b in answer.content if b.type == "tool_use"]
            if not calls:
                log += "".join(b.text for b in answer.content if b.type == "text")
                break
            results = []
            for call in calls:
                value = list(call.input.values())[0]
                log += f"turn {turn}: {call.name}({value})\n"
                results.append({
                    "type": "tool_result",
                    "tool_use_id": call.id,
                    "content": run(call) or "nothing found",
                })
            history.append({"role": "user", "content": results})
        file.write_text(log + "\n")
    print(file.read_text())


# Step 1: our tools, without Claude
print(get_classes("Leo"))
print(find_coaches("boxing"))
print()

# Step 2: the agent receives a goal
agent("sick", "Leo is sick today. Who can take his classes?")

# Step 3: the same agent, another goal
agent("nora", "Nora wants to leave before 18:00. Is it possible?")
