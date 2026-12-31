# Part 2: Examples or a larger model?

[← Part 1](../Part_1_Prompting_Modes) · [Episode 2](../README.md) · [Part 3 →](../Part_3_First_API_Call)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** measure if a small model with a few examples can replace a larger model.

## The lab

1. Test the small model, Haiku, on six messages, without an example.
2. Test a larger model, Opus, on the same six messages.
3. Test Haiku again, with three examples, and compare the good answers and the prices.

| | File |
|---|---|
| Java | [`Examples.java`](./java/src/main/java/Examples.java) |
| Python | [`examples.py`](./python/examples.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Examples
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Examples"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python examples.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per test: `haiku-zero-shot.txt`, `opus-zero-shot.txt` and `haiku-multi-shot.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
