
# WIN #159 — 658. Find K Closest Elements

[LeetCode Problem](https://leetcode.com/problems/find-k-closest-elements/)

**Difficulty:** Medium  
**Topics:** Array, Two Pointers, Binary Search, Sliding Window, Sorting, Heap (Priority Queue)

---

## Problem Statement

Given a sorted integer array `arr`, two integers `k` and `x`, return the `k` closest integers to `x` in the array.

The result should also be sorted in ascending order.

An integer `a` is closer to `x` than an integer `b` if:

- `|a - x| < |b - x|`, or
- `|a - x| == |b - x|` and `a < b`.

### Example 1

**Input:**
```text
arr = [1,2,3,4,5], k = 4, x = 3
```

**Output:**
```text
[1,2,3,4]
```

**Explanation:** The four closest elements to `3` are `1`, `2`, `3`, and `4`.

### Example 2

**Input:**
```text
arr = [1,2,3,4,5], k = 4, x = -1
```

**Output:**
```text
[1,2,3,4]
```

**Explanation:** Since `-1` is smaller than every element, the first four elements are the closest.

---

## Core Idea

Use **Binary Search on the Starting Index of a Sliding Window**.

Since the array is already sorted, the `k` closest elements will always form a contiguous window of size `k`.

Instead of searching for the closest elements individually, search for the starting index of that window.

The possible starting indices range from:

```text
0 to arr.length - k
```

For each possible window starting at `mid`, compare:

```text
x - arr[mid]
```

with:

```text
arr[mid + k] - x
```

These values represent the distances from `x` to the two elements just outside the candidate window:

- `arr[mid]` is the leftmost element inside the window.
- `arr[mid + k]` is the first element immediately outside the window on the right.

If the left distance is greater, the window should move right. Otherwise, the current window or a window further left is preferable.

Binary search finds the optimal starting index.

---

## Java Solution

```java
class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> list = new ArrayList<>();
        int low= 0;
        int high = arr.length-k;

        while(low < high){
            int mid = low + (high - low)/2;

            if(x - arr[mid] > arr[mid+k] -x){
                low = mid+1;
            }else{
                high = mid;
            }
        }

        for(int i=low ;i <= low+k-1;i++){
            list.add(arr[i]);
        }

        return list;
    }
}
```

---

## Step-by-Step Explanation

### 1. Initialize the result and search range

```java
List<Integer> list = new ArrayList<>();
int low = 0;
int high = arr.length - k;
```

The window must contain exactly `k` elements.

Therefore, its starting index cannot be greater than `arr.length - k`.

### 2. Perform binary search

```java
while(low < high){
    int mid = low + (high - low)/2;
```

We calculate the middle possible starting index of the window.

### 3. Compare the two boundaries

```java
if(x - arr[mid] > arr[mid+k] - x){
    low = mid+1;
}else{
    high = mid;
}
```

This is the most important part of the solution.

**Case 1: Left element is farther**

If:

```text
x - arr[mid] > arr[mid+k] - x
```

The element immediately outside the window on the right is closer to `x` than the leftmost element inside the window.

Therefore, shift the window right:

```java
low = mid + 1;
```

**Case 2: Left element is closer or equally close**

Otherwise, the current window or a window further left is preferable.

Therefore:

```java
high = mid;
```

When `low == high`, the correct starting index has been found.

### 4. Collect the k closest elements

```java
for(int i=low ;i <= low+k-1;i++){
    list.add(arr[i]);
}
```

Starting from the identified index, add exactly `k` consecutive elements to the result.

Since the original array is sorted, the resulting list is automatically sorted.

---

## Dry Run

**Input:**

```text
arr = [1,2,3,4,5]
k = 4
x = 3
```

Initial search range:

```text
low = 0
high = 1
```

| Iteration | low | high | mid | x - arr[mid] | arr[mid+k] - x | Decision |
|---|---:|---:|---:|---:|---:|---|
| 1 | 0 | 1 | 0 | 2 | 2 | Equal, move high to mid |

After the first iteration:

```text
low = 0
high = 0
```

The loop terminates.

The optimal starting index is `0`.

Collect four elements:

```text
arr[0], arr[1], arr[2], arr[3]
```

Result:

```text
[1,2,3,4]
```

**Output:**
```text
[1,2,3,4]
```

---

## Edge Cases

| Input | Output | Reason |
|---|---|---|
| `arr = [1,2,3,4,5], k = 4, x = 3` | `[1,2,3,4]` | Equal-distance tie favors smaller elements |
| `arr = [1,2,3,4,5], k = 4, x = -1` | `[1,2,3,4]` | Target is smaller than every element |
| `arr = [1,2,3,4,5], k = 4, x = 10` | `[2,3,4,5]` | Target is greater than every element |
| `arr = [1,2,3,4,5], k = 1, x = 4` | `[4]` | Only one closest element is required |
| `arr = [1,2,3,4,5], k = 5, x = 3` | `[1,2,3,4,5]` | Entire array is selected |

---

## Complexity Analysis

Let `n` be the length of the array.

- **Time Complexity:** `O(log(n-k) + k)` — binary search takes `O(log(n-k+1))` time, and collecting the `k` elements takes `O(k)` time. Overall, this is commonly expressed as `O(log n + k)`.
- **Space Complexity:** `O(k)` — the result list stores exactly `k` elements. The binary search itself uses `O(1)` extra space.

---

## Pattern Recognition

**Binary Search on a Sliding Window**

When an array is sorted and the answer consists of `k` consecutive elements, consider searching for the optimal starting index instead of checking every possible window.

The comparison between the two elements at the window boundaries tells us whether the window should move left or right.

---

## Key Takeaway

The `k` closest elements in a sorted array always form a contiguous window.

Instead of sorting by distance or using a heap, binary search directly finds the best starting index of that window.

**Remember:** Compare `x - arr[mid]` with `arr[mid + k] - x` to decide which direction the window should move.
