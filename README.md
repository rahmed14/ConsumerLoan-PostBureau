# `Consumerloan-Postbureau`

## Tech Stack
•	Java 8
•	Spring Boot
•	Spring Web
•	Maven
•	REST APIs
•	Docker
•	AWS EC2
•	JUnit
•	GitLab CI/CD

## Features
•	Mock post-bureau API
•	Generate bureau response attributes
•	Simulate credit score and risk indicators
•	Return post-bureau decision result
•	Lightweight microservice design
•	Docker-ready deployment
•	JUnit-ready testing setup

## API Endpoints
Mock Bureau Check
POST /mock-bureau/check

(Adjust endpoint if your actual controller mapping differs.)

## How to Run Locally
1. Clone the repository
git clone <your-github-link>
cd Consumerloan-Postbureau
2. Update application.properties

Example:

server.port=9093
server.servlet.context-path=/mock-bureau
spring.application.name=ConsumerLoan-PostBureau
3. Build the project
mvn clean install
4. Run the application
mvn spring-boot:run

Or run from your IDE.

## 5. Test in Postman
POST http://localhost:9093/mock-bureau/check

Example Use Cases
•	Simulate credit bureau decision stage
•	Integrate with main loan decision engine
•	Demonstrate microservice communication
•	Showcase risk / lending workflow architecture

Future Enhancements
•	Add richer bureau response fields
•	Add XML/JSON payload mapping
•	Add decision reason codes
•	Add unit tests and mock integrations
•	Add Docker Compose integration

---


## `README.md`
```md
# ConsumerLoan Post-Bureau Service

## Overview
ConsumerLoan Post-Bureau Service is a mock microservice that simulates a credit bureau / post-bureau decision stage in a consumer lending system.

This service is responsible for generating mock bureau-related outputs such as:
- credit score
- bankruptcy flag
- delinquency indicators
- debt-to-income related attributes
- post-bureau decision status

It is designed to integrate with the main ConsumerLoans backend service.

---

## What It Does

This service simulates how a lender would evaluate an application after retrieving credit bureau information.

It accepts application/applicant-related inputs and returns mock bureau decision signals such as:
- credit score
- derogatory indicators
- bureau decision status

This project is meant to represent a simplified version of a post-bureau risk assessment service.

---

## Architecture Diagram

```text
ConsumerLoans Main Service
        |
        v
Post-Bureau Service
        |
        v
Mock Bureau Decision Response
Internal Flow
Request Received
        |
        v
Generate Mock Bureau Data
        |
        v
Apply Simple Post-Bureau Rules
        |
        v
Return Bureau Response




<img width="468" height="650" alt="image" src="https://github.com/user-attachments/assets/a9729c6a-939d-4a62-9351-6f6d45698e3e" />
