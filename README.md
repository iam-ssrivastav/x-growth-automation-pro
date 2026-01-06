# 🚀 X-Engage: Professional Twitter Growth Automation

Build a high-authority technical presence on X (Twitter) with automated, value-driven content. This Spring Boot application automates the distribution of daily technical cheat sheets, roadmaps, and architecture insights, precisely engineered to capture the attention of top-tier developers and tech enthusiasts.

## 🏗️ Architecture Design

```mermaid
graph TD
    User([User]) --> |API Keys| Config[application.properties]
    subgraph Spring Boot App
        Scheduler[DailyPostScheduler] --> |Trigger| Provider[TechnicalContentProvider]
        Provider --> |Tech Tip| Service[TwitterService]
        Service --> |v2 API Call| XAPI[X / Twitter API]
    end
    Scheduler -.-> |Cron: 0 0 9 * * *| PostTime[Daily 9:00 AM Post]
```

## ✨ Features

- **Automated Scheduling**: Precise daily posting at peak engagement times (9:00 AM).
- **Technical Content Engine**: Pre-loaded with professional-grade content covering:
    - **Microservices Patterns** (Saga, CQRS, Circuit Breakers)
    - **Java 21 Virtual Threads** & Performance Tuning
    - **System Design Roadmaps**
    - **Spring Boot Internals** & Bean Lifecycle
    - **Database Optimization**
- **X API v2 Integration**: Robust implementation using `twittered` library.
- **Quota Optimized**: Strictly adheres to the 280-character limit and rate limits for Free Tier stability.

## 🛠️ Tech Stack

- **Core**: Java 17+
- **Framework**: Spring Boot 3.2.2
- **Automation**: Spring Scheduling
- **API Interaction**: `twittered` (v2.23)
- **Build Tool**: Maven

## 🚀 Getting Started

### 1. Prerequisites
- Java 17 or higher
- Maven 3.6+
- X Developer Account with `Read & Write` permissions.

### 2. Configuration
Update `src/main/resources/application.properties` with your credentials obtained from the [X Developer Portal](https://developer.x.com).

```properties
twitter.api.key=YOUR_API_KEY
twitter.api.secret=YOUR_API_SECRET
twitter.access.token=YOUR_ACCESS_TOKEN
twitter.access.token.secret=YOUR_ACCESS_TOKEN_SECRET
```

### 3. Run Locally
```bash
mvn spring-boot:run
```

## 📈 Content Strategy
The bot follows a **90/10 value-to-promotion ratio**. It focuses on technical depth (cheat sheets and architecture flows) to build a loyal, high-intent audience before transitioning to monetization strategies.

---
*Built for the top 1% engineers.*
