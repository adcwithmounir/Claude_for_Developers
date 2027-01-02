# Part 3: A tool call, piece by piece

[← Part 2](../Part_2_From_Pieces_to_Sentences) · [Episode 6](../README.md) · [Part 4 →](../Part_4_A_Stream_That_Is_Cut)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** receive the input of a tool in pieces, and run the tool only when the call is complete.

## The lab

1. After each piece of the input, check if it is correct JSON.
2. Run the tool only when the stop reason is `tool_use`, and the JSON is correct.
3. Do it again with a limit that is too small, and book nothing.

| | File |
|---|---|
| Java | [`Partial.java`](./java/src/main/java/Partial.java) |
| Python | [`partial.py`](./python/partial.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Partial
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Partial"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python partial.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: one file per limit, `limit-4000.jsonl` and `limit-80.jsonl`, with one event on each line.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
