# Part 1: Prompting modes

[Episode 2](../README.md) · [Part 2 →](../Part_2_Examples_or_a_Larger_Model)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** Zero-shot, one-shot and multi-shot prompts: show the format that you want, and see what it costs.

## The lab

1. Zero-shot: send only the instruction.
2. One-shot: add one example of the note that you want.
3. Send a message without the hour, and see what Claude does when the example doesn't say it.
4. Multi-shot: add two more examples, for the cases where something is missing.

| | File |
|---|---|
| Java | [`Prompting.java`](./java/src/main/java/Prompting.java) |
| Python | [`prompting.py`](./python/prompting.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Prompting
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Prompting"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python prompting.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per test: `zero-shot.txt`, `one-shot.txt`, `one-shot-no-hour.txt` and `multi-shot.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
