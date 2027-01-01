from pathlib import Path

import anthropic

client = anthropic.Anthropic()


def ask(task, thinking):
    return client.messages.create(
        model="claude-haiku-5-5",
        max_tokens=16000,
        thinking=thinking,
        messages=[{"role": "user", "content": task}],
    )


# Step 1: the old setting, a fixed budget
LABEL = """Is this message about a BOOKING or a PAYMENT? Answer with one word.
I paid twice in May!"""
file = Path("budget.txt")
if not file.exists():
    try:
        ask(LABEL, {"type": "enabled", "budget_tokens": 2000})
        file.write_text("accepted")
    except anthropic.BadRequestError as error:
        file.write_text(f"error {error.status_code}: {error.body['error']['message']}")
print(file.read_text() + "\n")


# Step 2: a simple task, without and with thinking
def compare(name, task, expected, thinking):
    file = Path(name + ".txt")
    if not file.exists():
        answers, written, thought = [], 0, 0
        for _ in range(5):
            answer = ask(task, thinking)
            text = "".join(b.text for b in answer.content if b.type == "text")
            answers.append(text)
            written += answer.usage.output_tokens
            details = answer.usage.output_tokens_details
            thought += details.thinking_tokens if details else 0
        starts = " | ".join(" ".join(a.split())[:30] for a in answers)
        result = f"--- {name}: {answers.count(expected)} of 5 correct\n"
        result += f"answers: {starts}\n"
        result += f"written: {written} tokens, {thought} for thinking\n"
        file.write_text(result)
    print(file.read_text())


OFF = {"type": "disabled"}
ON = {"type": "adaptive"}
compare("label-off", LABEL, "PAYMENT", OFF)
compare("label-on", LABEL, "PAYMENT", ON)

# Step 3: a problem with several steps
PRICE = """Sara comes every Tuesday and every Friday, from January 4 to March 31, 2027.
January 4 is a Monday. The gym is closed from February 8 to February 21.
One class costs 11 euros. A card for 10 classes costs 85 euros.
What is the lowest price for all her classes? Answer with the number only."""
compare("price-off", PRICE, "181", OFF)
compare("price-on", PRICE, "181", ON)
