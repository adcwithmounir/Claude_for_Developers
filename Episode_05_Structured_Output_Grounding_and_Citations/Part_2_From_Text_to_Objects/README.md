# Part 2: From text to objects

[← Part 1](../Part_1_A_Schema_for_the_Answer) · [Episode 5](../README.md) · [Part 3 →](../Part_3_Three_Checks)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** let the library write the schema from your own classes, and receive an object.

## The lab

1. Give a class to the library, and receive a complete order.
2. Add a description to one field, and compare the two answers.
3. Use the object in normal code: count the places and the price.

| | File |
|---|---|
| Java | [`Typed.java`](./java/src/main/java/Typed.java) |
| Python | [`typed.py`](./python/typed.py) |

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Typed
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Typed"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

The run can print lines that begin with `SLF4J(W)`: they come from a part of the library that looks for a log tool. They change nothing, and the video hides them.

**Python**

```bash
cd python
pip install -r requirements.txt
python typed.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per step: `order.json` and `order-described.json`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

`order.json` was saved in step 1, before we added the description to the class. If you delete it and run the finished code again, the description is already there, so the two answers will look the same.

Your own answers will not be exactly the same as in the video.
