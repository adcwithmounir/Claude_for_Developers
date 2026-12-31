# Episode 1: How LLMs Behave, Models & Reasoning

[All the episodes](../README.md) · [Episode 2 →](../Episode_02_Prompting_Modes_and_Technical_Substrate)

**Status:** 🚧 In progress. The code of the six parts is here. The video is coming soon.

Ask Claude the same question twice, and the answer can change. In this episode, we see why, and what it means for your code. After each idea, we do a lab, first in Java, and then in Python.

## Parts

| # | Part | What you'll learn | Java lab | Python lab | Code | Video |
|:-:|---|---|---|---|:-:|:-:|
| 1 | [**Tokens**](./Part_1_Tokens) | What you pay for; the API key; count tokens and calculate the price of a call | [`Tokens.java`](./Part_1_Tokens/java/src/main/java/Tokens.java) | [`tokens.py`](./Part_1_Tokens/python/tokens.py) | ✅ | 🔜 |
| 2 | [**Context window**](./Part_2_Context_Window) | What Claude can hold; send the history; a request that is too long; read the stop reason | [`Context.java`](./Part_2_Context_Window/java/src/main/java/Context.java) | [`context.py`](./Part_2_Context_Window/python/context.py) | ✅ | 🔜 |
| 3 | [**Sampling**](./Part_3_Sampling) | Why the same question can give different answers; guide Claude with the prompt | [`Sampling.java`](./Part_3_Sampling/java/src/main/java/Sampling.java) | [`sampling.py`](./Part_3_Sampling/python/sampling.py) | ✅ | 🔜 |
| 4 | [**Testing**](./Part_4_Testing) | Test what must be true, not the exact words | [`Testing.java`](./Part_4_Testing/java/src/main/java/Testing.java) | [`testing.py`](./Part_4_Testing/python/testing.py) | ✅ | 🔜 |
| 5 | [**The models**](./Part_5_The_Models) | Haiku, Sonnet, Opus and Fable on the same task: quality, speed, price | [`Models.java`](./Part_5_The_Models/java/src/main/java/Models.java) | [`models.py`](./Part_5_The_Models/python/models.py) | ✅ | 🔜 |
| 6 | [**Reasoning**](./Part_6_Reasoning) | How hard Claude thinks: adaptive thinking and effort, on an easy and a hard problem | [`Reasoning.java`](./Part_6_Reasoning/java/src/main/java/Reasoning.java) | [`reasoning.py`](./Part_6_Reasoning/python/reasoning.py) | ✅ | 🔜 |

> ✅ Available · 🔜 Coming soon

One folder per part, with a `java` folder and a `python` folder: each lab runs alone. In the video, we write all the labs in the same project.

## The app of the labs

FitSlot, an app to book classes in a gym. The same app is used in the whole course.

## Challenge ideas

Here are three ideas to practise what you learned in this episode. Choose one, or do all three.

1. **Put the messages of your customers in categories.** Write ten messages, ask Claude for the category of each one, and look for the cheapest model that makes no mistake.
2. **Reply to a customer who isn't happy.** Send the same request five times, and write a test with what must always be true: for example, the reply says sorry, and it promises nothing about a refund.
3. **Build the timetable of the week.** Start from the lab of part 6, add more classes and more rules, and compare a low effort and a high effort: the answer, the time and the tokens.

Tell us your results in the comments of the video.

## Run the labs

Open the folder of a part: its README gives the commands. The API key is explained in the [main README](../README.md#1-create-your-api-key).

Parts 4, 5 and 6 come with the answers of the video, so you can run them without asking the models again. Delete the files of answers to get your own. Parts 1 to 3 always send their requests to Claude, and need your API key: their result in the video is in `video_answers.txt`, only for reading.
