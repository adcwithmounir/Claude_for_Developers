# Part 6: Reasoning

[← Part 5](../Part_5_The_Models) · [Episode 1](../README.md)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** How hard Claude thinks: adaptive thinking and effort, on an easy and a hard problem.

## The lab

1. Give an easy question to Haiku, with a low effort and then with a high effort, and compare the tokens.
2. Give it a hard problem, the timetable of the gym with many rules, with a low effort.
3. Give it the same problem with a high effort, and read a summary of its thinking.
4. Give the same problem to Opus, with a low effort, and compare.

| | File |
|---|---|
| Java | [`Reasoning.java`](./java/src/main/java/Reasoning.java) |
| Python | [`reasoning.py`](./python/reasoning.py) |

## Run it

The answers of the video are already here, so you can run the lab without an API key: see [The saved answers](#the-saved-answers).

To get your own answers, give your API key to the terminal: see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Reasoning
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Reasoning"`.

**Python**

```bash
cd python
pip install -r requirements.txt
python reasoning.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers that Claude gave in the video, one file per request: `easy-low.txt`, `easy-high.txt`, `hard-low.txt`, `hard-high.txt` and `hard-opus.txt`.

- **The files are there:** the lab reads them. It sends nothing to Claude, and you don't need an API key.
- **You want your own answers:** delete the five files, or only one of them, and run the lab again with your API key. It sends one request for each file that you deleted, and you pay for these requests. Then it writes the new files, and the next runs read them.

Your own answers, times and numbers of tokens will not be exactly the same as in the video.
