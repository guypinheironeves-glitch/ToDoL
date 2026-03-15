# ToDoL — Command Line Todo List

A command-line todo list application built with pure Java, developed as a first Java project to practice object-oriented programming fundamentals.

## Features

- Add tasks
- List all tasks
- Complete a task
- Remove a task
- Edit a task title
- List completed tasks
- Duplicate task validation
- Invalid input handling

## Project Structure

```
ToDoL/
└── src/
    ├── Main.java
    └── model/
        ├── Task.java
        ├── TaskManager.java
        └── TaskFileManager.java
```

- `Task.java` — Task model with attributes, constructor, getters, setter and toString
- `TaskManager.java` — Business logic for managing tasks
- `TaskFileManager.java` — File persistence (in progress)
- `Main.java` — User interface with interactive terminal menu

## What I Learned

- Object-oriented programming: classes, constructors, getters and setters
- Access modifiers: `public` and `private`
- `ArrayList` for dynamic data storage
- `Scanner` for reading user input
- `switch` for menu navigation
- Exception handling with `try-catch`
- Separation of responsibilities between classes
- `@Override` and the `toString()` method

## How to Run

**Requirements:** Java JDK 11 or higher

```bash
# Compile
javac src/Main.java src/model/*.java -d out

# Run
java -cp out Main
```

## Next Steps

- [ ] File persistence to save tasks between sessions
- [ ] Filter pending tasks

## Tech Stack

- Java (pure, no frameworks)
- IntelliJ IDEA

---

*First Java project — built from scratch as part of my learning journey.*
