# RideWise

RideWise is a console-based Ride-Sharing System built to demonstrate clean low-level design, SOLID principles, strategy pattern usage, and composition over inheritance.

## Features

- Register riders and drivers
- Show available drivers
- Request rides with pluggable matching strategy
- Calculate fare with pluggable pricing strategy
- Track ride lifecycle: REQUESTED, ASSIGNED, COMPLETED, CANCELLED

## Structure

- `src/` contains Java source code under `com.airtribe.ridewise`
- `docs/` contains project documentation and design notes

## Running

Compile and run from the project root with `javac` and `java`, or open in your IDE.
