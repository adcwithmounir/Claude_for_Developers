from pathlib import Path

import anthropic

client = anthropic.Anthropic()
QUESTION = (
    "Hi, it's Sara. Which class did I book? "
    "And can I do boxing? Two short sentences."
)


def read_visits():
    messages = []
    for line in Path("sessions.md").read_text().splitlines():
        role, _, text = line.partition(": ")
        if role in ("user", "assistant"):
            messages.append({"role": role, "content": text})
    return messages


def ask(name, past):
    file = Path(f"forget-{name}.txt")
    if not file.exists():
        answer = client.messages.create(
            model="claude-haiku-5-5",
            max_tokens=4000,
            messages=past + [{"role": "user", "content": QUESTION}],
        )
        text = "".join(b.text for b in answer.content if b.type == "text")
        tokens = answer.usage.input_tokens
        file.write_text(f"{name}: {tokens} input tokens\n{text}\n")
    print(file.read_text())


# Step 1: a new conversation, with nothing before
ask("nothing", [])

# Step 2: we send the four old visits again
visits = read_visits()
ask("everything", visits)

# Step 3: the same customer, after one hundred visits
file = Path("forget-100.txt")
if not file.exists():
    count = client.messages.count_tokens(
        model="claude-haiku-5-5",
        messages=visits * 25,
    )
    file.write_text(str(count.input_tokens))
print("100 visits:", file.read_text(), "tokens")
