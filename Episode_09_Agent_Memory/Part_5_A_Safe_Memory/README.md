# Part 5: A safe memory

[← Part 4](../Part_4_The_Memory_Tool) · [Episode 9](../README.md) · [Part 6 →](../Part_6_Find_the_Bug)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** check every path, refuse secrets and long notes, and delete the old notes.

## The lab

1. Try a good path, and two bad ones.
2. Try a card number, and a very long note.
3. Delete a note that is too old.

| | File |
|---|---|
| Java | [`Safe.java`](./java/src/main/java/Safe.java) |
| Python | [`safe.py`](./python/safe.py) |

The lab writes its files in a new folder, `safe`. The card number is a well-known number for tests, not a real one.

## Run it

This lab doesn't call Claude: no API key, and nothing to pay.

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Safe
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Safe"`.

**Python**

```bash
cd python
python safe.py
```

## The saved answers

This lab has none: it only tests our own code, and the result is the same as in the video.
