# Expense Tracker

Web application for tracking income and expenses by category, with monthly reports and an expense chart.

Course: Team Project – IT, Vistula University.

## Features
- Income and expense transactions (add and delete in the UI, full CRUD in the REST API)
- Categories (Salary, Gift, Food, Transport, Entertainment, Other)
- Monthly report: income, expense, balance, expenses by category
- Pie chart of expenses by category (Chart.js)

## Tech stack
- Java 21, Spring Boot 4 (Spring Web, Spring Data JPA, Validation)
- H2 file database (`./data/expenses`), PostgreSQL driver for production
- Frontend: HTML, CSS, JavaScript, Chart.js
- Maven, Git feature branches and Pull Requests

## Architecture
Three layers inside one Spring Boot application:

- **Controller** (`controller`): REST endpoints.
- **Repository** (`repository`): Spring Data JPA access to the database.
- **Model** (`model`, `dto`): entities `Category`, `Transaction` and the report DTO.

The static frontend (`src/main/resources/static`) is served by the same application and calls the REST API with `fetch`.

```
Browser (HTML/JS) -> REST controllers -> JPA repositories -> H2 database
```

Data model: `Category(id, name, type)` 1 — N `Transaction(id, amount, description, date, category_id)`.

## REST API

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/api/categories` | List categories |
| POST | `/api/categories` | Create category |
| PUT | `/api/categories/{id}` | Update category |
| DELETE | `/api/categories/{id}` | Delete category (409 if it has transactions) |
| GET | `/api/transactions?month=YYYY-MM` | List transactions, optional month filter |
| POST | `/api/transactions` | Create transaction |
| PUT | `/api/transactions/{id}` | Update transaction |
| DELETE | `/api/transactions/{id}` | Delete transaction |
| GET | `/api/reports/monthly?month=YYYY-MM` | Monthly report |

Example `POST /api/transactions`:
```json
{
  "amount": 120,
  "description": "food",
  "date": "2026-12-25",
  "category": { "id": 3 }
}
```

Example `GET /api/reports/monthly?month=2026-12`:
```json
{
  "month": "2026-12",
  "income": 5000,
  "expense": 420,
  "balance": 4580,
  "expenseByCategory": { "Food": 120, "Transport": 100, "Entertainment": 200 }
}
```

Validation: `amount` must be positive, `date` and `category` are required.

## Run locally
Requirements: JDK 21.

```
git clone https://github.com/vistula-team-project-72593/expense-tracker.git
cd expense-tracker
.\mvnw.cmd spring-boot:run
```
Open http://localhost:8080

## Screenshots
![Main page](docs/app-main.png)
![Categories](docs/app-categories.png)

## Links
- Repository: https://github.com/vistula-team-project-72593/expense-tracker

## Authors and contributions
- Danyil Lazariev (student ID 72593): project setup, Transaction and Report API, Docker configuration, README.
- Kiril Chepel (student ID 72121): category API, data seeder, frontend, code review of Pull Requests.