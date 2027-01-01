from pathlib import Path

import anthropic

client = anthropic.Anthropic()

V1 = """Which action must the app do for this message?
BOOK, CANCEL, MOVE or HUMAN? Answer with one word."""
TESTS = [
    ("One place for yoga on Monday, please.", "BOOK"),
    ("I can't come to boxing tomorrow, sorry.", "CANCEL"),
    ("Can I do pilates on Friday instead of Thursday?", "MOVE"),
    ("The coach was not friendly with me.", "HUMAN"),
]


def test(name, prompt, tests):
    file = Path(name + ".txt")
    if not file.exists():
        result, good = f"--- {name}\n", 0
        for message, expected in tests:
            answer = client.messages.create(
                model="claude-haiku-5-5",
                max_tokens=4000,
                system=prompt,
                messages=[{"role": "user", "content": message}],
            )
            action = "".join(b.text for b in answer.content if b.type == "text")
            good += action == expected
            mark = "ok" if action == expected else "FAILED"
            result += f"{mark} | {action}, expected {expected} | {message}\n"
        ready = "READY" if good == len(tests) else "NOT READY"
        file.write_text(f"{result}{good} of {len(tests)}: {ready}\n")
    print(file.read_text())


# Step 1: the first version, and its tests
test("v1", V1, TESTS)

# Step 2: two real messages that caused a problem
TESTS += [
    ("Cancel my dance class, and book yoga for my sister.", "HUMAN"),
    ("Book the class with Tom for me.", "HUMAN"),
]
test("v1-new-tests", V1, TESTS)

# Step 3: one new rule, and all the tests again
V2 = V1 + """
Use HUMAN also in these two cases:
- the message asks for two different things
- the type of class is not written in the message"""
test("v2", V2, TESTS)
