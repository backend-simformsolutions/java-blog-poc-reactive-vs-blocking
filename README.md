# Reactive vs Blocking — Benchmark POC

A lightweight proof-of-concept comparing **Spring Boot MVC (blocking)** and **Spring WebFlux (reactive)** for a Product Dashboard Aggregation API.

## Prerequisites

- Java 21+
- Maven 3.9+
- [k6](https://k6.io/docs/getting-started/installation/) (for load testing)

### Installing k6

**Windows (winget):**
```bash
winget install GrafanaLabs.k6
```

**macOS (Homebrew):**
```bash
brew install k6
```

**Linux (apt):**
```bash
sudo apt-key adv --keyserver hkp://keyserver.ubuntu.com:80 --recv-keys C5AD17C747E3415A3642D57D77C6C491D6AC1D69
echo "deb https://dl.k6.io/deb stable main" | sudo tee /etc/apt/sources.list.d/k6.list
sudo apt-get update && sudo apt-get install k6
```

## Project Structure

```
java-blog-poc-reactive-vs-blocking/
├── mock-service/           # Shared mock downstream APIs (port 9090)
├── blocking-service/       # Spring Boot MVC + JPA + H2 (port 8080)
├── reactive-service/       # Spring WebFlux + WebClient (port 8081)
├── k6-test/                # k6 benchmark scripts
├── pom.xml                 # Parent POM
└── README.md
```

## Build

```bash
mvn clean package -DskipTests
```

## Running the Applications

**Start all 3 services (in separate terminals):**

### 1. Mock Service (port 9090) — Start this FIRST

```bash
cd mock-service
mvn spring-boot:run
```

### 2. Blocking Service (port 8080)

```bash
cd blocking-service
mvn spring-boot:run
```

### 3. Reactive Service (port 8081)

```bash
cd reactive-service
mvn spring-boot:run
```

### Verify Services

```bash
curl http://localhost:9090/mock/inventory
curl http://localhost:8080/products/dashboard
curl http://localhost:8081/products/dashboard
```

## Running the Benchmark

### Test Blocking Service — 100 VUs

```bash
cd k6-test
k6 run -e TARGET_URL=http://localhost:8080 -e SCENARIO=low benchmark.js
```

### Test Blocking Service — 500 VUs

```bash
k6 run -e TARGET_URL=http://localhost:8080 -e SCENARIO=high benchmark.js
```

### Test Reactive Service — 100 VUs

```bash
k6 run -e TARGET_URL=http://localhost:8081 -e SCENARIO=low benchmark.js
```

### Test Reactive Service — 500 VUs

```bash
k6 run -e TARGET_URL=http://localhost:8081 -e SCENARIO=high benchmark.js
```

## Endpoint

Both services expose the same endpoint:

```
GET /products/dashboard
```

Returns aggregated product data, inventory status, and pricing info.

## Tech Stack

| Component       | Blocking              | Reactive              |
|-----------------|-----------------------|-----------------------|
| Framework       | Spring Boot MVC       | Spring WebFlux        |
| HTTP Client     | RestTemplate          | WebClient             |
| Database        | JPA + H2              | In-memory list        |
| Server          | Tomcat                | Netty                 |
| Mock APIs       | mock-service (port 9090) | mock-service (port 9090) |

## Architecture

Both services call a **shared `mock-service`** (port 9090) for downstream API simulation:

- `/mock/inventory` — returns inventory data with 300ms delay
- `/mock/pricing` — returns pricing data with 300ms delay

The **blocking service** calls these endpoints **sequentially** using `RestTemplate` (~600ms total IO wait).
The **reactive service** calls them **concurrently** using `Mono.zip()` + `WebClient` (~300ms total IO wait).

## Notes

- Mock service uses `Thread.sleep(300ms)` and needs a high thread pool (2000) to handle concurrent requests from load tests.
- Both services return identical JSON responses for fair comparison.
