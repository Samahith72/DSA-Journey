
# WIN #167 — 2073. Time Needed to Buy Tickets

[LeetCode Problem](https://leetcode.com/problems/time-needed-to-buy-tickets/)

**Difficulty:** Easy  
**Topics:** Array, Queue, Simulation

---

## Problem Statement

There are `n` people standing in a queue to buy tickets. The person at position `i` wants to buy `tickets[i]` tickets.

Each person takes exactly one second to buy one ticket.

The queue follows these rules:

1. The person at the front buys one ticket.
2. If they still need more tickets, they move to the back of the queue.
3. Otherwise, they leave the queue.

Given an integer array `tickets` and an integer `k`, return the total time required for the person at position `k` to finish buying all their tickets.

### Example 1

**Input:**
```text
tickets = [2,3,2], k = 2
```

**Output:**
```text
6
```

**Explanation:** The person at index `2` needs two tickets. They finish buying their tickets after 6 seconds.

### Example 2

**Input:**
```text
tickets = [5,1,1,1], k = 0
```

**Output:**
```text
8
```

**Explanation:** The person at index `0` needs five tickets. After 8 seconds, they finish buying all their tickets.

---

## Core Idea

Use **Queue Simulation**.

The problem describes a first-in-first-out queue where every person buys one ticket per turn.

Instead of calculating the time directly, simulate the queue using a `Queue` that stores people's original indices.

The approach:

1. Insert every person's index into the queue.
2. Process the person at the front.
3. Decrease their remaining ticket count by one.
4. Increment the total time.
5. If they still need tickets, move them to the back of the queue.
6. Continue until the person at index `k` finishes.

The important condition is:

```java
while(tickets[k] > 0)
```

We only need to simulate the process until the target person has purchased all their tickets.

---

## Java Solution

```java
class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> queue = new LinkedList<>();

        int time = 0;

        for(int i=0;i<tickets.length;i++){
            queue.offer(i);
        }

        while(tickets[k] > 0){
            int person = queue.poll();

            tickets[person] = tickets[person] -1;
            time++;

            if(tickets[person] > 0){
                queue.offer(person);
            }
        }

        return time;
    }
}
```

---

## Step-by-Step Explanation

### 1. Create a queue

```java
Queue<Integer> queue = new LinkedList<>();
```

The queue stores the original indices of people rather than their ticket counts.

This allows us to access and update each person's remaining tickets directly in the `tickets` array.

### 2. Initialize the time counter

```java
int time = 0;
```

Every ticket purchase takes one second.

This variable tracks the total time elapsed.

### 3. Insert all people into the queue

```java
for(int i=0;i<tickets.length;i++){
    queue.offer(i);
}
```

Insert each person's index into the queue.

For example:

```text
tickets = [2,3,2]

queue = [0,1,2]
```

### 4. Simulate ticket purchases

```java
while(tickets[k] > 0){
    int person = queue.poll();

    tickets[person] = tickets[person] - 1;
    time++;
```

Continue while the target person still needs tickets.

For each turn:

- Remove the person at the front.
- Decrease their remaining ticket count.
- Increase the elapsed time by one second.

### 5. Move the person to the back if necessary

```java
if(tickets[person] > 0){
    queue.offer(person);
}
```

If the person still needs tickets, they return to the back of the queue.

Otherwise, they leave permanently.

### 6. Return the total time

```java
return time;
```

Once the target person's ticket count reaches zero, the loop stops and the elapsed time is returned.

---

## Dry Run

**Input:**

```text
tickets = [2,3,2]
k = 2
```

Initial state:

```text
queue = [0,1,2]
tickets = [2,3,2]
time = 0
```

| Time | Person | Remaining Tickets | Queue After Turn |
|---:|---:|---|---|
| 1 | 0 | `[1,3,2]` | `[1,2,0]` |
| 2 | 1 | `[1,2,2]` | `[2,0,1]` |
| 3 | 2 | `[1,2,1]` | `[0,1,2]` |
| 4 | 0 | `[0,2,1]` | `[1,2]` |
| 5 | 1 | `[0,1,1]` | `[2,1]` |
| 6 | 2 | `[0,1,0]` | `[1]` |

At time `6`, the person at index `2` has purchased all their tickets.

The loop terminates.

**Output:**
```text
6
```

---

## Edge Cases

| Input | Output | Reason |
|---|---:|---|
| `tickets = [1], k = 0` | `1` | Only one ticket needs to be purchased |
| `tickets = [5,1,1,1], k = 0` | `8` | Target person needs five tickets |
| `tickets = [2,3,2], k = 0` | `4` | Target finishes after four seconds |
| `tickets = [2,3,2], k = 2` | `6` | Target finishes after six seconds |
| `tickets = [1,1,1], k = 2` | `3` | Every person buys one ticket |

---

## Complexity Analysis

Let `n` be the number of people and `T` be the total number of seconds required for the target person to finish.

- **Time Complexity:** `O(T)` — each ticket purchase requires one queue operation, and the simulation stops when the target finishes.
- **Space Complexity:** `O(n)` — the queue stores the indices of people who are still waiting.

---

## Pattern Recognition

**Queue Simulation**

When a problem describes people taking turns in a first-in-first-out order, a queue is a natural data structure.

The important operations are:

- `poll()` to process the person at the front.
- `offer()` to move a person to the back.
- A condition to determine when the simulation should stop.

---

## Key Takeaway

A queue can directly simulate a real-world ticket-buying process.

Store people's indices, process one ticket per turn, and move people who still need tickets to the back.

**Remember:** Stop the simulation as soon as the target person's remaining ticket count becomes zero.
