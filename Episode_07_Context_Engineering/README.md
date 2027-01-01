# Episode 7: Context Engineering: Managing Long Conversations

[← Episode 6](../Episode_06_Streaming_Responses) · [All the episodes](../README.md) · [Episode 8 →](../Episode_08_Agent_Construction)

**Code:** ✅ Available, all six parts, in Java and in Python · **Video:** 🔜 Coming soon

Claude remembers nothing between two requests, so your program sends the whole conversation again each time. A long conversation costs more and more, and Claude can forget a detail. What do we keep, and what do we remove? After each idea, we do a lab, first in Java, and then in Python.

## Parts

| # | Part | What you'll learn | Java lab | Python lab | Code | Video |
|:-:|---|---|---|---|:-:|:-:|
| 1 | [**Measure the window**](./Part_1_Measure_the_Window) | Count the tokens of a request before you send it, for free, and see why a test with a small tool result tells you nothing | [`Count.java`](./Part_1_Measure_the_Window/java/src/main/java/Count.java) | [`count.py`](./Part_1_Measure_the_Window/python/count.py) | ✅ | 🔜 |
| 2 | [**Clear the old results**](./Part_2_Clear_Old_Results) | Remove the old tool results from the history, with your own code or with the API (context editing, in beta in January 2027), and leave a mark in their place | [`Prune.java`](./Part_2_Clear_Old_Results/java/src/main/java/Prune.java) | [`prune.py`](./Part_2_Clear_Old_Results/python/prune.py) | ✅ | 🔜 |
| 3 | [**A summary in place of the history**](./Part_3_A_Summary) | Ask the API for a summary of a long conversation (compaction, in beta in January 2027), and continue with it | [`Compact.java`](./Part_3_A_Summary/java/src/main/java/Compact.java) | [`compact.py`](./Part_3_A_Summary/python/compact.py) | ✅ | 🔜 |
| 4 | [**What the summary must keep**](./Part_4_What_to_Keep) | Write your own instructions for the summary, and keep the last messages word for word | [`Summary.java`](./Part_4_What_to_Keep/java/src/main/java/Summary.java) | [`summary.py`](./Part_4_What_to_Keep/python/summary.py) | ✅ | 🔜 |
| 5 | [**Go back, or start again**](./Part_5_Go_Back_or_Start_Again) | Go back after a wrong way, and start a new conversation with a small note | [`Rewind.java`](./Part_5_Go_Back_or_Start_Again/java/src/main/java/Rewind.java) | [`rewind.py`](./Part_5_Go_Back_or_Start_Again/python/rewind.py) | ✅ | 🔜 |
| 6 | [**A helper with its own window**](./Part_6_A_Helper) | Give a big job to a helper (a subagent) with its own context window, and keep only its short report | [`Helper.java`](./Part_6_A_Helper/java/src/main/java/Helper.java) | [`helper.py`](./Part_6_A_Helper/python/helper.py) | ✅ | 🔜 |

> ✅ Available · 🔜 Coming soon

One folder per part, with a `java` folder and a `python` folder: each lab runs alone. In the video, we write all the labs in the same project.

## The app of the labs

FitSlot, an app to book classes in a gym. The same app is used in the whole course. All the people and the messages are invented.

## Challenge ideas

Here are three ideas to practise what you learned in this episode. Choose one, or do all three.

1. **Put a guard in your own chat.** Count the tokens before each request. When you pass your limit, ask for a summary, and go on. Then check that the conversation still works.
2. **Test your summary.** Write ten questions about a real conversation. Ask them with the complete history, and then with the summary. How many answers are still good?
3. **Build a helper for a big file.** Take the logs of an application, and ask the helper for the three most frequent errors. Measure the tokens of the two conversations.

Tell us your results in the comments of the video.

## Run the labs

Open the folder of a part: its README gives the commands. The API key is explained in the [main README](../README.md#1-create-your-api-key).

All the parts come with the answers of the video, so you can run them without asking Claude again. Delete the files of answers to get your own, with your API key.
