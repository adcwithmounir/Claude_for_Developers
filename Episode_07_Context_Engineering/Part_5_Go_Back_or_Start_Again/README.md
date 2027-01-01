# Part 5: Go back, or start again

[← Part 4](../Part_4_What_to_Keep) · [Episode 7](../README.md) · [Part 6 →](../Part_6_A_Helper)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** go back after a wrong way, and start a new conversation with a small note.

## The lab

1. Go on after a wrong way: the wrong answer stays in the history.
2. Go back, and write a better first message.
3. Start a new conversation, without a note, and then with a note.

| | File |
|---|---|
| Java | [`Rewind.java`](./java/src/main/java/Rewind.java) |
| Python | [`rewind.py`](./python/rewind.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Rewind
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Rewind"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python rewind.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: one file per request: `rewind-machines.txt`, `rewind-continue.txt`, `rewind-rewind.txt`, `rewind-empty.txt` and `rewind-note.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
