from pathlib import Path

import anthropic

client = anthropic.Anthropic()
LIMIT = 3000


def count(name, messages):
    file = Path(f"count-{name}.txt")
    if not file.exists():
        answer = client.messages.count_tokens(
            model="claude-haiku-5-5",
            messages=messages,
        )
        file.write_text(str(answer.input_tokens))
    return int(file.read_text())


def read_chat():
    messages = []
    for line in Path("chat.md").read_text().splitlines():
        role, text = line.split(": ", 1)
        messages.append({"role": role, "content": text})
    return messages


def timetable(size):
    line = "yoga, 18:00, room 2, with Lea"
    return "\n".join(f"class {n}: {line}" for n in range(1, size + 1))


# Step 1: count one question
chat = read_chat()
print("first question:", count("first", chat[:1]), "tokens")

# Step 2: what we send at each request
total = 0
for end in range(1, len(chat), 2):
    tokens = count(f"chat-{end}", chat[:end])
    total += tokens
    print(f"{end} messages: {tokens} tokens")
print("all the requests:", total, "tokens")

# Step 3: a small result in the test, a big one in real life
for name, size in [("test", 5), ("real", 200)]:
    result = {"role": "user", "content": timetable(size)}
    tokens = count(name, chat + [result])
    answer = "send" if tokens <= LIMIT else "too big, don't send"
    print(f"{name}, {size} classes: {tokens} tokens -> {answer}")
