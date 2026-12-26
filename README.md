# Task Book

# Task Book – Java Task Manager

## Project Description
Task Book is a file-based task management application developed using Java. It allows users to add, view, complete, and delete tasks. Tasks are stored in CSV files so that they can be loaded again when the application restarts.

## Features
- Add new tasks with a title, due date, and priority.
- View all tasks.
- Mark tasks as completed.
- Delete tasks.
- Save tasks in a CSV file.
- Handle invalid input using a custom checked exception.
- Report invalid lines when loading task data.

## Technologies Used
- Java
- File Handling
- Collections Framework
- JUnit 6

## How to Compile and Run

Compile:

```bash
javac -d out *.java
```

Run:

```bash
java -cp out TaskBook
```

## Testing

The project includes 8 JUnit tests and an automated checker with 15 checks.

Compile JUnit tests (Windows PowerShell):

```powershell
javac -cp "out;junit-platform-console-standalone-6.1.3 (1).jar" -d out test/TaskManagerTest.java
```

Run JUnit tests:

```powershell
java -jar "junit-platform-console-standalone-6.1.3 (1).jar" execute --class-path out --scan-class-path
```

Run the automated checker:

```bash
java -cp out Check
```

**Test Results:** 15/15 automated checks passed and 8/8 JUnit tests passed.

## File Storage
The application initially reads tasks from `java_tasks_sample_v1.csv`. New changes are saved in `tasks.csv`. The original sample file remains unchanged. If a line contains invalid data, the application reports the line number and reason instead of stopping the entire loading process.

## Learning Outcomes
Through this project, I learned Java file handling, CSV data processing, exception handling, collections, and JUnit testing. I also learned how to validate user input and save application data permanently.

## What it does

- Commands to add, list, complete and delete tasks; every change is saved to tasks.csv at once
- Starts from the sample file, and leaves out each broken line with a message that gives its line number
- A missing file is a message, not a crash, and the sample file is never changed
- Its own checked exception, InvalidTaskException, for anything a task cannot be
- JUnit tests for reading, saving, adding, completing and deleting

## Build and run it

You need a JDK (Java Development Kit), version 17 or newer, such as Eclipse Temurin.

1. Build it: `javac -d out *.java`
2. Run it: `java -cp out TaskBook`. Type list, add, done 3, delete 3 or quit.
3. Run the JUnit tests: see "Running the tests" below.

## How I checked it

- `java -cp out Check` runs the checks that came with the task (after the build).
- WRITE ONE OR TWO LINES ON WHAT ELSE YOU TESTED BY HAND.

## Running the tests

WRITE THE STEPS YOU USED: WHERE TO DOWNLOAD JUNIT, THE TWO COMMANDS, AND WHAT THEY PRINT WHEN EVERY TEST PASSES. ADD A SCREENSHOT OF IT.

## Files and errors

WRITE THREE OR FOUR SENTENCES: WHERE THE TASKS ARE SAVED, WHAT HAPPENS WHEN THE FILE IS MISSING, AND WHAT HAPPENS TO A BROKEN LINE.

## What this project taught me

WRITE TWO OR THREE SENTENCES IN YOUR OWN WORDS: WHAT WAS NEW, WHAT WAS HARD, WHAT YOU WOULD DO NEXT.
