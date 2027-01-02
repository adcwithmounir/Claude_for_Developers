# Part 3: Claude writes the notes

[← Part 2](../Part_2_Notes_Outside) · [Episode 9](../README.md) · [Part 4 →](../Part_4_The_Memory_Tool)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** ask Claude to write the notes of a visit, and to replace an old fact with the new one.

## The lab

1. Claude writes the notes after the first visit.
2. Claude updates the notes after each new visit.
3. Start a new conversation with the notes only.

| | File |
|---|---|
| Java | [`Learn.java`](./java/src/main/java/Learn.java) |
| Python | [`learn.py`](./python/learn.py) |

`sessions.md` holds the four visits of Sara, a customer of the gym. Change a fact, and look at the notes.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Learn
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Learn"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python learn.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: `learn-notes-1.txt` to `learn-notes-4.txt`, and `learn-answer.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
