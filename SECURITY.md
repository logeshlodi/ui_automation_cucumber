# Security policy

This is a learning repository, not a production service, but secrets and dependencies still matter.

## Reporting a problem

Please report a vulnerability privately through GitHub: open the repository's **Security** tab and choose **Report a vulnerability**. Do not open a public issue for it.

## What this repository does to stay safe

- No credentials are committed. OrangeHRM and OpenAI values come only from environment variables, CI secrets or an ignored `.env.local` (see `.env.example`).
- The CI workflow has read-only repository permissions and never receives the OpenAI key.
- Dependabot checks Maven dependencies, GitHub Actions and the Selenium Grid images every week.
- The AI drafting example treats acceptance criteria as untrusted text and never logs the key.

## Supported versions

Only the `main` branch is maintained.
