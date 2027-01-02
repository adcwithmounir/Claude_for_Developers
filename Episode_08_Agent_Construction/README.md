# Episode 8: Agent Construction: Build Your First Agent

[← Episode 7](../Episode_07_Context_Engineering) · [All the episodes](../README.md) · [Episode 9 →](../Episode_09_Agent_Memory)

**Code:** ✅ Available, all six parts, in Java and in Python · **Video:** 🔜 Coming soon

In a workflow, your code chooses the steps. In an agent, you give a goal, and Claude chooses the next step, with the result of the step before. When do you need an agent? How do you build one, step by step, and how do you keep it under control? After each idea, we do a lab, first in Java, and then in Python.

## Parts

| # | Part | What you'll learn | Java lab | Python lab | Code | Video |
|:-:|---|---|---|---|:-:|:-:|
| 1 | [**Workflow or agent?**](./Part_1_Workflow_or_Agent) | Write a workflow, where your code chooses the steps, and see when it isn't enough and you need an agent | [`Flow.java`](./Part_1_Workflow_or_Agent/java/src/main/java/Flow.java) | [`flow.py`](./Part_1_Workflow_or_Agent/python/flow.py) | ✅ | 🔜 |
| 2 | [**A first agent**](./Part_2_A_First_Agent) | Build an agent with two tools and a loop: you give a goal, and Claude chooses the steps | [`Agent.java`](./Part_2_A_First_Agent/java/src/main/java/Agent.java) | [`agent.py`](./Part_2_A_First_Agent/python/agent.py) | ✅ | 🔜 |
| 3 | [**A clear role, and the right tools**](./Part_3_Role_and_Tools) | Write a role that says what the agent does and doesn't do, and give it the smallest list of tools | [`Scope.java`](./Part_3_Role_and_Tools/java/src/main/java/Scope.java) | [`scope.py`](./Part_3_Role_and_Tools/python/scope.py) | ✅ | 🔜 |
| 4 | [**An agent must stop**](./Part_4_Limits) | Put limits in your code: a number of turns, a budget of tokens, and the same call three times | [`Limits.java`](./Part_4_Limits/java/src/main/java/Limits.java) | [`limits.py`](./Part_4_Limits/python/limits.py) | ✅ | 🔜 |
| 5 | [**A person looks before the change**](./Part_5_A_Person_Looks) | Put a person between the change that Claude proposes and the change that your program writes | [`Checkpoint.java`](./Part_5_A_Person_Looks/java/src/main/java/Checkpoint.java) | [`checkpoint.py`](./Part_5_A_Person_Looks/python/checkpoint.py) | ✅ | 🔜 |
| 6 | [**The tool runner**](./Part_6_The_Tool_Runner) | Let the library run the loop (tool runner, in beta in January 2027), and check the stop reason at the end | [`Runner.java`](./Part_6_The_Tool_Runner/java/src/main/java/Runner.java) | [`runner.py`](./Part_6_The_Tool_Runner/python/runner.py) | ✅ | 🔜 |

> ✅ Available · 🔜 Coming soon

One folder per part, with a `java` folder and a `python` folder: each lab runs alone. In the video, we write all the labs in the same project.

## The app of the labs

FitSlot, an app to book classes in a gym. The same app is used in the whole course. All the people, the messages and the phone number are invented.

## Challenge ideas

Here are three ideas to practise what you learned in this episode. Choose one, or do all three.

1. **Give your agent a third tool.** For example, the sports that each customer likes. Then ask a harder question, and read the log. Does the agent use the new tool at the right time?
2. **Find the good limit.** Give the same goal five times, and write down the number of turns and tokens. Then choose your limits, and try a job that has no end.
3. **Put a real person in the loop.** Replace our manager with a question in the terminal: yes, or no with a reason. Say no two times, and look at what the agent does.

Tell us your results in the comments of the video.

## Run the labs

Open the folder of a part: its README gives the commands. The API key is explained in the [main README](../README.md#1-create-your-api-key).

All the parts come with the answers of the video, so you can run them without asking Claude again. Delete the files of answers to get your own, with your API key.
