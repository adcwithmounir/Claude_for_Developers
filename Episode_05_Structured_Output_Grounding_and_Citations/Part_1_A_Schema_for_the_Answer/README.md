# Part 1: A schema for the answer

[Episode 5](../README.md) · [Part 2 →](../Part_2_From_Text_to_Objects)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** write a schema with fields, types, a closed list and a value that can be missing, so the answer always has the same form.

## The lab

1. Write a schema with three text fields, and look at the actions that Claude writes.
2. Add a closed list of actions (an enum), and read the invented name.
3. Accept a missing name with `null`.

| | File |
|---|---|
| Java | [`Schema.java`](./java/src/main/java/Schema.java) |
| Python | [`schema.py`](./python/schema.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Schema
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Schema"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python schema.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per test: `text.txt`, `enum.txt` and `null.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
