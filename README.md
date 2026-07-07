# Test Automation Project (Web UI, API & Performance Testing)

This repository contains a comprehensive test automation suite developed as part of the i2i Academy program. The project covers Web UI automation, API testing, and performance/stress testing components within a unified Java-based framework.

## Project Structure

The project is structured into three main testing domains under the `testautomation` package:

* **Web UI Automation (`/selenium`)**: Contains Selenium WebDriver scripts automating e-commerce login functionalities, covering both valid and invalid login scenarios.
* **API Automation (`/api`)**: Implements REST Assured test cases executing HTTP GET and POST requests to validate endpoint responses, status codes, and payloads.
* **Performance Testing**: Includes Apache JMeter test plans designed to simulate concurrent user loads and evaluate server resilience.

## Technologies & Tools Used

* **Language**: Java
* **Build Tool**: Maven (or Gradle)
* **UI Automation**: Selenium WebDriver
* **API Testing**: REST Assured & JSON Parsing libraries
* **Performance Testing**: Apache JMeter & Nginx (Web Server)
* **Test Execution**: JUnit / TestNG

## Getting Started

### Prerequisites
* Java Development Kit (JDK 11 or higher)
* Apache Maven (or Gradle)
* Chrome / Firefox Browser (with matching WebDriver installed)
* Apache JMeter (for running `.jmx` performance scripts)

### Installation & Execution

1. Clone the repository:
   ```bash
   git clone [https://github.com/your-username/your-repo-name.git](https://github.com/your-username/your-repo-name.git)
