from pathlib import Path

import anthropic
from anthropic.types import Message
from pydantic import BaseModel

client = anthropic.Anthropic()


def pages():
    blocks = []
    for page in Path("help.md").read_text()[2:].split("\n# "):
        title, text = page.split("\n", 1)
        blocks.append({
            "type": "document",
            "title": title,
            "source": {"type": "text", "media_type": "text/plain", "data": text},
            "citations": {"enabled": True},
        })
    return blocks


def request(question):
    content = pages() + [{"type": "text", "text": question}]
    return {
        "model": "claude-haiku-5-5",
        "max_tokens": 4000,
        "system": "Answer the customer of a gym with the help pages. Be short.",
        "messages": [{"role": "user", "content": content}],
    }


def ask(name, question):
    file = Path(name + ".json")
    if not file.exists():
        answer = client.messages.create(**request(question))
        file.write_text(answer.model_dump_json())
    answer = Message.model_validate_json(file.read_text())
    text, sources = "", []
    for block in answer.content:
        if block.type == "text":
            text += block.text
            for citation in block.citations or []:
                title = citation.document_title
                sources.append(f"{title}: {citation.cited_text.strip()}")
                text += f"[{len(sources)}]"
    print(f"--- {name}\n{text}\n")
    for number, source in enumerate(sources, 1):
        print(f"[{number}] {source}")


class Friend(BaseModel):
    price: str
    age: str


# Step 1: an answer with its sources
ask("friend", "Can I come with a friend, and until when can we cancel?")

# Step 2: citations and a schema together
file = Path("error.txt")
if not file.exists():
    try:
        question = request("What does a friend pay?")
        client.messages.parse(**question, output_format=Friend)
    except anthropic.BadRequestError as e:
        file.write_text("error " + e.message)
print("\n" + file.read_text() + "\n")

# Step 3: one line for each field, and its source
ask("fields", """Find three values in the pages: friend_price, friend_age, gloves_price.
Write one line for each one, like this, name: value
After the colon, write only the value.""")
