# ATM Machine Spring Boot App

A layered Spring Boot application for basic ATM operations:

- Withdraw money
- Deposit money
- Check account balance
- Change PIN

## Project Structure

```text
src/main/java/com/example/atm
|-- config
|-- controller
|-- dto
|-- entity
|-- exception
|-- mapper
|-- repository
|-- service
|   `-- impl
```

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2 in-memory database
- Bean Validation

## Run

```bash
mvn spring-boot:run
```

The app starts at `http://localhost:8080`.

## Demo Account

The app creates this sample account on startup:

```text
Account Number: 1001001001
PIN: 1234
Opening Balance: 10000.00
```

## API Endpoints

### Create Account

```http
POST /api/accounts
Content-Type: application/json

{
  "accountNumber": "2002002002",
  "holderName": "Gaurabh",
  "pin": "4321",
  "openingBalance": 5000.00
}
```

### Deposit

```http
POST /api/atm/deposit
Content-Type: application/json

{
  "accountNumber": "1001001001",
  "pin": "1234",
  "amount": 1000.00
}
```

### Withdraw

```http
POST /api/atm/withdraw
Content-Type: application/json

{
  "accountNumber": "1001001001",
  "pin": "1234",
  "amount": 500.00
}
```

### Check Balance

```http
POST /api/atm/balance
Content-Type: application/json

{
  "accountNumber": "1001001001",
  "pin": "1234"
}
```

### Change PIN

```http
PUT /api/atm/pin
Content-Type: application/json

{
  "accountNumber": "1001001001",
  "oldPin": "1234",
  "newPin": "5678"
}
```

### Get Account

```http
GET /api/accounts/1001001001
```

### Get Transactions

```http
GET /api/accounts/1001001001/transactions
```
