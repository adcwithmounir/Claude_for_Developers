import anthropic

client = anthropic.Anthropic()

message = """Hi! I'm Sara. Can you book the yoga class
on Tuesday at 6 pm for me, please?"""
messages = [{"role": "user", "content": message}]

for model in ["claude-haiku-4-5", "claude-haiku-5-5"]:
    count = client.messages.count_tokens(model=model, messages=messages)
    print(f"{model}: {count.input_tokens} tokens")

answer = client.messages.create(
    model="claude-haiku-5-5",
    max_tokens=1000,
    messages=messages,
)
usage = answer.usage
print("sent:", usage.input_tokens)
print("written by Claude:", usage.output_tokens)

price = (usage.input_tokens * 0.10 + usage.output_tokens * 0.50) / 1_000_000
print(f"price: ${price:.6f}")
