from pathlib import Path

import anthropic

client = anthropic.Anthropic()


def ask(name, prompt):
    file = Path(name + ".txt")
    if not file.exists():
        answer = client.messages.create(
            model="claude-haiku-5-5",
            max_tokens=4000,
            messages=[{"role": "user", "content": prompt}],
        )
        sent = answer.usage.input_tokens
        text = "".join(block.text for block in answer.content if block.type == "text")
        file.write_text(f"--- {name}, sent: {sent} tokens\n{text}\n")
    print(file.read_text())


TASK = "Write a booking note for the team of the gym.\n"

# Step 1: zero-shot, only the instruction
SARA = """
Message: Hi, it's Sara! Can I come to the yoga class on Tuesday at 6 pm?
Note:"""
ask("zero-shot", TASK + SARA)

# Step 2: one-shot, one example
FIRST = """
Message: Hello, Tom here. One place for boxing on Monday at 7 in the evening.
Note: boxing > Mon > 19:00 > Tom
"""
ask("one-shot", TASK + FIRST + SARA)

# Step 3: a message without the hour
NADIA = """
Message: This is Nadia. I want to do pilates on Friday, after work.
Note:"""
ask("one-shot-no-hour", TASK + FIRST + NADIA)

# Step 4: multi-shot, three examples
OTHERS = """
Message: Can Leo join the dance class on Saturday, some time in the morning?
Note: dance > Sat > ASK > Leo

Message: Emma again! I'd like to do the cycling class, at 10 am.
Note: cycling > ASK > 10:00 > Emma
"""
ask("multi-shot", TASK + FIRST + OTHERS + NADIA)
