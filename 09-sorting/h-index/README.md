
# WIN #161 — 274. H-Index

[LeetCode Problem](https://leetcode.com/problems/h-index/)

**Difficulty:** Medium  
**Topics:** Array, Sorting, Counting Sort

---

## Problem Statement

Given an array of integers `citations`, where `citations[i]` represents the number of citations received by the `i`th paper, return the researcher's h-index.

The h-index is defined as the maximum value of `h` such that the researcher has published at least `h` papers, each having at least `h` citations.

### Example 1

**Input:**
```text
citations = [3,0,6,1,5]
```

**Output:**
```text
3
```

**Explanation:**

The researcher has 3 papers with at least 3 citations each: papers with 3, 5, and 6 citations.

### Example 2

**Input:**
```text
citations = [1,3,1]
```

**Output:**
```text
1
```

**Explanation:**

There is at least 1 paper with at least 1 citation.

---

## Core Idea

Use **Sorting + Greedy Counting**.

Instead of checking every possible h-index, sort the citation counts in ascending order.

Then traverse the sorted array from right to left, starting with the paper having the highest number of citations.

At each position:

- `papers = n - i` represents the number of papers considered so far.
- Check whether the current paper has at least `papers` citations.
- If it does, update the h-index.
- If it does not, stop because the remaining papers have fewer citations.

The largest valid `papers` value becomes the h-index.

---

## Java Solution

```java
class Solution {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);

        int n = citations.length;
        int h = 0;

        for(int i = n-1; i>=0;i--){
            int papers = n-i;

            if(citations[i] >= papers){
                h = papers;
            }else{
                break;
            }
        }
        return h;
    }
}
```

---

## Step-by-Step Explanation

### 1. Sort the citations

```java
Arrays.sort(citations);
```

Sort the array in ascending order.

For example:

```text
[3,0,6,1,5]
```

After sorting:

```text
[0,1,3,5,6]
```

Now the highest citation counts are at the end.

### 2. Initialize variables

```java
int n = citations.length;
int h = 0;
```

- `n` stores the total number of papers.
- `h` stores the maximum valid h-index found so far.

### 3. Traverse from right to left

```java
for(int i = n-1; i>=0;i--){
    int papers = n-i;
```

Start with the paper having the highest citations.

As we move left, the number of papers considered increases.

For example:

| Index | Citations | Papers considered |
|---:|---:|---:|
| 4 | 6 | 1 |
| 3 | 5 | 2 |
| 2 | 3 | 3 |
| 1 | 1 | 4 |
| 0 | 0 | 5 |

### 4. Check the h-index condition

```java
if(citations[i] >= papers){
    h = papers;
}else{
    break;
}
```

If the current paper has at least as many citations as the number of papers considered, the h-index can be updated.

Otherwise, stop.

Because the array is sorted, all papers to the left have citation counts no greater than the current paper. Therefore, no larger candidate can satisfy the condition.

### 5. Return the answer

```java
return h;
```

After checking all valid candidates, return the maximum h-index.

---

## Dry Run

**Input:**

```text
citations = [3,0,6,1,5]
```

After sorting:

```text
[0,1,3,5,6]
```

Initial values:

```text
n = 5
h = 0
```

| Iteration | Index | Citations | Papers (`n - i`) | Condition | Updated h |
|---|---:|---:|---:|---|---:|
| 1 | 4 | 6 | 1 | `6 >= 1` | 1 |
| 2 | 3 | 5 | 2 | `5 >= 2` | 2 |
| 3 | 2 | 3 | 3 | `3 >= 3` | 3 |
| 4 | 1 | 1 | 4 | `1 < 4` | Break |

The loop stops because the fourth candidate does not satisfy the h-index condition.

**Output:**
```text
3
```

There are 3 papers with at least 3 citations each.

---

## Edge Cases

| Input | Output | Reason |
|---|---:|---|
| `[0]` | `0` | No citations |
| `[1]` | `1` | One paper with one citation |
| `[100]` | `1` | Only one paper exists |
| `[0,0,0]` | `0` | No paper has citations |
| `[1,1,1,1]` | `1` | Only one paper has at least one citation |
| `[3,0,6,1,5]` | `3` | Three papers have at least three citations |

---

## Complexity Analysis

Let `n` be the number of papers.

- **Time Complexity:** `O(n log n)` — sorting takes `O(n log n)`, and the traversal takes `O(n)`.
- **Space Complexity:** Depends on the sorting implementation. Java's primitive array sorting uses an implementation-dependent amount of auxiliary space; the traversal itself uses `O(1)` extra space.

---

## Pattern Recognition

**Sorting + Greedy Counting**

When a problem asks for the maximum number of elements satisfying a threshold condition, sorting can help establish an order for checking candidates.

Here, sorting citations allows us to count how many papers have sufficiently high citation counts without repeatedly scanning the entire array.

---

## Key Takeaway

The h-index is the maximum number of papers that each have at least that many citations.

Sort the citation counts, traverse from the highest to the lowest, and compare each citation count with the number of papers considered.

**Remember:** `h` papers must each have at least `h` citations.
