# Part 5: The models

[← Part 4](../Part_4_Testing) · [Episode 1](../README.md) · [Part 6 →](../Part_6_Reasoning)

**Code:** ✅ Available · **Video:** 🔜 Coming soon

**What you'll learn:** Haiku, Sonnet, Opus and Fable on the same task: quality, speed, price.

## The lab

1. Ask the API for the list of the models that you can use. This request is free.
2. Give a real question to the smallest model, Haiku, and measure the time, the tokens and the price.
3. Give the same question to Sonnet, Opus and Fable, and compare the answers and the prices.

| | File |
|---|---|
| Java | [`Models.java`](./java/src/main/java/Models.java) |
| Python | [`models.py`](./python/models.py) |

## Run it

First, give your API key to the terminal: see the [main README](../../README.md#1-create-your-api-key).

**Java** (Java 25 and Maven)

```bash
cd java
mvn -q compile exec:java -Dexec.mainClass=Models
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Models"`.

**Python**

```bash
cd python
pip install -r requirements.txt
python models.py
```

The lab asks for the list of models (free), and sends one request to each of the four models. Each result is kept in a text file, for example `claude-haiku-5-5.txt`: the next runs read these files, and don't ask the models again. Delete them if you want new answers.

These requests use your key, and you pay for them.

Your answers will not be exactly the same as in the video.
