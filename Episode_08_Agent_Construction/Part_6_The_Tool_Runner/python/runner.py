from pathlib import Path

import anthropic
from anthropic import beta_tool

client = anthropic.Anthropic()
GYM = Path("gym.md").read_text().splitlines()


@beta_tool
def get_classes(coach: str) -> str:
    """The classes of one coach today: hour and sport.

    Args:
        coach: The first name, for example Leo
    """
    return "\n".join(x for x in GYM if x.startswith("class") and coach in x)


@beta_tool
def find_coaches(sport: str) -> str:
    """All the coaches who can teach one sport.

    Args:
        sport: For example boxing
    """
    return "\n".join(x for x in GYM if x.startswith("coach") and sport in x)


SYSTEM = """You plan the classes of a gym. Use your tools, and never guess.
A coach can teach only one class at the same hour.
At the end, write one short line for each class, in plain text."""


def agent(name, goal, turns):
    file = Path(f"runner-{name}.txt")
    if not file.exists():
        runner = client.beta.messages.tool_runner(
            model="claude-haiku-5-5",
            max_tokens=4000,
            max_iterations=turns,
            thread=False,
            system=SYSTEM,
            tools=[get_classes, find_coaches],
            messages=[{"role": "user", "content": goal}],
        )
        log = f"goal: {goal}\n"
        for message in runner:
            for block in message.content:
                if block.type == "tool_use":
                    log += f"{block.name} {block.input}\n"
                if block.type == "text":
                    log += block.text + "\n"
        file.write_text(log + f"stop reason: {message.stop_reason}\n")
    print(file.read_text())


# Step 1: the library reads our function
print(get_classes.name, get_classes.to_dict()["input_schema"])
print()

# Step 2: the library runs the loop
GOAL = "Leo is sick today. Who can take his classes?"
agent("all", GOAL, turns=10)

# Step 3: a limit that is too small
agent("two", GOAL, turns=2)
