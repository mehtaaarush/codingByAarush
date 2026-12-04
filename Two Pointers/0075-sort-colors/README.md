# 75. Sort Colors

![Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) [Open on LeetCode](https://leetcode.com/problems/sort-colors/)

`Array` · `Two Pointers` · `Sorting` · `Quicksort` · `Bubble Sort`

## Intuition  
The array contains only three distinct values (0, 1, 2).  
Because the relative order of equal elements is irrelevant, we can treat the problem as a counting sort: first determine how many of each value appear, then overwrite the array with the correct number of 0s, followed by 1s, and finally 2s. This guarantees the desired ordering without any comparisons between elements.

## Approach  
1. **Counting phase** – Iterate once over `nums`, incrementing three counters (`count0`, `count1`, `count2`) whenever a 0, 1, or 2 is encountered.  
2. **Reconstruction phase** – Overwrite the array in three contiguous blocks:  
   * Write `count0` zeros starting at index 0.  
   * Write `count1` ones starting immediately after the zeros.  
   * Write `count2` twos for the remainder of the array.  
The two passes together produce a fully sorted array in place.

## Complexity  
- **Time:** O(n) – one full scan to count and a second scan to rewrite, each linear in the array length.  
- **Space:** O(1) – only three integer counters are used, independent of input size.

## Solution (Java)

```java
class Solution {
    public void sortColors(int[] nums) {
        int count0 = 0;
        int count1 = 0;
        int count2 = 0;
        
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i] == 0){
                count0 += 1;
            }if(nums[i] == 1){
                count1 += 1;
            }if(nums[i] == 2){
                count2 += 1;
            }
        }
        for(int i = 0 ; i < count0 ; i++){
            nums[i] = 0;
        }
        for(int i = count0 ; i < count1 + count0 ; i++){
            nums[i] = 1;
        }
        for(int i = count0 + count1 ; i < nums.length ; i++){
            nums[i] = 2;
        }
    }
}
```

---

**Runtime** 0 ms (beats 100.0%) · **Memory** 42.7 MB (beats 94.3%)

<sub>Synced by AILeetHub on 2026-12-04.</sub>
