import json
from datetime import date
from pathlib import Path

import anthropic

client = anthropic.Anthropic()

CLASSES = ["YOGA", "BOXING", "DANCE"]
COACHES = ["Mia", "Tom", "Lina"]
MESSAGES = [
    "Book yoga on Friday, for my wife and me.",
    "I want to box tomorrow.",
    "One place for dance on Thursday, with Tom.",
]
SYSTEM = """You book classes for the customers of a gym. Today is Monday, January 4, 2027.
Always book directly with the tool. Never ask a question."""


def check(booking):
    try:
        date.fromisoformat(booking["date"])
    except ValueError:
        return "WRONG DATE"
    if booking["class"] not in CLASSES:
        return "WRONG CLASS"
    if type(booking["places"]) is not int:
        return "PLACES IS A TEXT"
    if booking.get("coach", "Mia") not in COACHES:
        return "UNKNOWN COACH"
    return "ok"


def test(name, fields, required, strict):
    file = Path(name + ".txt")
    if not file.exists():
        tool = {
            "name": "book_class",
            "description": "Book a class at the gym for the customer.",
            "strict": strict,
            "input_schema": {
                "type": "object",
                "properties": fields,
                "required": required,
                "additionalProperties": False,
            },
        }
        result = f"--- {name}\n"
        for message in MESSAGES:
            answer = client.messages.create(
                model="claude-haiku-5-5",
                max_tokens=4000,
                system=SYSTEM,
                tools=[tool],
                messages=[{"role": "user", "content": message}],
            )
            for block in answer.content:
                if block.type == "tool_use":
                    result += f"[{check(block.input)}] {json.dumps(block.input)}\n"
        file.write_text(result)
    print(file.read_text())


# Step 1: four texts, all required
TEXT = {"type": "string"}
loose = {"class": TEXT, "date": TEXT, "places": TEXT, "coach": TEXT}
test("loose", loose, ["class", "date", "places", "coach"], False)

# Step 2: exact types, closed list, strict
exact = {
    "class": {"type": "string", "enum": CLASSES},
    "date": {"type": "string", "format": "date"},
    "places": {"type": "integer", "description": "Number of persons"},
    "coach": {"type": "string", "description": "First name of the coach"},
}
test("exact", exact, ["class", "date", "places", "coach"], True)

# Step 3: the coach is optional
exact["coach"]["description"] = "Only if the customer gives the name of a coach"
test("optional", exact, ["class", "date", "places"], True)
