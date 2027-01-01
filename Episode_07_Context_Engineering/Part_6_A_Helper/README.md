# Part 6: A helper with its own window

[← Part 5](../Part_5_Go_Back_or_Start_Again) · [Episode 7](../README.md)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** give a big job to a helper (a subagent) with its own context window, and keep only its short report.

## The lab

1. Put the forty reviews in the main conversation.
2. Give the reviews to a helper, and ask for a report of three lines.
3. Put only the report in the main conversation, and ask for a detail.

| | File |
|---|---|
| Java | [`Helper.java`](./java/src/main/java/Helper.java) |
| Python | [`helper.py`](./python/helper.py) |

`reviews.md` holds the forty reviews of the gym, one per line. Change them, or use your own.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Helper
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Helper"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python helper.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: one file per request: `helper-alone.txt`, `helper-report.txt`, `helper-main.txt` and `helper-nina.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
