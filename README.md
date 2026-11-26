# Stack Implementation Using Singly Linked List

A clean, beginner-friendly Java implementation of a **Stack** data structure built from scratch using a manually created **Singly Linked List** — without using Java's built-in `Stack`, `ArrayList`, `LinkedList`, or any Java Collection Framework classes.

---

## Assignment Details

| Field | Details |
| :--- | :--- |
| **Project Title** | Stack Implementation Using Singly Linked List |
| **Subject** | Data Structures and Algorithms (DSA) |
| **Language** | Java |
| **Difficulty** | Medium |
| **Author** | Gaurav Kumar |
| **GitHub Account** | [@gauravbaghel18](https://github.com/gauravbaghel18) |
| **Repository URL** | [https://github.com/gauravbaghel18/Java-Stack-Using-LinkedList](https://github.com/gauravbaghel18/Java-Stack-Using-LinkedList) |

---

## Project Description

A **Stack** is a linear data structure that stores elements dynamically. Instead of using a fixed-size array (which can suffer from Stack Overflow when full), this project implements the Stack using a **Singly Linked List** composed of custom `Node` objects.

By inserting and deleting nodes only at the `top` (head) of the linked list, every core stack operation (`push`, `pop`, `peek`, `isEmpty`, `size`) runs in **$O(1)$ constant time**, and the stack can grow or shrink dynamically at runtime.

---

## LIFO Principle

A Stack follows the **LIFO (Last In, First Out)** principle:
- The **last** element inserted (`push`) into the stack is the **first** element removed (`pop`).
- Think of a stack of plates: you always place a new plate on top and remove the topmost plate first.

---

## Stack Diagram (ASCII)

After pushing `10`, `20`, and `30` in order:

```text
  push(10) -> push(20) -> push(30)

        top
         |
         v
      +------+------+      +------+------+      +------+------+
      |  30  | next | ---> |  20  | next | ---> |  10  | next | ---> null
      +------+------+      +------+------+      +------+------+
      (Last In / First Out)                     (First In / Last Out)
```

When `pop()` is called:
1. `30` is read from `top.data`.
2. `top` moves to `top.next` (which points to `20`).
3. `size` is decremented from `3` to `2`.

```text
        top
         |
         v
      +------+------+      +------+------+
      |  20  | next | ---> |  10  | next | ---> null
      +------+------+      +------+------+
```

---

## Features

- Pure manual implementation using `Node` and `Stack` classes (no `java.util` collections).
- Dynamic memory allocation with no fixed capacity limit.
- Handles empty-stack edge cases cleanly (`"Stack Underflow"` on `pop()` when empty).
- Clear top-to-bottom visual display using arrows (`30 -> 20 -> 10 -> null`).
- Includes 4 DSA challenge problems solved using the custom `Stack`:
  1. Reverse a String
  2. Palindrome Checker
  3. In-place Stack Reversal using another Stack
  4. Find Middle Element (returning upper middle for even lengths)
- Beginner-friendly, well-commented code ready for college submission and viva explanation.

---

## Project Structure

```text
Stack-Using-LinkedList/
│
├── src/
│   ├── Node.java              # Node class (int data, Node next)
│   ├── Stack.java             # Custom Singly Linked List Stack
│   ├── Main.java              # Main driver testing required operations & challenges
│   └── StackChallenges.java   # Solutions for the 4 additional DSA challenges
│
├── README.md                  # Project documentation
├── .gitignore                 # Ignores compiled .class files, build dirs, and IDE files
└── LICENSE                    # MIT License
```

---

## Required Operations

| Method | Description |
| :--- | :--- |
| `push(int data)` | Creates a new `Node`, links `newNode.next` to `top`, updates `top = newNode`, and increments `size`. |
| `pop()` | Checks `isEmpty()`; if empty, prints `"Stack Underflow"` and returns `-1`. Otherwise, removes `top`, updates `top = top.next`, decrements `size`, and returns the removed value. |
| `peek()` | Returns `top.data` without removing the node. Prints `"Stack is empty"` and returns `-1` if empty. |
| `isEmpty()` | Returns `true` if `top == null`, otherwise `false`. |
| `size()` | Returns the `size` counter tracking the number of elements in the stack. |
| `display()` | Traverses from `top` to `null` and prints elements connected by `->` arrows. |

---

## Time & Space Complexity

### Time Complexity Table

| Operation | Time Complexity | Explanation |
| :--- | :--- | :--- |
| `push(int data)` | $O(1)$ | Inserts a new node directly at `top` without shifting elements. |
| `pop()` | $O(1)$ | Removes the `top` node by updating one pointer (`top = top.next`). |
| `peek()` | $O(1)$ | Reads `top.data` directly. |
| `isEmpty()` | $O(1)$ | Checks `top == null`. |
| `size()` | $O(1)$ | Returns the maintained `size` field. |
| `display()` | $O(n)$ | Traverses all $n$ nodes from `top` to `null`. |

### Space Complexity

- **Core Stack:** $O(n)$ where $n$ is the number of elements currently stored in the stack (each element allocates one `Node` with `data` and `next`).
- **Auxiliary Space per Core Operation:** $O(1)$ extra space for `push`, `pop`, `peek`, `isEmpty`, `size`, and `display`.

---

## How to Compile and Run

1. **Clone the repository (or open the project folder):**
   ```bash
   git clone https://github.com/gauravbaghel18/Java-Stack-Using-LinkedList.git
   cd Java-Stack-Using-LinkedList
   ```
2. **Compile all Java source files:**
   ```bash
   javac -d out src/*.java
   ```
   *(On Windows Command Prompt or PowerShell, if `src/*.java` wildcard is not expanded, run:)*
   ```powershell
   javac -d out src\Node.java src\Stack.java src\StackChallenges.java src\Main.java
   ```
3. **Run the main program:**
   ```bash
   java -cp out Main
   ```
4. *(Optional)* Run only the additional challenges standalone:
   ```bash
   java -cp out StackChallenges
   ```

---

## Sample Output

```text
===== STACK USING SINGLY LINKED LIST =====

Operation: push(10)
Pushed 10 onto the stack.

Operation: push(20)
Pushed 20 onto the stack.

Operation: push(30)
Pushed 30 onto the stack.

Operation: display()
Stack (top -> bottom): 30 -> 20 -> 10 -> null

Operation: peek()
Top element: 30

Operation: pop()
Popped element: 30

Operation: display()
Stack (top -> bottom): 20 -> 10 -> null

Operation: size()
Current stack size: 2

Operation: isEmpty()
Is stack empty? false

Operation: pop()
Popped element: 20

Operation: pop()
Popped element: 10

Operation: isEmpty()
Is stack empty? true

Operation: pop() on an empty stack
Stack Underflow

================ ADDITIONAL CHALLENGES ================

--- Challenge 1: Reverse a String ---
Input: Hello
Output: olleH
Input: DataStructures
Output: serutcurtSataD

--- Challenge 2: Palindrome Checker ---
madam -> Palindrome
hello -> Not a Palindrome

--- Challenge 3: Reverse Stack Elements ---
Original Stack (top -> bottom): 40 -> 30 -> 20 -> 10 -> null
Reversed Stack (top -> bottom): 10 -> 20 -> 30 -> 40 -> null

--- Challenge 4: Find Middle Element ---
Odd-sized Stack (top -> bottom): 50 -> 40 -> 30 -> 20 -> 10 -> null
Middle element (size = 5): 30
Even-sized Stack (top -> bottom): 40 -> 30 -> 20 -> 10 -> null
Upper middle element (size = 4): 20
Empty stack check -> Stack is empty. No middle element.
```

---

## Additional Challenge Solutions

All four challenges are implemented in `src/StackChallenges.java` using the custom `Stack` class:

1. **Reverse a String (`reverseString`)**
   - Pushes each character (`char` widened to `int`) onto the custom `Stack`, then pops each character into a `char[]` array. Because of LIFO order, characters come out reversed.
   - **Complexity:** $O(n)$ time, $O(n)$ space.

2. **Palindrome Checker (`isPalindrome`)**
   - Pushes every character of the input string onto the `Stack`, then compares each popped character (reversed order) with characters from left to right. If all match, the string is a palindrome.
   - **Complexity:** $O(n)$ time, $O(n)$ space.

3. **Reverse Stack Elements (`reverseStack`)**
   - Reverses the stack **in-place** using **one auxiliary `Stack`** (`auxStack`). For each position `i`, the current top is popped and saved, the remaining `n - 1 - i` elements are moved to `auxStack`, the saved element is pushed back to the bottom of the remaining section, and the elements are moved back from `auxStack`.
   - **Complexity:** $O(n^2)$ time, $O(n)$ space.

4. **Find Middle Element (`findMiddle`)**
   - Uses the **Slow and Fast Pointer** technique directly on the linked list starting at `top`. `slow` moves 1 node per step while `fast` moves 2 nodes per step (`while (fast != null && fast.next != null)`).
   - **Even Number of Elements (Upper Middle):** For a 4-element stack `40 -> 30 -> 20 -> 10` (indices `0, 1, 2, 3` from `top`), the two middle elements are `30` (lower middle, index `1`) and `20` (upper middle, index `2`). Because `slow` advances `size / 2` steps from `top`, this method returns the **upper middle** (`20`) without modifying the stack.
   - **Complexity:** $O(n)$ time, $O(1)$ extra space.

---

## Technologies Used

- **Language:** Java (tested on JDK 25)
- **Concepts:** Singly Linked List, Stack (LIFO), Slow & Fast Pointers, Algorithm Complexity Analysis

---

## Author

**Gaurav Kumar**  
GitHub Account: [@gauravbaghel18](https://github.com/gauravbaghel18)  
Repository: [https://github.com/gauravbaghel18/Java-Stack-Using-LinkedList](https://github.com/gauravbaghel18/Java-Stack-Using-LinkedList)
