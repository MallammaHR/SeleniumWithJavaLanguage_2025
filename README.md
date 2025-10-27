# Selenium Automation Framework (Java)

A Selenium-based automation testing framework using Java, TestNG & Maven.  
Built with Page Object Model (POM) for maintainability, supports cross-browser execution and data-driven tests.

## Features
- Selenium WebDriver + Java + TestNG
- Page Object Model (POM) design pattern
- Maven for build & dependency management
- Cross-browser support (Chrome, Edge, Firefox)
- Data-driven testing using properties/Excel files
- HTML reporting (ExtentReports / Allure)
- CI/CD ready (GitHub Actions / Jenkins)

## Tech Stack
| Item            | Technology               |
|-----------------|-------------------------|
| Language        | Java                     |
| Automation Tool | Selenium WebDriver       |
| Test Framework  | TestNG                   |
| Build Tool      | Maven                    |
| Reporting       | ExtentReports / Allure   |
| Version Control | Git & GitHub             |
| CI/CD           | GitHub Actions / Jenkins |

## Project Structure
SeleniumWithJavaLanguage_2025/
├── src/test/java/ # test scripts & base classes
├── src/main/java/ # utilities, config readers
├── testdata/ # test data files
├── config.properties # env & URL configuration
├── pom.xml # Maven build file
└── README.md # this file



## Quick Setup
1. Clone the repo: `git clone https://github.com/MallammaHR/SeleniumWithJavaLanguage_2025.git`
2. Install dependencies: `mvn clean install`
3. Run tests: `mvn test`
4. View report (if using Allure): `allure serve target/allure-results`

## Author
**Mallamma H R**  

