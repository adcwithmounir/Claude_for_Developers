# Episode 3: Prompting Craft & Extended Thinking

[← Episode 2](../Episode_02_Prompting_Modes_and_Technical_Substrate) · [All the episodes](../README.md) · [Episode 4 →](../Episode_04_Tool_Use_and_Schema_Design)

**Code:** ✅ Available, all six parts, in Java and in Python · **Video:** 🔜 Coming soon

Your prompt works on the first test, and then it fails on real messages. How do you repair it, how do you keep it good, and when does Claude need to think? After each idea, we do a lab, first in Java, and then in Python.

## Parts

| # | Part | What you'll learn | Java lab | Python lab | Code | Video |
|:-:|---|---|---|---|:-:|:-:|
| 1 | [**Find what is missing in the prompt**](./Part_1_Find_the_Missing_Part) | Find what is missing when a prompt fails, and get an exact format with an output constraint | [`Shape.java`](./Part_1_Find_the_Missing_Part/java/src/main/java/Shape.java) | [`shape.py`](./Part_1_Find_the_Missing_Part/python/shape.py) | ✅ | 🔜 |
| 2 | [**The system prompt**](./Part_2_The_System_Prompt) | Write a system prompt like a contract, with a role, a scope, a format and limits, and check that it holds for the whole conversation | [`Contract.java`](./Part_2_The_System_Prompt/java/src/main/java/Contract.java) | [`contract.py`](./Part_2_The_System_Prompt/python/contract.py) | ✅ | 🔜 |
| 3 | [**Tags**](./Part_3_Tags) | Separate the instructions from the data, and ask for an answer in tags that your program can cut | [`Tags.java`](./Part_3_Tags/java/src/main/java/Tags.java) | [`tags.py`](./Part_3_Tags/python/tags.py) | ✅ | 🔜 |
| 4 | [**Versions and tests**](./Part_4_Versions_and_Tests) | Give a prompt its tests and its versions, and find a regression before production | [`Versions.java`](./Part_4_Versions_and_Tests/java/src/main/java/Versions.java) | [`versions.py`](./Part_4_Versions_and_Tests/python/versions.py) | ✅ | 🔜 |
| 5 | [**Extended thinking**](./Part_5_Extended_Thinking) | Know what changed in the settings, and measure when thinking is useful and what it costs | [`Thinking.java`](./Part_5_Extended_Thinking/java/src/main/java/Thinking.java) | [`thinking.py`](./Part_5_Extended_Thinking/python/thinking.py) | ✅ | 🔜 |
| 6 | [**The thinking blocks**](./Part_6_Thinking_Blocks) | Read the blocks of an answer, and send the thinking back in the next request, without any change | [`Blocks.java`](./Part_6_Thinking_Blocks/java/src/main/java/Blocks.java) | [`blocks.py`](./Part_6_Thinking_Blocks/python/blocks.py) | ✅ | 🔜 |

> ✅ Available · 🔜 Coming soon

One folder per part, with a `java` folder and a `python` folder: each lab runs alone. In the video, we write all the labs in the same project.

## The app of the labs

FitSlot, an app to book classes in a gym. The same app is used in the whole course.

## Challenge ideas

Here are three ideas to practise what you learned in this episode. Choose one, or do all three.

1. **Repair one of your own prompts.** Find three messages that fail. For each one, write what is missing, then add only this part, and run the test again.
2. **Write version three of our prompt.** Add one example for the message about Tom, run all the tests five times, and check that nothing else is broken.
3. **Compare the thinking on a calculation from your work.** Ask the same question five times with thinking off, then five times with thinking on, and compare the good answers and the tokens.

Tell us your results in the comments of the video.

## Run the labs

Open the folder of a part: its README gives the commands. The API key is explained in the [main README](../README.md#1-create-your-api-key).

All the parts come with the answers of the video, so you can run them without asking Claude again. Delete the files of answers to get your own, with your API key.
