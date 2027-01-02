import json
from pathlib import Path

import anthropic

client = anthropic.Anthropic()


def ask(question):
    file = Path("events.jsonl")
    if not file.exists():
        stream = client.messages.create(
            model="claude-haiku-5-5",
            max_tokens=4000,
            messages=[{"role": "user", "content": question}],
            stream=True,
        )
        lines = [event.to_json(indent=None) for event in stream]
        file.write_text("\n".join(lines))
    return [json.loads(line) for line in file.read_text().split("\n")]


# Step 1: the name of each event
events = ask("I'm a beginner. Yoga or boxing? Answer in two short sentences.")
for event in events:
    print(event["type"], event.get("index", ""))

# Step 2: put the pieces together
text = ""
for event in events:
    piece = event.get("delta", {}).get("text")
    if piece:
        print(f"[{piece}]")
        text += piece
print("text:", text)

# Step 3: the end of the message
for event in events:
    if event["type"] == "message_delta":
        print("stop:", event["delta"]["stop_reason"])
        print("tokens:", event["usage"]["output_tokens"])
    if event["type"] == "message_stop":
        print("The message is complete.")
