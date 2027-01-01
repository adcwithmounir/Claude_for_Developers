from enum import Enum
from pathlib import Path

import anthropic
from anthropic.types import Message
from pydantic import BaseModel, ValidationError

client = anthropic.Anthropic()

Kind = Enum("Kind", {name: name for name in ["BOOKING", "OTHER"]})
Sport = Enum("Sport", {name: name for name in ["YOGA", "BOXING", "DANCE"]})
DAYS = ["MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"]
Day = Enum("Day", {name: name for name in DAYS})


class Request(BaseModel):
    kind: Kind
    sport: Sport
    day: Day
    places: int


MESSAGES = [
    "Two places for yoga on Monday, please.",
    "Twelve places for yoga on Monday, for my company.",
    "One place for boxing on Sunday, please.",
    "Is there a car park next to the gym?",
]
TIMETABLE = {
    Sport.YOGA: [Day.MONDAY, Day.THURSDAY],
    Sport.BOXING: [Day.TUESDAY, Day.FRIDAY],
    Sport.DANCE: [Day.WEDNESDAY],
}


def ask(number, limit):
    file = Path(f"message-{number}-limit-{limit}.json")
    if not file.exists():
        schema = anthropic.transform_schema(Request)
        answer = client.messages.create(
            model="claude-haiku-5-5",
            max_tokens=limit,
            system="Read the message of a customer of a gym.",
            messages=[{"role": "user", "content": MESSAGES[number - 1]}],
            output_config={"format": {"type": "json_schema", "schema": schema}},
        )
        file.write_text(answer.model_dump_json())
    return Message.model_validate_json(file.read_text())


def text(answer):
    return "".join(block.text for block in answer.content if block.type == "text")


def problem(request):
    if request.kind == Kind.OTHER:
        return "not a booking"
    if not 1 <= request.places <= 4:
        return "1 to 4 places only"
    if request.day not in TIMETABLE[request.sport]:
        return "no class on this day"
    return ""


def handle(number):
    for limit in [10, 4000]:
        answer = ask(number, limit)
        if answer.stop_reason == "end_turn":
            try:
                request = Request.model_validate_json(text(answer))
                why = problem(request)
                return "HUMAN: " + why if why else "BOOKED"
            except ValidationError:
                print("not the JSON that we expect")
    return "HUMAN: no complete answer"


def show(number, limit):
    answer = ask(number, limit)
    print("limit:", limit)
    print("stop reason:", answer.stop_reason)
    print("text:", text(answer), "\n")


# Step 1: the same message, with two limits
show(1, 10)
show(1, 4000)

# Step 2: a perfect JSON, and our own rules
for number in range(1, 5):
    json_text = text(ask(number, 4000))
    print(json_text)
    print("  ->", problem(Request.model_validate_json(json_text)) or "ok")

# Step 3: one function that never breaks
print()
for number in range(1, 5):
    print(handle(number), "|", MESSAGES[number - 1])
