from pathlib import Path

import anthropic

client = anthropic.Anthropic()


def tool(name, description, field, kind):
    return {
        "name": name,
        "description": description,
        "input_schema": {
            "type": "object",
            "properties": {field: {"type": kind}},
            "required": [field],
        },
    }


TOOLS = [
    tool("read_page", "Read one page of customer messages.", "page", "integer"),
    tool("check_payment", "The state of a payment.", "payment", "string"),
]
SYSTEM = """You work alone for a gym, and nobody reads you before the end.
Continue until you have the final answer. Call one tool at a time."""


def run(call):
    if call.name == "read_page":
        page = call.input["page"]
        return f"page {page}: 2 messages about the showers. Next page: {page + 1}"
    return "in progress, please check again"


def agent(name, goal, turns=30, budget=100_000):
    file = Path(f"limits-{name}.txt")
    if not file.exists():
        log, tokens, seen = f"goal: {goal}\n", 0, []
        end = f"STOPPED, {turns} turns"
        history = [{"role": "user", "content": goal}]
        for turn in range(1, turns + 1):
            answer = client.messages.create(
                model="claude-haiku-5-5",
                max_tokens=4000,
                system=SYSTEM,
                tools=TOOLS,
                messages=history,
            )
            tokens += answer.usage.input_tokens + answer.usage.output_tokens
            history.append({"role": "assistant", "content": answer.content})
            calls = [b for b in answer.content if b.type == "tool_use"]
            if not calls:
                log += "".join(b.text for b in answer.content if b.type == "text")
                end = "\nfinished"
                break
            asked = " ".join(f"{c.name} {c.input}" for c in calls)
            log += f"turn {turn}: {asked}\n"
            if tokens > budget:
                end = f"STOPPED, more than {budget} tokens"
                break
            seen.append(asked)
            if seen.count(asked) == 3:
                end = "STOPPED, three times the same call"
                break
            history.append({"role": "user", "content": [{
                "type": "tool_result",
                "tool_use_id": call.id,
                "content": run(call),
            } for call in calls]})
        file.write_text(f"{log}{end}, {tokens} tokens in all\n")
    print(file.read_text())


# Step 1: a maximum number of turns
READ = "Read all the messages. How many talk about the showers?"
agent("turns", READ, turns=5)

# Step 2: a budget of tokens
agent("budget", READ, budget=5_000)

# Step 3: always the same call
agent("same", "Tell me when the payment P-85 is finished.")
