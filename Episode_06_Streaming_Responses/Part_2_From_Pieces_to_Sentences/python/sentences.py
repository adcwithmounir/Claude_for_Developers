import json
from pathlib import Path

import anthropic

client = anthropic.Anthropic()


def live():
    file = Path("pieces.json")
    if file.exists():
        yield from json.loads(file.read_text())
        return
    prompt = (
        "Present a yoga class to a new member of a gym, in six "
        "short sentences. Plain text, and a period after each sentence."
    )
    pieces = []
    with client.messages.stream(
        model="claude-haiku-5-5",
        max_tokens=4000,
        messages=[{"role": "user", "content": prompt}],
    ) as stream:
        for piece in stream.text_stream:
            yield piece
            pieces.append(piece)
    file.write_text(json.dumps(pieces))


# Step 1: show each piece when it arrives
for piece in live():
    print(piece, end="|", flush=True)
print("\n")

# Step 2: wait for a complete sentence
buffer = ""
for piece in live():
    buffer += piece
    while ". " in buffer:
        sentence, buffer = buffer.split(". ", 1)
        print("> " + sentence + ".")

# Step 3: the rest, at the end
print("> " + buffer)
