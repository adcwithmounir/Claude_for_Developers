# Part 2: The system prompt

[← Part 1](../Part_1_Find_the_Missing_Part) · [Episode 3](../README.md) · [Part 3 →](../Part_3_Tags)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** write a system prompt like a contract, with a role, a scope, a format and limits, and check that it holds for the whole conversation.

## The lab

1. Start with only a role, and ask three questions.
2. Write a complete contract, and ask the same questions.
3. Test a customer who insists.

| | File |
|---|---|
| Java | [`Contract.java`](./java/src/main/java/Contract.java) |
| Python | [`contract.py`](./python/contract.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Contract
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Contract"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python contract.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per test: `role.txt`, `contract.txt` and `insist.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
