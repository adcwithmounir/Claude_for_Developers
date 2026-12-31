# Part 3: Sampling

[← Part 2](../Part_2_Context_Window) · [Episode 1](../README.md) · [Part 4 →](../Part_4_Testing)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** why the same question can give different answers; guide Claude with the prompt.

## The lab

1. Ask for a slogan five times: the answers can change.
2. Try to send the temperature: this model refuses it, and we read the error.
3. Ask a closed question five times, with only three possible answers: the prompt guides Claude.

| | File |
|---|---|
| Java | [`Sampling.java`](./java/src/main/java/Sampling.java) |
| Python | [`sampling.py`](./python/sampling.py) |

## Run it

First, give your API key to the terminal: see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Sampling
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Sampling"`.

**Python**

```bash
cd python
pip install -r requirements.txt
python sampling.py
```

The lab sends eleven requests to Claude. One of them is refused on purpose.

These requests use your key, and you pay for them.

Your answers will not be exactly the same as in the video.
