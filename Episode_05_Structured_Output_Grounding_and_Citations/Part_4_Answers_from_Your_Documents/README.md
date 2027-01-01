# Part 4: Answers from your documents

[← Part 3](../Part_3_Three_Checks) · [Episode 5](../README.md) · [Part 5 →](../Part_5_Show_the_Sources)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** make Claude answer only with your documents, give it the right to say "not found", and check a quote with your code.

## The lab

1. Ask three questions without any document.
2. Send the help pages with two rules: use only the pages, and say NOT FOUND.
3. Ask for a quote, and check that it is really in the pages.

| | File |
|---|---|
| Java | [`Ground.java`](./java/src/main/java/Ground.java) |
| Python | [`ground.py`](./python/ground.py) |

`help.md` holds the twelve help pages of the gym. Change them, and ask your own questions.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Ground
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Ground"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

The run can print lines that begin with `SLF4J(W)`: they come from a part of the library that looks for a log tool. They change nothing, and the video hides them.

**Python**

```bash
cd python
pip install -r requirements.txt
python ground.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per test: `no-pages.txt`, `pages.txt`, and two `quote-….json` files.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
