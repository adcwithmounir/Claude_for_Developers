import json
from pathlib import Path

import anthropic

client = anthropic.Anthropic()
BETAS = ["compact-2026-09-04"]


def read_chat():
    messages = []
    for line in Path("chat.md").read_text().splitlines():
        role, text = line.split(": ", 1)
        messages.append({"role": role, "content": text})
    return messages


def ask(name, messages, question):
    file = Path(f"summary-{name}.txt")
    if not file.exists():
        answer = client.beta.messages.create(
            model="claude-haiku-5-5",
            max_tokens=4000,
            betas=BETAS,
            messages=messages + [{"role": "user", "content": question}],
        )
        text = "".join(b.text for b in answer.content if b.type == "text")
        file.write_text(f"Q: {question}\nA: {text}\n")
    print(file.read_text())


def compact(name, messages, instructions):
    file = Path(f"summary-{name}.json")
    if not file.exists():
        answer = client.beta.messages.create(
            model="claude-haiku-5-5",
            max_tokens=16000,
            betas=BETAS,
            messages=messages,
            compaction={"type": "summarize", "instructions": instructions},
        )
        if answer.stop_reason != "compaction":
            raise RuntimeError("no summary, keep the history")
        file.write_text(answer.content[0].to_json())
    block = json.loads(file.read_text())
    print(f"--- {name}\n{block['content']}\n")
    return [{"role": "assistant", "content": [block]}]


# Step 1: an instruction that says almost nothing
chat = read_chat()
BOOKINGS = "Which classes did I book? Give the day and the hour."
short = compact("vague", chat, "Say in one sentence what we talked about.")
ask("vague", short, BOOKINGS)

# Step 2: we say what to keep
KEEP = """Write a summary for the next assistant of the gym.
Keep the health problems, the decisions, the bookings with day and hour,
the prices, and each error with its solution.
One short line for each fact, no title. Don't call any tool."""
short = compact("precise", chat, KEEP)
ask("precise", short, BOOKINGS)

# Step 3: the last messages stay word for word
LAST = "What was my last message before this one? Copy it exactly."
ask("no-tail", short, LAST)
short = compact("older", chat[:-4], KEEP)
ask("tail", short + chat[-4:], LAST)
