# Assignment 1: Petri Lab

This Java program models microbes living in a Petri dish. Microbes eat, use energy through metabolism, divide when they have enough energy, and die when their energy reaches zero. The dish stores microbes in an array and advances the simulation one tick at a time. `Main` runs a 10-tick simulation with scheduled feeding and addition of random feeding, prints a report after each tick, and displays a final summary.

## Requirements

- Java 17 or newer
- Run the commands below from the project root

## Compile and run

```text
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

`Main` runs the simulation. `PetriTests` runs the 10 normal, boundary, and invalid-input checks. Random feeding means the output can differ between runs.

## Project files

```text
src/
  Main.java
  Microbe.java
  PetriDish.java
  PetriTests.java
docs/
  screenshots/
    classes.png
    MainRun1.png
    MainRun2.png
    MainRun3.png
    PetriTests.png
```

## Class diagram

![UML class diagram](docs/screenshots/classes.png)

## Screenshots

### Main output

![Main simulation output, run 1](docs/screenshots/MainRun1.png)

![Main simulation output, run 2](docs/screenshots/MainRun2.png)

![Main simulation output, run 3](docs/screenshots/MainRun3.png)

### PetriTests

The screenshot shows all 10 checks passing.

![PetriTests output with 10 passes and 0 failures](docs/screenshots/PetriTests.png)

## Design notes

There is no setter for `species` because a microbe's species does not change after it is created, and it inherits species from the parent cell(Or gets it when created). There is no setter for `energy` because energy should change through `eat()`, `live()`, and `divide()` and which preserve the simulation rules. There is no setter for `generation` because it should advance only when a microbe produces offsprings.

At the start of `tick()`, the dish saves the current count as `before`. It uses that number for the live and divide steps so only microbes already in the dish at the start of the tick are processed. New daughters are added afterward and begin participating on the next tick. This also prevents a daughter from losing energy on the same tick it is born. Works like tick counting in the game **Minecraft™**.

## Bug found and fixed

A null-validation bug allowed `null` names or species to be stored instead of using the required defaults, and `setName(null)` could throw an exception. The checks were corrected so constructors replace null or blank strings with defaults and `setName()` rejects null or blank input without changing the name. Also, multitudes if other bugs were fixed, that were related with `PetriTests.java` file.

## AI use

OpenAI ChatGPT/Codex was used to review the assignment, explain and debug input validation and energy-overflow handling in `Microbe.java`, and help prepare the class diagram and draft barebones of this very README.