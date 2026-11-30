# 16. 3Sum Closest

![Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) [Open on LeetCode](https://leetcode.com/problems/3sum-closest/)

`Array` · `Two Pointers` · `Sorting`

## Intuition  
The goal is to find a triple of numbers whose sum is as close as possible to a given target. Since the array size is small (≤ 500), a straightforward brute‑force search over all distinct index triples is feasible and guarantees the optimal answer.

## Approach  
1. **Initialize** a variable `min` to `Integer.MAX_VALUE` to store the smallest absolute difference found so far, and `closestSum` to hold the corresponding sum.  
2. **Triple nested loops** iterate over all combinations of indices `k < i < j`.  
3. For each triple, compute `sum = nums[k] + nums[i] + nums[j]`.  
4. If `|sum - target|` is smaller than `min`, update `min` and set `closestSum` to `sum`.  
5. After exploring all triples, return `closestSum`.  
This exhaustive search ensures that the returned sum is the unique closest sum to the target.

## Complexity  
- **Time:** O(n³) – three nested loops each run up to `n` times, leading to cubic time.  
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

**Runtime** 689 ms (beats 5.0%) · **Memory** 44.5 MB (beats 95.8%)

<sub>Synced by AILeetHub on 2026-11-30.</sub>
