import json
import os
import urllib.request

import anthropic

# Step 1: REST, without the library of Anthropic
body = {
    "model": "claude-haiku-5-5",
    "max_tokens": 1000,
    "messages": [{"role": "user", "content": "Say hello to Sara, in five words."}],
}
request = urllib.request.Request(
    "https://api.anthropic.com/v1/messages",
    data=json.dumps(body).encode(),
    headers={
        "Authorization": "Bearer " + os.environ["ANTHROPIC_API_KEY"],
        "anthropic-version": "2026-10-21",
        "content-type": "application/json",
    },
)
with urllib.request.urlopen(request) as response:
    print("status:", response.status)
    print(json.dumps(json.load(response), indent=2))

# Step 2: the same request, with the library
client = anthropic.Anthropic()
answer = client.messages.create(**body)
for block in answer.content:
    if block.type == "text":
        print("library:", block.text)

# Step 3: a wrong key
wrong = anthropic.Anthropic(api_key="wrong-key")
try:
    wrong.messages.create(**body)
except anthropic.AuthenticationError as error:
    print("error", error.status_code, "- check your API key")
