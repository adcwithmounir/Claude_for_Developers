import re
from pathlib import Path

import anthropic

client = anthropic.Anthropic()
CARD = "How much is a card of ten classes?"
BUGGY = "Where can I put my buggy during the class?"
ALL_PAGES = Path("help.md").read_text()[2:].split("\n# ")
RULES = """Answer the customer of a gym in one short sentence.
Use only the pages.
If the answer isn't there, write only: NOT FOUND"""


def ask(name, question, pages):
    file = Path(name + ".txt")
    if not file.exists():
        text = "<pages>\n# " + "\n# ".join(pages) + "</pages>\n\n"
        answer = client.messages.create(
            model="claude-haiku-5-5",
            max_tokens=4000,
            system=text + RULES,
            messages=[{"role": "user", "content": question}],
        )
        found = "".join(b.text for b in answer.content if b.type == "text")
        tokens = answer.usage.input_tokens
        file.write_text(f"{name}: {len(pages)} pages, {tokens} input tokens\n{found}\n")
    print(file.read_text())
    return file.read_text()


def score(page, question):
    words = re.findall(r"\w+", question.lower())
    return sum(len(word) > 3 and word in page.lower() for word in words)


def search(question):
    best = sorted(ALL_PAGES, key=lambda page: -score(page, question))[:2]
    for page in best:
        title = page.split("\n")[0]
        print(f"selected: {title}, {score(page, question)}")
    return best


# Step 1: all the pages
ask("card-all", CARD, ALL_PAGES)

# Step 2: only the two best pages
ask("card-search", CARD, search(CARD))
answer = ask("buggy-search", BUGGY, search(BUGGY))

# Step 3: not found? then all the pages
if "NOT FOUND" in answer:
    ask("buggy-all", BUGGY, ALL_PAGES)
