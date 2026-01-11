--STOCK EXCHANGE--

This project implements the JP Morgan “stock exchange” assignment in Java.

The goal is to model a small in-memory stock market using clean object-oriented design and to implement the formulas provided in the assignment.

What is implemented
- Dividend Yield calculation for Common and Preferred stocks
- P/E Ratio calculation
- Recording trades with timestamp, quantity, buy/sell indicator and price
- Volume Weighted Stock Price (VWSP) using trades from the last 5 minutes
- GBCE All Share Index using the geometric mean of VWSP

Design notes
- Core domain logic is kept in the model package
- Market-level calculations are handled in a separate service
- Trades are stored in memory only (no database or I/O)
- Basic input validation is handled using IllegalArgumentException
- Code is kept simple and readable, aligned with the assignment scope

Tests
- Unit tests are written using JUnit 4
- Tests are split by responsibility (Dividend Yield, P/E Ratio, VWSP, GBCE)
- Shared test data is created once and reused
- Edge cases and invalid inputs are covered

How to run
- Run the Main class for a simple demo
- Run tests using “Run As → JUnit Test” in Eclipse

Notes
- No external libraries or frameworks are used
