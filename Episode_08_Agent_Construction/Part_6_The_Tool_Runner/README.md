# Part 6: The tool runner

[← Part 5](../Part_5_A_Person_Looks) · [Episode 8](../README.md)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** let the library run the loop (tool runner, in beta in January 2027), and check the stop reason at the end.

## The lab

1. Look at the description that the library creates from your class or your function.
2. Give the goal to the tool runner.
3. Give too few turns, and see that only the stop reason tells you.

| | File |
|---|---|
| Java | [`Runner.java`](./java/src/main/java/Runner.java) |
| Python | [`runner.py`](./python/runner.py) |

`gym.md` holds the data of the tools, the same as in part 2. In January 2027, the runner can keep the conversation on the server for a short time: the line `thread(false)` in Java, `thread=False` in Python, turns it off, and the conversation stays in your program.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Runner
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Runner"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python runner.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: one file for each goal: `runner-all.txt` and `runner-two.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video. The Java run and the Python run of the video are also a little different.
