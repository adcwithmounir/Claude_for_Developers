from pathlib import Path

import anthropic

client = anthropic.Anthropic()
PLAN = (
    "Make a training plan for 4 weeks, with 3 exercises "
    "for each week. Plain text, and a title before each week: Week 1, Week 2."
)
QUESTION = (
    "What is the first exercise of week 1? "
    "Answer in one short sentence."
)


def read(name, messages, stop=None):
    file = Path(name + ".txt")
    if not file.exists():
        text = ""
        with client.messages.stream(
            model="claude-haiku-5-5",
            max_tokens=4000,
            messages=messages,
        ) as stream:
            for piece in stream.text_stream:
                text += piece
                if stop and stop in text:
                    break  # the user clicks on Stop
        file.write_text(text.strip())
    return file.read_text()


# Step 1: the user stops the answer at week 2
history = [{"role": "user", "content": PLAN}]
plan = read("plan", history, "Week 2")
print(plan)

# Step 2: a question, without the plan in the history
question = {"role": "user", "content": QUESTION}
print("\n--- forgotten")
print(read("forgotten", history + [question]))

# Step 3: the same question, with the plan and a note
history.append({
    "role": "assistant",
    "content": plan + "\n(The user stopped this answer here.)",
})
print("\n--- kept")
print(read("kept", history + [question]))
