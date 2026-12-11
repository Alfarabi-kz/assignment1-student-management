# Assignment 1: Object-Oriented Student Management System

**Author:** Alfarabi Suleimenov

## A. Project Overview

This project is a small Java program for managing students and a course. It consists of three classes:

- `Student` – stores information about one student.
- `Course` – stores a course and an array of students.
- `Main` – the driver program that creates objects and tests all methods.

**Purpose:** to store student data safely, update GPA and credits, and calculate statistics (average GPA, student with the most credits, top student, number of honors students, total credits).

**Topics used in the project:**

| Topic | Where it is used |
|---|---|
| Variables and data types | `String`, `int`, `double`, `boolean` |
| Conditions | `if / else` in `addStudent`, `addCredits`, `updateGPA`, `isHonors` |
| Loops | `for` loops in `Course` and in the static methods of `Main` |
| Arrays | `Student[] students` in `Course`, `Student[] all` in `Main` |
| Classes, objects, constructors | `Student`, `Course`, objects created in `Main` |
| Encapsulation | all fields are `private`, accessed only by getters and setters |
| Composition | `Course` contains an array of `Student` objects |

## B. Class Descriptions

### Student

**Fields (all private):** `name`, `id`, `major`, `gpa`, `credits`.

**Constructor:** `Student(String name, String id, String major)` sets name, id and major; `gpa` starts at `0.0` and `credits` at `0`.

**Methods:**
- Getters and setters for every field.
- `addCredits(int c)` – adds `c` credits (only if `c > 0`, otherwise prints an error).
- `updateGPA(double newGPA)` – sets a new GPA (only between 0.0 and 4.0, otherwise prints an error).
- `isHonors()` – returns `true` if GPA is 3.5 or higher.
- `toString()` – returns the student's data as text.

### Course

**Fields (all private):** `courseName`, `instructor`, `students` (array of `Student`).

**Constructor:** `Course(String courseName, String instructor, int size)` creates an empty array of the given size.

**Methods:**
- `addStudent(Student s, int index)` – puts a student into the array; prints an error if the student is `null` or the index is out of range.
- `courseAverageGPA()` – returns the average GPA of the students in the course (`0.0` if there are none).
- `highestCreditStudent()` – returns the student with the most credits.
- `toString()` – returns a short summary of the course.

**Composition:** `Course` *has* an array of `Student` objects. The course works with students only through their public methods (`getGpa()`, `getCredits()`), never through their private fields.

### Main

Creates five students, sets their GPA and credits, prints them, creates a `Course` and adds the students to it. It also contains three static methods that process the array of students:

- `getTopStudent(Student[] arr)` – student with the highest GPA.
- `countHonors(Student[] arr)` – number of students with GPA ≥ 3.5.
- `totalCredits(Student[] arr)` – sum of all credits.

At the end it calls methods with wrong values (invalid index, invalid GPA, negative credits) to show error handling.

## C. How to Compile and Run

```bash
cd src
javac *.java
java Main
```

## D. Screenshots

Output of the program:

![Program output](docs/screenshots/program-output.png)

The output shows the list of students, the course information, the results of the three static methods, and the error messages.


## E. Reflection

In this assignment I learned how to create classes in Java and connect them together. I learned that fields should be `private`, and that we use getters and setters to work with them. I also learned composition: the `Course` class has an array of `Student` objects inside it. I practiced loops, conditions and arrays to find the average GPA, the student with the most credits and the number of honors students.

It was difficult to work with empty places in the array (`null`), because the program can crash if we do not check them. I also made some mistakes in my code, like using the wrong type in a setter and a wrong assignment in `updateGPA`, but I fixed them. In addition, I learned how to use Git and GitHub.

Encapsulation is useful because it protects the data. For example, GPA can be changed only through `updateGPA`, which checks that it is between 0 and 4. So the object cannot have a wrong value.