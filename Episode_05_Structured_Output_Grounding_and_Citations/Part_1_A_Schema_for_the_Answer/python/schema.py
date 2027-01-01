import json
from pathlib import Path

import anthropic

client = anthropic.Anthropic()

MESSAGES = [
    "Hi, it's Sara. I'd like two places for yoga on Monday.",
    "Please cancel my boxing class tomorrow. Thanks, Tom",
    "Can I do dance on Friday instead of Thursday?",
]
ACTIONS = ["BOOK", "CANCEL", "MOVE"]


def schema(name, action):
    return {
        "type": "object",
        "properties": {
            "name": name,
            "action": action,
            "sport": {"type": "string"},
        },
        "required": ["name", "action", "sport"],
        "additionalProperties": False,
    }


def test(name, schema):
    file = Path(name + ".txt")
    if not file.exists():
        result = f"--- {name}\n"
        for message in MESSAGES:
            prompt = "Read this message of a customer.\n\n" + message
            answer = client.messages.create(
                model="claude-haiku-5-5",
                max_tokens=4000,
                messages=[{"role": "user", "content": prompt}],
                output_config={"format": {"type": "json_schema", "schema": schema}},
            )
            text = "".join(b.text for b in answer.content if b.type == "text")
            order = json.loads(text)
            mark = "ok" if order["action"] in ACTIONS else "WRONG ACTION"
            result += f"[{mark}] {json.dumps(order)}\n"
        file.write_text(result)
    print(file.read_text())


# Step 1: three fields, and each one is a text
TEXT = {"type": "string"}
test("text", schema(TEXT, TEXT))

# Step 2: a closed list of actions
ACTION = {"type": "string", "enum": ACTIONS}
test("enum", schema(TEXT, ACTION))

# Step 3: the name can be missing
TEXT_OR_NULL = {"type": ["string", "null"]}
test("null", schema(TEXT_OR_NULL, ACTION))
