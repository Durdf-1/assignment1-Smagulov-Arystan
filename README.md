# Assignment 1: Object-Oriented Student Management System

## A. Project Overview

This project is a small Java program that manages students and courses. It applies:
- **Encapsulation**: all fields are `private`, accessed through getters and setters.
- **Composition**: `Course` contains an array of `Student` objects.
- **Arrays of objects**: `Main` processes an array of students (top GPA, honors count, total credits).
- **Validation and error handling**: invalid GPA, negative credits, and bad array indexes are rejected with messages.

Files:
- `src/Student.java`: the Student class (fields, constructor, methods, `toString`).
- `src/Course.java`: the Course class (array composition, average GPA, highest-credit student).
- `src/Main.java`: the driver program and the static array-processing methods.

## B. Class Descriptions

### Student
- **Fields:** `name`, `id`, `major`, `gpa`, `credits`. All are private.
- **Constructor:** takes `name`, `id`, `major`; sets `gpa = 0.0` and `credits = 0`.
- **Methods:**
  - getters and setters for all fields (`setGpa` and `setCredits` validate their input);
  - `addCredits(int c)`: adds credits if `c > 0`;
  - `updateGPA(double newGPA)`: sets the GPA through the validated setter;
  - `isHonors()`: returns `true` if `gpa >= 3.5`;
  - `toString()`: returns a readable summary of the student.

### Course
- **Fields:** `courseName`, `instructor`, `students[]` (array of `Student`).
- **Composition:** a `Course` owns its `Student[]` array. Students are created outside and inserted into the course, so the course "has" students.
- **Constructor:** takes `courseName`, `instructor`, and the array size.
- **Methods:**
  - `addStudent(Student s, int index)`: inserts into the array, checking for null, out-of-range index, and occupied slots;
  - `courseAverageGPA()`: average GPA of enrolled students (0.0 if none);
  - `highestCreditStudent()`: student with the most credits (or `null`);
  - `toString()`: course summary.

## C. Instructions to Compile and Run

From the `src` folder:

```bash
cd src
javac *.java
java Main
```

## D. Screenshots

<!-- Add screenshots of the program output to docs/screenshots/ and reference them here, e.g.: -->
<!-- ![Student details](docs/screenshots/output1.png) -->

_TODO: add screenshots of the program output._

## E. Reflection

<!-- Write 1-2 paragraphs in your own words: what you learned, challenges you faced, and the benefits of encapsulation and OOP. -->

_TODO: write your reflection._
