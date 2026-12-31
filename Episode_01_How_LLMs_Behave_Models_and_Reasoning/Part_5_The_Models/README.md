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

The answers of the video are already here. Only the list of models, in step 1, needs an API key, and this request is free: see [The saved answers](#the-saved-answers).

To give your API key to the terminal, see the [main README](../../README.md#1-create-your-api-key).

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

## The saved answers

The `java` folder and the `python` folder hold the answers that the models gave in the video, one file per model: `claude-haiku-5-5.txt`, `claude-sonnet-5-6.txt`, `claude-opus-5-6.txt` and `claude-fable-5-2.txt`.

- **The files are there:** the lab reads them, and doesn't ask the models again. It only asks for the list of models: this request is free, but it needs your API key.
- **You don't have an API key:** put the two lines of step 1 in comments, and the lab sends nothing to Claude.

  In `Models.java`:

  ```java
  // client.models().list().data().forEach(model ->
  //         System.out.println(model.id()));
  ```

  In `models.py`:

  ```python
  # for model in client.models.list().data:
  #     print(model.id)
  ```

- **You want your own answers:** delete the four files, or only the file of one model, and run the lab again with your API key. It sends one request for each file that you deleted, and you pay for these requests. Then it writes the new files, and the next runs read them.

Your own answers, times and prices will not be exactly the same as in the video.
