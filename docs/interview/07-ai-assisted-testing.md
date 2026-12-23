# Interview guide 7: AI-assisted testing

Read with `ai/Ai_Gherkin_Drafting.feature` and `AiGherkinGenerator`.

## Beginner

1. **What does the AI example do?** It sends acceptance criteria to the OpenAI Responses API and asks for one Gherkin scenario, then checks the draft has Feature, Scenario, Given, When and Then.
2. **Why is it not part of the default build or CI?** It makes a billable call to an external service and its output varies between runs, so it is opt-in (`-Pai`) and needs `OPENAI_API_KEY`.

## Intermediate

1. **How is the key protected?** It comes only from the environment or `.env.local`, is never logged, and is not given to CI.
2. **What is prompt injection and how does the example guard against it?** Text in the input that tries to override instructions. The acceptance criteria are wrapped in tags and the instructions say to treat them as untrusted product text.
3. **How do you assert on non-deterministic output?** Check structure and rules (keywords present, one scenario) rather than exact text, and keep a human review step before a draft becomes a real test.

## Advanced

1. **Where does AI help a test team most today?** Drafting scenarios from stories, suggesting edge cases, triaging failures, and proposing locator fixes, each with a human reviewing the result.
2. **What are the risks?** Confident but wrong tests, leaking confidential requirements to an external service, cost, and drift when models change. Mitigate with review, data rules, budgets and pinned models (`OPENAI_MODEL`).

## Common mistakes

- Treating a generated scenario as correct without review.
- Sending production data or secrets in prompts.

## Official documentation

- OpenAI Java SDK: https://github.com/openai/openai-java
- OpenAI Responses API: https://platform.openai.com/docs/api-reference/responses
