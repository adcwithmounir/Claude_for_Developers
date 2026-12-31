import time
from pathlib import Path

import anthropic

client = anthropic.Anthropic()

# Step 1: the models we can use
for model in client.models.list().data:
    print(model.id)

TASK = """FitSlot rule: a refund is possible until 12 hours before the class.
Sara's class is on Tuesday at 6 pm. She cancelled on Tuesday at 7 am.
Can she get a refund? Answer in one short sentence."""


def ask(model, input_price, output_price):
    start = time.time()
    answer = client.messages.create(
        model=model,
        max_tokens=4000,
        messages=[{"role": "user", "content": TASK}],
    )
    seconds = time.time() - start

    sent = answer.usage.input_tokens
    written = answer.usage.output_tokens
    price = (sent * input_price + written * output_price) / 1_000_000

    text = "".join(block.text for block in answer.content if block.type == "text")
    return f"""{model} | {seconds:.1f} s | {sent} + {written} tokens | ${price:.6f}
100,000 messages: ${price * 100_000:.0f}
{text}"""


def compare(model, input_price, output_price):
    file = Path(model + ".txt")
    if not file.exists():
        file.write_text(ask(model, input_price, output_price))
    print("\n" + file.read_text())


# Step 2: the smallest model
compare("claude-haiku-5-5", 0.10, 0.50)

# Step 3: the three other models
compare("claude-sonnet-5-6", 2, 10)
compare("claude-opus-5-6", 4, 20)
compare("claude-fable-5-2", 8, 40)
