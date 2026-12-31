import time
from pathlib import Path

import anthropic

client = anthropic.Anthropic()
MESSAGES = [
    "What time does the gym open on Sunday?",
    "I forgot my towel in the yoga room.",
    "Can I bring a friend to the boxing class?",
    "Is there a class for beginners?",
    "I can't come tonight. Can you cancel my class?",
]

# Step 1: send all the requests, only once
file = Path("batch-id.txt")
if not file.exists():
    requests = []
    for number, message in enumerate(MESSAGES, start=1):
        requests.append({
            "custom_id": f"message-{number}",
            "params": {
                "model": "claude-haiku-5-5",
                "max_tokens": 2000,
                "messages": [{
                    "role": "user",
                    "content": "You work at the reception of a gym. Write a short, "
                    f"friendly reply, in one sentence.\nMessage: {message}",
                }],
            },
        })
    batch = client.messages.batches.create(requests=requests)
    file.write_text(batch.id)
batch_id = file.read_text()
print("batch:", batch_id)

# Step 2: wait for the end
batch = client.messages.batches.retrieve(batch_id)
while batch.processing_status != "ended":
    print("status:", batch.processing_status)
    time.sleep(30)
    batch = client.messages.batches.retrieve(batch_id)
print("status:", batch.processing_status)
print("succeeded:", batch.request_counts.succeeded)

# Step 3: read the results
sent = written = 0
for result in client.messages.batches.results(batch_id):
    if result.result.type == "succeeded":
        answer = result.result.message
        text = "".join(b.text for b in answer.content if b.type == "text")
        print(f"{result.custom_id}: {text}")
        sent += answer.usage.input_tokens
        written += answer.usage.output_tokens
    else:
        print(f"{result.custom_id}: not succeeded")
normal = (sent * 0.10 + written * 0.50) / 1_000_000
print(f"normal price: ${normal:.6f} | batch price: ${normal / 2:.6f}")
