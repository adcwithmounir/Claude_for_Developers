from pathlib import Path

import anthropic

client = anthropic.Anthropic()
REVIEWS = Path("reviews.md").read_text()
QUESTION = "Which problem do we repair first? One short sentence."


def ask(name, messages):
    file = Path(f"helper-{name}.txt")
    if not file.exists():
        answer = client.messages.create(
            model="claude-haiku-5-5",
            max_tokens=4000,
            messages=messages,
        )
        text = "".join(b.text for b in answer.content if b.type == "text")
        tokens = answer.usage.input_tokens
        file.write_text(f"{name}: {tokens} input tokens\n{text}")
    print(file.read_text() + "\n")
    return file.read_text().split("\n", 1)[1]


def user(text):
    return {"role": "user", "content": text}


# Step 1: everything in the main conversation
ask("alone", [user(REVIEWS + "\n" + QUESTION)])

# Step 2: the helper reads, and writes a short report
TASK = """You read the reviews of a gym for another assistant.
Find the three problems that come back the most.
For each one, write one line: the problem, and one short example.
Write only these three lines."""
report = ask("report", [user(TASK + "\n\n" + REVIEWS)])

# Step 3: the main conversation gets only the report
main = [user("The report of our helper:\n" + report + "\n\n" + QUESTION)]
answer = ask("main", main)
main.append({"role": "assistant", "content": answer})
main.append(user("And what did Nina write? One short sentence."))
ask("nina", main)
