# Part 3: Tags

[← Part 2](../Part_2_The_System_Prompt) · [Episode 3](../README.md) · [Part 4 →](../Part_4_Versions_and_Tests)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** separate the instructions from the data, and ask for an answer in tags that your program can cut.

## The lab

1. Send the instruction and a review without a border, and see who gives the orders.
2. Put the review inside tags.
3. Use several tags in the prompt, and tags in the answer too.

| | File |
|---|---|
| Java | [`Tags.java`](./java/src/main/java/Tags.java) |
| Python | [`tags.py`](./python/tags.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Tags
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Tags"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python tags.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per test: `no-tags.txt`, `tags.txt` and `reply.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
