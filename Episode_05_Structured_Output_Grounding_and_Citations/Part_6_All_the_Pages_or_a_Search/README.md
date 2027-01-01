# Part 6: All the pages, or a search

[← Part 5](../Part_5_Show_the_Sources) · [Episode 5](../README.md)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** choose between all the documents and a search (retrieval, or RAG), and see what happens when the search chooses the wrong pages.

## The lab

1. Send all the pages, and look at the number of tokens.
2. Send only the two best pages, and find a question that fails.
3. When the answer is NOT FOUND, send all the pages.

| | File |
|---|---|
| Java | [`Search.java`](./java/src/main/java/Search.java) |
| Python | [`search.py`](./python/search.py) |

`help.md` holds the twelve help pages of the gym. Change them, and ask your own questions.

## Run it

The answers of the video are already here, so the lab runs without a request to Claude: see [The saved answers](#the-saved-answers). The library still wants the variable of the key: without a key, write any text in it.

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Search
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Search"`.

In Java, the terminal can wait for some seconds at the end, after the last answer: the library keeps its connections open for a moment.

**Python**

```bash
cd python
pip install -r requirements.txt
python search.py
```

## The saved answers

The `java` folder and the `python` folder hold the answers of the video, one file per request: `card-all.txt`, `card-search.txt`, `buggy-search.txt` and `buggy-all.txt`.

- **The files are there:** the lab reads them, and sends nothing to Claude.
- **You want your own answers:** delete the files, or only one of them, and run the lab again with your API key. You pay for these requests. Then the lab writes the new files, and the next runs read them.

`buggy-all.txt` exists only because the search failed. If you change the search and delete the files, your lab can finish without it.

Your own answers will not be exactly the same as in the video.
