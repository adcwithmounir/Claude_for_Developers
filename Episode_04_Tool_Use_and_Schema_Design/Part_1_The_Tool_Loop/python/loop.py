import json
from pathlib import Path

import anthropic

client = anthropic.Anthropic()

CLASSES = {
    "monday": "yoga at 6 pm, boxing at 7 pm",
    "tuesday": "dance at 6 pm, yoga at 8 pm",
}
TOOL = {
    "name": "get_classes",
    "description": "Get the classes of the gym for one day, with their hours.",
    "input_schema": {
        "type": "object",
        "properties": {
            "day": {"type": "string", "description": "In small letters: monday"},
        },
        "required": ["day"],
    },
}


def ask(name, history):
    file = Path(name + ".json")
    if not file.exists():
        answer = client.messages.create(
            model="claude-haiku-5-5",
            max_tokens=4000,
            tools=[TOOL],
            messages=history,
        )
        file.write_text(answer.to_json())
    answer = json.loads(file.read_text())
    print(f"--- {name}, stop reason: {answer['stop_reason']}")
    for block in answer["content"]:
        if block["type"] == "text":
            print("text:", block["text"])
        if block["type"] == "tool_use":
            print("tool:", block["name"], block["input"], "\nid:", block["id"])
    print()
    return answer["content"]


# Step 1: Claude asks for a tool
question = {"role": "user", "content": "Which classes do you have on Tuesday?"}
blocks = ask("question", [question])

# Step 2: our code runs the tool, and sends the result
call = next(block for block in blocks if block["type"] == "tool_use")
result = {
    "type": "tool_result",
    "tool_use_id": call["id"],
    "content": CLASSES[call["input"]["day"]],
}
asked = {"role": "assistant", "content": blocks}
ask("answer", [question, asked, {"role": "user", "content": [result]}])

# Step 3: we forget the result
file = Path("forgotten.txt")
if not file.exists():
    try:
        ask("forgotten", [question, asked, {"role": "user", "content": "So?"}])
    except anthropic.BadRequestError as error:
        message = error.body["error"]["message"]
        file.write_text(f"error {error.status_code}: {message}")
print("--- forgotten\n" + file.read_text())
