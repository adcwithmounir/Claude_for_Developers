import json
from pathlib import Path

import anthropic

client = anthropic.Anthropic()

TOOL = {
    "name": "get_classes",
    "description": "Get the classes of the gym for one day, with the free places.",
    "input_schema": {
        "type": "object",
        "properties": {
            "day": {"type": "string", "description": "In small letters: monday"},
        },
        "required": ["day"],
    },
}


def chat(name, question, run):
    file = Path(name + ".txt")
    if not file.exists():
        log, tokens = f"--- {name}\n", 0
        history = [{"role": "user", "content": question}]
        for turn in range(5):
            answer = client.messages.create(
                model="claude-haiku-5-5",
                max_tokens=4000,
                system="Answer in two short sentences at most, in plain text.",
                tools=[TOOL],
                messages=history,
            )
            tokens += answer.usage.input_tokens
            history.append({"role": "assistant", "content": answer.content})
            for b in answer.content:
                if b.type == "text":
                    log += f"claude: {b.text}\n"
            if answer.stop_reason != "tool_use":
                break
            results = []
            for call in answer.content:
                if call.type == "tool_use":
                    result = {"type": "tool_result", "tool_use_id": call.id}
                    try:
                        result["content"] = run(call.input["day"])
                    except ValueError as error:
                        result["content"] = str(error)
                        result["is_error"] = True
                    results.append(result)
                    log += f"tool: {call.input['day']} -> {result['content'][:120]}\n"
            history.append({"role": "user", "content": results})
        file.write_text(log + f"input: {tokens} tokens\n")
    print(file.read_text())


# Step 1: the tool returns everything that is in the database
NAMES = ["yoga", "boxing", "dance", "pilates", "cycling", "stretching"]
ROWS = [
    {
        "class_uuid": f"8f14e45f-ceea-467f-a8d1-00000000000{i}",
        "room_uuid": f"c9f0f895-fb98-4b91-99f4-00000000000{i}",
        "created_at": "2026-09-01T08:00:00.000Z",
        "updated_at": "2026-12-15T17:42:10.000Z",
        "sync_status": 3,
        "name": name,
        "hour": 15 + i,
        "capacity": 20,
        "booked": 20 if i % 2 else 14 + i,
    }
    for i, name in enumerate(NAMES)
]
QUESTION = "Which classes still have a free place on Friday?"
chat("everything", QUESTION, lambda day: json.dumps(ROWS))

# Step 2: the tool returns only what Claude needs
USEFUL = "; ".join(
    f"{r['name']}, {r['hour']}:00, {r['capacity'] - r['booked']} free places" for r in ROWS
)
chat("useful", QUESTION, lambda day: USEFUL)


# Step 3: an error without a reason, then an error that helps
def error_500(day):
    raise ValueError("error 500")


def closed(day):
    if day == "sunday":
        raise ValueError("Closed on Sunday. Ask for another day, monday to saturday.")
    return USEFUL


WEEKEND = "I want to come this Sunday. Which classes can I take? If not, the day before."
chat("bad-error", WEEKEND, error_500)
chat("good-error", WEEKEND, closed)
