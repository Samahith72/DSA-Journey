
# WIN #156 — 162. Find Peak Element

[LeetCode Problem](https://leetcode.com/problems/find-peak-element/)

**Difficulty:** Medium  
**Topics:** Array, Binary Search

---

## Problem Statement

A peak element is an element that is strictly greater than its neighboring elements.

Given an integer array `nums`, find a peak element and return its index.

You may imagine that `nums[-1]` and `nums[n]` are negative infinity.

The solution must run in `O(log n)` time.

### Example 1

**Input:**
```text
nums = [1,2,3,1]
```

**Output:**
```text
2
```

**Explanation:** `3` is a peak element, and its index is `2`.

### Example 2

**Input:**
```text
nums = [1,2,1,3,5,6,4]
```

**Output:**
```text
5
```

**Explanation:** The element `6` is a peak element at index `5`. The element `2` at index `1` is also a valid peak, so either index is accepted.

---

## Core Idea

Use **Binary Search on the slope of the array**.

Instead of searching for a specific value, compare the middle element with the element immediately to its right.

There are two possibilities:

1. **Ascending slope:** If `nums[mid] < nums[mid + 1]`, a peak must exist on the right side. Move `low` to `mid + 1`.
2. **Descending slope or peak:** Otherwise, a peak exists at `mid` or somewhere on the left side. Move `high` to `mid`.

Continue until `low` and `high` meet. That index is a peak.

---

## Java Solution

```java
class Solution {
    public int findPeakElement(int[] nums) {
        int low = 0;
        int high = nums.length-1;

        while(low < high){
            int mid = low + (high - low )/2;

            if(nums[mid] < nums[mid+1]){
                low = mid+1;
            }else{
                high = mid;
            }
        }

        return low;
    }
}
```

---

## Step-by-Step Explanation

### 1. Initialize the search range

```java
int low = 0;
int high = nums.length-1;
```

Initially, the entire array is the search space.

### 2. Calculate the middle index

```java
int mid = low + (high - low )/2;
```

Calculate the middle index safely to avoid potential integer overflow from adding `low` and `high` directly.

### 3. Check the direction of the slope

```java
if(nums[mid] < nums[mid+1]){
    low = mid+1;
}
```

If the next element is greater, the array is ascending at this position.

A peak must exist somewhere to the right because the array either continues increasing until it reaches a peak or eventually changes direction.

Otherwise:

```java
else{
    high = mid;
}
```

If `nums[mid]` is greater than or equal to `nums[mid + 1]`, keep the middle index in the search range. A peak exists at `mid` or to its left.

### 4. Return the peak index

```java
return low;
```

When `low == high`, the search space contains exactly one index.

That index is guaranteed to be a peak.

---

## Dry Run

**Input:**

```text
nums = [1,2,3,1]
```

Initial values:

```text
low = 0
high = 3
```

| Iteration | low | high | mid | nums[mid] | nums[mid+1] | Decision |
|---|---:|---:|---:|---:|---:|---|
| 1 | 0 | 3 | 1 | 2 | 3 | Ascending, move right |
| 2 | 2 | 3 | 2 | 3 | 1 | Descending, keep mid |

After the first iteration:

```text
low = 2
high = 3
```

After the second iteration:

```text
low = 2
high = 2
```

The loop terminates because `low == high`.

**Output:**

```text
2
```

The element at index `2` is `3`, which is greater than both its neighbors.

---

## Edge Cases

| Input | Output | Reason |
|---|---:|---|
| `[1]` | `0` | A single element is a peak |
| `[1,2,3,4,5]` | `4` | Strictly increasing array |
| `[5,4,3,2,1]` | `0` | Strictly decreasing array |
| `[1,3,2]` | `1` | Middle element is a peak |
| `[1,2,1,3,5,6,4]` | `5` | One valid peak is at index `5` |

---

## Complexity Analysis

- **Time Complexity:** `O(log n)` — the search space is reduced by approximately half in every iteration.
- **Space Complexity:** `O(1)` — only a constant number of variables are used.

---

## Pattern Recognition

**Binary Search on a Monotonic Property / Slope**

This problem does not require searching for a target value. Instead, binary search is used to identify the direction in which a peak must exist.

The comparison between `nums[mid]` and `nums[mid + 1]` tells us which half of the array can safely be eliminated.

---

## Key Takeaway

When searching for a peak element, think about the slope rather than the values themselves.

- If the slope is increasing, move right.
- If the slope is decreasing or flat, keep the middle index and search left.

The important detail is using `high = mid`, not `high = mid - 1`, because `mid` itself may be the peak.
