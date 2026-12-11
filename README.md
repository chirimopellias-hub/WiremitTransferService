# Wiremit Transfer Service

A Spring Boot REST API and PostgreSQL database for a customer-scoped transfer workflow. Java 25, Spring Boot, Spring Data JPA/Hibernate, Spring Security JWT, PostgreSQL, Docker Compose.

## Core customer-isolation rule

Every private API request must carry `Authorization: Bearer <token>`. The API reads the authenticated customer's database ID from the verified JWT-backed `CustomerPrincipal`. It never accepts an owner/customer ID from the client for private reads or writes.

- `GET /api/recipients` lists only the logged-in customer's active saved recipients.
- `POST /api/recipients` adds a registered customer to that customer's address book.
- `DELETE /api/recipients/{recipientLinkId}` removes only a link owned by the logged-in customer.
- `POST /api/transfers` accepts a saved-recipient link ID and checks that it is active and owned by the caller.
- `GET /api/transfers/{id}`, `PATCH /api/transfers/{id}/cancel`, and `GET /api/customers/me/transfers` are scoped to the authenticated customer in repository queries.
- `GET /api/customers/me` returns only the authenticated customer's safe profile fields.

Removing a recipient is a soft removal (`active=false`). This hides the recipient from the address book and prevents new transfers to it, while preserving the recipient row referenced by historical transfers. A customer can add that same person again later; this creates a new saved-recipient link.

## Database and Hibernate

`database/schema.sql` is the authoritative manually maintained schema. Hibernate is configured with `spring.jpa.hibernate.ddl-auto=validate`; it validates mappings but does not create or update tables. `database/sample-data.sql` contains synthetic seed data. `database/queries.sql` contains the three assessment queries.

## Run with Docker

1. Install Docker Desktop with Docker Compose support.
2. Copy `.env.example` to `.env`.
3. Replace `POSTGRES_PASSWORD` and `JWT_SECRET` with strong random values. Use a JWT secret of at least 32 bytes. Do not commit `.env`.
4. Run `docker compose up --build`.
5. API health check: `GET http://localhost:8080/health`.
6. Stop: `docker compose down`. To delete the local database volume too: `docker compose down -v` (destructive).

The PostgreSQL init scripts run only when the database volume is first created. If you change `schema.sql` after first startup, recreate the development volume with `docker compose down -v` before starting again. Do not do this where you need to preserve data.

## Authentication

`POST /api/auth/signup` JSON:
```json
{"name":"Test Customer","phone":"+263771234567","address":"Harare","nationalId":"TEST-NID-001","password":"a-long-demo-password"}
```
`POST /api/auth/signin` JSON:
```json
{"phone":"+263771234567","password":"a-long-demo-password"}
```
Both return a short-lived Bearer JWT. Seeded sample accounts use the demo password `password`; use only for local assessment/demo work. Store the token securely in the frontend and send it in the Authorization header. Never send a customer ID to select whose data to load.

## Recipient API examples

Add a registered customer by their customer ID (the server checks the account exists):
```http
POST /api/recipients
Authorization: Bearer <token>
Content-Type: application/json

{"recipientCustomerId":2}
```
List own address book:
```http
GET /api/recipients
Authorization: Bearer <token>
```
Remove one of own saved links (use `id` returned by the list response):
```http
DELETE /api/recipients/15
Authorization: Bearer <token>
```
A recipient link ID owned by a different customer returns `404`, not another customer's data.

## Transfers

`POST /api/transfers` accepts `recipientId` (the saved-recipient link ID returned by `GET /api/recipients`) and an amount from 10.00 to 1000.00. The service calculates a 3% fee with a minimum of 2.00, rounded to two decimal places. Transfers start as `PENDING`.

## Tests

Run locally with JDK 25 and Maven:
```bash
mvn clean verify
```
The GitHub Actions workflow runs the Maven verification lifecycle on pushes and pull requests. The Docker image builds the application with Maven and runs it as a non-root user.

## Important next steps before handling real money

This is an assessment implementation, not a production payment platform. Add a real payment-provider integration and ledger, idempotency keys, rate limiting and login abuse controls, token refresh/revocation, audit trails, operational monitoring, secrets management, database backups, stronger identity verification, and security review. Do not represent a database status update as proof that money moved.
