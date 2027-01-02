import json
import time
from pathlib import Path

import anthropic

client = anthropic.Anthropic()
REQUEST = {
    "model": "claude-haiku-5-5",
    "max_tokens": 4000,
    "system": "You answer for a gym. The rule: a customer can always cancel, "
    "but less than 4 hours before the class, the price is lost. "
    "Say first if it is possible, then the price. Two short sentences.",
    "messages": [{
        "role": "user",
        "content": "My yoga class is at 6 pm. Can I cancel it at 4 pm?",
    }],
}


def read(attempt):
    file = Path(f"attempt-{attempt}.json")
    if not file.exists():
        text = ""
        complete = False
        with client.messages.create(**REQUEST, stream=True) as stream:
            for event in stream:
                if event.type == "content_block_delta":
                    if event.delta.type == "text_delta":
                        text += event.delta.text
                if attempt == 1 and len(text) > 18:
                    break  # the network is cut, only for our test
                if event.type == "message_stop":
                    complete = True
        file.write_text(json.dumps({"text": text, "complete": complete}))
    return json.loads(file.read_text())


# Step 1: the loop is finished, so we show the answer
answer = read(1)
print("customer sees:", answer["text"])

# Step 2: is the message finished too?
print("complete:", answer["complete"])

# Step 3: throw it away, and ask again
for attempt in range(1, 4):
    answer = read(attempt)
    print(f"attempt {attempt}: {answer['complete']}")
    if answer["complete"]:
        print("customer sees:", answer["text"])
        break
    time.sleep(attempt)
