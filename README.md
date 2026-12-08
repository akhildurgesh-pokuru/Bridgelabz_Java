# Java Data Structures and Algorithms

## Overview

This repository contains Java programs developed as part of the BridgeLabz Java training program. The main objective is to understand fundamental data structures, implement various algorithms, analyze their performance, and develop efficient solutions to programming problems.

The programs are organized into separate folders based on their respective data structures and algorithmic concepts for easy understanding and navigation.

## Repository Structure

```
Bridgelabz_Java/
└── src/
    └── main/
        └── java/
            ├── Java-Complexity/
            ├── Java-LinkedList/
            ├── Java-Searching/
            ├── Java-Sorting/
            └── Java-Stack-Queue-Hashmap/
```

## Topics Covered

### 1. Java Complexity Analysis

Understanding the efficiency of algorithms based on their execution time and memory consumption. Complexity analysis helps in selecting suitable algorithms for different programming problems.

**Concepts:**

- Time complexity
- Space complexity
- Big O notation
- Big Omega notation
- Big Theta notation
- Best-case, average-case and worst-case complexity
- Algorithm performance analysis
- Execution time measurement
- Comparison of algorithm efficiency

**Common Time Complexities:**

| Complexity | Name | Example |
|---|---|---|
| O(1) | Constant | Accessing an array element |
| O(log n) | Logarithmic | Binary search |
| O(n) | Linear | Linear search |
| O(n log n) | Linearithmic | Merge sort |
| O(n²) | Quadratic | Bubble sort |
| O(2ⁿ) | Exponential | Naive recursive Fibonacci |
| O(n!) | Factorial | Generating all permutations |

**Use Cases:**

- Comparing execution time of algorithms
- Analyzing searching and sorting algorithms
- Comparing iterative and recursive approaches
- Measuring algorithm performance for different input sizes
- Identifying inefficient code
- Optimizing time and memory consumption

### 2. Java Linked List

Understanding dynamic data structures in which elements are stored as nodes and connected through references.

**Concepts:**

- Node creation
- Singly linked list
- Doubly linked list
- Circular linked list
- Head and tail references
- Insertion and deletion
- Linked list traversal
- Searching elements
- Updating node values
- Reversing linked lists

**Use Cases:**

- Student record management system
- Employee management system
- Inventory management system
- Music playlist management
- Browser history management
- Task scheduling system
- Round-robin scheduling
- Dynamic data storage

**Comparison of Linked Lists:**

| Type | Description |
|---|---|
| Singly Linked List | Each node points to the next node |
| Doubly Linked List | Each node points to both previous and next nodes |
| Circular Linked List | The last node points back to the first node |

### 3. Java Searching

Understanding different searching techniques used to locate specific elements within a collection of data.

**Concepts:**

- Linear search
- Binary search
- Iterative searching
- Recursive searching
- Searching in arrays
- Searching in strings
- Searching in sorted and unsorted data
- Searching algorithm optimization

**Searching Algorithm Comparison:**

| Algorithm | Best Case | Average Case | Worst Case |
|---|---|---|---|
| Linear Search | O(1) | O(n) | O(n) |
| Binary Search | O(1) | O(log n) | O(log n) |

Binary search requires sorted data, whereas linear search can work with both sorted and unsorted data.

**Use Cases:**

- Finding a specific element in an array
- Searching student records
- Finding an employee by ID
- Searching products in an inventory
- Finding the first and last occurrence of an element
- Searching for missing numbers
- Searching within sorted datasets
- Finding specific characters in strings

### 4. Java Sorting

Understanding different sorting algorithms used to arrange data in ascending or descending order.

**Concepts:**

- Bubble sort
- Selection sort
- Insertion sort
- Merge sort
- Quick sort
- Heap sort
- Counting sort
- Stable and unstable sorting
- In-place sorting
- Divide and conquer technique
- Sorting algorithm performance comparison

**Sorting Algorithm Comparison:**

| Algorithm | Best Case | Average Case | Worst Case |
|---|---|---|---|
| Bubble Sort (Optimized) | O(n) | O(n²) | O(n²) |
| Selection Sort | O(n²) | O(n²) | O(n²) |
| Insertion Sort | O(n) | O(n²) | O(n²) |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) |
| Quick Sort | O(n log n) | O(n log n) | O(n²) |
| Heap Sort | O(n log n) | O(n log n) | O(n log n) |
| Counting Sort | O(n+k) | O(n+k) | O(n+k) |

Here, n represents the number of elements and k represents the range of input values in counting sort.

**Use Cases:**

- Sorting student marks
- Sorting employee salaries
- Arranging products based on price
- Sorting names alphabetically
- Sorting numerical datasets
- Ranking students based on performance
- Organizing customer records
- Comparing algorithm execution times

