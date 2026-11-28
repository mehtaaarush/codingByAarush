# 2149. Rearrange Array Elements by Sign

![Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) [Open on LeetCode](https://leetcode.com/problems/rearrange-array-elements-by-sign/)

`Array` · `Two Pointers` · `Simulation`

## Intuition
The array contains the same number of positives and negatives, and the result must start with a positive.  
If we place every positive number on an even index (0, 2, 4, …) and every negative on an odd index (1, 3, 5, …), the signs automatically alternate.  
Because we traverse the original array in order, the relative order of numbers with the same sign is preserved.

## Approach
Create a new array `ans` of the same length.  
Maintain two indices: `positive = 0` for the next even slot and `negative = 1` for the next odd slot.  
Iterate through `nums`:  
- If the current element is positive, assign it to `ans[positive]` and increment `positive` by 2.  
- If it is negative, assign it to `ans[negative]` and increment `negative` by 2.  
After processing all elements, return `ans`.  
This single pass guarantees the required alternating pattern and preserves order.

## Complexity
- **Time:** O(n) – one traversal of the input array.  
- **Space:** O(n) – auxiliary array of the same size as the input.

## Solution (Java)

```java
class Solution {
    public int[] rearrangeArray(int[] nums) {

        int[] ans = new int[nums.length];

        int positive = 0; 
        int negative = 1;  

        for(int i = 0; i < nums.length; i++){

            if(nums[i] > 0){
                ans[positive] = nums[i];
                positive += 2;
            }else{
                ans[negative] = nums[i];
                negative += 2;
            }
        }

        return ans;
    }
}
```

---

**Runtime** 4 ms (beats 59.2%) · **Memory** 174.9 MB (beats 67.1%)

<sub>Synced by AILeetHub on 2026-11-28.</sub>
