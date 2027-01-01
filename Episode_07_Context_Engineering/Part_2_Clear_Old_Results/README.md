# Part 2: Clear the old results

[← Part 1](../Part_1_Measure_the_Window) · [Episode 7](../README.md) · [Part 3 →](../Part_3_A_Summary)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** remove the old tool results from the history, with your own code or with the API (context editing, in beta in January 2027), and leave a mark in their place.

## The lab

1. Ask a question with the five results in the history.
2. Keep only the last result: our code replaces the others with a short text.
3. Let the API clear the old results, and ask about an old day.

| | File |
|---|---|
| Java | [`Prune.java`](./java/src/main/java/Prune.java) |
| Python | [`prune.py`](./python/prune.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Prune
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Prune"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python prune.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: one file per request: `prune-full.txt`, `prune-pruned.txt` and `prune-server.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
