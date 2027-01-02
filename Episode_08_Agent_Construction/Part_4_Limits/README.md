# Part 4: An agent must stop

[← Part 3](../Part_3_Role_and_Tools) · [Episode 8](../README.md) · [Part 5 →](../Part_5_A_Person_Looks)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** put limits in your code: a number of turns, a budget of tokens, and the same call three times.

## The lab

1. A maximum number of turns.
2. A budget of tokens.
3. A stop when the agent makes the same call three times.

| | File |
|---|---|
| Java | [`Limits.java`](./java/src/main/java/Limits.java) |
| Python | [`limits.py`](./python/limits.py) |

The two tools are traps, made for the test: the pages never end, and the payment is always in progress.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Limits
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Limits"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python limits.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: one file for each test: `limits-turns.txt`, `limits-budget.txt` and `limits-same.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video. The Java run and the Python run of the video are also a little different.
