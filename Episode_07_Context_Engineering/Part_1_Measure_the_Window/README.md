# Part 1: Measure the window

[Episode 7](../README.md) · [Part 2 →](../Part_2_Clear_Old_Results)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** count the tokens of a request before you send it, for free, and see why a test with a small tool result tells you nothing.

## The lab

1. Count the first question.
2. Count the whole conversation at each question, and add all the requests.
3. Add a small tool result, then a big one, and stop a request that is too big.

| | File |
|---|---|
| Java | [`Count.java`](./java/src/main/java/Count.java) |
| Python | [`count.py`](./python/count.py) |

`chat.md` holds the conversation of the lab, one message per line. Change it, and try your own conversation.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Count
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Count"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python count.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: one small file for each number: `count-first.txt`, `count-chat-1.txt` to `count-chat-15.txt`, `count-test.txt` and `count-real.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. Counting tokens is free: these requests don't ask Claude for an answer. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
