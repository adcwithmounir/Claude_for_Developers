# Part 5: Several tools

[← Part 4](../Part_4_Results_and_Errors) · [Episode 4](../README.md) · [Part 6 →](../Part_6_Human_Approval)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** run several calls together, stop the parallel calls, and see the order when one call needs the result of another.

## The lab

1. Ask a question that needs three independent calls: Claude makes them together.
2. Ask the same question with one call at a time, and compare the requests and the tokens.
3. Ask for a booking that needs the results of the other calls.

| | File |
|---|---|
| Java | [`Several.java`](./java/src/main/java/Several.java) |
| Python | [`several.py`](./python/several.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Several
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Several"`.

**Python**

```bash
cd python
pip install -r requirements.txt
python several.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per test: `together.txt`, `one-by-one.txt` and `then-book.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests, about 9 for the whole lab. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
