# Part 1: Find what is missing in the prompt

[Episode 3](../README.md) · [Part 2 →](../Part_2_The_System_Prompt)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** find what is missing when a prompt fails, and get an exact format with an output constraint.

## The lab

1. Send a vague instruction, and look at the wrong answers.
2. Add the names of the fields, and see what is still missing.
3. Write a complete output constraint: fields, values, length, and what Claude must not write.

| | File |
|---|---|
| Java | [`Shape.java`](./java/src/main/java/Shape.java) |
| Python | [`shape.py`](./python/shape.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Shape
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Shape"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python shape.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per test: `vague.txt`, `fields.txt` and `constraint.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
