# Episode 4: Tool Use and Schema Design

[← Episode 3](../Episode_03_Prompting_Craft_and_Extended_Thinking) · [All the episodes](../README.md) · [Episode 5 →](../Episode_05_Structured_Output_Grounding_and_Citations)

**Code:** ✅ Available, all six parts, in Java and in Python · **Video:** 🔜 Coming soon

Claude doesn't know your database. How do you give it a tool, how do you get clean data, and how do you keep control before an action that can't be undone? After each idea, we do a lab, first in Java, and then in Python.

## Parts

| # | Part | What you'll learn | Java lab | Python lab | Code | Video |
|:-:|---|---|---|---|:-:|:-:|
| 1 | [**The tool loop**](./Part_1_The_Tool_Loop) | Write the tool loop by hand: the tool call of Claude, the result of your code, and the identifier between them | [`Loop.java`](./Part_1_The_Tool_Loop/java/src/main/java/Loop.java) | [`loop.py`](./Part_1_The_Tool_Loop/python/loop.py) | ✅ | 🔜 |
| 2 | [**Good descriptions**](./Part_2_Good_Descriptions) | Describe a tool so that Claude chooses the right one: what it does, when to use it, when not, and what it doesn't know | [`Choice.java`](./Part_2_Good_Descriptions/java/src/main/java/Choice.java) | [`choice.py`](./Part_2_Good_Descriptions/python/choice.py) | ✅ | 🔜 |
| 3 | [**The schema**](./Part_3_The_Schema) | Design a schema that gives clean data: closed lists, exact types, `strict`, required or optional fields | [`Schema.java`](./Part_3_The_Schema/java/src/main/java/Schema.java) | [`schema.py`](./Part_3_The_Schema/python/schema.py) | ✅ | 🔜 |
| 4 | [**Results and errors**](./Part_4_Results_and_Errors) | Return only what is useful, and write errors that let Claude correct its call alone | [`Results.java`](./Part_4_Results_and_Errors/java/src/main/java/Results.java) | [`results.py`](./Part_4_Results_and_Errors/python/results.py) | ✅ | 🔜 |
| 5 | [**Several tools**](./Part_5_Several_Tools) | Run several calls together, stop the parallel calls, and see the order when one call needs the result of another | [`Several.java`](./Part_5_Several_Tools/java/src/main/java/Several.java) | [`several.py`](./Part_5_Several_Tools/python/several.py) | ✅ | 🔜 |
| 6 | [**Human approval**](./Part_6_Human_Approval) | Put a check in your code before a final action: a person for the big amounts, a rule for the small ones | [`Approval.java`](./Part_6_Human_Approval/java/src/main/java/Approval.java) | [`approval.py`](./Part_6_Human_Approval/python/approval.py) | ✅ | 🔜 |

> ✅ Available · 🔜 Coming soon

One folder per part, with a `java` folder and a `python` folder: each lab runs alone. In the video, we write all the labs in the same project.

## The app of the labs

FitSlot, an app to book classes in a gym. The same app is used in the whole course.

## Challenge ideas

Here are three ideas to practise what you learned in this episode. Choose one, or do all three.

1. **Test the descriptions of your own tools.** Write ten real questions, with the tool that you expect. Count the good choices, then improve only the descriptions, and count again.
2. **Add a third tool to lab 5, to cancel a booking.** Then ask: cancel my yoga class, and book dance. Look at the order of the calls, and at the number of requests.
3. **Change the person of lab 6.** The person can also say: yes, but only 51 euros. Send this answer to Claude, and check that it refunds the right amount.

Tell us your results in the comments of the video.

## Run the labs

Open the folder of a part: its README gives the commands. The API key is explained in the [main README](../README.md#1-create-your-api-key).

All the parts come with the answers of the video, so you can run them without asking Claude again. Delete the files of answers to get your own, with your API key.
