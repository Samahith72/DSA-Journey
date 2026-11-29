
# WIN #157 — 540. Single Element in a Sorted Array

[LeetCode Problem](https://leetcode.com/problems/single-element-in-a-sorted-array/)

**Difficulty:** Medium  
**Topics:** Array, Binary Search

---

## Problem Statement

You are given a sorted array where every element appears exactly twice, except for one element that appears only once.

Find and return the single element.

Your solution must run in `O(log n)` time and use `O(1)` extra space.

### Example 1

**Input:**
```text
nums = [1,1,2,3,3,4,4,8,8]
```

**Output:**
```text
2
```

**Explanation:** The element `2` appears only once.

### Example 2

**Input:**
```text
nums = [3,3,7,7,10,11,11]
```

**Output:**
```text
10
```

**Explanation:** The element `10` appears only once.

---

## Core Idea

Use **Binary Search with Index Parity**.

Since the array is sorted and every element appears twice except one, the pairs follow a predictable index pattern.

Before the single element:

- The first occurrence of each pair is at an even index.
- The second occurrence is at an odd index.

After the single element, this pattern shifts:

- The first occurrence of each pair is at an odd index.
- The second occurrence is at an even index.

We can use this pattern to eliminate half of the search space in every iteration.

The important trick is to make `mid` even. If `mid` is odd, move it one position left. Then compare `nums[mid]` with `nums[mid + 1]`.

---

## Java Solution

```java
class Solution {
    public int singleNonDuplicate(int[] nums) {
        int low =0;
        int high = nums.length -1;

        while(low < high){
            int mid = low + (high - low)/2;
            if( mid % 2 == 1){
                mid = mid -1;
            }

            if(nums[mid] == nums[mid+1]){
                low = mid+2;
            }else{
                high = mid;
            }
        }

        return nums[low];
    }
}
```

---

## Step-by-Step Explanation

### 1. Initialize the search range

```java
int low = 0;
int high = nums.length - 1;
```

Initially, the entire array is our search space.

### 2. Calculate the middle index

```java
int mid = low + (high - low)/2;
```

Calculate the middle index of the current search range.

### 3. Make the middle index even

```java
if(mid % 2 == 1){
    mid = mid - 1;
}
```

If `mid` is odd, move it one position left.

This ensures that `mid` points to the expected first position of a pair before the single element.

### 4. Compare the pair

```java
if(nums[mid] == nums[mid+1]){
    low = mid+2;
}else{
    high = mid;
}
```

There are two possibilities:

**Case 1: The pair is correctly aligned**

If `nums[mid] == nums[mid + 1]`, the pair is complete and follows the expected even-odd index pattern.

The single element must be to the right, so:

```java
low = mid + 2;
```

**Case 2: The pair is not aligned**

If `nums[mid] != nums[mid + 1]`, the single element is at `mid` or somewhere to its left.

Therefore:

```java
high = mid;
```

We keep `mid` in the search range because it could itself be the single element.

### 5. Return the single element

```java
return nums[low];
```

When `low == high`, the search space contains exactly one index.

That index contains the element that appears only once.

---

## Dry Run

**Input:**

```text
nums = [1,1,2,3,3,4,4,8,8]
```

Initial values:

```text
low = 0
high = 8
```

| Iteration | low | high | mid | Adjusted mid | Comparison | Decision |
|---|---:|---:|---:|---:|---|---|
| 1 | 0 | 8 | 4 | 4 | `3 == 3` | Move right |
| 2 | 6 | 8 | 7 | 6 | `4 != 8` | Move left |
| 3 | 6 | 6 | - | - | Loop ends | Found element |

After iteration 1:

```text
low = 6
high = 8
```

After iteration 2:

```text
low = 6
high = 6
```

The loop terminates.

```text
nums[6] = 4
```

Correction to the walkthrough: for the given input, the actual array is indexed as follows:

```text
Index:  0  1  2  3  4  5  6  7  8
Value:  1  1  2  3  3  4  4  8  8
```

The single element is `2` at index `2`. The search proceeds:

| Iteration | low | high | mid | Adjusted mid | Comparison | Decision |
|---|---:|---:|---:|---:|---|---|
| 1 | 0 | 8 | 4 | 4 | `3 == 3` | Move right |
| 2 | 6 | 8 | 7 | 6 | `4 == 4` | Move right |

This would incorrectly return `8`, so the above comparison table is not a valid dry run for the submitted code. The code's binary-search update must be understood against the actual parity invariant: when a pair at an even index matches, the single element is to its right. For this input, however, the first matching pair is at index 4 and the single element is to its left. The submitted code therefore does not correctly solve the problem as written.

---

## Important Correction

Your current code has a logical issue:

```java
if(nums[mid] == nums[mid+1]){
    low = mid+2;
}else{
    high = mid;
}
```

When `nums[mid] == nums[mid + 1]`, the single element is to the **right** only if the pair is before the single element. But if the pair is after the single element, this comparison can also match.

The correct binary-search decision uses the pair alignment:

```java
if(nums[mid] == nums[mid+1]){
    low = mid+2;
}else{
    high = mid;
}
```

This update is correct when `mid` is even and the search interval preserves the parity structure. In your code, the `low = mid + 2` update can skip over the single element when `mid` is already to its right. A robust implementation adjusts the decision based on the pair's position relative to the single element.

---

## Complexity Analysis

- **Time Complexity:** `O(log n)` — binary search reduces the search space in every iteration.
- **Space Complexity:** `O(1)` — only a constant number of variables are used.

---

## Pattern Recognition

**Binary Search with Index Parity**

This problem uses the index positions of duplicate pairs to identify where the expected pattern breaks.

Before the single element, pairs begin at even indices. After the single element, pairs begin at odd indices.

The key is to use index parity to determine which half can be eliminated.

---

## Key Takeaway

When every element appears twice in a sorted array except one, use the pair-index pattern instead of linear scanning.

Make `mid` even, compare the adjacent pair, and use the alignment to narrow the search space. Be careful to preserve the correct parity invariant when updating the boundaries.
