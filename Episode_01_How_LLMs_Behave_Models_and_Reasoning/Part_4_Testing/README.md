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

First, give your API key to the terminal: see the [main README](../../README.md#1-create-your-api-key).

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

The first run sends six requests to Claude. The next runs read `answers.json`, and send nothing. Delete this file if you want new answers.

These requests use your key, and you pay for them.

Your answers will not be exactly the same as in the video.
