# Part 5: Async calls

[← Part 4](../Part_4_Streaming) · [Episode 2](../README.md) · [Part 6 →](../Part_6_Batches)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** send many requests at the same time, and wait less.

## The lab

1. Answer five messages one by one, and measure the time.
2. Send the five requests at the same time, with the async client, and compare.

| | File |
|---|---|
| Java | [`Parallel.java`](./java/src/main/java/Parallel.java) |
| Python | [`parallel.py`](./python/parallel.py) |

## Run it

First, give your API key to the terminal: see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Parallel
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Parallel"`.

**Python**

```bash
cd python
pip install -r requirements.txt
python parallel.py
```

It sends ten requests to Claude: five one by one, then five together.

These requests use your key, and you pay for them.

## The saved answers

You don't have an API key? Read the result of the video in `video_answers.txt`, exactly as the lab prints it.

- Java: [`video_answers.txt`](./java/video_answers.txt)
- Python: [`video_answers.txt`](./python/video_answers.txt)

This file is only for reading. The lab doesn't use it: this lab always sends its requests to Claude, and needs your key. So you don't have to delete the file.

Your own answers and times will not be exactly the same as in the video.
