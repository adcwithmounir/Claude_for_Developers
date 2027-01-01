# Part 5: Show the sources

[← Part 4](../Part_4_Answers_from_Your_Documents) · [Episode 5](../README.md) · [Part 6 →](../Part_6_All_the_Pages_or_a_Search)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** use the citations of the API to show where each part of the answer comes from.

## The lab

1. Send the help pages as documents, with citations, and print the sources.
2. Ask for citations and a schema together, and read the error 400.
3. Get fields and sources with simple lines of text.

| | File |
|---|---|
| Java | [`Sources.java`](./java/src/main/java/Sources.java) |
| Python | [`sources.py`](./python/sources.py) |

`help.md` holds the twelve help pages of the gym. Change them, and ask your own questions.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Sources
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Sources"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python sources.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per request: `friend.json`, `error.txt` and `fields.json`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
