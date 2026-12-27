<p align="center">
    <picture>
        <source media="(prefers-color-scheme: dark)" srcset="art/banner-dark.svg">
        <source media="(prefers-color-scheme: light)" srcset="art/banner-light.svg">
        <img src="art/banner-light.svg" alt="Vortex Spiral animated TV screensaver" width="800">
    </picture>
</p>

<p align="center">Flowing luminous spiral ribbons for Fire TV, Android TV, and Google TV.</p>

<p align="center"><strong><a href="https://github.com/jeremykenedy/fire-tv-toolkit#desktop-app">Install with Fire TV Toolkit</a></strong><br>Download Toolkit for macOS, Windows or Linux, connect your TV and open <a href="https://github.com/jeremykenedy/fire-tv-toolkit/blob/main/docs/DESKTOP.md#install-all-screensavers">Screensavers</a>.</p>

<p align="center">
    <a href="https://github.com/jeremykenedy/vortex-spiral/releases"><img src="https://img.shields.io/github/downloads/jeremykenedy/vortex-spiral/total" alt="GitHub release downloads"></a>
    <a href="https://github.com/jeremykenedy/vortex-spiral/releases"><img src="https://img.shields.io/github/v/release/jeremykenedy/vortex-spiral?label=latest%20release" alt="Latest release"></a>
    <a href="https://github.com/jeremykenedy/vortex-spiral/actions/workflows/ci.yml"><img src="https://github.com/jeremykenedy/vortex-spiral/actions/workflows/ci.yml/badge.svg" alt="Build, tests, and coverage"></a>
    <a href="https://github.com/jeremykenedy/vortex-spiral/actions/workflows/style.yml"><img src="https://github.com/jeremykenedy/vortex-spiral/actions/workflows/style.yml/badge.svg" alt="Code style"></a>
    <a href="https://github.com/jeremykenedy/vortex-spiral/actions/workflows/docs.yml"><img src="https://github.com/jeremykenedy/vortex-spiral/actions/workflows/docs.yml/badge.svg" alt="Documentation checks"></a>
    <a href="https://github.com/jeremykenedy/vortex-spiral/actions/workflows/security.yml"><img src="https://github.com/jeremykenedy/vortex-spiral/actions/workflows/security.yml/badge.svg" alt="Security checks"></a>
    <a href="LICENSE"><img src="https://img.shields.io/badge/License-Apache--2.0-blue.svg" alt="Apache-2.0 license"></a>
    <a href="https://github.com/jeremykenedy"><img src="https://img.shields.io/github/followers/jeremykenedy?label=Follow&style=social" alt="Follow Jeremy Kenedy on GitHub"></a>
    <a href="https://github.com/jeremykenedy/vortex-spiral" title="Open the repository and click Star"><img src="https://img.shields.io/badge/Star-this%20repo-yellow?logo=github&style=social" alt="Star this repo"></a>
    <a href="https://github.com/jeremykenedy/vortex-spiral/stargazers"><img src="https://img.shields.io/github/stars/jeremykenedy/vortex-spiral?style=social" alt="Star Vortex Spiral on GitHub"></a>
    <a href="https://github.com/sponsors/jeremykenedy"><img src="https://img.shields.io/badge/Sponsor-jeremykenedy-EA4AAA?logo=githubsponsors&logoColor=white" alt="Sponsor Jeremy Kenedy"></a>
</p>

<p align="center">Show some love by starring this repository on GitHub.</p>

## Table of contents

- [Privacy](#privacy)
- [Features](#features)
- [Requirements](#requirements)
- [Installation](#installation)
- [Configuration](#configuration)
- [Screenshots](#screenshots)
- [Building and testing](#building-and-testing)
- [Documentation](#documentation)
- [Release notes](#release-notes)
- [License](#license)

## Privacy

The app does not request network permission and contains no ads, analytics, telemetry, crash reporting, or tracking code. The tunnel and particles are rendered locally with OpenGL ES. The standalone installer contacts GitHub only after you start an install or update to fetch the current release APK and its checksum; it does not send device or usage data.

## Features

| Feature | What it does | Guide |
| --- | --- | --- |
| Tunnel travel | A shaded 3D surface with helical light and traveling dust. | [Preview](docs/SCREENSHOTS.md) |
| Materials | Iridescent, chrome, obsidian or luminous surfaces. | [Surface controls](docs/CONFIGURATION.md#camera-and-rendering-controls) |
| Shape and camera | Round, hexagonal or fluted tunnels with motion, lens and twist choices. | [Camera settings](docs/CONFIGURATION.md) |
| TV controls | Frame rate, haze, particle density and an optional moving clock. | [Configuration](docs/CONFIGURATION.md) |

## Requirements

- Android 6.0 (API 23) or later with OpenGL ES 2.0 support.
- A device with Android DreamService screensaver support.
- Android SDK platform 36 and build-tools 36.0.0 for source builds.

Device compatibility statements are limited to the checks in [verification](docs/VERIFICATION.md).

## Installation

Connect the TV with ADB, then run `python3 install.py --serial TV_IP:5555`. The installer downloads the latest signed release, checks its SHA-256, and installs or updates the app. Choose Vortex Spiral in the TV's screensaver settings. For manual install, local builds, removal, and troubleshooting, see [installation](docs/INSTALLATION.md).

## Configuration

Open Vortex Spiral from the TV launcher to change its settings. Options are saved locally and can be read or changed by an authorized host app through the versioned provider. See [configuration](docs/CONFIGURATION.md) for defaults and provider details.

## Screenshots

[![Vortex Spiral 1.1.0 running on Google TV API 34](art/screenshots/scene-1.1.0-api34.png)](docs/SCREENSHOTS.md)

[View the moving scene and settings](docs/SCREENSHOTS.md). These captures come from the running Android TV application.

## Building and testing

```bash
bash build.sh
bash test.sh
bash scripts/test-python-coverage.sh
bash scripts/test-coverage.sh
```

The build uses the Android SDK and JDK. It generates a local signing key on the first build; keep the key and password outside the repository for future signed updates. See [building](docs/BUILDING.md), [testing](docs/TESTING.md), and [architecture](docs/ARCHITECTURE.md).

## Documentation

- [Scene and settings gallery](docs/SCREENSHOTS.md)
- [Version 1.1.0](docs/releases/v1.1.0.md)

- [Installation, update, and removal](docs/INSTALLATION.md)
- [Configuration and settings provider](docs/CONFIGURATION.md)
- [Building from source](docs/BUILDING.md)
- [Architecture](docs/ARCHITECTURE.md)
- [Testing and coverage](docs/TESTING.md)
- [Device verification](docs/VERIFICATION.md)
- [CI](docs/CI.md)
- [Troubleshooting](docs/TROUBLESHOOTING.md)
- [Release process](docs/RELEASING.md)
- [Changelog](CHANGELOG.md)
- [Contribution guidelines](CONTRIBUTING.md)
- [Security policy](SECURITY.md)

## Release notes

- [Version 1.0.0](docs/releases/v1.0.0.md)

Show some love by starring this repository on GitHub: [Star Vortex Spiral](https://github.com/jeremykenedy/vortex-spiral/stargazers).

## License

Vortex Spiral is licensed under the [Apache License, Version 2.0](LICENSE). See [NOTICE](NOTICE) for project notices.
