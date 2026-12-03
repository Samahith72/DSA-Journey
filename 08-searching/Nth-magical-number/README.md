
# WIN #163 — 878. Nth Magical Number

[LeetCode Problem](https://leetcode.com/problems/nth-magical-number/)

**Difficulty:** Hard  
**Topics:** Math, Binary Search, Number Theory

---

## Problem Statement

A positive integer is magical if it is divisible by either `a` or `b`.

Given three integers `n`, `a`, and `b`, return the `nth` magical number.

Since the answer can be very large, return it modulo:

\[
10^9 + 7
\]

### Example 1

**Input:**
```text
n = 1, a = 2, b = 3
```

**Output:**
```text
2
```

**Explanation:** The first magical number is `2`.

### Example 2

**Input:**
```text
n = 4, a = 2, b = 3
```

**Output:**
```text
6
```

**Explanation:** The magical numbers are `2, 3, 4, 6`. The fourth magical number is `6`.

### Example 3

**Input:**
```text
n = 5, a = 2, b = 4
```

**Output:**
```text
10
```

**Explanation:** The magical numbers are `2, 4, 6, 8, 10`. The fifth magical number is `10`.

---

## Core Idea

Use **Binary Search on Answer + LCM + Inclusion-Exclusion Principle**.

Instead of generating magical numbers one by one, binary search for the smallest number that contains at least `n` magical numbers.

The key observation is that a number is magical if it is divisible by `a` or `b`.

For any candidate number `mid`, count how many magical numbers exist from `1` to `mid`.

We use the inclusion-exclusion principle:

\[
count(mid) =
\left\lfloor\frac{mid}{a}\right\rfloor
+
\left\lfloor\frac{mid}{b}\right\rfloor
-
\left\lfloor\frac{mid}{LCM(a,b)}\right\rfloor
\]

Why subtract the LCM?

Numbers divisible by both `a` and `b` are counted twice. Subtracting the numbers divisible by their LCM ensures they are counted only once.

<LearningViz type_id="LCM" initial_values={{"first_number":2,"second_number":3}} />

Once we can count magical numbers up to any candidate, binary search finds the smallest candidate for which the count is at least `n`.

---

## Java Solution

```java
class Solution {
    public int nthMagicalNumber(int n, int a, int b) {
        long lcm = (long)a / gcd(a,b) * b;

        long low = Math.min(a,b);
        long high = (long) n*low;

        long MOD = 1_000_000_007L;

        while(low < high){
            long mid = low + (high - low)/2;

            long count = mid/a + mid/b - mid/lcm;

            if(count < n){
                low = mid+1;
            }else{
                high = mid;
            }
        }

        return (int)(low % MOD);
    }

    private long gcd(long n1, long n2){
        if(n2 == 0){
            return n1;
        }

        return gcd(n2, n1%n2);
    }
}
```

---

## Step-by-Step Explanation

### 1. Calculate the GCD and LCM

```java
long lcm = (long)a / gcd(a,b) * b;
```

The Least Common Multiple (LCM) is the smallest positive number divisible by both `a` and `b`.

Formula:

\[
LCM(a,b) = \frac{a \times b}{GCD(a,b)}
\]

Your implementation divides before multiplying to reduce the possibility of intermediate overflow.

### 2. Initialize binary search boundaries

```java
long low = Math.min(a,b);
long high = (long) n*low;
```

The smallest magical number must be at least `min(a, b)`.

The `nth` multiple of the smaller number is guaranteed to be magical, so it provides a valid upper bound.

For example, if:

```text
n = 4
a = 2
b = 3
```

Then:

```text
low = 2
high = 8
```

The fourth magical number must be within this range.

### 3. Define modulo

```java
long MOD = 1_000_000_007L;
```

The problem requires the final answer modulo `10^9 + 7`.

We keep the binary-search calculations in `long` and apply modulo only when returning the answer.

### 4. Perform binary search

```java
while(low < high){
    long mid = low + (high - low)/2;
```

Calculate the middle candidate.

We need to determine whether `mid` contains enough magical numbers.

### 5. Count magical numbers

```java
long count = mid/a + mid/b - mid/lcm;
```

This applies the inclusion-exclusion principle.

- `mid / a`: Number of multiples of `a`.
- `mid / b`: Number of multiples of `b`.
- `mid / lcm`: Number of values counted in both groups.

Subtracting the common multiples prevents double counting.

### 6. Adjust binary search

```java
if(count < n){
    low = mid+1;
}else{
    high = mid;
}
```

There are two possibilities.

**Case 1: Not enough magical numbers**

If:

```text
count < n
```

The candidate is too small. We need to search for a larger number.

```java
low = mid + 1;
```

**Case 2: Enough magical numbers**

If:

```text
count >= n
```

The candidate might be the answer, but a smaller number could also contain at least `n` magical numbers.

Therefore, keep searching left:

```java
high = mid;
```

When `low == high`, we have found the smallest number containing at least `n` magical numbers.

### 7. Return the answer modulo MOD

```java
return (int)(low % MOD);
```

The smallest valid candidate is the `nth` magical number.

Apply the required modulo and return it.

### 8. Calculate GCD using Euclidean Algorithm

```java
private long gcd(long n1, long n2){
    if(n2 == 0){
        return n1;
    }

    return gcd(n2, n1%n2);
}
```

The Euclidean algorithm repeatedly replaces the two numbers with the smaller number and their remainder.

When the remainder becomes zero, the other number is the GCD.

---

## Dry Run

**Input:**

```text
n = 4
a = 2
b = 3
```

First calculate the LCM:

```text
gcd(2, 3) = 1

lcm = (2 / 1) * 3 = 6
```

Initialize:

```text
low = 2
high = 8
```

Binary search:

| Iteration | low | high | mid | Magical count | Decision |
|---|---:|---:|---:|---:|---|
| 1 | 2 | 8 | 5 | `2 + 1 - 0 = 3` | Move right |
| 2 | 6 | 8 | 7 | `3 + 2 - 1 = 4` | Move left |
| 3 | 6 | 7 | 6 | `3 + 2 - 1 = 4` | Move left |

After iteration 1:

```text
low = 6
high = 8
```

After iteration 2:

```text
low = 6
high = 7
```

After iteration 3:

```text
low = 6
high = 6
```

The search terminates.

Magical numbers are:

```text
2, 3, 4, 6
```

The fourth magical number is `6`.

**Output:**

```text
6
```

---

## Edge Cases

| Input | Output | Reason |
|---|---:|---|
| `n = 1, a = 2, b = 3` | `2` | First magical number |
| `n = 4, a = 2, b = 3` | `6` | Fourth magical number |
| `n = 5, a = 2, b = 4` | `10` | One number divides the other |
| `n = 3, a = 6, b = 6` | `18` | Both divisors are identical |
| Large `n`, `a`, and `b` | Depends on constraints | Requires `long` arithmetic and modulo |

---

## Complexity Analysis

Let `U = n × min(a, b)` be the upper search boundary.

- **Time Complexity:** `O(log U + log(min(a,b)))` — binary search takes `O(log U)` iterations, and calculating GCD takes `O(log(min(a,b)))`.
- **Space Complexity:** `O(log(min(a,b)))` — the recursive GCD implementation uses stack space proportional to its recursion depth. The binary search itself uses `O(1)` space.

---

## Pattern Recognition

**Binary Search on Answer + Mathematical Counting**

This is a classic example of binary search on the answer.

Instead of directly generating the sequence, determine whether a candidate answer is large enough by counting how many valid numbers exist up to it.

The combination of:

- GCD and LCM
- Inclusion-exclusion principle
- Binary search for the first valid answer

makes it possible to solve the problem efficiently even for very large inputs.

---

## Key Takeaway

When a problem asks for the `nth` number satisfying a divisibility condition, consider counting how many valid numbers exist up to a candidate value.

Use the inclusion-exclusion principle to avoid double counting, then binary search for the smallest candidate whose count reaches `n`.

**Remember:** Binary search finds the answer; LCM and inclusion-exclusion make the counting possible.
