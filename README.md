# Claude for Developers

Code of the hands-on video course **Claude for Developers**, by **ADC with Mounir**: build with the Claude API, in **Java** and in **Python**.

- One folder per episode, and inside, one folder per part.
- The code labs exist in both languages: choose yours.
- The code is the same as in the videos, where every line is explained.

## Episodes

| # | Episode | What you'll learn | Code | Video |
|:-:|---|---|:-:|:-:|
| 1 | [**How LLMs Behave, Models & Reasoning**](./Episode_01_How_LLMs_Behave_Models_and_Reasoning) | Tokens, context window, sampling, testing, model choice, reasoning effort | ✅ | 🔜 |
| 2 | [**Prompting Modes & Technical Substrate: First API Call in Java and Python**](./Episode_02_Prompting_Modes_and_Technical_Substrate) | Zero-shot, one-shot and multi-shot prompts; examples or a larger model; the first API call, with REST and with the library; streaming, async calls, batches | ✅ | 🔜 |
| 3 | [**Prompting Craft & Extended Thinking**](./Episode_03_Prompting_Craft_and_Extended_Thinking) | Repair a prompt that fails, system prompt, tags, versions and tests, extended thinking, thinking blocks | ✅ | 🔜 |
| 4 | [**Tool Use and Schema Design**](./Episode_04_Tool_Use_and_Schema_Design) | Give tools to Claude, describe them well, return useful results and errors, ask for approval | ✅ | 🔜 |
| 5 | [**Structured Output, Grounding & Citations**](./Episode_05_Structured_Output_Grounding_and_Citations) | Answers in a strict format, answers based on your documents, cited sources, and "not found" when the answer isn't there | ✅ | 🔜 |
| 6 | [**Streaming Responses**](./Episode_06_Streaming_Responses) | Show the answer while Claude writes it, detect the end, handle a stream that is interrupted | ✅ | 🔜 |
| 7 | [**Context Engineering: Managing Long Conversations**](./Episode_07_Context_Engineering) | Measure the context window, clear old tool results, compaction and good summaries, go back or start again, a helper with its own window | ✅ | 🔜 |
| 8 | [**Agent Construction: Build Your First Agent**](./Episode_08_Agent_Construction) | Workflow or agent? The agent loop, a clear role, limits, a person who approves, and the tool runner | ✅ | 🔜 |
| 9 | [**Agent Memory**](./Episode_09_Agent_Memory) | Notes outside the conversation, notes written by Claude, the memory tool, a safe memory, and how to read a trace to find a bug | ✅ | 🔜 |
| 10 | [**Claude Agent SDK: Agents, Subagents & Hooks**](./Episode_10_Claude_Agent_SDK) | Define agents and subagents, and use hooks to control their actions | 🔜 | 🔜 |
| 11 | [**Multimodal and Batch Ingestion: Images, PDFs, Batches**](./Episode_11_Multimodal_and_Batch_Ingestion) | Send images and PDFs, use the Files API, process many requests in a batch | 🔜 | 🔜 |
| 12 | [**Permission Modes, Human Gates & Project Context**](./Episode_12_Permission_Modes_Human_Gates_and_Project_Context) | Claude Code: permissions, approvals, sessions, settings, project instructions | 🔜 | 🔜 |
| 13 | [**Packaging Workflows: Skills, Hooks, Plugins**](./Episode_13_Packaging_Workflows) | Claude Code: rules, skills, hooks, subagents, plugins | 🔜 | 🔜 |
| 14 | [**MCP Servers & Enterprise Integration**](./Episode_14_MCP_Servers_and_Enterprise_Integration) | Build an MCP server; choose between a tool, a skill and MCP | 🔜 | 🔜 |
| 15 | [**Evals & Judges**](./Episode_15_Evals_and_Judges) | Measure the quality of the answers: a reference dataset, and a judge you can trust | 🔜 | 🔜 |
| 16 | [**Testing, Tracing & Failure Handling**](./Episode_16_Testing_Tracing_and_Failure_Handling) | Test, follow a request, handle errors, retries and fallbacks | 🔜 | 🔜 |
| 17 | [**Cost & Orchestration**](./Episode_17_Cost_and_Orchestration) | Prompt caching, token budgets, several calls working together | 🔜 | 🔜 |
| 18 | [**Security & Trust Boundaries**](./Episode_18_Security_and_Trust_Boundaries) | Prompt injection, least privilege, protection of your credentials | 🔜 | 🔜 |
| 19 | [**Packaging for Reuse, Contributing Back & Lifecycle**](./Episode_19_Packaging_for_Reuse_Contributing_Back_and_Lifecycle) | Reuse and share your work, and keep versions of your prompts | 🔜 | 🔜 |
| 20 | [**Deployment, Versioning & Comparing Platforms**](./Episode_20_Deployment_Versioning_and_Comparing_Platforms) | Deploy, fix the version of a model, check a new model before you use it, compare the platforms | 🔜 | 🔜 |

> ✅ Available · 🔜 Coming soon

Open the folder of an episode to see its parts and its labs. The list can change a little: Claude and its tools move fast.

## What you need

| | Java labs | Python labs |
|---|---|---|
| Language | Java 25 (LTS) | Python 3 |
| Tool | Maven | pip |
| Library | `anthropic-java` | `anthropic` |

And for both, an API key for Claude. No key yet? Some labs run without one: see [Saved answers](#4-saved-answers).

## 1. Create your API key

1. Go to the [Claude Console](https://platform.claude.com/) and create an account.
2. Create an API key, and copy it.

> The labs send real requests, with **your** key, and you pay for them (except when a lab reads [saved answers](#4-saved-answers)). The labs use small models when they can, to keep the price low. You can see what you spend in the Console.

## 2. Give the key to the labs

The library reads the key from an environment variable. Its name must be exactly `ANTHROPIC_API_KEY`.

**Mac and Linux**

```bash
export ANTHROPIC_API_KEY="your-key"
```

**Windows (PowerShell)**

```powershell
$env:ANTHROPIC_API_KEY="your-key"
```

The variable exists only in this terminal: in a new terminal, write the command again.

**Never write your key in the code, and never push it to GitHub.**

## 3. Run a lab

Open the folder of an episode, then the folder of a part. A part with code labs has a `java` folder and a `python` folder, and its README gives the exact commands.

**Java** (in the `java` folder; replace `Tokens` with the class of the lab)

```bash
mvn -q compile exec:java -Dexec.mainClass=Tokens
```

In Windows PowerShell, put quotes around the option: `"-Dexec.mainClass=Tokens"`.

**Python** (in the `python` folder; replace `tokens.py` with the file of the lab)

```bash
pip install -r requirements.txt
python tokens.py
```

Your answers will not be the same as in the video: Claude can write a different text each time. The first episode explains why.

## 4. Saved answers

Some labs keep the answers of Claude in a file, for example `answers.json`. For these labs, the answers of the video are already in the repository.

- **Keep the file**, and the lab reads it: no request to the models, and nothing to pay.
- **Delete the file**, and the lab sends the requests to Claude, with your key. Then it saves your own answers in a new file.

Other labs always send their requests, and need your key. They come with a file `video_answers.txt`: the result of the video, only for reading.

The README of each part, section "The saved answers", says which case it is, and gives the names of the files.

## Questions

Ask them in the comments of the videos, or [open an issue](https://github.com/adcwithmounir/Claude_for_Developers/issues).

## License

[MIT](LICENSE)

---

This is an independent course. It is not affiliated with Anthropic. Claude is a trademark of Anthropic.
