# Part 2: Notes outside the conversation

[← Part 1](../Part_1_No_Memory) · [Episode 9](../README.md) · [Part 3 →](../Part_3_Claude_Writes_the_Notes)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** save facts in one file for each customer, and load only the notes you need.

## The lab

1. Save four facts about a customer in a file (no request to Claude).
2. Ask the same question for two customers, each one with their own notes.
3. Load only one topic of the notes.

| | File |
|---|---|
| Java | [`Store.java`](./java/src/main/java/Store.java) |
| Python | [`store.py`](./python/store.py) |

The lab writes the notes in a new folder, `notes`.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Store
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Store"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python store.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: `store-sara.txt`, `store-nina.txt` and `store-health.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
