# Part 6: Human approval

[← Part 5](../Part_5_Several_Tools) · [Episode 4](../README.md)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** put a check in your code before a final action: a person for the big amounts, a rule for the small ones.

## The lab

1. Let Claude give money back, when nobody checks.
2. Put a person between the tool call and the refund, and send the refusal to Claude.
3. Write a rule: the small amounts are automatic, the others wait for the person.

| | File |
|---|---|
| Java | [`Approval.java`](./java/src/main/java/Approval.java) |
| Python | [`approval.py`](./python/approval.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Approval
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Approval"`.

**Python**

```bash
cd python
pip install -r requirements.txt
python approval.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per test: `nobody.txt`, `person.txt` and `rule.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests, about 8 for the whole lab. Then the lab writes the new files, and the next runs read them.

In steps 1 and 2, Claude doesn't make the same choice in Java and in Python, with the same message: one time it gives the money back, one time it asks a question first. That's why the check is in the code.

Your own answers will not be exactly the same as in the video.
