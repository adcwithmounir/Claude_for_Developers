from pathlib import Path

import anthropic

client = anthropic.Anthropic()

QUESTIONS = [
    ("Is there a yoga class tonight?", 0),
    ("Who teaches boxing on Friday?", 0),
    ("What do I need to bring to a dance class?", 1),
    ("How long is a yoga class?", 1),
    ("How much is a card for ten classes?", None),
]


def tool(name, description):
    fields = {"class_name": {"type": "string"}}
    schema = {"type": "object", "properties": fields}
    return {"name": name, "description": description, "input_schema": schema}


def test(name, tools):
    file = Path(name + ".txt")
    if not file.exists():
        result, good = f"--- {name}\n", 0
        for question, expected in QUESTIONS:
            answer = client.messages.create(
                model="claude-haiku-5-5",
                max_tokens=4000,
                tools=tools,
                messages=[{"role": "user", "content": question}],
            )
            used = [b.name for b in answer.content if b.type == "tool_use"]
            correct = [] if expected is None else [tools[expected]["name"]]
            good += used == correct
            mark = "ok   " if used == correct else "WRONG"
            result += f"{mark} {question} -> {' + '.join(used) or 'no tool'}\n"
        file.write_text(result + f"{good} of {len(QUESTIONS)}\n")
    print(file.read_text())


# Step 1: two names and two descriptions that say nothing
VAGUE = "Use this to find information about the classes."
test("vague", [tool("get_data", VAGUE), tool("get_info", VAGUE)])

# Step 2: better names, the same descriptions
test("names", [tool("get_timetable", VAGUE), tool("get_catalog", VAGUE)])

# Step 3: descriptions that say when, and when not
TIMETABLE = """Get the classes of this week: day, hour, coach and free places.
Use it to know when a class is, who teaches it, or if there is a place.
Do not use it to explain what a class is. It does not know the prices."""
CATALOG = """Get the description of a type of class: level, length and equipment.
Use it to know what a class is, how long it is, or what to bring.
Do not use it for a day, an hour or a coach. It does not know the prices."""
test("descriptions", [tool("get_timetable", TIMETABLE), tool("get_catalog", CATALOG)])
