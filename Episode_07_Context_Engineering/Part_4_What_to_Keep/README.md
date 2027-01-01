# Part 4: What the summary must keep

[← Part 3](../Part_3_A_Summary) · [Episode 7](../README.md) · [Part 5 →](../Part_5_Go_Back_or_Start_Again)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** write your own instructions for the summary, and keep the last messages word for word.

## The lab

1. Ask for a summary with a vague instruction, and see what is lost.
2. Say exactly what to keep, and ask the same question.
3. Keep the last four messages as they are, and ask for an exact copy.

| | File |
|---|---|
| Java | [`Summary.java`](./java/src/main/java/Summary.java) |
| Python | [`summary.py`](./python/summary.py) |

`chat.md` holds the conversation of the lab, one message per line. Change it, and try your own conversation.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Summary
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Summary"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python summary.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: the three summaries in `summary-vague.json`, `summary-precise.json` and `summary-older.json`, and the answers in `summary-vague.txt`, `summary-precise.txt`, `summary-no-tail.txt` and `summary-tail.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
