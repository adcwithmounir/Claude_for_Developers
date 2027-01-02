import os
import re
import time
from pathlib import Path

ROOT = Path("safe/customer-17").resolve()
DAY = 24 * 60 * 60


def check(path):
    if not path.startswith("/memories/"):
        raise PermissionError("only /memories is allowed")
    name = path.removeprefix("/memories/")
    file = (ROOT / name).resolve()
    if not file.is_relative_to(ROOT):
        raise PermissionError("outside the folder of this customer")
    return file


def create(path, text):
    try:
        file = check(path)
    except PermissionError as problem:
        return f"Error: {problem}"
    if len(text) > 2000:
        return "Error: too long, write a shorter note"
    if re.search(r"\d([ -]?\d){12,18}", text):
        return "Error: never write a card number"
    file.parent.mkdir(parents=True, exist_ok=True)
    file.write_text(text)
    return f"File created successfully at: {path}"


def clean(days):
    limit = time.time() - days * DAY
    for file in sorted(ROOT.iterdir()):
        if file.stat().st_mtime < limit:
            file.unlink()
            print("deleted:", file.name)
        else:
            print("kept:", file.name)


# Step 1: a good path, and two bad ones
print(create("/memories/health.md", "left knee, no jumps"))
print(create("/memories/../customer-42/health.md", "hello"))
print(create("/etc/passwd", "hello"))

# Step 2: a secret, and a very long note
print(create("/memories/pay.md", "card 4111 1111 1111 1111"))
print(create("/memories/chat.md", "bla " * 1000))

# Step 3: an old note
create("/memories/holiday.md", "on holiday this week")
before = time.time() - 200 * DAY
os.utime(check("/memories/holiday.md"), (before, before))
clean(180)
