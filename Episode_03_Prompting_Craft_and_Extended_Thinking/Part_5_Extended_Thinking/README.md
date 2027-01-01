# Part 5: Extended thinking

[← Part 4](../Part_4_Versions_and_Tests) · [Episode 3](../README.md) · [Part 6 →](../Part_6_Thinking_Blocks)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** know what changed in the settings, and measure when thinking is useful and what it costs.

## The lab

1. Send the old setting, a fixed budget, and read the error.
2. Compare a simple task without and with thinking, five times each.
3. Do the same with a calculation in several steps.

| | File |
|---|---|
| Java | [`Thinking.java`](./java/src/main/java/Thinking.java) |
| Python | [`thinking.py`](./python/thinking.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Thinking
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Thinking"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python thinking.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per test: `budget.txt`, `label-off.txt`, `label-on.txt`, `price-off.txt` and `price-on.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

With all the files deleted, the lab sends 21 requests. Ten of them are the calculation, with long answers.

Your own answers will not be exactly the same as in the video.
