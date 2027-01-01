# Part 1: The tool loop

[Episode 4](../README.md) · [Part 2 →](../Part_2_Good_Descriptions)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** write the tool loop by hand: the tool call of Claude, the result of your code, and the identifier between them.

## The lab

1. Send a question with a tool, and look at what Claude really writes when it needs the tool.
2. Run the tool in your code, and send its result back: Claude gives the answer.
3. Forget the result, and read the error 400.

| | File |
|---|---|
| Java | [`Loop.java`](./java/src/main/java/Loop.java) |
| Python | [`loop.py`](./python/loop.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Loop
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Loop"`.

**Python**

```bash
cd python
pip install -r requirements.txt
python loop.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, `question.json` and `answer.json` (the complete answers of Claude), and `forgotten.txt` (the error).

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests, about 3 for the whole lab. Then the lab writes the new files, and the next runs read them.

`question.json` holds the complete first answer of Claude. If you delete it, delete the two other files too: they are the next messages of the same conversation.

Your own answers will not be exactly the same as in the video.
