# 🗳️ Majority Element

> **LeetCode #169** · Difficulty: Easy · Topic: Array, Sorting, Divide and Conquer

---

## 📌 Problem Statement

Given an array `nums` of size `n`, return the **majority element** — the element that appears **more than `⌊n / 2⌋` times**.

You may assume that the majority element **always exists** in the array.

**Example:**

```
Input:  nums = [3, 2, 3]
Output: 3
```

---

## 💡 Approaches

### Approach 1 — Boyer-Moore Voting Algorithm

**Core Idea:**  
Every non-majority element cancels out one occurrence of the majority element. Since the majority element appears more than n/2 times, it always survives the cancellation process.

**Algorithm:**

1. Start with `candidate = nums[0]`, `count = 1`
2. For each subsequent element:
   - If `count == 0` → pick current element as new candidate, reset count to 1
   - If current element equals candidate → increment count
   - Else → decrement count
3. The surviving candidate is the majority element

**Time Complexity:** `O(n)`  
**Space Complexity:** `O(1)`

---

### 🔍 Dry Run — Boyer-Moore on `[3, 2, 3]`

| Step | i   | nums[i] | candidate | count | Action                                |
| ---- | --- | ------- | --------- | ----- | ------------------------------------- |
| Init | —   | —       | `3`       | `1`   | candidate = nums[0], count = 1        |
| 1    | 1   | `2`     | `3`       | `0`   | 2 ≠ 3 → count--                       |
| 2    | 2   | `3`     | `3`       | `1`   | count == 0 → candidate = 3, count = 1 |

✅ **Result: `3`**

---

### Approach 2 — Sorting

**Core Idea:**  
If we sort the array, the majority element (which appears more than n/2 times) **always occupies the middle index** `⌊n / 2⌋`.

**Algorithm:**

1. Sort the array using `Arrays.sort()`
2. Return `nums[n / 2]`

**Time Complexity:** `O(n log n)`  
**Space Complexity:** `O(1)` (in-place sort)

---

### 🔍 Dry Run — Sorting on `[3, 2, 3]`

```
Original array :  [3, 2, 3]
After sorting  :  [2, 3, 3]
                       ↑
              Index n/2 = 3/2 = 1  →  nums[1] = 3
```

✅ **Result: `3`**

---

## 📊 Complexity Comparison

| Approach           | Time         | Space  | Notes                         |
| ------------------ | ------------ | ------ | ----------------------------- |
| Boyer-Moore Voting | `O(n)`       | `O(1)` | Optimal — single pass         |
| Sorting            | `O(n log n)` | `O(1)` | Simple but modifies the array |
