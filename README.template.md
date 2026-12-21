# Project Name

<!-- Replace the title above with your service name. Optionally add one quiet badge line:
[![License](https://img.shields.io/github/license/ORG/REPO?style=flat-square)](LICENSE) -->

Short description of what this service does and who it is for.

## About

<!-- Describe the problem this service solves and the value it delivers. Up to one short line per bullet. -->

- **Capability** — a short, concrete description.
- **Capability** — a short, concrete description.
- **Who it's for** — the user or system this service serves.

## Tech Stack

- Java 25 / Spring Boot
- MyBatis 3.x (no JPA) + PostgreSQL 17
- Liquibase for schema migrations
- RabbitMQ for async messaging
- Spring Security + OAuth2 Resource Server (RS256 JWT)
- Micrometer + Prometheus
- springdoc-openapi (Swagger UI)

## Prerequisites

- JDK 25 (Eclipse Temurin)
- Maven 3.9+
- Docker & Docker Compose
- Node.js & pnpm (git hooks)

## Quick Start

```bash
# Start dependencies (PostgreSQL, RabbitMQ, etc.)
docker compose up -d

# Copy environment variables
cp .env.example .env.local
# Edit .env.local — defaults work for the local Docker setup

# Run the service
./mvnw spring-boot:run -Pdev
# → API:      http://localhost:8080
# → Actuator: http://localhost:8081/actuator/health
# → Swagger:  http://localhost:8080/swagger-ui.html
```

## Environment Variables

| Variable        | Default               | Description           |
| --------------- | --------------------- | --------------------- |
| `DB_HOST`       | `localhost`           | PostgreSQL host       |
| `DB_PORT`       | `5432`                | PostgreSQL port       |
| `DB_NAME`       | `servicename`         | Database name         |
| `DB_USERNAME`   | `svc_servicename_dba` | Database user         |
| `DB_PASSWORD`   | `svc_servicename_dba` | Database password     |
| `RABBITMQ_HOST` | `localhost`           | RabbitMQ host         |
| `RABBITMQ_PORT` | `5672`                | RabbitMQ AMQP port    |
| `ROLLOUT_MODE`  | `MULTI_TENANT`        | Platform rollout mode |

> Copy `.env.example` to `.env.local` / `.env.uat` / `.env.prd` and fill in values per environment.

## Maven Commands

```bash
# Build and test (skip Checkstyle during development)
./mvnw clean verify -Dcheckstyle.skip=true

# Run tests only
./mvnw test -Dcheckstyle.skip=true

# Coverage report → target/site/jacoco/index.html
./mvnw jacoco:report

# Production build
./mvnw clean package -Pproduction
```

## Docker

```bash
# Build image
docker build -t iqkv/servicename:latest .

# Run full stack (service + dependencies)
docker compose -f compose.container.yaml up -d
```

## Monitoring

| Endpoint                   | Description                 |
| -------------------------- | --------------------------- |
| `GET /actuator/health`     | Liveness + readiness probes |
| `GET /actuator/metrics`    | Application metrics         |
| `GET /actuator/prometheus` | Prometheus scrape endpoint  |
| `GET /swagger-ui.html`     | API documentation           |

## Project Structure

```
.
├── docker/
│   ├── postgres/       # DB initialization scripts
│   ├── prometheus/     # Prometheus configuration
│   └── grafana/        # Grafana dashboards and datasources
├── src/main/java/com/iqkv/foundation/servicename/
│   ├── {domain}/       # Feature module (vertical slice)
│   │   ├── {Entity}.java
│   │   ├── {Entity}Service.java
│   │   ├── {Entity}RestResource.java
│   │   └── dto/
│   ├── infrastructure/ # Spring config, security, MyBatis, RabbitMQ setup
│   └── shared/         # Common exceptions, utilities, value objects
```

## Documentation

- [API Documentation](./docs/api/README.md)
- [Architecture Overview](./docs/architecture/README.md)
- [Deployment Guide](./docs/deployment/README.md)
- [Contributing Guidelines](.github/CONTRIBUTING.md)

## Contributing

Please read our [Contributing Guidelines](.github/CONTRIBUTING.md) and [Code of Conduct](.github/CODE_OF_CONDUCT.md).

## License

This project is licensed under the Apache License. See the [LICENSE](LICENSE) file for details.
