# Problem Solver

A repository dedicated to solving problems using Java 25 LTS, following best practices and clean code principles.

## Overview

This repository contains solutions to various LeetCode problems, organized by category. Each solution includes:

- Clean code
- Complexity analysis
- Multiple approaches when applicable

## Prerequisites

- **Java 25 LTS** (or later)
- **Maven 3.6+** (for dependency management and building)

## Project Structure

```bash
problem-solver/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── problemsolver/
│   │               ├── arrays/
│   │               │   └── twosum/
│   │               │       └── Solution.java
│   │               ├── strings/
│   │               ├── graphs/
│   │               ├── dynamicprogramming/
│   │               ├── trees/
│   │               └── utils/
│   └── test/
│       └── java/
│           └── com/
│               └── problemsolver/
│                   ├── arrays/
│                   │   └── twosum/
│                   │       └── SolutionTest.java
│                   └── ...
├── .cursorrules
├── pom.xml
└── README.md
```

## Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd problem-solver
```

### 2. Build the Project

```bash
mvn clean compile
```

### 3. Run Tests

```bash
mvn test
```

### 4. Format Code

```bash
mvn spotless:apply
```

## Running LeetCode Problems

### Running a Specific Solution

Each problem solution can be run directly from the command line or through your IDE:

**From Command Line:**

```bash
# Compile
mvn compile

# Run a specific solution (example)
java -cp target/classes com.problemsolver.arrays.twosum.Solution
```

## Testing

All solutions include comprehensive test cases using JUnit 5. Run tests with:

```bash
# Run all tests
mvn test

# Run tests for a specific package
mvn test -Dtest=com.problemsolver.arrays.twosum.SolutionTest

# Run with coverage
mvn test jacoco:report
```

## Code Standards

This project follows strict coding standards defined in `.cursorrules`. Key principles:

- **KISS**: Keep It Simple, Stupid - prefer simple, readable solutions
- **SOLID**: Follow clean architecture principles
- **Java 25 LTS**: Use modern Java features appropriately
- **Exception Handling**: Catch specific exceptions, avoid broad catches
- **String Formatting**: Use `.formatted()` or string templates
- **Testing**: Comprehensive tests with edge cases
- **Documentation**: Clear JavaDoc with complexity analysis

**Important**: Always run `mvn spotless:apply` before committing code to ensure formatting compliance.

## Problem Categories

Problems are organized by category:

- **Arrays**: Array manipulation, two pointers, sliding window
- **Strings**: String processing, pattern matching
- **Graphs**: Graph traversal, shortest paths, cycles
- **Dynamic Programming**: Optimization problems, memoization
- **Trees**: Binary trees, BST operations, tree traversal
- **Linked Lists**: List manipulation, pointers
- **Math**: Mathematical algorithms and number theory
- **Backtracking**: Recursive problem solving
- **Greedy**: Greedy algorithms
- **Sorting**: Sorting algorithms and applications

## Contributing

1. Follow the coding standards in `.cursorrules`
2. Include comprehensive test cases
3. Document your approach and complexity analysis
4. Run `mvn spotless:apply` before committing
5. Write clear commit messages following the format:

   ```bash
   <category>: <problem name> - <brief description>
   
   - Implemented solution with O(n) time complexity
   - Added comprehensive test cases
   - Documented approach and edge cases
   ```

## License

This project is for educational purposes.
