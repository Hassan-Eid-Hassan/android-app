# Android App — DevOps CI/CD Learning Project

> A simple Android app for engineers starting their DevOps journey.  
> **Your task:** Build a CI/CD pipeline to build, test, and deploy this app.

---

## What is this?

This is a minimal Android application with **no CI/CD configured**.  
It's intentionally left as a clean codebase so you can:

1. **Clone** the repository
2. **Build** the app locally
3. **Create** a CI/CD pipeline from scratch
4. **Deploy** the built APK

This is a hands-on exercise — the value comes from building the pipeline yourself.

---

## The App

A simple "Hello World" Android app built with:

- **Language:** Java
- **Min SDK:** 21 (Android 5.0)
- **Target SDK:** 34 (Android 14)
- **Build system:** Gradle (AGP 8.2)

It displays a welcome message on the main screen. Nothing fancy — just enough to practice your pipeline.

---

## Your Challenge

### Step 1 — Build Locally

```bash
git clone https://github.com/<your-username>/andorid.git
cd andorid
./gradlew assembleDebug
```

Verify the APK is generated at:
```
app/build/outputs/apk/debug/DevOpsDemo-debug-1.0.0.apk
```

### Step 2 — Choose a CI/CD Tool

Pick **one** (or try all three) and build a pipeline:

| Tool | Difficulty | Best For |
|---|---|---|
| **GitHub Actions** | Beginner | Quick setup, no server needed |
| **Jenkins** | Intermediate | Full control, self-hosted |
| **GitLab CI** | Beginner | Simple YAML config |

### Step 3 — Build Your Pipeline

At minimum, your pipeline should:

1. **Checkout** the code
2. **Set up** JDK 17
3. **Cache** Gradle dependencies
4. **Run lint** (`./gradlew lint`)
5. **Run unit tests** (`./gradlew test`)
6. **Build** the release APK (`./gradlew assembleRelease`)
7. **Archive** the APK as a build artifact

### Step 4 — Go Further (Optional)

Once the basics work, try adding:

- [ ] Instrumented tests with Espresso
- [ ] Code coverage reporting
- [ ] APK signing with a release keystore
- [ ] Deploy to Firebase App Distribution
- [ ] Deploy to Google Play Console
- [ ] Docker-based pipeline runner
- [ ] Multi-branch support
- [ ] Slack/email notifications on failure

---

## Project Structure

```
andorid/
├── app/
│   ├── build.gradle
│   ├── proguard-rules.pro
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           ├── java/com/example/devopsdemo/
│           │   └── MainActivity.java
│           └── res/
│               ├── layout/activity_main.xml
│               └── values/strings.xml
├── build.gradle
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
├── gradle.properties
├── gradlew
├── gradlew.bat
├── settings.gradle
├── .gitignore
└── LICENSE
```

---

## Getting Started

### Prerequisites

- **Git** — version control
- **JDK 17** — Java Development Kit
- **Android Studio** (optional) — for local builds and emulator

### Quick Start

```bash
# 1. Clone
git clone https://github.com/<your-username>/andorid.git
cd andorid

# 2. Build debug APK
./gradlew assembleDebug

# 3. Build release APK
./gradlew assembleRelease

# 4. Run unit tests
./gradlew test

# 5. Run lint
./gradlew lint
```

---

## Pipeline Examples (After You Build Yours)

Once you've created your own pipeline, check out these community examples:

- [GitHub Actions sample](https://docs.github.com/en/actions/automating-builds-and-tests/building-and-testing-android)
- [Jenkins Android Pipeline](https://www.jenkins.io/doc/pipeline/examples/#android-app)
- [GitLab CI Android](https://docs.gitlab.com/ee/ci/examples/android/)

---

## License

MIT License — see [LICENSE](LICENSE) for details.
