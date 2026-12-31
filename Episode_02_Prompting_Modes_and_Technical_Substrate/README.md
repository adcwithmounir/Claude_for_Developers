# Episode 2: Prompting Modes & Technical Substrate: First API Call in Java and Python

[← Episode 1](../Episode_01_How_LLMs_Behave_Models_and_Reasoning) · [All the episodes](../README.md) · [Episode 3 →](../Episode_03_Prompting_Craft_and_Extended_Thinking)

**Status:** 🚧 In progress. The code of the six parts is here. The video is coming soon.

How do you get exactly the format that you want from Claude, and what happens behind the call? After each idea, we do a lab, first in Java, and then in Python.

## Parts

| # | Part | What you'll learn | Java lab | Python lab | Code | Video |
|:-:|---|---|---|---|:-:|:-:|
| 1 | [**Prompting modes**](./Part_1_Prompting_Modes) | Zero-shot, one-shot and multi-shot prompts: show the format that you want, and see what it costs | [`Prompting.java`](./Part_1_Prompting_Modes/java/src/main/java/Prompting.java) | [`prompting.py`](./Part_1_Prompting_Modes/python/prompting.py) | ✅ | 🔜 |
| 2 | [**Examples or a larger model?**](./Part_2_Examples_or_a_Larger_Model) | Measure if a small model with a few examples can replace a larger model | [`Examples.java`](./Part_2_Examples_or_a_Larger_Model/java/src/main/java/Examples.java) | [`examples.py`](./Part_2_Examples_or_a_Larger_Model/python/examples.py) | ✅ | 🔜 |
| 3 | [**The first API call: REST and the library**](./Part_3_First_API_Call) | The request without a library, then with the official one; the errors of the API; the key on the server | [`Rest.java`](./Part_3_First_API_Call/java/src/main/java/Rest.java) | [`rest.py`](./Part_3_First_API_Call/python/rest.py) | ✅ | 🔜 |
| 4 | [**Streaming**](./Part_4_Streaming) | Show the answer while Claude writes it, and measure the time before the first words | [`Streaming.java`](./Part_4_Streaming/java/src/main/java/Streaming.java) | [`streaming.py`](./Part_4_Streaming/python/streaming.py) | ✅ | 🔜 |
| 5 | [**Async calls**](./Part_5_Async_Calls) | Send many requests at the same time, and wait less | [`Parallel.java`](./Part_5_Async_Calls/java/src/main/java/Parallel.java) | [`parallel.py`](./Part_5_Async_Calls/python/parallel.py) | ✅ | 🔜 |
| 6 | [**Batches**](./Part_6_Batches) | Send many requests in one batch, find each answer with its ID, and pay half the price | [`Batch.java`](./Part_6_Batches/java/src/main/java/Batch.java) | [`batch.py`](./Part_6_Batches/python/batch.py) | ✅ | 🔜 |

> ✅ Available · 🔜 Coming soon

One folder per part, with a `java` folder and a `python` folder: each lab runs alone. In the video, we write all the labs in the same project.

## The app of the labs

FitSlot, an app to book classes in a gym. The same app is used in the whole course.

## Challenge ideas

Here are three ideas to practise what you learned in this episode. Choose one, or do all three.

1. **Find a message that breaks our booking note.** Write ten messages, with a missing name, or two classes in the same sentence. Then add only the examples that you need, and check that all the notes are correct.
2. **Build a small chat in the terminal.** The user writes a question, the answer arrives with streaming, and you keep the history, like in episode 1.
3. **Prepare the replies of the night.** Send twenty messages with async calls, then the same twenty messages in a batch, and compare the time and the price.

Tell us your results in the comments of the video.

## Run the labs

Open the folder of a part: its README gives the commands. The API key is explained in the [main README](../README.md#1-create-your-api-key).

Parts 1 and 2 come with the answers of the video, so you can run them without asking Claude again. Delete the files of answers to get your own. Parts 3 to 6 always send their requests to Claude, and need your API key: their result in the video is in `video_answers.txt`, only for reading.
