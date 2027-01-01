# Episode 5: Structured Output, Grounding & Citations

[← Episode 4](../Episode_04_Tool_Use_and_Schema_Design) · [All the episodes](../README.md) · [Episode 6 →](../Episode_06_Streaming_Responses)

**Code:** ✅ Available, all six parts, in Java and in Python · **Video:** 🔜 Coming soon

Your program needs data, not a nice text. And your customers need the truth, not a guess. How do you get answers that your code can trust? After each idea, we do a lab, first in Java, and then in Python.

## Parts

| # | Part | What you'll learn | Java lab | Python lab | Code | Video |
|:-:|---|---|---|---|:-:|:-:|
| 1 | [**A schema for the answer**](./Part_1_A_Schema_for_the_Answer) | Write a schema with fields, types, a closed list and a value that can be missing, so the answer always has the same form | [`Schema.java`](./Part_1_A_Schema_for_the_Answer/java/src/main/java/Schema.java) | [`schema.py`](./Part_1_A_Schema_for_the_Answer/python/schema.py) | ✅ | 🔜 |
| 2 | [**From text to objects**](./Part_2_From_Text_to_Objects) | Let the library write the schema from your own classes, and receive an object | [`Typed.java`](./Part_2_From_Text_to_Objects/java/src/main/java/Typed.java) | [`typed.py`](./Part_2_From_Text_to_Objects/python/typed.py) | ✅ | 🔜 |
| 3 | [**Three checks before you use a value**](./Part_3_Three_Checks) | Check that the answer is complete, that it is the JSON you asked for, and that it respects your own rules | [`Checks.java`](./Part_3_Three_Checks/java/src/main/java/Checks.java) | [`checks.py`](./Part_3_Three_Checks/python/checks.py) | ✅ | 🔜 |
| 4 | [**Answers from your documents**](./Part_4_Answers_from_Your_Documents) | Make Claude answer only with your documents, give it the right to say "not found", and check a quote with your code | [`Ground.java`](./Part_4_Answers_from_Your_Documents/java/src/main/java/Ground.java) | [`ground.py`](./Part_4_Answers_from_Your_Documents/python/ground.py) | ✅ | 🔜 |
| 5 | [**Show the sources**](./Part_5_Show_the_Sources) | Use the citations of the API to show where each part of the answer comes from | [`Sources.java`](./Part_5_Show_the_Sources/java/src/main/java/Sources.java) | [`sources.py`](./Part_5_Show_the_Sources/python/sources.py) | ✅ | 🔜 |
| 6 | [**All the pages, or a search**](./Part_6_All_the_Pages_or_a_Search) | Choose between all the documents and a search (retrieval, or RAG), and see what happens when the search chooses the wrong pages | [`Search.java`](./Part_6_All_the_Pages_or_a_Search/java/src/main/java/Search.java) | [`search.py`](./Part_6_All_the_Pages_or_a_Search/python/search.py) | ✅ | 🔜 |

> ✅ Available · 🔜 Coming soon

One folder per part, with a `java` folder and a `python` folder: each lab runs alone. In the video, we write all the labs in the same project.

## The app of the labs

FitSlot, an app to book classes in a gym. The same app is used in the whole course.

## Challenge ideas

Here are three ideas to practise what you learned in this episode. Choose one, or do all three.

1. **Write a schema for a real email or invoice from your work.** Choose the fields, test it with ten documents, and check what happens when a value is missing.
2. **Test the limits of your assistant.** Write five questions that have no answer in the help pages, and count how many times it says "not found".
3. **Make our search better.** Add a list of words that mean the same thing (buggy, pushchair), and check that the good page is in the result.

Tell us your results in the comments of the video.

## Run the labs

Open the folder of a part: its README gives the commands. The API key is explained in the [main README](../README.md#1-create-your-api-key).

All the parts come with the answers of the video, so you can run them without asking Claude again. Delete the files of answers to get your own, with your API key.
