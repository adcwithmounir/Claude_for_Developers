import anthropic

client = anthropic.Anthropic()
MODEL = "claude-haiku-4-5"


def ask(messages, max_tokens):
    answer = client.messages.create(model=MODEL, max_tokens=max_tokens, messages=messages)
    print(f"sent: {answer.usage.input_tokens}, stop reason: {answer.stop_reason}")
    return answer.content[0].text


# 1. The history grows
history = []
for question in [
    "Hi, I'm Sara. Which class is good for a beginner?",
    "Is it hard for my back?",
    "What is my name?",
]:
    history.append({"role": "user", "content": question})
    text = ask(history, 300)
    history.append({"role": "assistant", "content": text})
    print(text)

# 2. Keep only the last question
trimmed = [history[4]]
print(ask(trimmed, 300))

# 3. Too large
line = "Yoga class, Tuesday, 6 pm, 12 places.\n"
sample = [{"role": "user", "content": line * 1000}]
tokens = client.messages.count_tokens(model=MODEL, messages=sample).input_tokens
lines = 199_000 * 1000 // tokens
try:
    ask([{"role": "user", "content": line * (lines * 2)}], 300)
except anthropic.BadRequestError as e:
    print(f"error {e.status_code}: {e.body['error']['message']}")

# 4. The answer is cut
task = "Write a story about a yoga class."
print(ask([{"role": "user", "content": task}], 50))
