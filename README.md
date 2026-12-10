# 5 Cases — Code Reengineering Final Project

[![CI](https://github.com/razeequtama/5-cases-code-reengineering/actions/workflows/ci.yml/badge.svg?branch=refactor%2Ffive-cases)](https://github.com/razeequtama/5-cases-code-reengineering/actions/workflows/ci.yml)

COSC6048001 - Code Reengineering (Session 26 Showcase).

## Repository Layout

- `legacy/` — Original, untouched legacy Java files kept for manual before/after comparison:
  - `legacy/Webshop.java`
  - `legacy/Library.java`
  - `legacy/Payroll.java`
  - `legacy/Booking.java`
  - `legacy/Grader.java`
- `cases/` — Working refactored code (`src/`) and tests (`test/`) for all 5 cases:
  - `cases/case1-webshop/` — Case 1: Webshop Backend
  - `cases/case2-library/` — Case 2: Library Loan System
  - `cases/case3-payroll/` — Case 3: Payroll Engine
  - `cases/case4-booking/` — Case 4: Booking System
  - `cases/case5-grader/` — Case 5: Quiz / Exam Grader
- `reflection.md` — Individual reflections (300–500 words per member, added before final submission)

## Build & Run Instructions

Requires JDK (`javac` and `java`).

### Run any case (Windows PowerShell)

```powershell
# Example: Case 1 (Webshop)
javac -d out/case1-webshop cases/case1-webshop/src/*.java
java -cp out/case1-webshop Webshop
```

Replace `case1-webshop` / `Webshop` with:
- `case2-library` / `Library`
- `case3-payroll` / `Payroll`
- `case4-booking` / `Booking`
- `case5-grader` / `Grader`

### Run any case (Linux / macOS)

```bash
javac -d out/case1-webshop cases/case1-webshop/src/*.java
java -cp out/case1-webshop Webshop
```
