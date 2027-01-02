# Part 1: Workflow or agent?

[Episode 8](../README.md) · [Part 2 →](../Part_2_A_First_Agent)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** write a workflow, where your code chooses the steps, and see when it isn't enough and you need an agent.

## The lab

1. Claude sorts a message with one word.
2. Your code chooses the next step: a fixed text, a second request to Claude, or a person.
3. A message that the workflow didn't plan goes to a person.

| | File |
|---|---|
| Java | [`Flow.java`](./java/src/main/java/Flow.java) |
| Python | [`flow.py`](./python/flow.py) |

`messages.md` holds the three messages, one on each line. Change them, and try your own messages.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Flow
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Flow"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python flow.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: one small file for each request: `flow-sort-1.txt`, `flow-sort-2.txt`, `flow-sort-3.txt` and `flow-write-2.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video. The Java run and the Python run of the video are also a little different.
