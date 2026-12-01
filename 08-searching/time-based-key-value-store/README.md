
# WIN #160 — 981. Time Based Key-Value Store

[LeetCode Problem](https://leetcode.com/problems/time-based-key-value-store/)

**Difficulty:** Medium  
**Topics:** Hash Table, String, Binary Search, Design

---

## Problem Statement

Design a time-based key-value data structure that can store multiple values for the same key at different timestamps and retrieve the value associated with a particular timestamp.

Implement the `TimeMap` class:

- `TimeMap()` initializes the data structure.
- `set(String key, String value, int timestamp)` stores the key and value at the given timestamp.
- `get(String key, int timestamp)` returns the value associated with the largest timestamp that is less than or equal to the given timestamp.

If no such timestamp exists, return an empty string.

### Example

**Input:**
```text
TimeMap timeMap = new TimeMap();

timeMap.set("foo", "bar", 1);
timeMap.get("foo", 1);
timeMap.get("foo", 3);
timeMap.set("foo", "bar2", 4);
timeMap.get("foo", 4);
timeMap.get("foo", 5);
```

**Output:**
```text
null
"bar"
"bar"
null
"bar2"
"bar2"
```

**Explanation:**

- `set("foo", "bar", 1)` stores `"bar"` for key `"foo"` at timestamp `1`.
- `get("foo", 1)` returns `"bar"` because timestamp `1` exists.
- `get("foo", 3)` returns `"bar"` because timestamp `1` is the latest timestamp not greater than `3`.
- `set("foo", "bar2", 4)` stores another value for the same key.
- `get("foo", 4)` returns `"bar2"`.
- `get("foo", 5)` returns `"bar2"` because timestamp `4` is the latest timestamp not greater than `5`.

---

## Core Idea

Use a **HashMap + Binary Search**.

Each key can have multiple values stored at different timestamps. We need to efficiently find the value associated with the largest timestamp that does not exceed the requested timestamp.

The approach:

1. Use a `HashMap` where each key maps to a list of timestamp-value pairs.
2. When `set()` is called, append the timestamp and value to that key's list.
3. When `get()` is called, perform binary search on the list to find the largest timestamp less than or equal to the requested timestamp.
4. Return the corresponding value. If no valid timestamp exists, return an empty string.

Since timestamps for each key are guaranteed to be provided in strictly increasing order, the list remains sorted and binary search can be applied directly.

---

## Java Solution

```java
class TimeMap {
    private HashMap<String, List<Pair<Integer, String>>> map;

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key, new ArrayList<>());
        map.get(key).add(new Pair<>(timestamp, value));
    }

    public String get(String key, int timestamp) {
        if (!map.containsKey(key)) {
            return "";
        }

        List<Pair<Integer, String>> list = map.get(key);

        int low = 0;
        int high = list.size() - 1;

        String result = "";

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (list.get(mid).getKey() <= timestamp) {
                result = list.get(mid).getValue();
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return result;
    }
}
```

---

## Step-by-Step Explanation

### 1. Create the HashMap

```java
private HashMap<String, List<Pair<Integer, String>>> map;
```

Each key maps to a list of pairs.

Every pair contains:

- `timestamp` — when the value was stored.
- `value` — the actual string associated with that timestamp.

For example:

```text
"foo" -> [(1, "bar"), (4, "bar2"), (7, "bar3")]
```

### 2. Initialize the data structure

```java
public TimeMap() {
    map = new HashMap<>();
}
```

Create an empty HashMap.

### 3. Implement set()

```java
public void set(String key, String value, int timestamp) {
    map.putIfAbsent(key, new ArrayList<>());
    map.get(key).add(new Pair<>(timestamp, value));
}
```

- `putIfAbsent()` creates a new list if the key does not exist.
- `map.get(key)` retrieves the list associated with the key.
- `add()` appends the new timestamp-value pair.

Because timestamps arrive in increasing order, the list remains sorted.

### 4. Check whether the key exists

```java
if (!map.containsKey(key)) {
    return "";
}
```

If the key does not exist, there are no stored values to retrieve.

Return an empty string.

### 5. Initialize binary search

```java
List<Pair<Integer, String>> list = map.get(key);

int low = 0;
int high = list.size() - 1;

String result = "";
```

Retrieve the list and initialize the binary search boundaries.

`result` stores the latest valid value found so far.

### 6. Find the largest valid timestamp

```java
while (low <= high) {
    int mid = low + (high - low) / 2;

    if (list.get(mid).getKey() <= timestamp) {
        result = list.get(mid).getValue();
        low = mid + 1;
    } else {
        high = mid - 1;
    }
}
```

There are two possibilities:

**Case 1: Stored timestamp is less than or equal to the requested timestamp**

```java
result = list.get(mid).getValue();
low = mid + 1;
```

This timestamp is valid, so save its value.

However, there might be a later valid timestamp. Continue searching to the right.

**Case 2: Stored timestamp is greater than the requested timestamp**

```java
high = mid - 1;
```

This timestamp is too large, so search the left half.

When the loop finishes, `result` contains the value associated with the largest valid timestamp.

### 7. Return the result

```java
return result;
```

If no valid timestamp was found, `result` remains an empty string.

---

## Dry Run

Consider these operations:

```text
set("foo", "bar", 1)
set("foo", "bar2", 4)
set("foo", "bar3", 7)
```

The HashMap stores:

```text
"foo" -> [(1, "bar"), (4, "bar2"), (7, "bar3")]
```

Now execute:

```text
get("foo", 5)
```

We need the largest timestamp less than or equal to `5`.

Initial values:

```text
low = 0
high = 2
result = ""
```

| Iteration | low | high | mid | Timestamp | Comparison | Action |
|---|---:|---:|---:|---:|---|---|
| 1 | 0 | 2 | 1 | 4 | `4 <= 5` | Save `"bar2"`, search right |
| 2 | 2 | 2 | 2 | 7 | `7 > 5` | Search left |

After iteration 1:

```text
result = "bar2"
low = 2
high = 2
```

After iteration 2:

```text
result = "bar2"
low = 2
high = 1
```

The loop terminates.

**Output:**
```text
"bar2"
```

Timestamp `4` is the largest timestamp not greater than `5`.

---

## Edge Cases

| Scenario | Expected Result | Reason |
|---|---|---|
| Key does not exist | `""` | No values are stored for the key |
| Requested timestamp is before the first timestamp | `""` | No valid timestamp exists |
| Requested timestamp exactly matches a stored timestamp | Matching value | Exact timestamp is valid |
| Requested timestamp falls between two stored timestamps | Previous value | Find the largest timestamp less than or equal to the request |
| Requested timestamp is greater than all stored timestamps | Last stored value | The latest stored timestamp is valid |

---

## Complexity Analysis

Let `m` be the number of values stored for a particular key.

**set(key, value, timestamp)**

- **Time Complexity:** `O(1)` average — HashMap lookup and appending to the list take constant amortized time.
- **Space Complexity:** `O(1)` additional space per insertion, excluding the stored pair itself.

**get(key, timestamp)**

- **Time Complexity:** `O(log m)` — Binary search is performed on the sorted timestamp list.
- **Space Complexity:** `O(1)` — Binary search uses only a constant number of variables.

**Overall Space Complexity:** `O(N)` — where `N` is the total number of timestamp-value pairs stored across all keys.

---

## Pattern Recognition

**HashMap + Binary Search on Sorted Data**

This problem combines two techniques:

- **HashMap:** Provides fast access to the list associated with a key.
- **Binary Search:** Efficiently finds the latest timestamp that satisfies a condition.

The important binary-search condition is:

```java
list.get(mid).getKey() <= timestamp
```

Whenever the condition is true, save the current answer and continue searching right.

This is a variation of finding the **rightmost element satisfying a condition**.

---

## Key Takeaway

When multiple values are associated with the same key and each value has a timestamp, store them in a sorted list.

Use a HashMap to find the list quickly and binary search to retrieve the latest value whose timestamp is less than or equal to the requested timestamp.

**Remember:** Save the valid result and continue searching right to find a later valid timestamp.
