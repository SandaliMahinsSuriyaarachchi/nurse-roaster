# Nurse Scheduling System

A Java console application that builds a 7-day shift roster for one hospital ward from a CSV file, enforces scheduling rules, reports unfilled positions, and writes the roster to CSV.

## Problem Statement
A hospital ward needs 24/7 coverage with the right mix of nurses. Building rosters manually on paper or spreadsheets is slow and error-prone when leave requests, seniority, rest requirements, and shift fairness all have to be tracked at once.

**Objective:** Given a list of nurses, their seniority, and approved leave days, generate a 7-day roster that respects every rule below. If a slot cannot be filled without breaking a rule, report it as unfilled.

## Scope
- **In scope:** One ward, one week, fixed staffing counts, CSV input/output, console app, plain Java + Maven + JUnit + Git.
- **Out of scope:** Payroll, shift swaps, multiple wards, authentication, databases, real staff data (fictional data only).

## Business Rules
- **Shifts:** Morning, Evening, and Night every day.
- **Staff needed:** 2 Morning, 2 Evening, 1 Night (35 total positions in a 7-day week).
- **Skill mix:** At least 1 senior nurse on every shift.
- **Daily limit:** At most 1 shift per nurse per day.
- **Rest:** No Morning shift immediately after a Night shift.
- **Weekly limit:** At most 5 shifts per nurse in a 7-day roster.
- **Leave:** No shifts assigned on approved leave days.

## Project Status
- **Week 1 (in progress):** Setup, requirements, `README.md`, `.gitignore`, and initial GitHub push.
- Planned milestones: `v0.1` (model), `v0.2` (greedy scheduler), `v0.3` (CSV I/O & CLI), `v0.4` (tests), `v1.0` (final portfolio release).