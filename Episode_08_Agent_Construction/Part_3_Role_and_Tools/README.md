# Part 3: A clear role, and the right tools

[← Part 2](../Part_2_A_First_Agent) · [Episode 8](../README.md) · [Part 4 →](../Part_4_Limits)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** write a role that says what the agent does and doesn't do, and give it the smallest list of tools.

## The lab

1. A vague role: the assistant of a gym writes code.
2. A clear role: it refuses, and says what it can do.
3. The same question with three tools, then with two: a prompt is a request, the list of tools is a wall.

| | File |
|---|---|
| Java | [`Scope.java`](./java/src/main/java/Scope.java) |
| Python | [`scope.py`](./python/scope.py) |

The phone number in the code is invented.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Scope
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Scope"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python scope.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: one file for each test: `scope-vague.txt`, `scope-clear.txt`, `scope-three-tools.txt` and `scope-two-tools.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video. The Java run and the Python run of the video are also a little different.
