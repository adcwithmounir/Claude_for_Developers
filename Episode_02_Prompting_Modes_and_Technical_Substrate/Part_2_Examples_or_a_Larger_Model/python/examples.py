from pathlib import Path

import anthropic

client = anthropic.Anthropic()

TASK = """Which team of the gym must answer this message?
RECEPTION, COACH or MANAGER? Answer with one word.
"""
TESTS = [
    ("What time does the yoga class start on Friday?", "RECEPTION"),
    ("I left my shoes in the yoga room.", "RECEPTION"),
    ("My shoulder hurts after boxing. Can I train?", "COACH"),
    ("The coach was late again. I'm not happy.", "MANAGER"),
    ("I was ill in May. Can I have my money back?", "MANAGER"),
    ("Can we film a video in the gym on Sunday?", "MANAGER"),
]


def test(name, model, examples, input_price, output_price):
    file = Path(name + ".txt")
    if not file.exists():
        lines, good, price = [], 0, 0
        for message, expected in TESTS:
            answer = client.messages.create(
                model=model,
                max_tokens=4000,
                messages=[{
                    "role": "user",
                    "content": f"{TASK}{examples}\nMessage: {message}\nTeam:",
                }],
            )
            team = "".join(b.text for b in answer.content if b.type == "text")
            good += team == expected
            price += answer.usage.input_tokens * input_price
            price += answer.usage.output_tokens * output_price
            result = "ok" if team == expected else "WRONG"
            lines.append(f"{result} | {team} | {message}")
        lines.append(f"{name}: {good} of {len(TESTS)}, ${price / 1_000_000:.6f}")
        file.write_text("\n".join(lines) + "\n")
    print(file.read_text())


# Step 1: the small model, without an example
test("haiku-zero-shot", "claude-haiku-5-5", "", 0.10, 0.50)

# Step 2: a larger model, without an example
test("opus-zero-shot", "claude-opus-5-6", "", 4, 20)

# Step 3: the small model, with three examples
EXAMPLES = """
Message: My class was cancelled. I want a refund.
Team: MANAGER

Message: Can I buy a card for ten classes?
Team: RECEPTION

Message: My knee hurts when I run. What can I do?
Team: COACH
"""
test("haiku-multi-shot", "claude-haiku-5-5", EXAMPLES, 0.10, 0.50)
