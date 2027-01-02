# Episode 6: Streaming Responses

[← Episode 5](../Episode_05_Structured_Output_Grounding_and_Citations) · [All the episodes](../README.md) · [Episode 7 →](../Episode_07_Context_Engineering)

**Code:** ✅ Available, all six parts, in Java and in Python · **Video:** 🔜 Coming soon

With streaming, your user reads the answer while Claude writes it. But the answer arrives in small pieces, and it can stop in the middle. How do you build the text, run a tool, and know that nothing is missing? After each idea, we do a lab, first in Java, and then in Python.

## Parts

| # | Part | What you'll learn | Java lab | Python lab | Code | Video |
|:-:|---|---|---|---|:-:|:-:|
| 1 | [**The events of a stream**](./Part_1_The_Events_of_a_Stream) | Save the events of a stream, put the pieces of text together, and read the stop reason and the number of tokens | [`Events.java`](./Part_1_The_Events_of_a_Stream/java/src/main/java/Events.java) | [`events.py`](./Part_1_The_Events_of_a_Stream/python/events.py) | ✅ | 🔜 |
| 2 | [**From pieces to sentences**](./Part_2_From_Pieces_to_Sentences) | Show the text while Claude writes it, and build complete sentences with a buffer, without losing the last one | [`Sentences.java`](./Part_2_From_Pieces_to_Sentences/java/src/main/java/Sentences.java) | [`sentences.py`](./Part_2_From_Pieces_to_Sentences/python/sentences.py) | ✅ | 🔜 |
| 3 | [**A tool call, piece by piece**](./Part_3_A_Tool_Call_Piece_by_Piece) | Receive the input of a tool in pieces, and run the tool only when the call is complete | [`Partial.java`](./Part_3_A_Tool_Call_Piece_by_Piece/java/src/main/java/Partial.java) | [`partial.py`](./Part_3_A_Tool_Call_Piece_by_Piece/python/partial.py) | ✅ | 🔜 |
| 4 | [**A stream that is cut**](./Part_4_A_Stream_That_Is_Cut) | Detect an answer that is not complete with `message_stop`, and ask again | [`Cut.java`](./Part_4_A_Stream_That_Is_Cut/java/src/main/java/Cut.java) | [`cut.py`](./Part_4_A_Stream_That_Is_Cut/python/cut.py) | ✅ | 🔜 |
| 5 | [**The Stop button**](./Part_5_The_Stop_Button) | Stop an answer when the user wants it, and keep the text in the history with a note | [`Stop.java`](./Part_5_The_Stop_Button/java/src/main/java/Stop.java) | [`stop.py`](./Part_5_The_Stop_Button/python/stop.py) | ✅ | 🔜 |
| 6 | [**Stream, or wait?**](./Part_6_Stream_or_Wait) | Measure the two ways, and choose between a normal request and streaming | [`Choose.java`](./Part_6_Stream_or_Wait/java/src/main/java/Choose.java) | [`choose.py`](./Part_6_Stream_or_Wait/python/choose.py) | ✅ | 🔜 |

> ✅ Available · 🔜 Coming soon

One folder per part, with a `java` folder and a `python` folder: each lab runs alone. In the video, we write all the labs in the same project.

## The app of the labs

FitSlot, an app to book classes in a gym. The same app is used in the whole course.

## Challenge ideas

Here are three ideas to practise what you learned in this episode. Choose one, or do all three.

1. **Show the answer in a web page.** Your server reads the stream, and sends each piece to the browser. Measure the time of the first word on the screen.
2. **Continue an answer that was cut.** Cut a long text in the middle, give it to Claude in a new message, and ask it to continue. Check that no word is missing, and that no word is there two times.
3. **Make our sentences better.** Our code only knows the period. Add the question mark, and test it with a price, like 9.50.

Tell us your results in the comments of the video.

## Run the labs

Open the folder of a part: its README gives the commands. The API key is explained in the [main README](../README.md#1-create-your-api-key).

All the parts come with the answers of the video, so you can run them without asking Claude again. Delete the files of answers to get your own, with your API key.
