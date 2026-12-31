# Claude for Developers

Code of the hands-on video course **Claude for Developers**, by **ADC with Mounir**: build with the Claude API, in **Java** and in **Python**.

- One folder per episode.
- Every lab exists in both languages: choose yours.
- The code is the same as in the videos, where every line is explained.

## Episodes

| # | Episode | Code |
|:-:|---|:-:|
| 1 | How LLMs Behave, Models & Reasoning | 🔜 |

✅ Available · 🔜 Coming soon

The next episodes will be added here, one by one.

## What you need

| | Java labs | Python labs |
|---|---|---|
| Language | Java 25 (LTS) | Python 3 |
| Tool | Maven | pip |
| Library | `anthropic-java` | `anthropic` |

And for both, an API key for Claude.

## 1. Create your API key

1. Go to the [Claude Console](https://platform.claude.com/) and create an account.
2. Create an API key, and copy it.

> The labs send real requests, with **your** key, and you pay for them. The labs use small models when they can, to keep the price low. You can see what you spend in the Console.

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

Each episode has a `java` folder and a `python` folder.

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

## Questions

Ask them in the comments of the videos, or [open an issue](https://github.com/adcwithmounir/Claude_for_Developers/issues).

## License

[MIT](LICENSE)

---

This is an independent course. It is not affiliated with Anthropic. Claude is a trademark of Anthropic.
