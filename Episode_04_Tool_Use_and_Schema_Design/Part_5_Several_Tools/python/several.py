from pathlib import Path

import anthropic

client = anthropic.Anthropic()

PLACES = {"yoga": 2, "boxing": 0, "dance": 6}
CLASS_NAME = {
    "type": "object",
    "properties": {"name": {"type": "string", "enum": list(PLACES)}},
    "required": ["name"],
}
TOOLS = [
    {
        "name": "get_places",
        "description": "Get the number of free places in one class of tonight.",
        "input_schema": CLASS_NAME,
    },
    {
        "name": "book_class",
        "description": "Book one place in a class of tonight. Check the free places first.",
        "input_schema": CLASS_NAME,
    },
]


def run(tool, name):
    if tool == "get_places":
        return f"{name}: {PLACES[name]} free places"
    return f"{name}: booked, number B-{len(name)}7"


def chat(name, question, one_by_one=False):
    file = Path(name + ".txt")
    if not file.exists():
        log, tokens = f"--- {name}\n", 0
        history = [{"role": "user", "content": question}]
        for turn in range(1, 9):
            answer = client.messages.create(
                model="claude-haiku-5-5",
                max_tokens=4000,
                system="Answer in one short sentence, in plain text.",
                tools=TOOLS,
                tool_choice={"type": "auto", "disable_parallel_tool_use": one_by_one},
                messages=history,
            )
            tokens += answer.usage.input_tokens
            history.append({"role": "assistant", "content": answer.content})
            if answer.stop_reason != "tool_use":
                text = "".join(b.text for b in answer.content if b.type == "text")
                log += f"request {turn}: {text}\n"
                break
            calls = [b for b in answer.content if b.type == "tool_use"]
            results = [
                {
                    "type": "tool_result",
                    "tool_use_id": call.id,
                    "content": run(call.name, call.input["name"]),
                }
                for call in calls
            ]
            history.append({"role": "user", "content": results})
            names = ", ".join(f"{c.name}({c.input['name']})" for c in calls)
            log += f"request {turn}: {names}\n"
        file.write_text(log + f"input: {tokens} tokens\n")
    print(file.read_text())


# Step 1: three independent calls
QUESTION = "How many free places are there tonight in yoga, in boxing and in dance?"
chat("together", QUESTION)

# Step 2: the same question, one call at a time
chat("one-by-one", QUESTION, one_by_one=True)

# Step 3: a call that needs the result of the others
chat("then-book", "Book the class of tonight that has the most free places.")
