import json
from pathlib import Path

import anthropic

client = anthropic.Anthropic()


def read(name):
    return json.loads(Path(name).read_text())


def check(name):
    trace = read(name)
    problems = []
    if len(trace["tool"]["description"]) < 60:
        problems.append("TOOL: the description is too short")
    memory = trace["memory"]["memory_tokens"]
    request = trace["memory"]["request_tokens"]
    if memory > request / 2:
        problems.append(f"MEMORY: {memory} tokens of {request}")
    for turn in trace["turns"]:
        received, sent = turn["received"], turn["sent_back"]
        if turn["stop_reason"] is None:
            problems.append("STREAM: a message without an end is in the history")
        if sent != received:
            problems.append(f"CONTEXT: received {received}, sent back {sent}")
    for problem in problems:
        print(problem)
    print(f"{name}: {len(problems)} problems\n")


# Step 1: read the trace, turn by turn
for turn in read("trace.json")["turns"]:
    print(f"stop reason: {turn['stop_reason']}, received {turn['received']}")
print()

# Step 2: one check for each layer
check("trace.json")
check("fixed.json")

# Step 3: a second opinion, from Claude
PROMPT = """This is the trace of an agent that uses the Claude API.
It has four bugs. For each bug, write one line of plain text:
the problem, then the fix. Short and simple words.
"""
file = Path("debug-claude.txt")
if not file.exists():
    answer = client.messages.create(
        model="claude-haiku-5-5",
        max_tokens=4000,
        messages=[{"role": "user", "content": PROMPT + Path("trace.json").read_text()}],
    )
    file.write_text("".join(b.text for b in answer.content if b.type == "text"))
print(file.read_text())
