# Part 1: No memory

[Episode 9](../README.md) · [Part 2 →](../Part_2_Notes_Outside)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** see what a new conversation knows, and measure what it costs to send the whole history again.

## The lab

1. Ask a question in a new conversation.
2. Send the four old visits again, before the question.
3. Count the tokens of one hundred visits.

| | File |
|---|---|
| Java | [`Forget.java`](./java/src/main/java/Forget.java) |
| Python | [`forget.py`](./python/forget.py) |

`sessions.md` holds the four visits of Sara, a customer of the gym. Change them, or write your own.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Forget
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Forget"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python forget.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: `forget-nothing.txt`, `forget-everything.txt` and `forget-100.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
