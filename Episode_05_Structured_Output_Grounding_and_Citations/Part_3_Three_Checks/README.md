# Part 3: Three checks before you use a value

[← Part 2](../Part_2_From_Text_to_Objects) · [Episode 5](../README.md) · [Part 4 →](../Part_4_Answers_from_Your_Documents)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** check that the answer is complete, that it is the JSON you asked for, and that it respects your own rules.

## The lab

1. Use a limit that is too small, and read the stop reason.
2. Write the rules of the gym in normal code.
3. Put the three checks together: a booking, or a person.

| | File |
|---|---|
| Java | [`Checks.java`](./java/src/main/java/Checks.java) |
| Python | [`checks.py`](./python/checks.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Checks
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Checks"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

The run can print lines that begin with `SLF4J(W)`: they come from a part of the library that looks for a log tool. They change nothing, and the video hides them.

**Python**

```bash
cd python
pip install -r requirements.txt
python checks.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per message and per limit: `message-1-limit-10.json`, `message-1-limit-4000.json`, and the same for the other messages.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
