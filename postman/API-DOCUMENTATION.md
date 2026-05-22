# ATM Machine API Documentation

This document explains the API endpoints and Postman variables used by the ATM Machine Spring Boot application.

## Base Setup

Start the Spring Boot application first:

```powershell
mvn spring-boot:run
```

Default application URL:

```text
http://localhost:8080
```

Postman collection file:

```text
postman/ATM-Machine.postman_collection.json
```

## Postman Variables

The collection uses variables so you do not need to repeat the same values in every request.

| Variable | Default Value | Description |
| --- | --- | --- |
| `baseUrl` | `http://localhost:8080` | Base URL where the Spring Boot app is running. |
| `accountNumber` | `1001001001` | Demo account number created automatically when the app starts. |
| `pin` | `1234` | Demo account PIN. |
| `newPin` | `5678` | New PIN used by the Change PIN request. |

Example:

```text
{{baseUrl}}/api/accounts/{{accountNumber}}/transactions
```

Becomes:

```text
http://localhost:8080/api/accounts/1001001001/transactions
```

## Where To See Variables In Postman

1. Import `ATM-Machine.postman_collection.json`.
2. Open the collection named `ATM Machine Spring Boot App`.
3. Click the `Variables` tab.
4. View or edit `baseUrl`, `accountNumber`, `pin`, and `newPin`.
5. Save the collection after changing variable values.

## Demo Account

The application creates this account on startup:

```text
Account Number: 1001001001
PIN: 1234
Opening Balance: 10000.00
```

## APIs

### 1. Create Account

Creates a new bank account.

```http
POST {{baseUrl}}/api/accounts
```

Headers:

```text
Content-Type: application/json
```

Request body:

```json
{
  "accountNumber": "2002002002",
  "holderName": "Gaurabh",
  "pin": "4321",
  "openingBalance": 5000.00
}
```

Success status:

```text
201 Created
```

Success response example:

```json
{
  "id": 2,
  "accountNumber": "2002002002",
  "holderName": "Gaurabh",
  "balance": 5000.00,
  "createdAt": "2026-05-22T16:30:00",
  "updatedAt": "2026-05-22T16:30:00"
}
```

Validation rules:

| Field | Rule |
| --- | --- |
| `accountNumber` | Required, 10 to 18 digits. |
| `holderName` | Required, max 100 characters. |
| `pin` | Required, 4 to 6 digits. |
| `openingBalance` | Required, cannot be negative, max 2 decimal places. |

Possible errors:

| Status | Reason |
| --- | --- |
| `400 Bad Request` | Invalid request body or validation failure. |
| `409 Conflict` | Account number already exists. |

### 2. Get Account

Gets account details for an account number.

```http
GET {{baseUrl}}/api/accounts/{{accountNumber}}
```

Resolved demo URL:

```text
http://localhost:8080/api/accounts/1001001001
```

Success status:

```text
200 OK
```

Success response example:

```json
{
  "id": 1,
  "accountNumber": "1001001001",
  "holderName": "Demo User",
  "balance": 10000.00,
  "createdAt": "2026-05-22T16:30:00",
  "updatedAt": "2026-05-22T16:30:00"
}
```

Possible errors:

| Status | Reason |
| --- | --- |
| `404 Not Found` | Account number does not exist. |

### 3. Get Transactions

Gets all transactions for an account.

```http
GET {{baseUrl}}/api/accounts/{{accountNumber}}/transactions
```

Resolved demo URL:

```text
http://localhost:8080/api/accounts/1001001001/transactions
```

Success status:

```text
200 OK
```

Success response example:

```json
[
  {
    "id": 1,
    "accountNumber": "1001001001",
    "transactionType": "DEPOSIT",
    "amount": 1000.00,
    "balanceAfterTransaction": 11000.00,
    "createdAt": "2026-05-22T16:35:00"
  }
]
```

Possible transaction types:

```text
DEPOSIT
WITHDRAWAL
BALANCE_INQUIRY
PIN_CHANGE
```

Possible errors:

| Status | Reason |
| --- | --- |
| `404 Not Found` | Account number does not exist. |

### 4. Check Balance

Checks the current balance after validating the account PIN.

```http
POST {{baseUrl}}/api/atm/balance
```

Headers:

```text
Content-Type: application/json
```

Request body:

```json
{
  "accountNumber": "{{accountNumber}}",
  "pin": "{{pin}}"
}
```

Resolved request body:

```json
{
  "accountNumber": "1001001001",
  "pin": "1234"
}
```

Success status:

```text
200 OK
```

Success response example:

```json
{
  "accountNumber": "1001001001",
  "holderName": "Demo User",
  "balance": 10000.00,
  "checkedAt": "2026-05-22T16:40:00"
}
```

Possible errors:

