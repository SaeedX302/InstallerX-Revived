## Translations

English and Chinese Simplified are maintained by the developer. If you find inappropriate wording or missing translations, please open an issue or submit a pull request with details.

## Reporting bugs

Use [GitHub Issues](https://github.com/SaeedX302/Sidelo-Installer/issues) for reproducible bugs.

If the issue still exists, please reproduce it on the **latest preview or CI build** whenever possible. In preview and CI builds, you can export diagnostic logs from **Settings -> About**.

When you open an issue, include:

- Device brand and model.
- Android version and ROM version.
- Sidelo version and build channel.
- Selected authorizer: Shizuku, Dhizuku, Root, or None.
- Exact steps to reproduce the issue.
- The exported diagnostic log from the latest preview or CI build.

*(Note: Issues lacking necessary logs or clear reproduction steps may be closed.)*

## Suggesting features

Open an issue when the request is concrete enough to track.

## Code

Fork the Sidelo Installer repository, make your changes, and open a pull request.

Please note:

- Describe clearly what your changes do and the problem they solve.
- In the pull request description, specify the device(s) and Android version(s) on which the changes were tested.
- Follow the existing coding style and project conventions.
- Run `./gradlew spotlessCheck` before submitting. Use `./gradlew spotlessApply` to format changed Kotlin and Gradle Kotlin files.
- Make sure the project builds successfully before submitting the pull request. Build instructions are in [docs/README.md](docs/README.md#building).
- Format your code using Android Studio and optimize imports before committing.
