import json
from pathlib import Path

import anthropic

client = anthropic.Anthropic()
BETAS = ["compact-2026-09-04"]
QUESTION = "Which two sports must I avoid, and why? One short sentence."


def read_chat():
    messages = []
    for line in Path("chat.md").read_text().splitlines():
        role, text = line.split(": ", 1)
        messages.append({"role": role, "content": text})
    return messages


def ask(name, messages):
    file = Path(f"compact-{name}.txt")
    if not file.exists():
        answer = client.beta.messages.create(
            model="claude-haiku-5-5",
            max_tokens=4000,
            betas=BETAS,
            messages=messages + [{"role": "user", "content": QUESTION}],
        )
        text = "".join(b.text for b in answer.content if b.type == "text")
        tokens = answer.usage.input_tokens
        file.write_text(f"{name}: {tokens} input tokens\n{text}\n")
    print(file.read_text())


def compact(messages):
    file = Path("compact-block.json")
    if not file.exists():
        answer = client.beta.messages.create(
            model="claude-haiku-5-5",
            max_tokens=16000,
            betas=BETAS,
            messages=messages,
            compaction={"type": "summarize"},
        )
        if answer.stop_reason != "compaction":
            raise RuntimeError("no summary, keep the history")
        file.write_text(answer.content[0].to_json())
    return json.loads(file.read_text())


# Step 1: the complete conversation
chat = read_chat()
ask("full", chat)

# Step 2: the API writes a summary
block = compact(chat)
print(len(chat), "messages before, 1 message after")
print(block["content"][:900] + "\n")

# Step 3: we continue with the summary
ask("summary", [{"role": "assistant", "content": [block]}])
