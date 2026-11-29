
# WIN #158 — 215. Kth Largest Element in an Array

[LeetCode Problem](https://leetcode.com/problems/kth-largest-element-in-an-array/)

**Difficulty:** Medium  
**Topics:** Array, Sorting, Heap (Priority Queue), Divide and Conquer, Quickselect

---

## Problem Statement

Given an integer array `nums` and an integer `k`, return the `k`th largest element in the array.

Note that it is the `k`th largest element in sorted order, not the `k`th distinct element.

### Example 1

**Input:**
```text
nums = [3,2,1,5,6,4], k = 2
```

**Output:**
```text
5
```

**Explanation:** Sorting in descending order gives `[6,5,4,3,2,1]`. The second largest element is `5`.

### Example 2

**Input:**
```text
nums = [3,2,3,1,2,4,5,5,6], k = 4
```

**Output:**
```text
4
```

**Explanation:** Sorting in descending order gives `[6,5,5,4,3,3,2,2,1]`. The fourth largest element is `4`.

---

## Core Idea

Use a **Min Heap of Size K**.

A min heap always keeps the smallest element at its root.

Instead of storing every element in the heap, maintain only the `k` largest elements encountered so far.

The strategy:

1. Insert each number into the min heap.
2. If the heap size becomes greater than `k`, remove the smallest element.
3. Continue until all numbers have been processed.
4. The heap contains the `k` largest elements, and its root is the smallest among them.

Therefore, the root is the `k`th largest element in the original array.

---

## Java Solution

```java
class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for(int num: nums){
            minHeap.offer(num);

            if(minHeap.size() > k){
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }
}
```

---

## Step-by-Step Explanation

### 1. Create a Min Heap

```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
```

Java's `PriorityQueue` is a min heap by default.

The smallest element is always available at the root through `peek()`.

### 2. Insert every element

```java
for(int num: nums){
    minHeap.offer(num);
```

Iterate through the array and insert each number into the heap.

### 3. Maintain heap size K

```java
if(minHeap.size() > k){
    minHeap.poll();
}
```

If the heap contains more than `k` elements, remove the smallest one.

This ensures that the heap always retains only the `k` largest elements processed so far.

### 4. Return the root

```java
return minHeap.peek();
```

After processing the complete array, the heap contains the `k` largest elements.

The smallest among those elements is the `k`th largest element overall.

---

## Dry Run

**Input:**

```text
nums = [3,2,1,5,6,4]
k = 2
```

We maintain a min heap of maximum size `2`.

| Number | Heap after processing | Action |
|---:|---|---|
| 3 | `[3]` | Insert 3 |
| 2 | `[2, 3]` | Insert 2 |
| 1 | `[3, 1]` | Remove smallest: 1 |
| 5 | `[3, 5]` | Remove smallest: 2 |
| 6 | `[5, 6]` | Remove smallest: 3 |
| 4 | `[5, 6]` | Remove smallest: 4 |

Final heap:

```text
[5, 6]
```

The root is `5`.

**Output:**
```text
5
```

The second largest element is `5`.

---

## Why Does This Work?

Suppose we need the 3rd largest element.

We only need to retain the three largest values. Any element smaller than those three cannot become the 3rd largest element.

Whenever the heap grows beyond size `3`, removing its smallest element eliminates a value that does not belong in the three largest elements seen so far.

After processing every number:

- The heap contains the three largest elements.
- The smallest of those three is the 3rd largest element.

This works even when duplicate values exist because the problem asks for the `k`th largest element, not the `k`th distinct element.

---

## Edge Cases

| Input | Output | Reason |
|---|---:|---|
| `nums = [1], k = 1` | `1` | Only one element |
| `nums = [3,2,1,5,6,4], k = 1` | `6` | Largest element |
| `nums = [3,2,1,5,6,4], k = 6` | `1` | Smallest element |
| `nums = [3,2,3,1,2,4,5,5,6], k = 4` | `4` | Duplicate values are counted |
| `nums = [-1,-2,-3,-4], k = 2` | `-2` | Handles negative numbers |

---

## Complexity Analysis

Let `n` be the number of elements in the array.

- **Time Complexity:** `O(n log k)` — each insertion and possible removal takes `O(log k)` time, and the heap never contains more than `k` elements after an iteration.
- **Space Complexity:** `O(k)` — the heap stores at most `k` elements.

---

## Pattern Recognition

**Top K Elements Using a Heap**

When a problem asks for the `k`th largest or smallest element, a heap can help avoid sorting the entire array.

For the `k`th largest element:

- Use a min heap.
- Maintain a heap of size `k`.
- Remove the smallest whenever the size exceeds `k`.
- The root becomes the answer.

---

## Key Takeaway

You do not need to sort the entire array to find the `k`th largest element.

A min heap of size `k` efficiently maintains the largest `k` elements seen so far. Its root gives the `k`th largest element.

**Remember:** For the `k`th largest element, use a min heap of size `k`.
