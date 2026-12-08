
# WIN #164 — 225. Implement Stack using Queues

[LeetCode Problem](https://leetcode.com/problems/implement-stack-using-queues/)

**Difficulty:** Easy  
**Topics:** Stack, Queue, Design

---

## Problem Statement

Implement a Last-In-First-Out (LIFO) stack using only two queues.

The implemented stack should support the following operations:

- `push(x)`: Pushes element `x` onto the stack.
- `pop()`: Removes and returns the element at the top of the stack.
- `top()`: Returns the element at the top without removing it.
- `empty()`: Returns `true` if the stack is empty, otherwise `false`.

You must use only standard queue operations.

---

## Core Idea

Use **Two Queues to Simulate Stack Behavior**.

A stack follows LIFO (Last In, First Out), whereas a queue follows FIFO (First In, First Out).

To make a queue behave like a stack, rearrange the elements whenever a new element is inserted.

The main idea is to always maintain the newest element at the front of `q1`.

When `push(x)` is called:

1. Move all existing elements from `q1` to `q2`.
2. Insert the new element into `q1`.
3. Move all elements back from `q2` to `q1`.

This ensures that the most recently inserted element always stays at the front.

Therefore, `pop()` and `top()` can directly operate on the front of `q1`.

---

## Java Solution

```java
class MyStack {

    private Queue<Integer> q1;
    private Queue<Integer> q2;

    public MyStack() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }

    public void push(int x) {

        if(q1.isEmpty()){
            q1.offer(x);
        }else{
            while(!q1.isEmpty()){
                q2.offer(q1.poll());
            }

            q1.offer(x);

            while(!q2.isEmpty()){
                q1.offer(q2.poll());
            }
        }
    }

    public int pop() {
        return q1.poll();
    }

    public int top() {
        return q1.peek();
    }

    public boolean empty() {
        if(q1.isEmpty()){
            return true;
        }
        return false;
    }
}
```

---

## Step-by-Step Explanation

### 1. Declare two queues

```java
private Queue<Integer> q1;
private Queue<Integer> q2;
```

- `q1` is the main queue that maintains the stack order.
- `q2` is the temporary queue used to rearrange elements during insertion.

### 2. Initialize the queues

```java
public MyStack() {
    q1 = new LinkedList<>();
    q2 = new LinkedList<>();
}
```

Create two empty queues using Java's `LinkedList` implementation.

### 3. Implement push()

```java
public void push(int x) {

    if(q1.isEmpty()){
        q1.offer(x);
    }else{
        while(!q1.isEmpty()){
            q2.offer(q1.poll());
        }

        q1.offer(x);

        while(!q2.isEmpty()){
            q1.offer(q2.poll());
        }
    }
}
```

This is the most important operation.

Suppose the current queue is:

```text
q1 = [10, 20, 30]
```

We want to push `40`.

**Step 1:** Move all elements from `q1` to `q2`.

```text
q1 = []
q2 = [10, 20, 30]
```

**Step 2:** Insert the new element into `q1`.

```text
q1 = [40]
```

**Step 3:** Move all elements back from `q2` to `q1`.

```text
q1 = [40, 10, 20, 30]
q2 = []
```

Now the newest element is at the front.

### 4. Implement pop()

```java
public int pop() {
    return q1.poll();
}
```

Since the newest element is always at the front of `q1`, removing the front element behaves like popping from a stack.

### 5. Implement top()

```java
public int top() {
    return q1.peek();
}
```

`peek()` returns the front element without removing it.

Since the front represents the top of the stack, this operation works correctly.

### 6. Implement empty()

```java
public boolean empty() {
    if(q1.isEmpty()){
        return true;
    }
    return false;
}
```

If `q1` is empty, the stack contains no elements.

---

## Dry Run

Consider the following operations:

```text
push(10)
push(20)
push(30)
top()
pop()
top()
empty()
```

| Operation | q1 | q2 | Output |
|---|---|---|---|
| `push(10)` | `[10]` | `[]` | - |
| `push(20)` | `[20, 10]` | `[]` | - |
| `push(30)` | `[30, 20, 10]` | `[]` | - |
| `top()` | `[30, 20, 10]` | `[]` | `30` |
| `pop()` | `[20, 10]` | `[]` | `30` |
| `top()` | `[20, 10]` | `[]` | `20` |
| `empty()` | `[20, 10]` | `[]` | `false` |

The last inserted element is always at the front of `q1`.

Therefore, the queue successfully simulates stack behavior.

---

## Edge Cases

| Scenario | Expected Result | Reason |
|---|---|---|
| Push one element | Element becomes the top | First insertion |
| Push multiple elements | Latest element becomes the top | Queue rearrangement |
| Pop after multiple pushes | Returns latest inserted element | LIFO behavior |
| Call top() | Returns top without removing it | Uses `peek()` |
| Check empty stack | `true` | No elements exist |
| Pop the final element | Stack becomes empty | Queue is emptied |

---

## Complexity Analysis

Let `n` be the number of elements currently in the stack.

| Operation | Time Complexity | Explanation |
|---|---|---|
| `push(x)` | `O(n)` | Moves existing elements between two queues |
| `pop()` | `O(1)` | Removes the front element |
| `top()` | `O(1)` | Reads the front element |
| `empty()` | `O(1)` | Checks whether the main queue is empty |

**Space Complexity:** `O(n)` — both queues together store the stack elements.

---

## Pattern Recognition

**Data Structure Simulation**

This problem demonstrates how one data structure can be used to implement the behavior of another.

The important difference is:

- Stack: LIFO (Last In, First Out)
- Queue: FIFO (First In, First Out)

By rearranging the elements during insertion, the queue's front can always represent the stack's top.

---

## Key Takeaway

A queue can simulate a stack by rearranging elements whenever a new element is inserted.

In this implementation, `push()` takes `O(n)` time, while `pop()`, `top()`, and `empty()` take `O(1)` time.

**Remember:** Keep the newest element at the front of the main queue to achieve LIFO behavior.
