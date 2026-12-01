# 263. Ugly Number

![Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) [Open on LeetCode](https://leetcode.com/problems/ugly-number/)

`Math`

## Intuition  
An ugly number can only contain the prime factors 2, 3, and 5.  
If we repeatedly divide the input by these primes, any factor other than 2, 3, or 5 will remain in the number.  
When the process finishes, a number that had only the allowed factors will reduce to 1; otherwise it will stay greater than 1.

## Approach  
1. Reject non‑positive values immediately, as ugly numbers are positive.  
2. Create an array of the allowed primes `[2, 3, 5]`.  
3. For each prime in the array, repeatedly divide `n` by that prime while the remainder is zero.  
4. After all divisions, if the remaining `n` equals 1, the original number had no other prime factors and is ugly; otherwise it is not.

This straightforward loop removes all occurrences of 2, 3, and 5 from the number. If anything else remains, the number is not ugly.

## Complexity  
- **Time:** O(log n) – each division reduces `n` by at least a factor of 2, so the total number of iterations is proportional to the logarithm of the input.  
- **Space:** O(1) – only a few integer variables and a fixed‑size array are used, independent of the input size.

## Solution (Java)

```java
class Solution {
    public boolean isUgly(int n) {
        if(n <= 0){
            return false;
        }
       int[] allowed = {2 , 3 , 5};

       for(int number : allowed){
           while(n % number == 0){
                n = n / number;
           }
       }
       return n == 1;
    }
}
```

---

**Runtime** 1 ms (beats 99.8%) · **Memory** 42.3 MB (beats 26.6%)

<sub>Synced by AILeetHub on 2026-12-01.</sub>
