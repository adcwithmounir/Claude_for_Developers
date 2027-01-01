# Part 2: Good descriptions

[← Part 1](../Part_1_The_Tool_Loop) · [Episode 4](../README.md) · [Part 3 →](../Part_3_The_Schema)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** describe a tool so that Claude chooses the right one: what it does, when to use it, when not, and what it doesn't know.

## The lab

1. Test two tools with vague names and vague descriptions, on five questions.
2. Change only the names, and count the good choices again.
3. Write real descriptions: what the tool returns, when to use it, when not, and its limits.

| | File |
|---|---|
| Java | [`Choice.java`](./java/src/main/java/Choice.java) |
| Python | [`choice.py`](./python/choice.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Choice
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Choice"`.

**Python**

```bash
cd python
pip install -r requirements.txt
python choice.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per test: `vague.txt`, `names.txt` and `descriptions.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests, about 15 for the whole lab. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
