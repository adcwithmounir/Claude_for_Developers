import asyncio
import time

import anthropic

MESSAGES = [
    "What time does the gym open on Sunday?",
    "I forgot my towel in the yoga room.",
    "Can I bring a friend to the boxing class?",
    "Is there a class for beginners?",
    "I can't come tonight. Can you cancel my class?",
]


def request(message):
    return {
        "model": "claude-haiku-5-5",
        "max_tokens": 2000,
        "messages": [{
            "role": "user",
            "content": "You work at the reception of a gym. Write a short, "
            f"friendly reply, in one sentence.\nMessage: {message}",
        }],
    }


def show(answer):
    print("-", "".join(b.text for b in answer.content if b.type == "text"))


# Step 1: one after the other
def one_by_one():
    client = anthropic.Anthropic()
    start = time.time()
    for message in MESSAGES:
        show(client.messages.create(**request(message)))
    print(f"one by one: {time.time() - start:.1f} s\n")


# Step 2: all at the same time
async def together():
    client = anthropic.AsyncAnthropic()
    start = time.time()
    calls = [client.messages.create(**request(m)) for m in MESSAGES]
    for answer in await asyncio.gather(*calls):
        show(answer)
    print(f"together: {time.time() - start:.1f} s")


one_by_one()
asyncio.run(together())
