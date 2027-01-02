import time
from pathlib import Path

import anthropic

client = anthropic.Anthropic()


def request(question, limit=4000):
    return {
        "model": "claude-haiku-5-5",
        "max_tokens": limit,
        "messages": [{"role": "user", "content": question}],
    }


def compare(name, question):
    file = Path(name + ".txt")
    if not file.exists():
        start = time.time()
        client.messages.create(**request(question))
        wait = time.time() - start

        start = time.time()
        first = None
        with client.messages.stream(**request(question)) as stream:
            for piece in stream.text_stream:
                if first is None:
                    first = time.time() - start
        end = time.time() - start
        file.write_text(
            f"{name} | wait: {wait:.1f} s | "
            f"stream: first {first:.1f} s, end {end:.1f} s"
        )
    print(file.read_text())


# Step 1: a short answer, for our program
compare("short", "The shower is cold! Is it a complaint? Only YES or NO.")

# Step 2: a long answer, for a person
compare("long", "Write the rules of a gym, in about 400 words.")

# Step 3: a very high limit
big = request("Write one sentence to welcome a new member.", 64000)
try:
    client.messages.create(**big)
except ValueError as error:
    print("error:", error)
file = Path("big.txt")
if not file.exists():
    with client.messages.stream(**big) as stream:
        answer = stream.get_final_message()
    tokens = answer.usage.output_tokens
    file.write_text(f"stop: {answer.stop_reason}, tokens: {tokens}")
print(file.read_text())
