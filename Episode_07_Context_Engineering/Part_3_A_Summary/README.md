# Part 3: A summary in place of the history

[← Part 2](../Part_2_Clear_Old_Results) · [Episode 7](../README.md) · [Part 4 →](../Part_4_What_to_Keep)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** ask the API for a summary of a long conversation (compaction, in beta in January 2027), and continue with it.

## The lab

1. Ask a question with the complete conversation.
2. Ask the API for a summary, and save the block exactly as we received it.
3. Ask the same question with the summary only.

| | File |
|---|---|
| Java | [`Compact.java`](./java/src/main/java/Compact.java) |
| Python | [`compact.py`](./python/compact.py) |

`chat.md` holds the conversation of the lab, one message per line. Change it, and try your own conversation.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Compact
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Compact"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python compact.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: the block with the summary in `compact-block.json`, and the two answers in `compact-full.txt` and `compact-summary.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
