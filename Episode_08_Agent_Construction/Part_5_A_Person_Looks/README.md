# Part 5: A person looks before the change

[← Part 4](../Part_4_Limits) · [Episode 8](../README.md) · [Part 6 →](../Part_6_The_Tool_Runner)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** put a person between the change that Claude proposes and the change that your program writes.

## The lab

1. Nobody looks: the change is written at once.
2. A manager looks, and refuses with a reason.
3. The agent gets a strange result, and it can ask a question.

| | File |
|---|---|
| Java | [`Checkpoint.java`](./java/src/main/java/Checkpoint.java) |
| Python | [`checkpoint.py`](./python/checkpoint.py) |

In the lab, the manager is a small method or function, so the test always gives the same decision. Replace it with a real question in the terminal.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Checkpoint
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Checkpoint"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python checkpoint.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: one file for each test: `checkpoint-nobody.txt`, `checkpoint-manager.txt` and `checkpoint-ask.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video. The Java run and the Python run of the video are also a little different.
