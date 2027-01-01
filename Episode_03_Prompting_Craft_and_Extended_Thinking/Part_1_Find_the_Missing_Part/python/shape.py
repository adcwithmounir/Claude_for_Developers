import json
from pathlib import Path

import anthropic

client = anthropic.Anthropic()

MESSAGES = [
    "I paid twice in May! Please fix this today.",
    "Hi, can I move my yoga class from Monday to Friday?",
    "The shower on the first floor is cold. No hurry.",
]
TEAMS = ["PAYMENT", "BOOKING", "BUILDING"]


def check(text):
    try:
        ticket = json.loads(text)
    except ValueError:
        return "NOT JSON"
    return "ok" if ticket.get("category") in TEAMS else "WRONG CATEGORY"


def test(name, instruction):
    file = Path(name + ".txt")
    if not file.exists():
        result = f"--- {name}\n"
        for message in MESSAGES:
            answer = client.messages.create(
                model="claude-haiku-5-5",
                max_tokens=4000,
                messages=[{"role": "user", "content": f"{instruction}\n\n{message}"}],
            )
            text = "".join(b.text for b in answer.content if b.type == "text")
            start = " ".join(text.split())[:150]
            result += f"[{check(text)}] {start}\n"
        file.write_text(result)
    print(file.read_text())


# Step 1: a vague instruction
test("vague", "Extract the key information from this message.")

# Step 2: the names of the fields
test("fields", "Extract the category, the urgency and a short summary, as JSON.")

# Step 3: a complete output constraint
test("constraint", """Extract three fields from this message, as JSON:
"category": PAYMENT, BOOKING or BUILDING
"urgency": LOW or HIGH
"summary": one sentence, ten words at most
Answer with the JSON object only: no code block, no other text.""")
