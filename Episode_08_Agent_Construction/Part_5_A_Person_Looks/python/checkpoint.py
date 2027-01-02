from pathlib import Path

import anthropic

client = anthropic.Anthropic()
BAGS = {1: 12, 2: 8, 3: 20}


def tool(name, description, **fields):
    return {
        "name": name,
        "description": description,
        "input_schema": {
            "type": "object",
            "properties": {k: {"type": v} for k, v in fields.items()},
            "required": list(fields),
        },
    }


READ = tool("read_class", "Read one class: sport, room, places. It changes nothing.",
            hour="string")
UPDATE = tool("update_class", """Change the room and the number of places of a class.
Customers see the change at once. Read the class first. Between 1 and 30 places.
A person can refuse the change: then read the reason, and propose another one.""",
              hour="string", room="integer", places="integer")
ASK = tool("ask_person", "Ask the team a question, when something is not clear.",
           question="string")
SYSTEM = """You manage the classes of a gym with your tools. Work alone.
If a result is not what you expect, do not guess.
At the end, answer in two short sentences, in plain text."""


def run(call, gym, person):
    if call.name == "ask_person":
        return "Sorry, I wanted to say 18:00. How many places does it have?"
    hour = call.input["hour"]
    if hour not in gym:
        return f"error: no class at {hour}"
    if call.name == "read_class":
        return f"{hour}: {gym[hour]}"
    room, places = call.input["room"], call.input["places"]
    if not 1 <= places <= 30:
        return "error: between 1 and 30 places"
    after = f"boxing, room {room}, {places} places"
    answer = person(gym[hour], after, room, places)
    if answer == "yes":
        gym[hour] = after
        return f"written: {after}"
    return f"refused, nothing is written: {answer}"


def agent(name, goal, tools, person):
    file = Path(f"checkpoint-{name}.txt")
    if not file.exists():
        gym = {"18:00": "boxing, room 1, 12 places"}
        log = f"goal: {goal}\n"
        history = [{"role": "user", "content": goal}]
        for turn in range(10):
            answer = client.messages.create(
                model="claude-haiku-5-5",
                max_tokens=4000,
                system=SYSTEM,
                tools=tools,
                messages=history,
            )
            history.append({"role": "assistant", "content": answer.content})
            calls = [b for b in answer.content if b.type == "tool_use"]
            if not calls:
                log += "".join(b.text for b in answer.content if b.type == "text")
                break
            results = []
            for call in calls:
                result = run(call, gym, person)
                values = ", ".join(str(v) for v in call.input.values())
                log += f"{call.name}({values})\n  -> {result}\n"
                results.append({
                    "type": "tool_result",
                    "tool_use_id": call.id,
                    "content": result,
                })
            history.append({"role": "user", "content": results})
        file.write_text(log + "\n")
    print(file.read_text())


# Step 1: nobody looks at the change
FULL = "The boxing class of 18:00 is always full. Give it 20 places."
agent("nobody", FULL, [READ, UPDATE], lambda before, after, room, places: "yes")


# Step 2: a person looks before we write
def manager(before, after, room, places):
    if places > BAGS[room]:
        return f"Room {room} has only {BAGS[room]} boxing bags. Room 3 has 20."
    return "yes"


agent("manager", FULL, [READ, UPDATE], manager)

# Step 3: a result that the agent did not expect
agent("ask", "Give 15 places to the class of 19:00.", [READ, UPDATE, ASK], manager)
