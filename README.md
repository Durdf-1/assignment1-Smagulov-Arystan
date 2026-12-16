# Assignment 1: Object-Oriented Student Management System

## A. Project Overview

This Java console application demonstrates object-oriented programming concepts through a simple student-management system. The `Student` class represents an individual student, while the `Course` class owns an array of `Student` objects. The program creates and updates students, stores them in a course, calculates course statistics, and processes a student array.

The project applies Java classes and objects, constructors, encapsulation, getters and setters, conditionals, loops, arrays of objects, composition, and string representation through `toString()`.

## B. Class Descriptions

### `Student`

The `Student` class has private fields for `name`, `id`, `major`, `gpa`, and `credits`. Its constructor accepts name, ID, and major, and initializes GPA to `0.0` and credits to `0`.

Public getters and setters provide controlled access to every field. GPA and credits validation prevents invalid state: GPA must be between `0.0` and `4.0`, and credits cannot be negative. `addCredits()` adds positive earned credits, `updateGPA()` updates the GPA, `isHonors()` checks for a GPA of at least `3.5`, and `toString()` provides a textual student summary.

### `Course`

The `Course` class has private fields for `courseName`, `instructor`, and a fixed-size `Student[]` array. This is a composition relationship because the course owns the array of student objects.

`addStudent()` validates the student, array index, and occupied slots. `courseAverageGPA()` calculates the average GPA of enrolled students, `highestCreditStudent()` finds the student with the most credits, and `toString()` summarizes course details.

### `Main`

`Main` creates five students, updates GPAs and credits, prints details, creates a course, and inserts students. It also contains the required static array-processing methods:

- `getTopStudent(Student[] arr)` - highest GPA
- `countHonors(Student[] arr)` - number of honors students
- `totalCredits(Student[] arr)` - sum of all earned credits

The methods also handle empty or `null` arrays and ignore `null` student entries.

## C. Repository Structure

```text
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   └── screenshots/
├── README.md
└── .gitignore
```

## D. Compile and Run

From the repository root:

```bash
javac -d out src/*.java
java -cp out Main
```

For a source-only workflow, from the `src` directory:

```bash
javac *.java
java Main
```

## E. Screenshots

![Program output](docs/screenshots/program-output.png)

The screenshot shows student details, course summary, error-handling checks, and the three array-processing results.

## F. Reflection

Working on this project helped me understand how Java classes and objects interact in a complete program. I used constructors to initialize student data, private fields with getters and setters to protect the object state, and array-processing methods to calculate results. The validation for GPA and credits showed me why it is important to check input before changing the state of an object.

The most difficult part was coordinating course array indexes and handling cases such as occupied slots or invalid indexes. Encapsulation made it easier to identify the responsibility of each class, while composition showed how a course can contain and work with student objects. Overall, this assignment improved my understanding of loops, arrays, method design, and object-oriented programming in Java.
