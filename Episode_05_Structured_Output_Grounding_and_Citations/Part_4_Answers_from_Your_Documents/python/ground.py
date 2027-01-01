from pathlib import Path

import anthropic
from pydantic import BaseModel

client = anthropic.Anthropic()
HELP = Path("help.md").read_text()

QUESTIONS = [
    "Until when can I cancel a class for free?",
    "How much is a card of ten classes?",
    "Do you have a swimming pool?",
]
ROLE = """You are the assistant of FitSlot, a gym.
Answer the customer in one short sentence."""
RULES = """Use only the help pages, and not your general knowledge.
If the answer isn't in the pages, write only: NOT FOUND"""


def with_pages(rules):
    return f"<help_pages>\n{HELP}</help_pages>\n\n{ROLE}\n{rules}"


def ask(name, system):
    file = Path(name + ".txt")
    if not file.exists():
        result = f"--- {name}\n"
        for question in QUESTIONS:
            answer = client.messages.create(
                model="claude-haiku-5-5",
                max_tokens=4000,
                system=system,
                messages=[{"role": "user", "content": question}],
            )
            text = "".join(b.text for b in answer.content if b.type == "text")
            if text.strip() == "NOT FOUND":
                text = "(to the reception)"
            result += f"Q: {question}\nA: {text}\n"
        file.write_text(result)
    print(file.read_text())


class Answer(BaseModel):
    found: bool
    quote: str
    reply: str


QUOTE = """Use only the help pages, and not your general knowledge.
First copy the sentence of the pages that gives the answer, word for word.
If there is no such sentence, found is false, and the two texts are empty."""


def check(question):
    file = Path(f"quote-{len(question)}.json")
    if not file.exists():
        message = client.messages.parse(
            model="claude-haiku-5-5",
            max_tokens=4000,
            system=with_pages(QUOTE),
            messages=[{"role": "user", "content": question}],
            output_format=Answer,
        )
        file.write_text(message.parsed_output.model_dump_json())
    answer = Answer.model_validate_json(file.read_text())
    real = answer.found and answer.quote in " ".join(HELP.split())
    print("Q:", question)
    print("quote:", answer.quote)
    print("A:", answer.reply if real else "(to the reception)")


# Step 1: no document
ask("no-pages", ROLE)

# Step 2: the help pages, and the right to say no
ask("pages", with_pages(RULES))

# Step 3: a quote that our code can check
check("I was ill, and I cancelled 1 hour before. Do I lose my money?")
check("Can I come with my dog?")
