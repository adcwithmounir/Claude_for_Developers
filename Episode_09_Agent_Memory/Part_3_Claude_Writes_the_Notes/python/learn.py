from pathlib import Path

import anthropic

client = anthropic.Anthropic()
RULES = """You keep the notes of a gym about one customer.
Read the old notes and the new visit, then write the complete new notes.
Keep only the facts that are still useful next month.
If a fact changed, keep only the new one.
One short line for each fact, for example: health: left knee, no jumps
Write only the notes, with no title."""


def ask(name, system, message):
    file = Path(f"learn-{name}.txt")
    if not file.exists():
        answer = client.messages.create(
            model="claude-haiku-5-5",
            max_tokens=4000,
            system=system,
            messages=[{"role": "user", "content": message}],
        )
        text = "".join(b.text for b in answer.content if b.type == "text")
        file.write_text(text)
    return file.read_text()


def update(number, notes, visit):
    message = f"<notes>\n{notes}\n</notes>\n<visit>\n{visit}\n</visit>"
    return ask(f"notes-{number}", RULES, message)


# Step 1: after the first visit, Claude writes the notes
visits = Path("sessions.md").read_text().split("# Visit ")
notes = update(1, "(no notes yet)", visits[1])
print(f"After visit 1:\n{notes}\n")

# Step 2: after each new visit, Claude updates them
for i in range(2, 5):
    notes = update(i, notes, visits[i])
    print(f"After visit {i}:\n{notes}\n")

# Step 3: a new conversation, with the notes only
system = f"""You are the assistant of a gym. Two short sentences.
Our notes about this customer:
<notes>
{notes}
</notes>"""
question = "Hi, it's Sara. Which class did I book? And can I do boxing?"
print(ask("answer", system, question))
