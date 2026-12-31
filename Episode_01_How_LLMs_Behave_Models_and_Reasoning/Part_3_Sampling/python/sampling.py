import anthropic

client = anthropic.Anthropic()


def ask(prompt, **options):
    answer = client.messages.create(
        model="claude-haiku-5-5",
        max_tokens=2000,
        messages=[{"role": "user", "content": prompt}],
        **options,
    )
    for block in answer.content:
        if block.type == "text":
            print("-", block.text)


open_question = "Write one slogan of five words for FitSlot, a gym booking app."
for i in range(5):
    ask(open_question)

try:
    ask(open_question, extra_body={"temperature": 0})
except anthropic.BadRequestError as e:
    print(f"error {e.status_code}: {e.body['error']['message']}")

closed_question = """Classify this message: "I paid twice for my yoga class."
Answer with one word only: BOOKING, PAYMENT or OTHER."""
for i in range(5):
    ask(closed_question)
