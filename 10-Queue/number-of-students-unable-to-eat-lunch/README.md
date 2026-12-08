
# WIN #165 — 1700. Number of Students Unable to Eat Lunch

[LeetCode Problem](https://leetcode.com/problems/number-of-students-unable-to-eat-lunch/)

**Difficulty:** Easy  
**Topics:** Array, Stack, Queue, Simulation

---

## Problem Statement

The school cafeteria offers two types of sandwiches: circular and square.

Students stand in a queue, and each student has a preference for one type of sandwich:

- `0` represents a circular sandwich.
- `1` represents a square sandwich.

The sandwiches are placed in a stack. Students take sandwiches from the top of the stack one by one.

The process follows these rules:

1. If the student at the front of the queue prefers the sandwich at the top, they take it and leave the queue.
2. Otherwise, the student moves to the back of the queue.
3. If nobody in the queue wants the sandwich at the top, the process stops.

Return the number of students who are unable to eat.

### Example 1

**Input:**
```text
students = [1,1,0,0]
sandwiches = [0,1,0,1]
```

**Output:**
```text
0
```

**Explanation:** All students eventually receive their preferred sandwiches.

### Example 2

**Input:**
```text
students = [1,1,1,0,0,1]
sandwiches = [1,0,0,0,1,1]
```

**Output:**
```text
3
```

**Explanation:** Three students cannot get their preferred sandwiches because nobody remaining in the queue wants the sandwich at the top.

---

## Core Idea

Use **Queue Simulation with Rotation Counting**.

The students are arranged in a queue, so we use a `Queue` to simulate their movement.

The sandwiches are processed in their original order using an index.

The approach:

1. Insert all students into a queue.
2. Check whether the student at the front prefers the current sandwich.
3. If the preferences match, remove the student and move to the next sandwich.
4. Otherwise, move the student to the back of the queue.
5. Track how many consecutive students have been rotated without taking a sandwich.
6. If every remaining student has been rotated once without a match, stop the simulation.

The remaining queue size represents the number of students unable to eat.

---

## Java Solution

```java
class Solution {
    public int countStudents(int[] students, int[] sandwiches) {

        Queue<Integer> queue = new LinkedList<>();

        for(int student: students){
            queue.offer(student);
        }

        int index = 0;
        int rotation = 0;

        while(!queue.isEmpty()){
            if(queue.peek() == sandwiches[index]){
                queue.poll();
                index++;
                rotation = 0;
            }else{
                queue.offer(queue.poll());
                rotation++;

                if(rotation == queue.size()){
                    break;
                }
            }
        }

        return queue.size();
    }
}
```

---

## Step-by-Step Explanation

### 1. Create the student queue

```java
Queue<Integer> queue = new LinkedList<>();

for(int student: students){
    queue.offer(student);
}
```

Insert every student's sandwich preference into the queue.

For example:

```text
students = [1,1,0,0]

queue = [1,1,0,0]
```

### 2. Initialize tracking variables

```java
int index = 0;
int rotation = 0;
```

- `index` tracks the current sandwich.
- `rotation` counts how many consecutive students have moved to the back without taking the current sandwich.

### 3. Check the student at the front

```java
if(queue.peek() == sandwiches[index]){
    queue.poll();
    index++;
    rotation = 0;
}
```

If the student's preference matches the current sandwich:

- Remove the student using `poll()`.
- Move to the next sandwich by incrementing `index`.
- Reset the rotation counter because a student successfully received a sandwich.

### 4. Rotate the student

```java
else{
    queue.offer(queue.poll());
    rotation++;
}
```

If the preferences do not match:

- Remove the student from the front.
- Insert the student at the back.
- Increment the rotation counter.

This simulates the student moving to the end of the queue.

### 5. Detect when nobody can eat

```java
if(rotation == queue.size()){
    break;
}
```

If every remaining student has been rotated without taking the current sandwich, nobody in the queue wants it.

There is no reason to continue because the sandwich at the top cannot be consumed.

The simulation stops.

### 6. Return the remaining students

```java
return queue.size();
```

Every student remaining in the queue is unable to get a sandwich.

Therefore, return the queue size.

---

## Dry Run

**Input:**

```text
students = [1,1,1,0,0,1]
sandwiches = [1,0,0,0,1,1]
```

Initial state:

```text
queue = [1,1,1,0,0,1]
index = 0
rotation = 0
```

| Step | Front Student | Sandwich | Action | Queue |
|---|---:|---:|---|---|
| 1 | 1 | 1 | Takes sandwich | `[1,1,0,0,1]` |
| 2 | 1 | 0 | Rotate | `[1,0,0,1,1]` |
| 3 | 1 | 0 | Rotate | `[0,0,1,1,1]` |
| 4 | 0 | 0 | Takes sandwich | `[0,1,1,1]` |
| 5 | 0 | 0 | Takes sandwich | `[1,1,1]` |
| 6 | 1 | 0 | Rotate | `[1,1,1]` |
| 7 | 1 | 0 | Rotate | `[1,1,1]` |
| 8 | 1 | 0 | Rotate | `[1,1,1]` |

After three consecutive rotations:

```text
rotation = 3
queue.size() = 3
```

The stopping condition is satisfied:

```java
rotation == queue.size()
```

Nobody wants the current sandwich, which is `0`.

The remaining queue is:

```text
[1,1,1]
```

**Output:**
```text
3
```

---

## Edge Cases

| Scenario | Expected Result | Reason |
|---|---:|---|
| All students get their preferred sandwiches | `0` | Queue becomes empty |
| All students prefer `0`, but top sandwich is `1` | Number of students | Nobody can take the sandwich |
| All students prefer `1`, but top sandwich is `0` | Number of students | Nobody can take the sandwich |
| Only one student with a matching preference | `0` | Student takes the sandwich |
| Only one student with a different preference | `1` | Student cannot eat |

---

## Complexity Analysis

Let `n` be the number of students.

- **Time Complexity:** `O(n²)` — in the worst case, students may need to rotate through the queue repeatedly before a sandwich is consumed. Each rotation takes `O(1)`.
- **Space Complexity:** `O(n)` — the queue stores all students' preferences.

---

## Pattern Recognition

**Queue Simulation + Rotation Detection**

This problem demonstrates how queues can simulate real-world waiting-line behavior.

The important observation is that repeatedly rotating students is unnecessary once every remaining student has rejected the current sandwich.

The rotation counter detects this condition and prevents an infinite loop.

---

## Key Takeaway

Use a queue to simulate student movement and an index to track the current sandwich.

If a student prefers the current sandwich, remove them. Otherwise, rotate them to the back.

**Remember:** If every remaining student has been rotated once without taking the current sandwich, the process must stop.
