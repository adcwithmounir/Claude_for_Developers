# Part 3: The schema

[← Part 2](../Part_2_Good_Descriptions) · [Episode 4](../README.md) · [Part 4 →](../Part_4_Results_and_Errors)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** design a schema that gives clean data: closed lists, exact types, `strict`, required or optional fields.

## The lab

1. Use a loose schema, with only texts, and check the bookings with your code.
2. Use exact types, a closed list, a date format and `strict`.
3. Make the coach optional, so Claude doesn't have to invent one.

| | File |
|---|---|
| Java | [`Schema.java`](./java/src/main/java/Schema.java) |
| Python | [`schema.py`](./python/schema.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Schema
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Schema"`.

**Python**

```bash
cd python
pip install -r requirements.txt
python schema.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per test: `loose.txt`, `exact.txt` and `optional.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests, about 9 for the whole lab. Then the lab writes the new files, and the next runs read them.

Your own answers will not be exactly the same as in the video.
