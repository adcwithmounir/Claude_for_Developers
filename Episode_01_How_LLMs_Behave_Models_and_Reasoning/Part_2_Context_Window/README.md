# Part 2: Context window

[← Part 1](../Part_1_Tokens) · [Episode 1](../README.md) · [Part 3 →](../Part_3_Sampling)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** what Claude can hold; send the history; a request that is too long; read the stop reason.

## The lab

1. Ask three questions, and send the history each time: the number of tokens grows.
2. Send only the last question: Claude doesn't know the name anymore.
3. Send a text that is too long, and read the error.
4. Give a small limit to the answer: it's cut, and the stop reason tells you why.

| | File |
|---|---|
| Java | [`Context.java`](./java/src/main/java/Context.java) |
| Python | [`context.py`](./python/context.py) |

## Run it

First, give your API key to the terminal: see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Context
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Context"`.

**Python**

```bash
cd python
pip install -r requirements.txt
python context.py
```

The lab counts tokens once, and sends six requests to Claude. One of them is refused on purpose, because it's too long.

These requests use your key, and you pay for them.

## The saved answers

You don't have an API key? Read the result of the video in `video_answers.txt`: the answers of Claude and the errors, exactly as the lab prints them.

- Java: [`video_answers.txt`](./java/video_answers.txt)
- Python: [`video_answers.txt`](./python/video_answers.txt)

This file is only for reading. The lab doesn't use it: this lab always sends its requests to Claude, and needs your key. So you don't have to delete the file.

Your own answers will not be exactly the same as in the video.
