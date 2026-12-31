import time
from pathlib import Path

import anthropic

client = anthropic.Anthropic()


def ask(model, effort, task, show_thinking):
    start = time.time()
    answer = client.messages.create(
        model=model,
        max_tokens=16000,
        thinking={"type": "adaptive", "display": "summarized"},
        output_config={"effort": effort},
        messages=[{"role": "user", "content": task}],
    )
    seconds = time.time() - start

    written = answer.usage.output_tokens
    thinking = answer.usage.output_tokens_details.thinking_tokens

    result = f"{model}, effort {effort} | {seconds:.1f} s | "
    result += f"{written} tokens, {thinking} for thinking\n"
    for block in answer.content:
        if block.type == "thinking" and show_thinking:
            result += f"[thinking] {block.thinking}\n"
        if block.type == "text":
            result += block.text
    return result


def solve(name, model, effort, task, show_thinking=False):
    file = Path(name + ".txt")
    if not file.exists():
        file.write_text(ask(model, effort, task, show_thinking))
    print("\n" + file.read_text())


# Step 1: an easy question
EASY = "Yoga is at 6 pm and boxing is at 7 pm. When is yoga? Answer with the time only."
solve("easy-low", "claude-haiku-5-5", "low", EASY)
solve("easy-high", "claude-haiku-5-5", "high", EASY)

# Step 2: a hard problem
HARD = """FitSlot has one room and six classes, one per hour, from 3 pm to 8 pm:
yoga, boxing, dance, cycling, pilates and stretching.
Dance is not the first class. Pilates is earlier than yoga.
Boxing is later than dance, but earlier than yoga.
Stretching is exactly two hours after cycling. Yoga is not the last class.
At what time is each class? Answer with the timetable only."""
solve("hard-low", "claude-haiku-5-5", "low", HARD)

# Step 3: more effort, and we read the thinking
solve("hard-high", "claude-haiku-5-5", "high", HARD, show_thinking=True)

# Step 4: a larger model
solve("hard-opus", "claude-opus-5-6", "low", HARD)
