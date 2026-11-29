# 14. Longest Common Prefix

![Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) [Open on LeetCode](https://leetcode.com/problems/longest-common-prefix/)

`Array` · `String` · `Trie`

## Intuition  
The longest common prefix must be a prefix of the first string.  
If any other string lacks that prefix, the common part can only be shorter.  
Thus we can iteratively shrink the candidate prefix until it fits all strings.

## Approach  
1. Initialize `prefix` with the first string.  
2. For each subsequent string `s`:  
   * While `s` does not start with `prefix`, remove the last character from `prefix`.  
   * If `prefix` becomes empty, return `""` immediately.  
3. After all strings are processed, `prefix` holds the longest common prefix.

The algorithm keeps shrinking the prefix only when necessary, ensuring it never grows beyond the true common prefix.

## Complexity  
- **Time:** O(S) – each character of all strings is examined at most once while trimming.  
- **Space:** O(1) – only a few variables are used; the result string is the returned prefix.

## Solution (Java)

```java
class Solution {
    public String longestCommonPrefix(String[] strs) {

        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {

            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);

                if (prefix.length() == 0) {
                    return "";
                }
            }
        }

        return prefix;
    }
}
```

---

**Runtime** 0 ms (beats 100.0%) · **Memory** 42.8 MB (beats 64.1%)

<sub>Synced by AILeetHub on 2026-11-29.</sub>
