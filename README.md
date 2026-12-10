<div align="center">

# 🧩 LeetCode Activity

**My Data Structures & Algorithms practice journey, one problem at a time, in Java.**

![Language](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Solved](https://img.shields.io/badge/Solved-3-brightgreen?style=for-the-badge)
![Goal](https://img.shields.io/badge/Goal-25-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Active-success?style=for-the-badge)

</div>

---

## 📖 About This Repository

This repository tracks the LeetCode problems I solve while building strong **problem-solving and DSA fundamentals**. Every solution is written in **Java**, organized by difficulty, and documented with its approach and complexity.

**Why I maintain this repo**
- 🧠 Build consistent daily problem-solving habits
- 📈 Track my progress over time
- 🎯 Prepare for technical interviews and coding rounds

---

## 👤 About Me

**Nagulan K (King)**
B.E. Computer Science and Engineering with AIML specialization, VSB Engineering College, Karur

[![GitHub](https://img.shields.io/badge/GitHub-Nagulankumar-181717?logo=github)](https://github.com/Nagulankumar)
[![Portfolio](https://img.shields.io/badge/Portfolio-nagulankumar.github.io-0A66C2?logo=googlechrome&logoColor=white)](https://nagulankumar.github.io)

---

## 📊 Progress

| Difficulty | Solved |
|:----------:|:------:|
| 🟢 Easy | 3 |
| 🟡 Medium | 0 |
| 🔴 Hard | 0 |
| **Total** | **3** |

**Goal: 25 problems**

`███░░░░░░░░░░░░░░░░░░░░░░` **3 / 25 (12%)**

---

## ✅ Solved Problems

### 🟢 Easy

| # | Problem | Solution | Topic | Time | Space |
|:-:|---------|:--------:|-------|:----:|:-----:|
| 344 | [Reverse String](https://leetcode.com/problems/reverse-string/) | [Java](LeetCode/Easy%20problem/344.%20Reverse%20String.txt) | Two Pointers | O(n) | O(1) |
| 1281 | [Subtract the Product and Sum of Digits of an Integer](https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/) | [Java](LeetCode/Easy%20problem/1281.%20Subtract%20the%20Product%20and%20Sum%20of%20Digits%20of%20an%20Integer.txt) | Math | O(d) | O(1) |
| 1920 | [Build Array from Permutation](https://leetcode.com/problems/build-array-from-permutation/) | [Java](LeetCode/Easy%20problem/1920_Permutation%20of%20array.txt) | Array | O(n) | O(n) |

> `n` = length of the input array, `d` = number of digits in the number.

### 🟡 Medium
_Coming soon._

### 🔴 Hard
_Coming soon._

---

## 💡 Approaches

<details>
<summary><b>344. Reverse String</b>: Two Pointers</summary>

<br>

**Idea:** Place one pointer at the start and one at the end. Swap the characters, then move both pointers toward the middle until they meet.

```java
int f = 0, l = s.length - 1;
while (f < l) {
    char t = s[f];
    s[f] = s[l];
    s[l] = t;
    f++;
    l--;
}
```

**Example:** `["h","e","l","l","o"]` → `["o","l","l","e","h"]`

</details>

<details>
<summary><b>1281. Subtract the Product and Sum of Digits</b>: Digit Extraction</summary>

<br>

**Idea:** Use `n % 10` to get the last digit and `n / 10` to remove it. Multiply digits into a product, add them into a sum, then return `product - sum`.

```java
int p = 1, s = 0;
while (n > 0) {
    int d = n % 10;
    p *= d;
    s += d;
    n /= 10;
}
return p - s;
```

**Example:** `n = 234` → product = 24, sum = 9 → **15**

</details>

<details>
<summary><b>1920. Build Array from Permutation</b>: Array Indexing</summary>

<br>

**Idea:** Create a new array where each position `i` stores `nums[nums[i]]`.

```java
int[] ans = new int[nums.length];
for (int i = 0; i < nums.length; i++) {
    ans[i] = nums[nums[i]];
}
return ans;
```

**Example:** `nums = [0,2,1,5,3,4]` → `[0,1,2,4,5,3]`

</details>

---

## 📂 Repository Structure

```
Leetcode_Activity/
├── README.md
└── LeetCode/
    ├── Easy problem/
    │   ├── 344. Reverse String.txt
    │   ├── 1281. Subtract the Product and Sum of Digits of an Integer.txt
    │   └── 1920_Permutation of array.txt
    ├── Medium problem/   (coming soon)
    └── Hard problem/     (coming soon)
```

---

## 🧠 Topics Covered

| Topic | Problems |
|-------|:--------:|
| Two Pointers | 1 |
| Math | 1 |
| Array | 1 |

---

## 🔄 My Problem-Solving Process

1. **Understand**: Read the problem and work through the examples by hand.
2. **Plan**: Find the pattern (two pointers, hashing, sliding window, etc.).
3. **Code**: Write a clean Java solution.
4. **Analyze**: Check time and space complexity.
5. **Upload**: Save the solution here and update this README.

---

## 🗺️ Learning Roadmap

- [x] Arrays & Strings basics
- [x] Two Pointers
- [ ] Hashing (HashMap / HashSet)
- [ ] Sliding Window
- [ ] Stack & Queue
- [ ] Linked List
- [ ] Binary Search
- [ ] Recursion & Backtracking
- [ ] Trees & Graphs
- [ ] Dynamic Programming

---

<div align="center">

⭐ **If you find this helpful, star the repo and follow my progress!** ⭐

</div>
