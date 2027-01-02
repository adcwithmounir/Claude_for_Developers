# Part 4: The memory tool

[← Part 3](../Part_3_Claude_Writes_the_Notes) · [Episode 9](../README.md) · [Part 5 →](../Part_5_A_Safe_Memory)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** give Claude the memory tool: Claude asks to read and write its notes, and your code does the work.

## The lab

1. A first visit: Claude creates a file with the facts.
2. A new conversation: Claude reads the file before it answers.
3. A fact changes: Claude corrects the file.

| | File |
|---|---|
| Java | [`Memory.java`](./java/src/main/java/Memory.java) |
| Python | [`memory.py`](./python/memory.py) |

The lab writes the files of Claude in a new folder, `memories`. It handles three commands: `view`, `create` and `str_replace`. The tool has three others, `insert`, `delete` and `rename`: see the first challenge idea.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Memory
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Memory"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python memory.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: `memory-first-1.json` to `memory-third-4.json`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.

These files hold the complete messages of Claude, because the lab needs its calls of the tool too.
