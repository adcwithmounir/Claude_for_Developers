# Episode 1: How LLMs Behave, Models & Reasoning

[All the episodes](../README.md) · [Episode 2 →](../Episode_02_Prompting_Modes_and_Technical_Substrate)

**Status:** 🚧 In progress. The video and the code are coming soon.

Ask Claude the same question twice, and the answer can change. In this episode, we see why, and what it means for your code. After each idea, we do a lab, first in Java, and then in Python.

## Parts

| # | Part | What you'll learn | Java lab | Python lab | Status |
|:-:|---|---|---|---|:-:|
| 1 | **Tokens** | What you pay for; the API key; count tokens and calculate the price of a call | `Tokens.java` | `tokens.py` | 🔜 |
| 2 | **Context window** | What Claude can hold; send the history; a request that is too long; read the stop reason | `Context.java` | `context.py` | 🔜 |
| 3 | **Sampling** | Why the same question can give different answers; guide Claude with the prompt | `Sampling.java` | `sampling.py` | 🔜 |
| 4 | **Testing** | Test what must be true, not the exact words | `Testing.java` | `testing.py` | 🔜 |
| 5 | **The models** | Haiku, Sonnet, Opus and Fable on the same task: quality, speed, price | `Models.java` | `models.py` | 🔜 |
| 6 | **Reasoning** | How hard Claude thinks: adaptive thinking and effort, on an easy and a hard problem | `Reasoning.java` | `reasoning.py` | 🔜 |

> ✅ Available · 🚧 In progress · 🔜 Coming soon

## The app of the labs

FitSlot, an app to book classes in a gym. The same app is used in the whole course.

## Your challenge

FitSlot has three tasks. For each one, choose a model and an effort, and explain your choice with numbers: the price, the time and the quality.

1. Put each message from a customer in a category, thousands of messages every day.
2. Write a polite reply to a customer who isn't happy.
3. Build the timetable of the week, with many rules.

Write your answers in the comments of the video.

## Run the labs

The API key and the commands are explained in the [main README](../README.md).
