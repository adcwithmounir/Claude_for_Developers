# Part 2: From pieces to sentences

[← Part 1](../Part_1_The_Events_of_a_Stream) · [Episode 6](../README.md) · [Part 3 →](../Part_3_A_Tool_Call_Piece_by_Piece)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** show the text while Claude writes it, and build complete sentences with a buffer, without losing the last one.

## The lab

1. Show each piece when it arrives.
2. Wait for a complete sentence, with a buffer, and find the sentence that is missing.
3. Empty the buffer at the end.

| | File |
|---|---|
| Java | [`Sentences.java`](./java/src/main/java/Sentences.java) |
| Python | [`sentences.py`](./python/sentences.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Sentences
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Sentences"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python sentences.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video: one file, `pieces.json`, with all the pieces of text.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.
- **You want to see the text arrive:** delete `pieces.json`. With the file, all the pieces are shown at once.

Your own answers will not be exactly the same as in the video.
