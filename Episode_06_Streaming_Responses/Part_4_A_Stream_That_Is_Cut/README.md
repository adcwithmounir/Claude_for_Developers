# Part 4: A stream that is cut

[← Part 3](../Part_3_A_Tool_Call_Piece_by_Piece) · [Episode 6](../README.md) · [Part 5 →](../Part_5_The_Stop_Button)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** detect an answer that is not complete with `message_stop`, and ask again.

## The lab

1. Cut the stream on purpose, and show what the customer sees.
2. Ask one more question: is the message finished too?
3. Throw the half away, and try again, three times at most.

| | File |
|---|---|
| Java | [`Cut.java`](./java/src/main/java/Cut.java) |
| Python | [`cut.py`](./python/cut.py) |

The lines that cut the stream are there only for the test. Don't write them in your own project.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Cut
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Cut"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python cut.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: one file per attempt, `attempt-1.json` (cut on purpose) and `attempt-2.json`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
