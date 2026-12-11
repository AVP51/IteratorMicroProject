# Iterator via Inner Class
### Java Micro Project – Assigned Statement No. 36

## Student Details

- **Name:** [AKSHARA_PATIL]
- **USN:** 2BL25CS013
- **GitHub Username:** AVP51
- **Project Type:** Individual

## Problem Statement

Develop a small array-backed collection using a stack that provides a non-static inner iterator class. The iterator must implement `hasNext()` and `next()` methods to traverse the elements by directly accessing the private array of the outer class.

The project demonstrates how a non-static inner class can access the private members of its enclosing class.

## Objectives

- To implement a stack using an array.
- To understand non-static inner classes in Java.
- To demonstrate direct access to private members of an outer class.
- To implement iterator traversal using `hasNext()` and `next()`.
- To handle stack overflow, stack underflow and iterator exhaustion.

## OOP Concepts Used

| Concept | Implementation |
|---|---|
| Class and Object | `MyStack` and `MyStackDemo` classes |
| Encapsulation | Private array `arr` and variable `top` in `MyStack` |
| Inner Class | Non-static `StackIterator` class inside `MyStack` |
| Access to Private Members | `StackIterator` directly accesses the private array `arr` |
| Abstraction | Iterator traversal is provided through `hasNext()` and `next()` methods |

## Project Structure

```text
IteratorMicroProject/
├── README.md
├── .gitignore
├── src/
│   └── MyStackDemo.java
├── output/
│   ├── normal_output.png
│   └── error_output.png
└── report/
    └── project-report.pdf
```

## How to Compile and Run

Make sure Java JDK is installed.

Open the terminal in the project directory and execute:

```bash
javac -d . src/MyStackDemo.java
java MyStackDemo
```

## Sample Output

```text
----- PUSH OPERATIONS -----
10 pushed into stack.
20 pushed into stack.
30 pushed into stack.
40 pushed into stack.
50 pushed into stack.
Stack Overflow!

Stack elements (Top to Bottom):
50
40
30
20
10

----- ITERATOR TRAVERSAL -----
50
40
30
20
10
Iterator Error: No more elements available!

----- POP OPERATIONS -----
50 popped from stack.
40 popped from stack.
30 popped from stack.
20 popped from stack.
10 popped from stack.
Stack Error: Stack is empty!

Program completed successfully.
```

## Conclusion

This project demonstrates the implementation of an array-based stack and a non-static inner iterator class in Java. It shows how an inner class can directly access private members of its outer class. It also provides an understanding of iterator traversal and exception handling for boundary conditions.
