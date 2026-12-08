
# WIN #166 — 649. Dota2 Senate

[LeetCode Problem](https://leetcode.com/problems/dota2-senate/)

**Difficulty:** Medium  
**Topics:** String, Greedy, Queue, Simulation

---

## Problem Statement

In the world of Dota2, there are two parties: Radiant and Dire.

The senate consists of senators from both parties. Each senator can exercise one of two rights during their turn:

- **Ban:** Remove another senator's right to vote in the current and all following rounds.
- **Announce Victory:** Declare the victory of their party when all remaining senators belong to the same party.

Given a string `senate` representing each senator's party:

- `R` represents Radiant.
- `D` represents Dire.

The voting process continues in rounds. Each senator acts in the original order, skipping senators whose rights have been banned.

Return the party that will eventually announce victory: `"Radiant"` or `"Dire"`.

### Example 1

**Input:**
```text
senate = "RD"
```

**Output:**
```text
"Radiant"
```

**Explanation:** The Radiant senator acts first and bans the Dire senator. Radiant wins.

### Example 2

**Input:**
```text
senate = "RDD"
```

**Output:**
```text
"Dire"
```

**Explanation:** The first Radiant senator is eventually banned by a Dire senator. The remaining senators belong to Dire.

---

## Core Idea

Use **Two Queues + Greedy Simulation**.

Instead of simulating every senator's action directly, maintain two separate queues:

- `radiant`: Stores the indices of Radiant senators.
- `dire`: Stores the indices of Dire senators.

The indices represent the order in which senators will act.

The key observation is that the senator with the smaller index gets to act first and can ban the opponent who would act next.

The approach:

1. Store the original indices of Radiant and Dire senators in separate queues.
2. While both queues contain senators, remove the front senator from each queue.
3. Compare their indices.
4. The senator with the smaller index survives and gets another turn in the next round.
5. Add `n` to the surviving senator's index to represent their next turn in the following round.
6. When one queue becomes empty, the other party wins.

---

## Java Solution

```java
class Solution {
    public String predictPartyVictory(String senate) {
        Queue<Integer> radiant = new LinkedList<>();
        Queue<Integer> dire = new LinkedList<>();

        int n = senate.length();

        for(int i=0;i<n;i++){
            if(senate.charAt(i) == 'R'){
                radiant.offer(i);
            }else{
                dire.offer(i);
            }
        }

        while(!radiant.isEmpty() && !dire.isEmpty()){
            int r = radiant.poll();
            int d = dire.poll();

            if(r<d){
                radiant.offer(r+n);
            }else{
                dire.offer(d+n);
            }
        }

        return radiant.isEmpty()? "Dire": "Radiant";
    }
}
```

---

## Step-by-Step Explanation

### 1. Create two queues

```java
Queue<Integer> radiant = new LinkedList<>();
Queue<Integer> dire = new LinkedList<>();
```

Each queue stores the positions of senators belonging to that party.

### 2. Store senator indices

```java
int n = senate.length();

for(int i=0;i<n;i++){
    if(senate.charAt(i) == 'R'){
        radiant.offer(i);
    }else{
        dire.offer(i);
    }
}
```

Traverse the input string.

- If the character is `R`, insert its index into the Radiant queue.
- Otherwise, insert its index into the Dire queue.

For example:

```text
senate = "RDD"

radiant = [0]
dire = [1,2]
```

### 3. Simulate the voting rounds

```java
while(!radiant.isEmpty() && !dire.isEmpty()){
    int r = radiant.poll();
    int d = dire.poll();
```

Remove the next available senator from each party.

The smaller index represents the senator who acts first.

### 4. Determine who survives

```java
if(r < d){
    radiant.offer(r+n);
}else{
    dire.offer(d+n);
}
```

**Case 1: Radiant acts first**

If `r < d`, the Radiant senator bans the Dire senator.

The Radiant senator survives and gets another turn in the next round.

```java
radiant.offer(r+n);
```

**Case 2: Dire acts first**

If `d < r`, the Dire senator bans the Radiant senator.

The Dire senator survives and gets another turn in the next round.

```java
dire.offer(d+n);
```

### 5. Why add n to the index?

```java
radiant.offer(r+n);
```

Adding `n` represents the senator's next turn in the following round.

For example, if the original senate length is `5` and a senator has index `2`:

```text
Original turn index = 2
Next round index = 2 + 5 = 7
```

This ensures that the senator is placed after all remaining senators from the current round.

### 6. Determine the winner

```java
return radiant.isEmpty()? "Dire": "Radiant";
```

When one queue becomes empty, all remaining senators belong to the other party.

If Radiant is empty, Dire wins. Otherwise, Radiant wins.

---

## Dry Run

**Input:**

```text
senate = "RDD"
```

Initial queues:

```text
radiant = [0]
dire = [1,2]
```

The senate length is:

```text
n = 3
```

**Iteration 1**

Remove the first senator from both queues:

```text
r = 0
d = 1
```

Since:

```text
r < d
```

Radiant acts first and bans Dire's senator at index `1`.

Radiant gets another turn in the next round:

```text
radiant = [3]
dire = [2]
```

**Iteration 2**

Remove the next available senators:

```text
r = 3
d = 2
```

Since:

```text
r > d
```

Dire acts first and bans Radiant's senator.

Dire gets another turn:

```text
radiant = []
dire = [5]
```

The Radiant queue is now empty.

**Output:**

```text
"Dire"
```

---

## Edge Cases

| Input | Output | Reason |
|---|---|---|
| `"R"` | `"Radiant"` | Only Radiant senators |
| `"D"` | `"Dire"` | Only Dire senators |
| `"RD"` | `"Radiant"` | Radiant acts first |
| `"DR"` | `"Dire"` | Dire acts first |
| `"RDD"` | `"Dire"` | Dire eventually eliminates Radiant |
| `"RRDDD"` | `"Dire"` | Dire eventually eliminates all Radiant senators |

---

## Complexity Analysis

Let `n` be the length of the senate string.

- **Time Complexity:** `O(n)` — each senator is inserted once, and each round eliminates one senator. The total number of queue operations is linear.
- **Space Complexity:** `O(n)` — the two queues together store at most `n` senator indices.

---

## Pattern Recognition

**Greedy + Queue Simulation**

This problem demonstrates how two queues can efficiently simulate a circular elimination process.

Instead of maintaining and modifying the original string, we track only the next available senator from each party.

The greedy decision is based on which senator has the smaller index.

Adding the original string length moves the surviving senator to the next round while preserving the correct order.

---

## Key Takeaway

When simulating a circular process involving two competing groups, separate queues can help maintain the order of upcoming actions.

The senator who acts first gets to eliminate the opponent and return to the queue for the next round.

**Remember:** Compare indices, eliminate the later senator, and add `n` to the surviving senator's index to represent the next round.
