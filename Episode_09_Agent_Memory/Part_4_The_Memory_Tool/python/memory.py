import json
from pathlib import Path

import anthropic

client = anthropic.Anthropic()
ROOT = Path("memories")
SYSTEM = """You are the assistant of a gym. Answer in one short sentence.
In your memory, write only the facts about the customer."""


def run(call):
    path = call.get("path", "")
    if not path.startswith("/memories") or ".." in path:
        return "Error: this path isn't allowed"
    file = Path("." + path)
    ROOT.mkdir(exist_ok=True)
    match call["command"]:
        case "view":
            if file.is_file():
                return file.read_text()
            files = [f"/{name}" for name in sorted(ROOT.iterdir())]
            return f"Files in /memories: {files}"
        case "create":
            file.parent.mkdir(parents=True, exist_ok=True)
            file.write_text(call["file_text"])
            return f"File created successfully at: {path}"
        case "str_replace":
            text = file.read_text() if file.exists() else ""
            if call["old_str"] not in text:
                return "Error: old_str isn't in the file"
            file.write_text(text.replace(call["old_str"], call.get("new_str", "")))
            return "The memory file has been edited."
        case _:
            return "Error: use view, create or str_replace"


def ask(name, messages):
    file = Path(f"memory-{name}.json")
    if not file.exists():
        answer = client.messages.create(
            model="claude-haiku-5-5",
            max_tokens=4000,
            system=SYSTEM,
            tools=[{"type": "memory_20250818", "name": "memory"}],
            messages=messages,
        )
        file.write_text(answer.to_json())
    return json.loads(file.read_text())["content"]


def chat(name, question):
    print("SARA:", question)
    messages = [{"role": "user", "content": question}]
    for turn in range(1, 11):
        content = ask(f"{name}-{turn}", messages)
        messages.append({"role": "assistant", "content": content})
        results = []
        for block in content:
            if block["type"] == "text":
                print("CLAUDE:", block["text"])
            if block["type"] == "tool_use":
                call = block["input"]
                print("MEMORY:", call["command"], call.get("path"))
                results.append({
                    "type": "tool_result",
                    "tool_use_id": block["id"],
                    "content": run(call),
                })
        if not results:
            break
        messages.append({"role": "user", "content": results})
    print()


def show_files():
    for file in sorted(ROOT.iterdir()):
        print(f"--- {file}\n{file.read_text()}\n")


# Step 1: the first visit
chat("first", "Hi, I'm Sara. My left knee hurts, so no jumps. I like quiet classes.")
show_files()

# Step 2: a new conversation
chat("second", "Hi, it's Sara. Which class is good for me, boxing or yoga?")

# Step 3: a fact changes
chat("third", "Hi, it's Sara. My knee is fine now, and I can jump again.")
show_files()
