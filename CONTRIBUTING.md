# Contributing

Thanks for helping improve this learning lab. The aim is examples that a beginner can read top to bottom and an interviewer would recognise as current practice.

## Ground rules

1. **Keep the learning order.** Features live in numbered folders that follow [the learning roadmap](docs/LEARNING_ROADMAP.md). Put a new lesson in the folder for its topic.
2. **Prefer the practice site.** Browser lessons run against `src/test/resources/practice-site/`, so they work offline and in CI. Use live sites only in `24_live_orangehrm` with the `@ui` tag.
3. **Assert, don't log.** Every `Then` step must fail when the result is wrong.
4. **No secrets.** Read credentials from the environment through `LocalEnvironment`. Never commit `.env.local`.
5. **Explain the why.** A short comment on the class says what the lesson teaches and when not to use the technique.

## Before opening a pull request

```bash
mvn --batch-mode verify            # offline checks
mvn --batch-mode verify -Plab      # browser lessons (needs Chrome, Edge or Firefox)
```

Fill in the pull request template, including which commands you ran. CI runs the lessons in Chrome, Firefox, Edge and on a Selenium Grid.

## Adding a lesson

1. Add a page under `src/test/resources/practice-site/` and link it from `index.html`.
2. Add a page object under `src/main/java/com/page_objects/practice/` that extends `BasePage`.
3. Add step definitions under `src/test/java/com/steps/` that take `TestContext` in their constructor.
4. Add a feature under the right numbered folder, tagged `@lab` plus a topic tag.
5. Add interview questions for the topic under `docs/interview/`.
