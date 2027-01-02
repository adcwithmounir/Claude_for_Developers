# Episode 9: Agent Memory

[← Episode 8](../Episode_08_Agent_Construction) · [All the episodes](../README.md) · [Episode 10 →](../Episode_10_Claude_Agent_SDK)

**Code:** ✅ Available, all six parts, in Java and in Python · **Video:** 🔜 Coming soon

A new conversation knows nothing about the old ones. So how does an agent remember a customer? What must it write, what must it forget, and how do you protect these notes? And when an agent gives bad answers, where is the bug? After each idea, we do a lab, first in Java, and then in Python.

## Parts

| # | Part | What you'll learn | Java lab | Python lab | Code | Video |
|:-:|---|---|---|---|:-:|:-:|
| 1 | [**No memory**](./Part_1_No_Memory) | See what a new conversation knows, and measure what it costs to send the whole history again | [`Forget.java`](./Part_1_No_Memory/java/src/main/java/Forget.java) | [`forget.py`](./Part_1_No_Memory/python/forget.py) | ✅ | 🔜 |
| 2 | [**Notes outside the conversation**](./Part_2_Notes_Outside) | Save facts in one file for each customer, and load only the notes you need | [`Store.java`](./Part_2_Notes_Outside/java/src/main/java/Store.java) | [`store.py`](./Part_2_Notes_Outside/python/store.py) | ✅ | 🔜 |
| 3 | [**Claude writes the notes**](./Part_3_Claude_Writes_the_Notes) | Ask Claude to write the notes of a visit, and to replace an old fact with the new one | [`Learn.java`](./Part_3_Claude_Writes_the_Notes/java/src/main/java/Learn.java) | [`learn.py`](./Part_3_Claude_Writes_the_Notes/python/learn.py) | ✅ | 🔜 |
| 4 | [**The memory tool**](./Part_4_The_Memory_Tool) | Give Claude the memory tool: Claude asks to read and write its notes, and your code does the work | [`Memory.java`](./Part_4_The_Memory_Tool/java/src/main/java/Memory.java) | [`memory.py`](./Part_4_The_Memory_Tool/python/memory.py) | ✅ | 🔜 |
| 5 | [**A safe memory**](./Part_5_A_Safe_Memory) | Check every path, refuse secrets and long notes, and delete the old notes | [`Safe.java`](./Part_5_A_Safe_Memory/java/src/main/java/Safe.java) | [`safe.py`](./Part_5_A_Safe_Memory/python/safe.py) | ✅ | 🔜 |
| 6 | [**Find the bug**](./Part_6_Find_the_Bug) | Read the trace of an agent, and find four problems in four different places: the tool, the stream, the context and the memory | [`Debug.java`](./Part_6_Find_the_Bug/java/src/main/java/Debug.java) | [`debug.py`](./Part_6_Find_the_Bug/python/debug.py) | ✅ | 🔜 |

> ✅ Available · 🔜 Coming soon

One folder per part, with a `java` folder and a `python` folder: each lab runs alone. In the video, we write all the labs in the same project.

## The app of the labs

FitSlot, an app to book classes in a gym. The same app is used in the whole course. All the people and the messages are invented.

## Challenge ideas

Here are three ideas to practise what you learned in this episode. Choose one, or do all three.

1. **Finish the memory tool.** Add the three other commands, `insert`, `delete` and `rename`, and put the checks of part 5 in it. Then try to read the file of another customer.
2. **Test the memory.** Write a story with five visits, where two facts change. Then ask ten questions in a new conversation. How many answers use an old fact?
3. **Write a trace for your own agent.** For each turn, save the stop reason, the tokens and the tools. Then break something, give your trace to a friend, and ask them to find it.

Tell us your results in the comments of the video.

## Run the labs

Open the folder of a part: its README gives the commands. The API key is explained in the [main README](../README.md#1-create-your-api-key).

Parts 1, 2, 3, 4 and 6 come with the answers of the video, so you can run them without asking Claude again. Delete the files of answers to get your own, with your API key. Part 5 doesn't call Claude.
