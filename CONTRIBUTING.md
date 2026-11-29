# Contributing

Thank you for helping improve SET09803 Coursework Group 23. Contributions
should support the project and be respectful, clear, and easy to review.

## Before you start

- Check existing issues and pull requests before starting work to avoid
  duplicating effort.
- For bugs, use the repository's **Bug report** issue template and include
  steps to reproduce the problem, expected and actual results, and relevant
  environment details.
- For substantial changes, open an issue first to discuss the proposed
  approach.

## Making a change

1. Create a branch from `develop` with a short, descriptive name.
2. Keep the change focused, and add or update tests when behaviour changes.
3. Run the test suite before opening a pull request:

   ```sh
   mvn -B verify
   ```

4. Do not include generated build output, credentials, or unrelated changes in
   your commit.

## Opening a pull request

- Open the pull request against `develop`.
- Describe what changed and why, link any related issue, and include test
  results.
- Add screenshots or sample output when the change affects reports or other
  visible output.
- Respond to review feedback and keep the pull request focused.

All contributors are expected to follow the repository's
[Code of Conduct](Code_of_Conduct.md).
