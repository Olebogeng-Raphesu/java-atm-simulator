# Java ATM Simulator

A simple Java console ATM simulator that supports deposits, withdrawals, balance checks, and mini statements using methods, arrays, and method overloading.

## Project Overview

This project was built as part of my Java developer learning roadmap.

The program simulates a basic ATM session. It allows deposits, withdrawals, balance checks, and stores a small transaction history in an array. It also demonstrates method overloading and return values.

## Features

- deposit money using `deposit(double)`
- deposit integer amounts using overloaded `deposit(int)`
- withdraw money using `withdraw(double)`
- validate invalid amounts
- prevent withdrawals when funds are insufficient
- store transaction history in an array
- print a mini statement
- display final account balance

## Concepts Practiced

- methods
- method overloading
- return values
- static variables
- arrays
- conditional logic
- arithmetic operations
- formatted console output

## Technologies Used

- Java
- IntelliJ IDEA

## Example Output

```text
==== ATM SESSION START ====
Deposited:        R1500.00
Deposited:        R500.00
Withdrawn:        R200.00
Insufficient funds.
---------------------------
Available:        R6800.00
---------------------------
Invalid amount.
Invalid amount.

----- Mini Statement ------
1. CREDIT        R1500.00
2. CREDIT        R500.00
3. DEBIT         R200.00

Final balance: R6800.00
======= SESSION END =======
```
## How to Run
1. Open the project in IntelliJ IDEA
2. Open the Java file
3. Run the main method
4. View the ATM session output in the console

## Future Improvements
- use Scanner for user input
- support transfer functionality
- limit transaction history more safely
- use objects instead of only static fields
- add PIN validation
- convert this into a full menu-driven ATM app

## Author

Built by Olebogeng Raphesu as part of my Java developer roadmap toward fintech and banking backend development.