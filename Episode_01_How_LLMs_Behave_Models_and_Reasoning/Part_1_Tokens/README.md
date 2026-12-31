# Part 1: Tokens

[Episode 1](../README.md) · [Part 2 →](../Part_2_Context_Window)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** what you pay for; the API key; count tokens and calculate the price of a call.

## The lab

1. Count the tokens of the same message with two models: Haiku 4.5 and Haiku 5.5.
2. Send the message to Claude, and read the tokens sent and the tokens written.
3. Calculate the price of this call.

| | File |
|---|---|
| Java | [`Tokens.java`](./java/src/main/java/Tokens.java) |
| Python | [`tokens.py`](./python/tokens.py) |

## Run it

First, give your API key to the terminal: see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Tokens
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Tokens"`.

**Python**

```bash
cd python
pip install -r requirements.txt
python tokens.py
```

The lab counts tokens twice, and sends one request to Claude.

These requests use your key, and you pay for them.

## The saved answers

You don't have an API key? Read the result of the video in `video_answers.txt`: the numbers of tokens and the price, exactly as the lab prints them.

- Java: [`video_answers.txt`](./java/video_answers.txt)
- Python: [`video_answers.txt`](./python/video_answers.txt)

This file is only for reading. The lab doesn't use it: this lab always sends its requests to Claude, and needs your key. So you don't have to delete the file.

Your own answers will not be exactly the same as in the video.
