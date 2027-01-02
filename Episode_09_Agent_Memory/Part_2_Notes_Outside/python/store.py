from pathlib import Path

import anthropic

client = anthropic.Anthropic()
FOLDER = Path("notes")


def save(customer, facts):
    FOLDER.mkdir(exist_ok=True)
    (FOLDER / f"{customer}.txt").write_text("\n".join(facts))


def load(customer, topic=""):
    file = FOLDER / f"{customer}.txt"
    if not file.exists():
        return "We have no notes about this customer."
    facts = file.read_text().splitlines()
    return "\n".join(fact for fact in facts if fact.startswith(topic))


def ask(name, notes, question):
    file = Path(f"store-{name}.txt")
    if not file.exists():
        answer = client.messages.create(
            model="claude-haiku-5-5",
            max_tokens=4000,
            system="You are the assistant of a gym. Answer in one short sentence.\n"
            f"Our notes about this customer:\n<notes>\n{notes}\n</notes>",
            messages=[{"role": "user", "content": question}],
        )
        text = "".join(b.text for b in answer.content if b.type == "text")
        tokens = answer.usage.input_tokens
        file.write_text(f"{name}: {tokens} input tokens\n{text}\n")
    print(file.read_text())


# Step 1: at the end of a visit, we save the facts
save("customer-17", [
    "health: left knee, no jumps",
    "booking: pilates, Thursday at 19:00",
    "payment: ten-class card",
    "contact: email, never by phone",
])
print(load("customer-17") + "\n")

# Step 2: a new conversation, for two different customers
QUESTION = "Can I do the boxing class tonight?"
ask("sara", load("customer-17"), QUESTION)
ask("nina", load("customer-42"), QUESTION)

# Step 3: only the notes that we need
ask("health", load("customer-17", "health"), QUESTION)
