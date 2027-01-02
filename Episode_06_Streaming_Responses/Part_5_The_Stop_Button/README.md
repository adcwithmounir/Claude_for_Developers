# Part 5: The Stop button

[← Part 4](../Part_4_A_Stream_That_Is_Cut) · [Episode 6](../README.md) · [Part 6 →](../Part_6_Stream_or_Wait)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** stop an answer when the user wants it, and keep the text in the history with a note.

## The lab

1. Stop a training plan when week 2 starts.
2. Ask a question, and forget the plan: Claude writes a new one.
3. Ask the same question, with the plan and a small note in the history.

| | File |
|---|---|
| Java | [`Stop.java`](./java/src/main/java/Stop.java) |
| Python | [`stop.py`](./python/stop.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Stop
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Stop"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python stop.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: one file per answer, `plan.txt` (stopped), `forgotten.txt` and `kept.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
