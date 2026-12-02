# ☕ Selenium 4 + Java 21 + Docker Grid Framework

> Enterprise **Java 21 + Selenium 4 + TestNG** automation framework with thread-safe `ThreadLocal<WebDriver>` management and containerized **Selenium Grid 4**.

## ✨ Highlights
- **Thread-Safe Parallel Execution**: `DriverFactory` isolates `WebDriver` instances per thread (`parallel="methods"`).
- **Dockerized Selenium Grid 4**: Ready-to-run `docker-compose.yml` with Hub + Chrome & Firefox nodes.
- **Local or Remote Grid Toggle**: Switch seamlessly via `-DgridUrl=http://localhost:4444/wd/hub`.

## 🚀 Quick Start
```bash
docker compose up -d
mvn test -DgridUrl=http://localhost:4444/wd/hub
```
