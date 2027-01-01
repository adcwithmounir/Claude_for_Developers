import json
from pathlib import Path

import anthropic

client = anthropic.Anthropic()


def ask(history):
    return client.messages.create(
        model="claude-haiku-5-5",
        max_tokens=16000,
        output_config={"effort": "high"},
        messages=history,
    )


# Step 1: a first answer, saved with all its blocks
PLAN = """One room is free tonight, from 6 to 9 pm, for yoga, boxing and dance.
Each class takes one hour. Tom teaches boxing and dance.
He needs one hour of rest between his two classes. Dance is not the last class.
Give me the timetable, one line for each class, and nothing else."""
file = Path("plan.json")
if not file.exists():
    file.write_text(ask([{"role": "user", "content": PLAN}]).to_json())
blocks = json.loads(file.read_text())["content"]
for block in blocks:
    if block["type"] == "thinking":
        print("thinking block, text:", len(block["thinking"]), "characters,",
              "signature:", len(block["signature"]), "characters")
    if block["type"] == "text":
        print("text block:\n" + block["text"] + "\n")

# Step 2: the next question, with the complete answer in the history
CHANGE = "Mia will teach boxing tonight, but she can only come at 6 pm. New timetable?"


def follow(name, content):
    file = Path(name + ".txt")
    if not file.exists():
        try:
            answer = ask([
                {"role": "user", "content": PLAN},
                {"role": "assistant", "content": content},
                {"role": "user", "content": CHANGE},
            ])
            text = "".join(b.text for b in answer.content if b.type == "text")
        except anthropic.BadRequestError as error:
            text = f"error {error.status_code}: {error.body['error']['message']}"
        file.write_text(text)
    print(f"--- {name}\n{file.read_text()}\n")


follow("complete", blocks)

# Step 3: the same blocks, but the signature is cut
for block in blocks:
    if block["type"] == "thinking":
        block["signature"] = block["signature"][:100]
follow("cut", blocks)
