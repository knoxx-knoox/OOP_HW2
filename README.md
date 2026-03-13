# Rubik Clock Simulation (Homework Project)

This project was originally developed as a **homework assignment**
during a university programming course.\
The goal of the assignment was to design and implement a simulation of
the **Rubik Clock puzzle** using object‑oriented programming principles.

The project models the mechanics of the puzzle and provides a small
graphical interface for interacting with it.

------------------------------------------------------------------------

## Project Purpose

The homework focused on practicing:

-   Object-Oriented Programming (OOP)
-   Class design and responsibility separation
-   Modeling a real-world puzzle in software
-   Writing unit tests
-   Basic GUI handling

------------------------------------------------------------------------

## About the Rubik Clock

Rubik's Clock is a mechanical puzzle consisting of multiple small clocks
that must be synchronized.

Players manipulate:

-   Pins
-   Clock rotations
-   Linked mechanisms

to adjust the time on several clocks simultaneously.

The challenge comes from the fact that turning one control affects
**multiple clocks at once**.

------------------------------------------------------------------------

## Project Structure

    src/rubicclock/
        Board.java
        Clock.java
        Corner.java
        Game.java
        GameController.java
        GameFrame.java
        Main.java
        TestFrame.java

### Main Components

**Board** - Represents the puzzle board - Stores and manages all clocks

**Clock** - Represents a single clock element - Handles rotation and
time changes

**Corner** - Represents corner mechanisms affecting clock behavior

**Game** - Contains core game logic

**GameController** - Connects game logic with the user interface

**GameFrame** - Graphical interface for interacting with the puzzle

**Main** - Program entry point

------------------------------------------------------------------------

## Unit Tests

JUnit tests are included for verifying important parts of the system.

Examples:

-   BoardTest
-   ClockTest
-   CornerTest
-   GameTest

These tests validate the correctness of the puzzle logic and
interactions.

------------------------------------------------------------------------

## Build & Run

This project was built using **Apache Ant** and NetBeans project
configuration.

### Build

    ant build

### Run

    ant run

or run the `Main.java` file directly from your IDE.

------------------------------------------------------------------------

## Files Included

The repository also includes:

    files/
        DiagramAsPDF.pdf
        HW2.pdf
        hw2.png

These contain:

-   The original homework description
-   Design diagrams
-   Additional assignment resources

------------------------------------------------------------------------

## Notes

This repository is preserved as a **course homework project**.\
It focuses on modeling puzzle mechanics and practicing object-oriented
design rather than advanced graphics or optimization.

