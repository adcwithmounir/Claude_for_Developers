# Part 6: Find the bug

[← Part 5](../Part_5_A_Safe_Memory) · [Episode 9](../README.md)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** read the trace of an agent, and find four problems in four different places: the tool, the stream, the context and the memory.

## The lab

1. Read the trace, turn by turn.
2. Write one check for each place, and test a trace without problems too.
3. Ask Claude for a second opinion, and compare.

| | File |
|---|---|
| Java | [`Debug.java`](./java/src/main/java/Debug.java) |
| Python | [`debug.py`](./python/debug.py) |

`trace.json` is the trace with the problems, and `fixed.json` is the same trace without them. Both are invented.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Debug
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Debug"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python debug.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: `debug-claude.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
