# 3884. First Matching Character From Both Ends

![Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) [Open on LeetCode](https://leetcode.com/problems/first-matching-character-from-both-ends/)

`Two Pointers` · `String`

## Intuition  
The string is symmetric around its center. If a character at position `i` equals the character mirrored at position `n‑i‑1`, then `i` is a candidate answer. The smallest such `i` is the first match encountered when scanning from the outermost pair inward.

## Approach  
Use two pointers: `left` starts at the beginning (0) and `right` at the end (`n-1`). While `left` does not cross `right`, compare `s[left]` and `s[right]`.  
- If they are equal, `left` is the minimal index satisfying the condition, so return it.  
- If not, increment `left` and decrement `right` to move one step toward the center.  
If the loop finishes without finding a match, return `-1`. This scans each character at most once, ensuring the earliest possible match is found.

## Complexity  
- **Time:** O(n) – each character is examined at most once while moving the two pointers inward.  
- **Space:** O(1) – only a constant number of integer variables are used, regardless of input size.

## Solution (Java)

```java
class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int left = 0;
        int right = n - 1;
        while(left <= right){
            if(s.charAt(left) == s.charAt(right)){
                return left;
            }
            left++;
            right--;
        }
        return -1;
    }
}
```

---

**Runtime** 1 ms (beats 81.3%) · **Memory** 43.2 MB (beats 28.4%)

<sub>Synced by AILeetHub on 2026-12-04.</sub>
