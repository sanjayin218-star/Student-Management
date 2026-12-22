# Student Management System

## Project Description

A menu-driven Java application that manages student
enrolment, grades, searching and student reports.

## Features

- Enrol new students
- Assign and update grades
- Search students using ID
- Generate student reports
- Save student records into a text file
- Load saved records when the application starts

## Technologies Used

- Java
- Object-Oriented Programming
- Interfaces
- ArrayList
- File Handling
- BufferedReader
- BufferedWriter

## Class Hierarchy

StudentOperations (Interface)
        |
        | implemented by
        v
StudentManager
        |
        | manages
        v
Student

Main class runs the menu-driven application.

## Classes Explained

1. Student.java
   Stores student ID, name, course and grade.

2. StudentOperations.java
   Defines the operations using an interface.

3. StudentManager.java
   Implements the interface and manages student
   records, searching, grading and file handling.

4. Main.java
   Provides the menu and accepts user input.

## How to Run

1. Install Java JDK.
2. Open the project folder in VS Code.
3. Open the terminal.
4. Compile the files:

   javac *.java

5. Run the application:

   java Main

## Data Storage

Student records are stored in students.txt.
The application loads existing records when started
and saves changes automatically.
