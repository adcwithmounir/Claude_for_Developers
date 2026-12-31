import time

import anthropic

client = anthropic.Anthropic()
request = {
    "model": "claude-haiku-5-5",
    "max_tokens": 4000,
    "messages": [{
        "role": "user",
        "content": "Write a welcome message for the new members of a gym, "
        "in about 150 words. Plain text, short sentences.",
    }],
}


# Step 1: wait for the complete answer
def complete():
    start = time.time()
    answer = client.messages.create(**request)
    seconds = time.time() - start
    for block in answer.content:
        if block.type == "text":
            print(block.text)
    print(f"\ncomplete | first text: {seconds:.1f} s | end: {seconds:.1f} s\n")


# Step 2: read the answer piece by piece
def streaming():
    start = time.time()
    first = None
    with client.messages.stream(**request) as stream:
        for text in stream.text_stream:
            if first is None:
                first = time.time() - start
            print(text, end="", flush=True)
        answer = stream.get_final_message()
    seconds = time.time() - start
    print(f"\n\nstreaming | first text: {first:.1f} s | end: {seconds:.1f} s")

    # Step 3: the end of the stream
    print("stop reason:", answer.stop_reason)
    print("written:", answer.usage.output_tokens, "tokens")


complete()
streaming()
