
# WIN #168 — 950. Reveal Cards In Increasing Order

[LeetCode Problem](https://leetcode.com/problems/reveal-cards-in-increasing-order/)

**Difficulty:** Medium  
**Topics:** Array, Queue, Sorting, Simulation

---

## Problem Statement

You are given an integer array `deck`, representing a deck of cards.

The cards are initially arranged in some order. You can perform the following operations repeatedly:

1. Reveal the card at the front of the deck and remove it.
2. If there are still cards remaining, move the next card from the front to the bottom of the deck.

The process continues until all cards are revealed.

Return an ordering of the deck such that the revealed cards appear in increasing order.

### Example 1

**Input:**
```text
deck = [17,13,11,2,3,5,7]
```

**Output:**
```text
[2,13,3,11,5,17,7]
```

**Explanation:**

The reveal sequence is:

```text
2, 3, 5, 7, 11, 13, 17
```

### Example 2

**Input:**
```text
deck = [1,1000]
```

**Output:**
```text
[1,1000]
```

**Explanation:** The cards are revealed in increasing order.

---

## Core Idea

Use **Sorting + Queue Simulation**.

The challenge is to arrange the original deck so that revealing cards one by one produces an increasing sequence.

Instead of simulating the reveal process directly, reverse the idea:

1. Sort the cards in ascending order.
2. Create a queue containing all the indices of the result array.
3. For every sorted card:
   - Remove the front index from the queue.
   - Place the card at that index in the result array.
   - Move the next available index to the back of the queue.
4. Return the constructed result array.

The queue simulates the positions in which cards will be revealed.

By assigning the smallest card to the first revealed position, the second-smallest card to the next revealed position, and so on, we construct the required deck arrangement.

---

## Java Solution

```java
class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);

        int[] result = new int[deck.length];
        Queue<Integer> queue = new LinkedList<>();

        for(int i=0;i < deck.length;i++){
            queue.offer(i);
        }

        for(int card: deck){
            int idx = queue.poll();
            result[idx] = card;

            if(!queue.isEmpty()){
                queue.offer(queue.poll());
            }
        }

        return result;
    }
}
```

---

## Step-by-Step Explanation

### 1. Sort the deck

```java
Arrays.sort(deck);
```

Sort all cards in ascending order.

For example:

```text
deck = [17,13,11,2,3,5,7]
```

After sorting:

```text
[2,3,5,7,11,13,17]
```

We want these cards to appear in exactly this order when revealed.

### 2. Create the result array and queue

```java
int[] result = new int[deck.length];
Queue<Integer> queue = new LinkedList<>();
```

- `result` stores the final deck arrangement.
- `queue` stores the indices of positions that will be revealed.

### 3. Insert all indices into the queue

```java
for(int i=0;i < deck.length;i++){
    queue.offer(i);
}
```

For a deck of seven cards:

```text
queue = [0,1,2,3,4,5,6]
```

These indices represent the positions in the result array.

### 4. Place cards in increasing order

```java
for(int card: deck){
    int idx = queue.poll();
    result[idx] = card;
```

Remove the first available index and place the current smallest card at that position.

For example:

```text
idx = 0
card = 2

result[0] = 2
```

### 5. Simulate moving the next position to the back

```java
if(!queue.isEmpty()){
    queue.offer(queue.poll());
}
```

After assigning a card, the next index represents the card that would be moved to the bottom during the reveal process.

Remove that index from the front and insert it at the back.

This reproduces the queue movement without actually rearranging the cards.

### 6. Return the result

```java
return result;
```

After every sorted card has been assigned, the result array contains the required initial deck arrangement.

---

## Dry Run

**Input:**

```text
deck = [17,13,11,2,3,5,7]
```

After sorting:

```text
[2,3,5,7,11,13,17]
```

Initial queue:

```text
[0,1,2,3,4,5,6]
```

Initially, all result positions are empty.

| Card | Selected Index | Result Array | Queue After Rotation |
|---:|---:|---|---|
| 2 | 0 | `[2,_,_,_,_,_,_]` | `[2,3,4,5,6,1]` |
| 3 | 2 | `[2,_,3,_,_,_,_]` | `[4,5,6,1,3]` |
| 5 | 4 | `[2,_,3,_,5,_,_]` | `[6,1,3,5]` |
| 7 | 6 | `[2,_,3,_,5,_,7]` | `[3,5,1]` |
| 11 | 3 | `[2,_,3,11,5,_,7]` | `[1,5]` |
| 13 | 1 | `[2,13,3,11,5,_,7]` | `[5]` |
| 17 | 5 | `[2,13,3,11,5,17,7]` | `[]` |

Final result:

```text
[2,13,3,11,5,17,7]
```

**Output:**
```text
[2,13,3,11,5,17,7]
```

---

## Edge Cases

| Input | Output | Reason |
|---|---|---|
| `[1]` | `[1]` | Only one card |
| `[1,1000]` | `[1,1000]` | Two-card deck |
| `[1,2,3]` | `[1,3,2]` | Three-card arrangement |
| `[17,13,11,2,3,5,7]` | `[2,13,3,11,5,17,7]` | Standard example |

---

## Complexity Analysis

Let `n` be the number of cards.

- **Time Complexity:** `O(n log n)` — sorting takes `O(n log n)`, while initializing the queue and assigning cards take `O(n)`.
- **Space Complexity:** `O(n)` — the result array and queue each require linear space.

---

## Pattern Recognition

**Sorting + Queue Simulation + Reverse Construction**

Sometimes a problem describes a process that transforms an initial arrangement into a desired output.

Instead of simulating the process forward, reverse the construction:

- Determine the order in which elements must appear.
- Track the positions where those elements will be processed.
- Assign elements to those positions in the required order.

Here, the queue tracks reveal positions rather than actual card values.

---

## Key Takeaway

When a problem asks you to construct an initial arrangement that produces a desired sequence through repeated queue operations, consider simulating the positions instead of the actual elements.

**Remember:** Sort the cards, use a queue of indices, and assign each card to the next reveal position.
