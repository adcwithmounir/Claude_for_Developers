from pathlib import Path

import anthropic

client = anthropic.Anthropic()
MESSAGES = Path("messages.md").read_text().splitlines()
SORT = """Sort the message of a customer of our gym.
Answer with one word only: price, cancel, or other."""
CANCEL = """Answer the customer of our gym in one short sentence.
Our rule: a class can be cancelled for free, up to 4 hours before."""


def ask(name, system, message):
    file = Path(f"flow-{name}.txt")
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


def workflow(number):
    message = MESSAGES[number - 1]
    print("message:", message)
    kind = ask(f"sort-{number}", SORT, message).strip().lower()
    print("step 1, Claude sorts:", kind)
    if kind == "price":
        print("step 2, our text: 80 euros for ten classes.")
    elif kind == "cancel":
        print("step 2, Claude writes:", ask(f"write-{number}", CANCEL, message))
    else:
        print("step 2, a person: this message is not in our plan")
    print()


# Step 1: Claude sorts the message
workflow(1)

# Step 2: our code chooses the next step
workflow(2)

# Step 3: a message that we did not plan
workflow(3)
