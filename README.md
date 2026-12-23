# BankAccountManagementSystem

Practical Work 3 (Variant 01) — Encapsulation and Data Validation in Java.

## Description
Console application for managing bank accounts with private fields, unique auto-generated IDs, input validation, and an interactive menu.

## Supported Operations
1. Display all objects
2. Deposit money (validates positive finite amounts)
3. Withdraw money (checks balance and withdrawal limit)
4. Check balance
5. Change withdrawal limit (rejects non-positive or non-finite values)
0. Exit

## How to Run
Compile and run from the project root:

## UML Diagram

```mermaid
classDiagram
    class BankAccount {
        -static int idGenerator
        -int accountId
        -String ownerName
        -double balance
        -double withdrawalLimit
        +BankAccount()
        +BankAccount(ownerName: String, balance: double, withdrawalLimit: double)
        +getAccountId() int
        +getOwnerName() String
        +setOwnerName(ownerName: String) void
        +getBalance() double
        +getWithdrawalLimit() double
        +setWithdrawalLimit(withdrawalLimit: double) void
        +deposit(amount: double) boolean
        +withdraw(amount: double) boolean
        -isValidAmount(amount: double) boolean
        +toString() String
    }

    class Main {
        +main(args: String[]) void
        -findById(items: BankAccount[], scanner: Scanner) BankAccount
    }

    Main ..> BankAccount : creates / uses
```


## Test Run (Step 12)

Account used: `ID: 2` (`Sample B`, initial balance `10000.0`, withdrawal limit `5000.0`).

| # | Action / Input | Expected Result | Actual Output | Status |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Deposit `2000` | Balance `12000.0` | `Accepted. Balance: 12000.0` | PASS |
| 2 | Deposit `-2` | Rejected, balance `12000.0` | `Rejected. Balance unchanged: 12000.0` | PASS |
| 3 | Deposit `0` | Rejected, balance `12000.0` | `Rejected. Balance unchanged: 12000.0` | PASS |
| 4 | Withdraw `3000` | Balance `9000.0` | `Accepted. Balance: 9000.0` | PASS |
| 5 | Withdraw `6000` | Rejected (limit `5000.0`), balance `9000.0` | `Rejected. Balance unchanged: 9000.0` | PASS |
| 6 | Withdraw `15000` | Rejected (limit `5000.0`), balance `9000.0` | `Rejected. Balance unchanged: 9000.0` | PASS |
| 7 | Change limit `-1` | Rejected, limit `5000.0` | `Rejected. Limit unchanged: 5000.0` | PASS |
| 8 | Check balance, ID `999` | Not found message | `Object not found.` | PASS |
| 9 | Exit (`0`) | Clean exit (`code 0`) | `Exiting...` (`exit code 0`) | PASS |



