# CodeAlpha DevOps Internship — Task 3: Java & Gradle CI/CD Application

![Java Gradle CI](https://github.com/suryanarayanan2207-spec/CodeAlpha_JavaGradleApp/actions/workflows/ci.yml/badge.svg)

A portable Java 17 application built with the **Gradle Wrapper**, tested with **JUnit 5**, and integrated with a **GitHub Actions** Continuous Integration (CI) pipeline that automatically builds and tests every push on an Ubuntu Linux runner.

---

## Tech Stack
* **Language:** Java 17 (JDK)
* **Build Tool:** Gradle 8.10.2 (with cross-platform Gradle Wrapper `gradlew` / `gradlew.bat`)
* **Testing Framework:** JUnit 5 (JUnit Jupiter)
* **CI/CD Pipeline:** GitHub Actions (`ubuntu-latest`)

---

## Project Structure
```text
CodeAlpha_JavaGradleApp/
├── .github/
│   └── workflows/
│       └── ci.yml                 # Automated GitHub Actions CI workflow
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
├── src/
│   ├── main/
│   │   └── java/com/codealpha/
│   │       └── App.java           # Main Java application
│   └── test/
│       └── java/com/codealpha/
│           └── AppTest.java       # Automated JUnit 5 unit tests
├── .gitignore
├── build.gradle                   # Gradle build & test configuration
├── gradlew                        # Linux/macOS Gradle Wrapper script
├── gradlew.bat                    # Windows Gradle Wrapper script
├── settings.gradle                # Gradle project settings
└── README.md
