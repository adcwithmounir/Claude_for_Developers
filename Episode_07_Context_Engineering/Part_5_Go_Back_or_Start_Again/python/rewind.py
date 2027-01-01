from pathlib import Path

import anthropic

client = anthropic.Anthropic()


def ask(name, messages):
    file = Path(f"rewind-{name}.txt")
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


# Step 1: the wrong way, and we go on
history = [user("Give me three exercises for the legs, with the machines "
                "of the gym. One short line each, no title.")]
plan = ask("machines", history)
history.append({"role": "assistant", "content": plan})
history.append(user("Sorry, I'm at home today, without any machine. "
                    "Three other exercises, please."))
ask("continue", history)

# Step 2: back to the start, with a better first message
ask("rewind", [user("Give me three exercises for the legs, at home, "
                    "without any machine. One short line each, no title.")])

# Step 3: a new subject, a new conversation
QUESTION = "Boxing or yoga for me tomorrow? One short sentence."
ask("empty", [user(QUESTION)])
NOTE = """What we know about this customer:
Sara, left knee problem, no jumps. Yoga with Lea on Tuesday."""
ask("note", [user(NOTE + "\n\n" + QUESTION)])
