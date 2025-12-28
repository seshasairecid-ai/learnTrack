# Design Notes – LearnTrack


## 1. Why ArrayList was used instead of arrays

ArrayList was used to store Students, Courses, and Enrollments because:

- The number of objects is not known in advance
- Data grows dynamically during runtime
- No manual resizing is required

Using arrays would require:
- Fixed size
- Manual copying when resizing
- More complex code

ArrayList provides a cleaner and more flexible solution.


## 2. Where static members are used and why

Static members are used in the IdGenerator class:

- studentIdCounter
- courseIdCounter
- enrollmentIdCounter

These values must be shared across the whole application so that:

- Every new Student gets a unique ID
- Every new Course gets a unique ID
- Every new Enrollment gets a unique ID

Static ensures there is only one copy of each counter in memory.


## 3. Where inheritance is used and its benefit

Inheritance is used between:

Person → Student

A Student is a type of Person, so common fields like:
- id
- firstName
- lastName
- email

are placed in the Person class.

The Student class adds:
- batch
- active

This avoids duplicate fields and keeps the design clean and easy to maintain.


## 4. Clean Code principles followed

### Small methods
Each method performs a single task.  
Examples:
- addStudentWithEmail
- fetchCourseById
- updateEnrollmentStatus

This makes code easier to read and test.


### Meaningful names
Methods and classes use clear and descriptive names.

Good examples:
- addStudent
- findCourseById
- listStudents

Bad names like fun1 or doWork are avoided.

Clear naming makes the system easier to understand and maintain.


## 5. Why layers are separated

The application uses layers to keep responsibilities clear:

Menu Layer – handles user input  
InputValidator – validates user input  
Service Layer – business rules  
Repository Layer – stores data  
Model Layer – represents data

This separation makes the system:
- Easier to extend
- Easier to debug
- Easier to test