| Status | Reason |
| --- | --- |
| `400 Bad Request` | Invalid request body or validation failure. |
| `401 Unauthorized` | Invalid PIN. |
| `404 Not Found` | Account number does not exist. |

### 5. Deposit

Deposits money into the account after validating the account PIN.

```http
POST {{baseUrl}}/api/atm/deposit
```

Headers:

```text
Content-Type: application/json
```

Request body:

```json
{
  "accountNumber": "{{accountNumber}}",
  "pin": "{{pin}}",
  "amount": 1000.00
}
```

Success status:

```text
200 OK
```

Success response example:

```json
{
  "id": 1,
  "accountNumber": "1001001001",
  "transactionType": "DEPOSIT",
  "amount": 1000.00,
  "balanceAfterTransaction": 11000.00,
  "createdAt": "2026-05-22T16:45:00"
}
```

Validation rules:

| Field | Rule |
| --- | --- |
| `accountNumber` | Required. |
| `pin` | Required, 4 to 6 digits. |
| `amount` | Required, greater than 0, max 2 decimal places. |

Possible errors:

| Status | Reason |
| --- | --- |
| `400 Bad Request` | Invalid amount or validation failure. |
| `401 Unauthorized` | Invalid PIN. |
| `404 Not Found` | Account number does not exist. |

### 6. Withdraw

Withdraws money from the account after validating the account PIN and available balance.

```http
POST {{baseUrl}}/api/atm/withdraw
```

Headers:

```text
Content-Type: application/json
```

Request body:

```json
{
  "accountNumber": "{{accountNumber}}",
  "pin": "{{pin}}",
  "amount": 500.00
}
```

Success status:

```text
200 OK
```

Success response example:

```json
{
  "id": 2,
  "accountNumber": "1001001001",
  "transactionType": "WITHDRAWAL",
  "amount": 500.00,
  "balanceAfterTransaction": 10500.00,
  "createdAt": "2026-05-22T16:50:00"
}
```

Validation rules:

| Field | Rule |
| --- | --- |
| `accountNumber` | Required. |
| `pin` | Required, 4 to 6 digits. |
| `amount` | Required, greater than 0, max 2 decimal places. |

Possible errors:

| Status | Reason |
| --- | --- |
| `400 Bad Request` | Invalid amount, validation failure, or insufficient funds. |
| `401 Unauthorized` | Invalid PIN. |
| `404 Not Found` | Account number does not exist. |

### 7. Change PIN

Changes the account PIN after validating the old PIN.

```http
PUT {{baseUrl}}/api/atm/pin
```

Headers:

```text
Content-Type: application/json
```

Request body:

```json
{
  "accountNumber": "{{accountNumber}}",
  "oldPin": "{{pin}}",
  "newPin": "{{newPin}}"
}
```

Resolved request body:

```json
{
  "accountNumber": "1001001001",
  "oldPin": "1234",
  "newPin": "5678"
}
```

Success status:

```text
200 OK
```

Success response example:

```json
{
  "accountNumber": "1001001001",
  "message": "PIN changed successfully",
  "changedAt": "2026-05-22T16:55:00"
}
```

Important:

After this request succeeds, the account PIN changes from `1234` to `5678`. The Postman collection includes a test script that updates the collection `pin` variable to the value of `newPin` after a successful response.

Validation rules:

| Field | Rule |
| --- | --- |
| `accountNumber` | Required. |
| `oldPin` | Required, 4 to 6 digits. |
| `newPin` | Required, 4 to 6 digits. |

Possible errors:

| Status | Reason |
| --- | --- |
| `400 Bad Request` | Invalid request body or validation failure. |
| `401 Unauthorized` | Invalid old PIN. |
| `404 Not Found` | Account number does not exist. |

## Common Error Response Format

Example:

```json
{
  "timestamp": "2026-05-22T17:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Invalid PIN",
  "path": "/api/atm/balance",
  "validationErrors": {}
}
```

Validation error example:

```json
{
  "timestamp": "2026-05-22T17:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Request validation failed",
  "path": "/api/atm/deposit",
  "validationErrors": {
    "amount": "Deposit amount must be greater than zero"
  }
}
```

## H2 Database Console

The app includes an H2 in-memory database console.

URL:

```text
http://localhost:8080/h2-console
```

Connection details:

| Field | Value |
| --- | --- |
| JDBC URL | `jdbc:h2:mem:atmdb` |
| User Name | `sa` |
| Password | Leave blank |

## Recommended Testing Flow

1. Start the app with `mvn spring-boot:run`.
2. Import the Postman collection.
3. Run `Check Balance`.
4. Run `Deposit`.
5. Run `Withdraw`.
6. Run `Get Transactions`.
7. Run `Change PIN`.
8. Run `Check Balance` again with the updated `pin` variable.
