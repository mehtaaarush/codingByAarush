# 16. 3Sum Closest

![Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) [Open on LeetCode](https://leetcode.com/problems/3sum-closest/)

`Array` · `Two Pointers` · `Sorting`

## Intuition  
The goal is to find the triple of numbers whose sum is as close as possible to a given target.  
Because the array size is small (≤ 500), a straightforward exhaustive search is feasible:  
evaluate every possible combination of three distinct indices, compute its sum, and keep track of the one with the minimal absolute difference to the target.

## Approach  
1. **Initialize** a variable `minDiff` to `Integer.MAX_VALUE` and `closestSum` to 0.  
2. **Triple nested loops**:  
   - Outer loop `k` runs from 0 to `n-3`.  
   - Middle loop `i` runs from `k+1` to `n-2`.  
   - Inner loop `j` runs from `i+1` to `n-1`.  
   For each `(k,i,j)` compute `sum = nums[k] + nums[i] + nums[j]`.  
3. **Update**: If `|sum - target| < minDiff`, set `minDiff` to this new difference and store `sum` as `closestSum`.  
4. After all iterations, return `closestSum`.

This brute‑force method guarantees that every possible triplet is examined, ensuring the unique optimal sum is found.

## Complexity  
- **Time:** O(n³) – three nested loops each iterate over the array.  
- **Space:** O(1) – only a few integer variables are used regardless of input size.

## Solution (Java)

```java
class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int min = Integer.MAX_VALUE;
        
        int closestSum = 0;
        for(int k = 0 ; k < nums.length - 2; k++){
            for(int i = k + 1 ; i < nums.length - 1; i++){
                for(int j = i + 1 ; j < nums.length ; j++){
                    int sum = nums[k] + nums[i] + nums[j];
                    
                    if(Math.abs(sum - target) < min){
                        min = Math.abs(sum - target);
                        closestSum = sum;
                    }
                }
            }
        }
        return closestSum;
    }
}
```

---

**Runtime** 688 ms (beats 5.0%) · **Memory** 44.6 MB (beats 94.1%)

<sub>Synced by AILeetHub on 2026-11-30.</sub>
