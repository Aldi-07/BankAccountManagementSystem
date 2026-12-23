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


## Test Run (Step 12)

Accounts used: `ID: 2` (`Sample B`, initial balance `10000.0`, limit `5000.0`) and `ID: 3` (`Sample C`, initial balance `10000.0`, limit `5000.0`).

| # | Account ID | Action / Input | Expected Result | Actual Output | Status |
| :--- | :---: | :--- | :--- | :--- | :--- |
| 1 | `2` | Deposit `2000` | Balance `12000.0` | `Accepted. Balance: 12000.0` | PASS |
| 2 | `2` | Deposit `-2` | Rejected, balance `12000.0` | `Rejected. Balance unchanged: 12000.0` | PASS |
| 3 | `2` | Deposit `0` | Rejected, balance `12000.0` | `Rejected. Balance unchanged: 12000.0` | PASS |
| 4 | `3` | Withdraw `3000` | Balance `7000.0` (from `10000.0`) | `Accepted. Balance: 7000.0` | PASS |
| 5 | `3` | Withdraw `6000` | Rejected (limit `5000.0`) | `Rejected. Balance unchanged: 7000.0` | PASS |
| 6 | `3` | Withdraw `15000` | Rejected (limit `5000.0`) | `Rejected. Balance unchanged: 7000.0` | PASS |
| 7 | `5` | Change limit (not found) | `Object not found.` | `Object not found.` | PASS |
| 8 | `3` | Change limit `-1` | Rejected, limit `5000.0` | `Rejected. Limit unchanged: 5000.0` | PASS |
| 9 | `999` | Withdraw (not found) | `Object not found.` | `Object not found.` | PASS |