### 5. Java Stack, Queue and HashMap

Understanding commonly used data structures for managing sequential data, processing requests and storing key-value pairs efficiently.

#### Stack

A stack follows the Last In, First Out (LIFO) principle, where the last element inserted is the first element removed.

**Concepts:**

- Stack implementation
- Push operation
- Pop operation
- Peek operation
- Stack overflow and underflow
- Stack using arrays
- Stack using linked lists
- Stack implementation using Java collections

**Use Cases:**

- Balanced parentheses verification
- Expression evaluation
- Reversing strings
- Undo and redo operations
- Browser back navigation
- Function call management
- Infix, prefix and postfix expressions
- Stock span problem

#### Queue

A queue generally follows the First In, First Out (FIFO) principle, where the first element inserted is the first element removed.

**Concepts:**

- Queue implementation
- Enqueue operation
- Dequeue operation
- Front and rear references
- Circular queue
- Priority queue
- Double-ended queue (Deque)
- Queue using arrays and linked lists

**Use Cases:**

- Customer service management
- Printer job scheduling
- CPU task scheduling
- Ticket booking system
- Request processing
- Hospital patient management
- Round-robin scheduling
- Message processing systems

#### HashMap

A HashMap stores data in the form of key-value pairs and provides efficient insertion, deletion and retrieval operations through hashing.

**Concepts:**

- Key-value pairs
- Hashing
- Hash functions
- Hash collisions
- Insertion and deletion
- Searching using keys
- Traversing HashMap entries
- Frequency mapping
- Duplicate key handling

**Commonly Used Methods:**

| Method | Description |
|---|---|
| put() | Inserts or updates a key-value pair |
| get() | Retrieves the value associated with a key |
| remove() | Removes a key-value pair |
| containsKey() | Checks whether a key exists |
| containsValue() | Checks whether a value exists |
| keySet() | Returns the collection of keys as a set |
| values() | Returns a collection of values |
| entrySet() | Returns the set of key-value entries |
| getOrDefault() | Returns a default value if the key is absent |
| size() | Returns the number of entries |

**Use Cases:**

- Counting character frequency
- Counting word frequency
- Finding duplicate elements
- Two-sum problem
- Student record management
- Employee ID mapping
- Product inventory management
- Finding common elements between arrays

## Data Structure Comparison

| Data Structure | Working Principle | Common Application |
|---|---|---|
| Array | Indexed storage | Fixed-size data storage |
| Linked List | Connected nodes | Dynamic data storage |
| Stack | LIFO | Undo and redo operations |
| Queue | FIFO | Task scheduling |
| HashMap | Key-value mapping | Efficient data retrieval |
| Priority Queue | Priority-based processing | Task prioritization |

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Programming language |
| JDK | Java development and execution |
| Java Collections Framework | Built-in data structure implementations |
| IDE | Writing, debugging and executing programs |
| Git | Version control |
| GitHub | Source code management |

## How to Run

1. Clone the repository.

2. Switch to the data structure branch.

```bash
git checkout feature/dataStructure
```

3. Navigate to the required topic folder.

4. Compile the Java program.

```bash
javac FileName.java
```

5. Execute the compiled program.

```bash
java FileName
```

Replace `FileName` with the actual Java class name. These commands assume standalone Java programs without additional dependencies or package-specific compilation.

## Coding Practices

- Meaningful variable, method and class names.
- Proper indentation and code formatting.
- Modular and reusable code implementation.
- Efficient selection of data structures.
- Time and space complexity optimization.
- Proper handling of edge cases.
- Input validation and exception handling.
- Avoiding unnecessary loops and operations.
- Maintaining consistent naming conventions.
- Comparing algorithm performance for different input sizes.

## Learning Outcomes

- Developed a strong understanding of fundamental data structures.
- Learned to analyze time and space complexity.
- Understood the working principles of searching and sorting algorithms.
- Gained practical knowledge of singly, doubly and circular linked lists.
- Understood LIFO and FIFO operations through stacks and queues.
- Learned efficient data retrieval using HashMap.
- Improved logical thinking and algorithmic problem-solving skills.
- Developed the ability to select appropriate data structures for real-world problems.
- Understood the importance of algorithm optimization.
- Built a strong foundation for advanced data structures, competitive programming and technical interviews.

## Conclusion

This repository represents the Data Structures and Algorithms phase of the BridgeLabz Java training program. It provides a structured approach to understanding data organization, algorithm implementation and performance analysis through practical programming exercises.

The knowledge gained through these concepts establishes a strong foundation for developing efficient, scalable and optimized Java applications.
