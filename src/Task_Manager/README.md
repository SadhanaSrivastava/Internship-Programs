# File-Based Task Manager Using Java

## Project Overview

A console-based Task Manager application developed using Core Java. This application allows users to add, display, search, update, delete and mark tasks as completed.

The application uses an ArrayList to manage task objects and File Handling to store task details permanently in a text file. Previously saved tasks are loaded when the application restarts.

## Features

- Add new tasks
- Display all tasks
- Search tasks using Task ID
- Update task title and description
- Delete tasks
- Mark tasks as completed
- Prevent duplicate Task IDs
- Save task details into a text file
- Load previously saved tasks
- Menu-driven application using switch-case

## Technologies Used

- Core Java
- IntelliJ IDEA
- Java Collections Framework
- Java File Handling
- Git and GitHub

## Java Concepts Used

- Classes and Objects
- Constructors
- Encapsulation
- Getters and Setters
- ArrayList
- Scanner Class
- Switch-Case
- Do-While Loop
- For-Each Loop
- Exception Handling
- Try-with-Resources
- FileReader and FileWriter
- BufferedReader and BufferedWriter

## Project Structure

- `Task_Manager/`
    - `Task.java` – Stores task properties and provides getters and setters.
    - `TaskManager.java` – Handles task operations and file handling.
    - `TaskOptions.java` – Provides the menu-driven interface.
    - `tasks.txt` – Stores task records.
    - `README.md` – Project documentation.

## Application Menu

    *======* TASK MANAGER *======*

    1. Add Task
    2. Display All Tasks
    3. Search Task
    4. Update Task
    5. Delete Task
    6. Mark Task as Completed
    7. Exit

    Enter Your Choice:

## File Handling

The application stores task details in a `tasks.txt` file using BufferedWriter and FileWriter.

BufferedReader and FileReader are used to retrieve previously saved tasks when the application starts.

### Sample File Data

    101|Learn Java|Practice File Handling|false
    102|Learn SQL|Practice Joins|true

Here:

- `false` represents a pending task.
- `true` represents a completed task.
- `|` is used as a separator between task properties.

## How to Run

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA.
3. Navigate to the `Task_Manager` package.
4. Open and run `Main.java`.
5. Select an operation from the displayed menu.
6. The `tasks.txt` file is automatically created when tasks are successfully saved.

## Learning Outcomes

Through this project, I practised:

- Implementing CRUD operations using Java.
- Managing objects using ArrayList.
- Applying Object-Oriented Programming concepts.
- Reading and writing data using File Handling.
- Handling exceptions using try-catch.
- Creating menu-driven console applications.
- Implementing persistent data storage.


## Author

Sadhana Srivastava