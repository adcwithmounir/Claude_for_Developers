# Part 4: Versions and tests

[← Part 3](../Part_3_Tags) · [Episode 3](../README.md) · [Part 5 →](../Part_5_Extended_Thinking)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** give a prompt its tests and its versions, and find a regression before production.

## The lab

1. Write version one of the prompt, and four tests.
2. Add two real messages that caused a problem: version one isn't ready any more.
3. Write version two, and run all the tests again.

| | File |
|---|---|
| Java | [`Versions.java`](./java/src/main/java/Versions.java) |
| Python | [`versions.py`](./python/versions.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Versions
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Versions"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python versions.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per test: `v1.txt`, `v1-new-tests.txt` and `v2.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
