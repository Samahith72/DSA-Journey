
# WIN #162 — 483. Smallest Good Base

[LeetCode Problem](https://leetcode.com/problems/smallest-good-base/)

**Difficulty:** Hard  
**Topics:** Math, Binary Search

---

## Problem Statement

Given an integer `n` represented as a string, return the smallest good base of `n`.

A good base `k` is an integer greater than or equal to `2` such that the number `n`, when represented in base `k`, consists entirely of digit `1`.

In other words, there must be some integer `m >= 1` such that:

\[
n = 1 + k + k^2 + \cdots + k^m
\]

Return the smallest possible good base as a string.

### Example 1

**Input:**
```text
n = "13"
```

**Output:**
```text
"3"
```

**Explanation:**

\[
13 = 1 + 3 + 3^2 = 1 + 3 + 9
\]

Therefore, `3` is the smallest good base.

### Example 2

**Input:**
```text
n = "4681"
```

**Output:**
```text
"8"
```

**Explanation:**

\[
4681 = 1 + 8 + 8^2 + 8^3
\]

### Example 3

**Input:**
```text
n = "1000000000000000000"
```

**Output:**
```text
"999999999999999999"
```

**Explanation:**

The smallest good base is `n - 1`, because:

\[
n = 1 + (n-1)
\]

---

## Core Idea

Use **Binary Search + Mathematical Representation**.

A good base represents the number as a sum of consecutive powers of the base:

\[
n = 1 + k + k^2 + \cdots + k^{m-1}
\]

The goal is to find the smallest possible base `k`.

The important observation is:

- A representation with more digits requires a smaller base.
- A representation with fewer digits generally requires a larger base.

Therefore, try the maximum possible number of digits first and use binary search to find the corresponding base.

For each possible digit count:

1. Binary search for a base between `2` and `n - 1`.
2. Calculate the geometric sum:

   \[
   1 + k + k^2 + \cdots + k^{digits-1}
   \]

3. If the sum is smaller than `n`, increase the base.
4. If the sum is greater than `n`, decrease the base.
5. If the sum equals `n`, return the base.

If no representation is found, the answer is always `n - 1`, corresponding to the representation `11` in base `n - 1`.

---

## Java Solution

```java
class Solution {
    public String smallestGoodBase(String n) {
        long num = Long.parseLong(n);

        int maxDigit = 63;

        for(int digits = maxDigit; digits >= 2; digits--){
            long low = 2;
            long high = num-1;

            while(low <= high){
                long mid = low + (high - low)/2;

                long sum=1;
                long power = 1;
                boolean overflow = false;

                for(int i=1; i < digits;i++){
                    if(power > num/mid){
                        overflow = true;
                        break;
                    }

                    power *= mid;

                    if(sum > num - power){
                        overflow = true;
                        break;
                    }

                    sum += power;
                }

                if(overflow || sum > num){
                    high = mid-1;
                }else if(sum < num){
                    low = mid+1;
                }else{
                    return String.valueOf(mid);
                }
            }
        }

        return String.valueOf(num-1);
    }
}
```

---

## Step-by-Step Explanation

### 1. Convert the input into a long

```java
long num = Long.parseLong(n);
```

The input is provided as a string because the number can be very large.

Using `long` allows us to work with values up to the Java `long` limit.

### 2. Start with the maximum possible digit count

```java
int maxDigit = 63;
```

The input is bounded by the maximum signed 64-bit integer.

The maximum possible number of digits in a good-base representation is 63, because the base must be at least `2`.

We start with the largest digit count because a representation with more digits generally corresponds to a smaller base.

### 3. Try different digit counts

```java
for(int digits = maxDigit; digits >= 2; digits--){
```

Try representing the number using:

- 63 digits
- 62 digits
- 61 digits
- ...
- 2 digits

We stop at 2 because every valid number greater than 2 has a representation using two `1` digits in base `n - 1`.

### 4. Initialize binary search

```java
long low = 2;
long high = num-1;
```

The good base must satisfy:

\[
2 \leq k \leq n-1
\]

We use binary search to find the base that produces the required geometric sum.

### 5. Calculate the middle base

```java
long mid = low + (high - low)/2;
```

The middle value is the candidate base being tested.

### 6. Calculate the geometric sum

```java
long sum=1;
long power = 1;
boolean overflow = false;
```

Initially:

\[
sum = 1
\]

\[
power = 1
\]

The loop calculates:

\[
1 + mid + mid^2 + \cdots + mid^{digits-1}
\]

The `power` variable stores the current power of the candidate base.

```java
for(int i=1; i < digits;i++){
```

Each iteration calculates the next power.

### 7. Prevent multiplication overflow

```java
if(power > num/mid){
    overflow = true;
    break;
}

power *= mid;
```

Before multiplying `power` by `mid`, check whether the multiplication would exceed `num`.

If:

\[
power > \frac{num}{mid}
\]

then:

\[
power \times mid > num
\]

Therefore, the candidate sum cannot equal `num`.

The overflow flag prevents unsafe multiplication.

### 8. Prevent addition overflow

```java
if(sum > num - power){
    overflow = true;
    break;
}

sum += power;
```

Before adding the new power, check whether the sum would exceed `num`.

If:

\[
sum > num - power
\]

then adding `power` would make the sum greater than `num`.

This avoids unnecessary calculations and keeps the sum within the valid range.

### 9. Adjust binary search

```java
if(overflow || sum > num){
    high = mid-1;
}else if(sum < num){
    low = mid+1;
}else{
    return String.valueOf(mid);
}
```

There are three possibilities.

**Case 1: Sum is greater than the target or overflow occurs**

The candidate base is too large for the requested number of digits.

Decrease the base:

```java
high = mid - 1;
```

**Case 2: Sum is smaller than the target**

The candidate base is too small.

Increase the base:

```java
low = mid + 1;
```

**Case 3: Sum equals the target**

We found a valid good base:

```java
return String.valueOf(mid);
```

Because we try digit counts from largest to smallest, the first valid representation gives the smallest good base.

### 10. Return the fallback answer

```java
return String.valueOf(num-1);
```

If no representation with three or more `1` digits is found, use:

\[
n = 1 + (n-1)
\]

Therefore, the fallback good base is:

\[
k = n-1
\]

---

## Dry Run

**Input:**

```text
n = "13"
```

Convert to long:

```text
num = 13
```

We try larger digit counts first. For this small example, only the two-digit representation is valid.

For `digits = 3`, we need:

\[
13 = 1 + k + k^2
\]

Try candidate bases using binary search.

| Candidate base | Calculation | Sum | Decision |
|---:|---|---:|---|
| 7 | `1 + 7 + 49` | 57 | Too large |
| 4 | `1 + 4 + 16` | 21 | Too large |
| 2 | `1 + 2 + 4` | 7 | Too small |
| 3 | `1 + 3 + 9` | 13 | Found |

The candidate base `3` produces the exact number.

**Output:**

```text
"3"
```

---

## Edge Cases

| Input | Output | Reason |
|---|---|---|
| `"3"` | `"2"` | `3 = 1 + 2` |
| `"13"` | `"3"` | `13 = 1 + 3 + 9` |
| `"4681"` | `"8"` | `4681 = 1 + 8 + 64 + 512 + 4096` |
| `"1000000000000000000"` | `"999999999999999999"` | Falls back to the two-digit representation |
| `"100000000000000000"` | Depends on the valid representation | Large input requires careful overflow handling |

---

## Complexity Analysis

Let `n` be the input number and `D` be the maximum number of digits considered.

- **Time Complexity:** `O(D × log n × D)` in the worst case. There are at most `D` digit counts, each using binary search over possible bases, and each candidate sum takes up to `D` operations. This can be expressed as `O(D² log n)`.
- **Space Complexity:** `O(1)` — only a constant number of variables are used.

Since the input is a 64-bit integer, `D` is bounded by 63.

---

## Pattern Recognition

**Binary Search on Answer + Mathematical Validation**

This problem is not a traditional binary search over an array.

Instead, binary search is performed over possible base values.

The mathematical condition determines whether a candidate base is:

- Too small
- Too large
- Exactly correct

The outer loop explores possible representation lengths, while the inner binary search finds the corresponding base.

Overflow checks are essential when working with large powers and geometric sums.

---

## Key Takeaway

A good base represents a number using only the digit `1`.

The main mathematical relationship is:

\[
n = 1 + k + k^2 + \cdots + k^{m-1}
\]

Try the largest possible digit count first, use binary search to find the base, and carefully handle multiplication and addition overflow.

**Remember:** More digits in the representation generally mean a smaller good base. Searching digit counts from largest to smallest helps find the smallest valid base.
