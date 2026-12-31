# Part 4: Streaming

[← Part 3](../Part_3_First_API_Call) · [Episode 2](../README.md) · [Part 5 →](../Part_5_Async_Calls)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** show the answer while Claude writes it, and measure the time before the first words.

## The lab

1. Ask for a complete answer, and measure the time.
2. Ask for the same text with streaming, and measure the time before the first words.
3. Read the stop reason and the tokens at the end of the stream.

| | File |
|---|---|
| Java | [`Streaming.java`](./java/src/main/java/Streaming.java) |
| Python | [`streaming.py`](./python/streaming.py) |

## Run it

First, give your API key to the terminal: see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Streaming
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Streaming"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python streaming.py
```

It sends two requests to Claude each time you run it.

These requests use your key, and you pay for them.

## The saved answers

You don't have an API key? Read the result of the video in `video_answers.txt`, exactly as the lab prints it.

- Java: [`video_answers.txt`](./java/video_answers.txt)
- Python: [`video_answers.txt`](./python/video_answers.txt)

This file is only for reading. The lab doesn't use it: this lab always sends its requests to Claude, and needs your key. So you don't have to delete the file.

Your own answers and times will not be exactly the same as in the video.
