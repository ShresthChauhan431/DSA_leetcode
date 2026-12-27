# 4153. Maximum Reachable Level

**Difficulty:** Easy

## Problem Statement

You are given two strings `s` and `t` of the **same** length, consisting of lowercase English letters, where `t` is an **anagram** of `s`.

A pairing is **valid** if every index `i` of `s` is paired with **exactly one** index `j` of `t` such that `s[i] == t[j]`, and every index of `t` is used **exactly once**.

The **permutation difference** of a pairing is the sum of `|i - j|` over all pairs `(i, j)`, where `|i - j|` denotes the **absolute** difference between `i` and `j`.

Return the **minimum** possible **permutation difference** among all valid pairings.

 

OriginalJava**Example 1:**

**Input:** s = "abc", t = "bac"

**Output:** 2

**Explanation:**

Every character occurs exactly once, so only one pairing is possible:

CharacterIndices in sIndices in tPairs ChosenCost'a'01(0, 1)|0 - 1| = 1'b'10(1, 0)|1 - 0| = 1'c'22(2, 2)|2 - 2| = 0

The permutation difference is `1 + 1 + 0 = 2`.

**Example 2:**

**Input:** s = "aab", t = "aba"

**Output:** 2

**Explanation:**

The character `'a'` occurs twice, so its two occurrences can be paired in two ways. The optimal one is shown below:

CharacterIndices in sIndices in tPairs ChosenCost'a'0, 10, 2(0, 0), (1, 2)|0 - 0| + |1 - 2| = 1'b'21(2, 1)|2 - 1| = 1

The minimum permutation difference is `1 + 1 = 2`.

**Example 3:**

**Input:** s = "abba", t = "baab"

**Output:** 4

**Explanation:**

Both characters occur twice, so each can be paired in two ways. The optimal one is shown below:

CharacterIndices in sIndices in tPairs ChosenCost'a'0, 31, 2(0, 1), (3, 2)|0 - 1| + |3 - 2| = 2'b'1, 20, 3(1, 0), (2, 3)|1 - 0| + |2 - 3| = 2

The minimum permutation difference is `2 + 2 = 4`.

 

**Constraints:**

- `1 <= s.length == t.length <= 5 * 10^(5)`

	- `s` and `t` consist of lowercase English letters.

	- `t` is an anagram of `s`.

## Sample Test Cases

### Example 1

**Input:**
```
s = "abc", t = "bac"
```

**Output:**
```
2
```

### Example 2

**Input:**
```
s = "aab", t = "aba"
```

**Output:**
```
2
```

### Example 3

**Input:**
```
s = "abba", t = "baab"
```

**Output:**
```
4
```
