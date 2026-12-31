# Part 4: Testing

[← Part 3](../Part_3_Sampling) · [Episode 1](../README.md) · [Part 5 →](../Part_5_The_Models)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** test what must be true, not the exact words.

## The lab

1. Ask the same question six times, and keep the answers in `answers.json`.
2. Test the exact text: good answers can fail.
3. Test what must be true: the activity, the hour, and a reply that isn't empty.
4. Give two wrong answers to the test: it must refuse them.

| | File |
|---|---|
| Java | [`Testing.java`](./java/src/main/java/Testing.java) |
| Python | [`testing.py`](./python/testing.py) |

## Run it

The answers of the video are already here, so you can run this lab **without an API key**: see [The saved answers](#the-saved-answers).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Testing
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Testing"`.

**Python**

```bash
cd python
pip install -r requirements.txt
python testing.py
```

## The saved answers

The file `answers.json`, in the `java` folder and in the `python` folder, holds the six answers that Claude gave in the video.

- **The file is there:** the lab reads it. It sends nothing to Claude, you don't need an API key, and you pay nothing. You get the same results as in the video.
- **You want your own answers:** delete `answers.json`, give your API key to the terminal (see the [main README](../../README.md#1-create-your-api-key)), and run the lab again. It sends six requests to Claude, with your key, and you pay for them. Then it writes a new `answers.json`, and the next runs read it.

Your own answers will not be exactly the same as in the video.
