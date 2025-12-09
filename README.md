# Distributed Job Scheduler (Java 21, Spring Boot, Maven)

## Project Overview
This project is a minimal implementation of a distributed job scheduling and execution system. It provides:
- Runner registration (runners can register with a unique id and heartbeat).
- Trigger jobs via REST API.
- Dispatch jobs to registered runners (simulated execution).
- Track job execution status and retries with exponential backoff (max 3 attempts).
- Prevent duplicate execution using optimistic locking and execution records persisted to H2.

The implementation is intentionally simple and focuses on fulfilling the functional requirements with clear, commented code.

## Assumptions & Trade-offs
- Runners are simulated; real networked runners would call runner endpoints to fetch tasks.
- Persistence uses embedded H2 for simplicity. Replace with PostgreSQL/MySQL for production.
- Dispatching is coordinator-driven (single instance). For horizontal scaling, use distributed locks (e.g., Redis/DB) or message queues.
- Duplicate prevention uses a DB unique constraint + optimistic checks; in heavy concurrency, consider distributed consensus.

## How to run locally (IntelliJ)
1. Import the project as a Maven project in IntelliJ.
2. Run `com.example.jobscheduler.JobSchedulerApplication` from the IDE.
3. H2 console is available at `/h2-console` (JDBC URL from application.properties).

## API Endpoints
- `POST /api/runners/register` - Register a runner. Body: `{ "id": "runner-1" }`
- `POST /api/jobs` - Trigger a job. Body: `{ "jobId": "job-1", "type": "TYPE_A", "payload": "any" }`
- `GET /api/jobs/{jobId}` - Get job execution status/history.
- `GET /api/runners` - List registered runners and last heartbeat.

## Tests
Run `mvn test` or use IntelliJ to run tests in `src/test/java`.

## Notes on Bonus / Extensibility
- Adding scheduled triggers, alternate execution strategies, or external runner services is straightforward by adding new services/components.
- To support high availability and scaling: introduce a message broker (Kafka/RabbitMQ) and distributed coordination for leader election.

# job-scheduler-service
