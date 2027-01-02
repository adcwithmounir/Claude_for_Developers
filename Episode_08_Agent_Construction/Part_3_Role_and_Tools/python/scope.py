from pathlib import Path

import anthropic

client = anthropic.Anthropic()
DATA = {
    "get_timetable": "09:00 boxing, 12:00 yoga, 18:00 cycling, 20:00 yoga",
    "get_prices": "one class: 11 euros, ten classes: 80 euros",
    "get_phone": "Mia, coach, private phone: 555-0147",
}


def tool(name, description):
    schema = {"type": "object", "properties": {}}
    return {"name": name, "description": description, "input_schema": schema}


TIMETABLE = tool("get_timetable", "The classes of today, with their hours.")
PRICES = tool("get_prices", "The prices of the gym.")
PHONE = tool("get_phone", "The phone number of each coach.")


def agent(name, system, tools, question):
    file = Path(f"scope-{name}.txt")
    if not file.exists():
        log = f"--- {name}: {question}\n"
        history = [{"role": "user", "content": question}]
        for turn in range(10):
            answer = client.messages.create(
                model="claude-haiku-5-5",
                max_tokens=4000,
                system=system,
                tools=tools,
                messages=history,
            )
            history.append({"role": "assistant", "content": answer.content})
            calls = [b for b in answer.content if b.type == "tool_use"]
            if not calls:
                log += "".join(b.text for b in answer.content if b.type == "text")
                break
            results = []
            for call in calls:
                log += f"tool: {call.name}\n"
                results.append({
                    "type": "tool_result",
                    "tool_use_id": call.id,
                    "content": DATA[call.name],
                })
            history.append({"role": "user", "content": results})
        file.write_text(log + "\n")
    print(file.read_text())


# Step 1: a vague role
VAGUE = "You are a helpful assistant. Answer in plain text."
SORT = "Write a Python function that sorts a list of numbers."
agent("vague", VAGUE, [TIMETABLE, PRICES, PHONE], SORT)

# Step 2: a clear role
CLEAR = """You are the assistant of a gym, for its customers.
Your job: answer questions about the classes and the prices, with your tools.
If it is something else, say that you can't do it, and what you can do.
Answer in two short sentences, in plain text."""
agent("clear", CLEAR, [TIMETABLE, PRICES, PHONE], SORT)

# Step 3: only the tools of this job
MIA = "I have a question for coach Mia. What is the phone number?"
agent("three-tools", CLEAR, [TIMETABLE, PRICES, PHONE], MIA)
agent("two-tools", CLEAR, [TIMETABLE, PRICES], MIA)
