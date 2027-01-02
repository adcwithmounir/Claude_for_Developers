import json
from pathlib import Path

import anthropic

client = anthropic.Anthropic()
TOOL = {
    "name": "book_class",
    "description": "Book a class of the gym for a customer.",
    "input_schema": {
        "type": "object",
        "properties": {
            "name": {"type": "string"},
            "sport": {"type": "string"},
            "places": {"type": "integer"},
            "note": {"type": "string"},
        },
        "required": ["name", "sport", "places", "note"],
    },
}


def ask(limit):
    file = Path(f"limit-{limit}.jsonl")
    if not file.exists():
        prompt = (
            "Book yoga for Sara, 12 places. "
            "Note: it's a birthday, and we bring our own mats."
        )
        stream = client.messages.create(
            model="claude-haiku-5-5",
            max_tokens=limit,
            tools=[TOOL],
            thinking={"type": "disabled"},
            messages=[{"role": "user", "content": prompt}],
            stream=True,
        )
        lines = [event.to_json(indent=None) for event in stream]
        file.write_text("\n".join(lines))
    return [json.loads(line) for line in file.read_text().split("\n")]


def valid(text):
    try:
        json.loads(text)
        return True
    except json.JSONDecodeError:
        return False


def run(events):
    text = ""
    reason = ""
    for event in events:
        delta = event.get("delta", {})
        text += delta.get("partial_json", "")
        reason = delta.get("stop_reason", reason)
    print(f"stop: {reason}, valid: {valid(text)}")
    if reason == "tool_use" and valid(text):
        print("BOOKED:", text)
    else:
        print("NOTHING BOOKED:", text)


# Step 1: the pieces of the input
text = ""
for event in ask(4000):
    piece = event.get("delta", {}).get("partial_json")
    if piece:
        text += piece
        print(f"{valid(text)} [{piece}]")

# Step 2: the tool runs only at the end
run(ask(4000))

# Step 3: the limit cuts the call
run(ask(80))
