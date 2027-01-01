from pathlib import Path

import anthropic

client = anthropic.Anthropic()
DAYS = ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday"]
SPORTS = ["yoga", "boxing", "cycling", "pilates", "swimming"]
TOOL = {
    "name": "get_timetable",
    "description": "All the classes of the gym for one day, with their hours.",
    "input_schema": {
        "type": "object",
        "properties": {"day": {"type": "string", "enum": DAYS}},
        "required": ["day"],
    },
}


def timetable(day):
    lines = []
    for hour in range(7, 22):
        sport = SPORTS[(hour + DAYS.index(day)) % 5]
        lines.append(f"{hour}:00 | {sport} | room 2 | 12 places | towel")
    return "\n".join(lines)


def history(keep):
    messages = [{"role": "user", "content": "Read the timetable of the week."}]
    for number, day in enumerate(DAYS):
        call = {"type": "tool_use", "id": f"call_{day}", "name": "get_timetable",
                "input": {"day": day}}
        old = number < len(DAYS) - keep
        text = "[removed: call the tool again]" if old else timetable(day)
        result = {"type": "tool_result", "tool_use_id": f"call_{day}",
                  "content": text}
        messages.append({"role": "assistant", "content": [call]})
        messages.append({"role": "user", "content": [result]})
    messages.append({"role": "assistant", "content": "I read the five days."})
    return messages


def ask(name, question, messages, **more):
    file = Path(f"prune-{name}.txt")
    if not file.exists():
        answer = client.beta.messages.create(
            model="claude-haiku-5-5",
            max_tokens=4000,
            tools=[TOOL],
            messages=messages + [{"role": "user", "content": question}],
            **more,
        )
        text = f"{name}: {answer.usage.input_tokens} input tokens\n"
        if answer.context_management:
            for edit in answer.context_management.applied_edits:
                text += f"cleared: {edit.cleared_input_tokens} tokens\n"
        for block in answer.content:
            if block.type == "text":
                text += block.text + "\n"
            if block.type == "tool_use":
                text += f"Claude calls the tool: {block.input['day']}\n"
        file.write_text(text)
    print(file.read_text())


# Step 1: the five results are in the history
FRIDAY = "At what time is the first yoga on Friday? One short sentence."
ask("full", FRIDAY, history(5))

# Step 2: our code keeps only the last result
ask("pruned", FRIDAY, history(1))

# Step 3: the API does it for us, and we ask about an old day
MONDAY = "At what time is the first yoga on Monday? One short sentence."
ask("server", MONDAY, history(5),
    betas=["context-management-2025-06-27"],
    context_management={"edits": [{
        "type": "clear_tool_uses_20250919",
        "trigger": {"type": "tool_uses", "value": 3},
        "keep": {"type": "tool_uses", "value": 1},
    }]})
