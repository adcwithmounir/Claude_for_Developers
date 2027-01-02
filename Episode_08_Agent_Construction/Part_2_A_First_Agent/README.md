# Part 2: A first agent

[← Part 1](../Part_1_Workflow_or_Agent) · [Episode 8](../README.md) · [Part 3 →](../Part_3_Role_and_Tools)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** build an agent with two tools and a loop: you give a goal, and Claude chooses the steps.

## The lab

1. Test the tools yourself, without Claude.
2. Give a goal to the agent, and follow its steps in the log.
3. Give another goal to the same agent, without a new line of code in the loop.

| | File |
|---|---|
| Java | [`Agent.java`](./java/src/main/java/Agent.java) |
| Python | [`agent.py`](./python/agent.py) |

`gym.md` holds the data of the tools: the classes of the day, and the sports of each coach. Change it, and the agent takes another path.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Agent
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Agent"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python agent.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: one file for each goal: `agent-sick.txt` and `agent-nora.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video. The Java run and the Python run of the video are also a little different.
