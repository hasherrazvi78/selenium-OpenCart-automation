# OpenCart Advanced Test Automation Framework

\<p align="center"\>
\<img src="[https://img.shields.io/badge/Language-Java-orange.svg](https://www.google.com/search?q=https://img.shields.io/badge/Language-Java-orange.svg)" alt="Language"\>
\<img src="[https://img.shields.io/badge/Framework-Selenium-green.svg](https://www.google.com/search?q=https://img.shields.io/badge/Framework-Selenium-green.svg)" alt="Framework"\>
\<img src="[https://img.shields.io/badge/Test%20Runner-TestNG-yellow.svg](https://www.google.com/search?q=https://img.shields.io/badge/Test%2520Runner-TestNG-yellow.svg)" alt="Test Runner"\>
\<img src="[https://img.shields.io/badge/Build-Maven-blue.svg](https://www.google.com/search?q=https://img.shields.io/badge/Build-Maven-blue.svg)" alt="Build Tool"\>
\<img src="[https://img.shields.io/badge/Reporting-Allure-red.svg](https://www.google.com/search?q=https://img.shields.io/badge/Reporting-Allure-red.svg)" alt="Reporting"\>
\</p\>

> A comprehensive, end-to-end test automation framework built to test the [OpenCart demo e-commerce website](https://naveenautomationlabs.com/opencart/). It is designed using industry-standard practices and tools to be robust, maintainable, and scalable.

This framework is built with **Java**, **Selenium**, **TestNG**, and **Maven**. It follows the **Page Object Model (POM)** design pattern and includes advanced features like professional Allure reporting, parallel execution, automatic screenshots on failure, and dynamic test data generation using Generative AI.

-----

## ✨ Key Features

  * **Page Object Model (POM):** For clean separation of test logic from UI locators, making the framework highly maintainable and reusable.
  * **Professional Allure Reporting:** Generates beautiful, interactive HTML reports with detailed test steps, execution metrics, and environment details.
  * **Automatic Screenshots on Failure:** Automatically captures a screenshot at the exact moment a test fails for rapid debugging and analysis.
  * **Cross-Browser & Parallel Testing:** Pre-configured to run tests on multiple browsers (like Chrome and Firefox) simultaneously, significantly reducing execution time.
  * **Dynamic Test Data with GenAI:** Integrates with a Generative AI API to create unique test data on the fly, enabling robust negative testing scenarios.
  * **Secure Credential Management:** Uses a `.gitignore` and template file system to ensure personal secrets (like API keys and passwords) are never committed to version control.

-----

## 🛠️ Tech Stack

| Technology                | Purpose                          |
| ------------------------- | -------------------------------- |
| ☕ **Java 17** | Core Programming Language        |
| 🌐 **Selenium WebDriver** | Browser Automation               |
| 🚀 **TestNG** | Test Runner & Orchestration      |
| 📦 **Maven** | Build & Dependency Management    |
| 📊 **Allure** | Professional Reporting           |
| 🤖 **Generative AI (API)** | Dynamic Test Data Generation     |

-----

## 🚀 Getting Started

Follow these instructions to get the project set up and running on your local machine.

### Prerequisites

  * Java JDK 17 or newer
  * Apache Maven
  * Git

### ‼️ Important: Security & Configuration

This project requires personal credentials (a test account login and a GenAI API key) to run. For security, these secrets **must not** be committed to GitHub. This repository uses a `.gitignore` file to protect your personal configuration.

To set up your local environment:

1.  **Clone the repository:**

    ```sh
    git clone https://github.com/your-username/your-repository-name.git
    cd your-repository-name
    ```

2.  **Create your personal configuration file:**

      * Navigate to the `src/test/resources/` directory.
      * You will find a file named `config.properties.template`.
      * **Duplicate this file and rename the copy to `config.properties`**.

3.  **Add your secrets to `config.properties`:**

      * Open your new `config.properties` file.
      * Replace the placeholder values (e.g., `your-email@example.com`, `sk-xxxxxxxx...`) with your own real credentials.
      * The `config.properties` file is already ignored by Git, so your secrets are safe on your local machine.

-----

## 🏃‍♀️ Running the Tests

You can run the entire test suite from the command line using Maven.

```sh
# Clean the project and run all tests defined in testng.xml
mvn clean test
```

-----

## 📊 Viewing the Allure Report

After the test run is complete, generate and view the interactive Allure report.

1.  **Generate the report data (if you haven't already run the tests):**
    ```sh
    mvn clean test
    ```
2.  **Serve the report using the Maven plugin:**
    ```sh
    mvn allure:serve
    ```

This will generate the report and open it in your default web browser.
