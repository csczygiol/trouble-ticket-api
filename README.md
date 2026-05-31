# Trouble Ticket API

A simple REST API for managing trouble tickets. Built with Spring Boot 3 and Java 21, PostgreSQL for storage, Flyway for migrations.

## How to run

You only need Docker.

```bash
docker compose up --build
```

API will be at `http://localhost:8080/api/v1/tickets`.

### Run tests

```bash
docker compose up -d
./mvnw test
```

## Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/v1/tickets` | Create a ticket |
| `GET` | `/api/v1/tickets` | List tickets |
| `GET` | `/api/v1/tickets/{id}` | Get by ID |
| `PUT` | `/api/v1/tickets/{id}` | Update ticket |
| `PATCH` | `/api/v1/tickets/{id}/status` | Change status |
| `DELETE` | `/api/v1/tickets/{id}` | Delete ticket |

You can filter the list by `status`, `priority`, `page` and `size`:
```bash
curl "http://localhost:8080/api/v1/tickets?status=NEW&priority=HIGH"
```

### Quick example

```bash
curl -X POST http://localhost:8080/api/v1/tickets \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Login page is broken",
    "description": "Users cannot log in since the last deployment",
    "priority": "HIGH",
    "reportedBy": "jan.kowalski"
  }'
```

## Decisions and assumptions

A few things that weren't in the spec so I made a call:

**Status values** (`NEW`, `IN_PROGRESS`, `RESOLVED`, `CLOSED`) I went with a simple linear lifecycle. New tickets start as `NEW` automatically. The API doesn't enforce transition order (e.g. you can jump from `NEW` to `CLOSED`) I didn't add that since the spec didn't define any rules.

**Priority values** (`LOW`, `MEDIUM`, `HIGH`, `CRITICAL`) not in the spec, added based on what's typical in support systems.

**Separate PATCH endpoint for status** I kept status changes separate from the full PUT update so it's clear when you're doing a business action vs just editing fields.

**UUIDs for IDs** safer than integers for a public API doesn't expose how many records exist.

**No authentication** the spec didn't mention it so I left it out. In a real system this would obviously need to be secured.

**Tests use a real PostgreSQL** no H2 fallback. I wanted the tests to run against the same database as production to avoid surprises.

**`reportedBy` is not editable** once set it stays. Feels like an audit field that shouldn't change.