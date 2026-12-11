# 5 Cases — Code Reengineering Final Project

[![CI](https://github.com/razeequtama/5-cases-code-reengineering/actions/workflows/ci.yml/badge.svg?branch=refactor%2Ffive-cases)](https://github.com/razeequtama/5-cases-code-reengineering/actions/workflows/ci.yml)

COSC6048001 - Code Reengineering (Session 26 Showcase).

## Team

| Member | Role / Focus *(placeholder — adjust as needed)* |
| :--- | :--- |
| **Falah Aji Wiranata** | Case 5 (Grader), slide deck & design-decision defense |
| **Muhammad Fatih Rafa Raditya Hasan** | Case 2 (Library), characterization & TDD feature tests |
| **Raziq Rabbani Utama** | Case 1 (Webshop), Case 4 (Booking), CI & repository setup |
| **Tri Anggoro Jati** | Case 3 (Payroll), before/after metrics & report |


## Repository Layout

- `legacy/` — Original, untouched legacy Java files kept for manual before/after comparison:
  - `legacy/Webshop.java`
  - `legacy/Library.java`
  - `legacy/Payroll.java`
  - `legacy/Booking.java`
  - `legacy/Grader.java`
- `cases/` — Refactored code (`src/`) and tests (`test/`) for all 5 cases:
  - `cases/case1-webshop/` — Extract Class (`PricingService`, `ShippingCalculator`), Polymorphism (`DiscountPolicy`), Feature `(d)`: second shipping provider with `FallbackShippingProvider` decorator
  - `cases/case2-library/` — Extract Class (`LoanPolicy`, `FinePolicy`) + deduplicate fine rule, Polymorphism (`MemberPolicy`), Feature `(c)`: per-member fine cap
  - `cases/case3-payroll/` — Polymorphism (`GrossPayPolicy`), Strategy (`TaxStrategy`) + named constants, Feature `(b)`: new `"north"` tax region (`NorthTaxStrategy`)
  - `cases/case4-booking/` — Extract Method (`validateBooking`) + reuse `isFree`, Polymorphism (`RoomPricingPolicy`), Feature `(d)`: configurable cleanup buffer between bookings
  - `cases/case5-grader/` — Polymorphism (`Question` subtypes + shared `ExactMatchQuestion`), Replace Magic Number (`GradeScale`), Feature `(c)`: `"numeric"` question type (`NumericQuestion`)
- `reflection.md` — Individual reflections (300–500 words each)

## Build, Test & Run Instructions

Requires JDK (`javac` and `java`, tested on JDK 21 in CI and JDK 25 locally).

### Run All Characterization & Feature Tests (10 Suites)

**Windows PowerShell:**
```powershell
$cases = @("case1-webshop", "case2-library", "case3-payroll", "case4-booking", "case5-grader")
foreach ($c in $cases) {
  $out = "out/$c"
  New-Item -ItemType Directory -Force -Path $out | Out-Null
  javac -d $out "cases/$c/src/*.java"
  if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
  javac -cp $out -d $out "cases/$c/test/*.java"
  if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
  Get-ChildItem "cases/$c/test/*Test.java" | ForEach-Object {
    java -ea -cp $out $_.BaseName
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
  }
}
```

**Linux / macOS:**
```bash
for c in case1-webshop case2-library case3-payroll case4-booking case5-grader; do
  out="out/$c"
  mkdir -p "$out"
  javac -d "$out" cases/$c/src/*.java
  javac -cp "$out" -d "$out" cases/$c/test/*.java
  for t in cases/$c/test/*Test.java; do
    java -ea -cp "$out" "$(basename "$t" .java)"
  done
done
```

### Run Any Case Demo (`main`)

**Windows PowerShell / Linux / macOS:**
```bash
# Example: Case 1 (Webshop)
javac -d out/case1-webshop cases/case1-webshop/src/*.java
java -cp out/case1-webshop Webshop
```

Replace `case1-webshop` / `Webshop` with:
- `case2-library` / `Library`
- `case3-payroll` / `Payroll`
- `case4-booking` / `Booking`
- `case5-grader` / `Grader`

## Metrics Reproduction

```bash
# BEFORE state (commit d5f79cc / legacy/)
lizard legacy/ -l java -V

# AFTER state (commit 46bb3d2 / cases/*/src)
lizard cases/case1-webshop/src cases/case2-library/src cases/case3-payroll/src cases/case4-booking/src cases/case5-grader/src -l java -V
```
