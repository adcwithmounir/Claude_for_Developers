# Part 6: Batches

[← Part 5](../Part_5_Async_Calls) · [Episode 2](../README.md)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** send many requests in one batch, find each answer with its ID, and pay half the price.

## The lab

1. Create a batch of five requests, and keep its ID in a file.
2. Ask for the status until the batch is ended.
3. Read the results, find each message with its ID, and compare the price.

| | File |
|---|---|
| Java | [`Batch.java`](./java/src/main/java/Batch.java) |
| Python | [`batch.py`](./python/batch.py) |

## Run it

First, give your API key to the terminal: see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Batch
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Batch"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python batch.py
```

It sends one batch of five requests to Claude, and keeps its ID in `batch-id.txt`. If you stop the lab, run it again: it reads the ID, and doesn't create a second batch. To send a new batch, delete `batch-id.txt`. A batch is often ready in a few minutes, but it can take up to 24 hours.

These requests use your key, and you pay for them.

## The saved answers

You don't have an API key? Read the result of the video in `video_answers.txt`, exactly as the lab prints it.

- Java: [`video_answers.txt`](./java/video_answers.txt)
- Python: [`video_answers.txt`](./python/video_answers.txt)

This file is only for reading. The lab doesn't use it: this lab always sends its requests to Claude, and needs your key. So you don't have to delete the file.

Your own answers and times will not be exactly the same as in the video.
