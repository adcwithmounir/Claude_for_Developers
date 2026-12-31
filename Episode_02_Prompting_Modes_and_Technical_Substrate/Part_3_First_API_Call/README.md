# Part 3: The first API call: REST and the library

[← Part 2](../Part_2_Examples_or_a_Larger_Model) · [Episode 2](../README.md) · [Part 4 →](../Part_4_Streaming)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** the request without a library, then with the official one; the errors of the API; the key on the server.

## The lab

1. Build the HTTP request by hand, send it, and read the JSON of the answer.
2. Send the same request with the official library.
3. Send a request with a wrong key on purpose, and catch the error 401.

| | File |
|---|---|
| Java | [`Rest.java`](./java/src/main/java/Rest.java) |
| Python | [`rest.py`](./python/rest.py) |

## Run it

First, give your API key to the terminal: see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Rest
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Rest"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python rest.py
```

It sends three requests to Claude, and one with a wrong key, on purpose.

These requests use your key, and you pay for them.

## The saved answers

You don't have an API key? Read the result of the video in `video_answers.txt`, exactly as the lab prints it.

- Java: [`video_answers.txt`](./java/video_answers.txt)
- Python: [`video_answers.txt`](./python/video_answers.txt)

This file is only for reading. The lab doesn't use it: this lab always sends its requests to Claude, and needs your key. So you don't have to delete the file.

Your own answers and times will not be exactly the same as in the video.
