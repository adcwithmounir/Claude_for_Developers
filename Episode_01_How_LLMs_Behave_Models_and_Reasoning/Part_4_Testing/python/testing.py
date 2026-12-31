import json
from pathlib import Path

import anthropic

client = anthropic.Anthropic()
PROMPT = """Sara writes: "Can you book the yoga class on Tuesday at 6 pm, please?"
Answer with a JSON object only, without a code block:
{"activity": one word in lower case, "hour": 0 to 23, "reply": a friendly sentence for Sara}"""


def ask():
    answer = client.messages.create(
        model="claude-haiku-5-5",
        max_tokens=2000,
        messages=[{"role": "user", "content": PROMPT}],
    )
    return "".join(block.text for block in answer.content if block.type == "text")


# Step 1: six answers to the same question
file = Path("answers.json")
if not file.exists():
    file.write_text(json.dumps([ask() for i in range(6)]))
answers = json.loads(file.read_text())
for answer in answers:
    print(answer)


# Step 2: test the exact text
for i in range(1, 6):
    print(f"answer {i + 1} | same text: {answers[i] == answers[0]}")


# Step 3: test what must be true
def is_valid(answer):
    try:
        booking = json.loads(answer)
        return (
            booking["activity"] == "yoga"
            and booking["hour"] == 18
            and booking["reply"].strip() != ""
        )
    except (ValueError, KeyError):
        return False


for i in range(6):
    print(f"answer {i + 1} | valid booking: {is_valid(answers[i])}")


# Step 4: two wrong answers
boxing = answers[0].replace("yoga", "boxing")
print("boxing | valid booking:", is_valid(boxing))
print("no JSON | valid booking:", is_valid("See you on Tuesday, Sara!"))
