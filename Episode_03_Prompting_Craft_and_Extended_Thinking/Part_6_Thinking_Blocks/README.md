# Part 6: The thinking blocks

[← Part 5](../Part_5_Extended_Thinking) · [Episode 3](../README.md)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** read the blocks of an answer, and send the thinking back in the next request, without any change.

## The lab

1. Save a complete answer, with all its blocks, and look at them.
2. Ask the next question, with the complete answer in the history.
3. Cut the signature, and read the error.

| | File |
|---|---|
| Java | [`Blocks.java`](./java/src/main/java/Blocks.java) |
| Python | [`blocks.py`](./python/blocks.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Blocks
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Blocks"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python blocks.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per test: `plan.json`, `complete.txt` and `cut.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

`plan.json` holds the complete first answer of Claude. If you delete it, delete the two other files too: they are the next messages of the same conversation.

Your own answers will not be exactly the same as in the video.
