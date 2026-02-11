package Arrays;

//“A rotated sorted array can have only one place where the order decreases.”

public class CheckifArrayIsSortedandRotated1752 {
    class Solution {
        public boolean check(int[] nums) {

            int n = nums.length;
            int count = 0; // to count how many times order breaks

            // Loop through the array
            for (int i = 0; i < n; i++) {

                // Compare current element with next element
                // (i + 1) % n is used to handle circular comparison
                if (nums[i] > nums[(i + 1) % n]) {
                    count++;
                }

                // If more than 1 break found → not sorted & rotated
                if (count > 1) {
                    return false;
                }
            }

            return true;
        }
    }


/*  for normal array - not for rotated array
class Solution {
    public boolean check(int[] nums) {

        for(int i=1;i<nums.length;i++){
            if(nums[i] >=nums[i-1]){
                continue;
            }
            else{
                return false;
            }
        }
        return true;
    }
}*/
}

/*
===========================================
LEETCODE 1752 – CHECK IF ARRAY IS SORTED
AND ROTATED (DETAILED NOTES)
===========================================

Problem Summary:
Given an array, check whether it is:
1) Sorted in non-decreasing order
2) Possibly rotated some number of times

------------------------------------------------
Approach:
------------------------------------------------

1. Key Observation:
   - A sorted array has NO breaks.
   - A sorted + rotated array has ONLY ONE break.
   - A break occurs when:
         nums[i] > nums[i + 1]

2. Circular Check:
   - Since array can be rotated,
     last element must be compared with first.
   - Use:
         (i + 1) % n
     to handle circular indexing.

3. Count Break Points:
   - Traverse the array
   - If nums[i] > nums[(i + 1) % n]
       → increase count

4. Decision:
   - If count ≤ 1 → valid sorted & rotated array
   - If count > 1 → invalid

------------------------------------------------
Why (i + 1) % n ?
------------------------------------------------
- Prevents index out of bounds
- Makes array circular
- Helps compare:
      last element → first element

Example:
n = 5
(4 + 1) % 5 = 0

------------------------------------------------
Dry Run Example:
------------------------------------------------
Array: [3, 4, 5, 1, 2]

i   nums[i]   nums[(i+1)%n]   Break?
0     3            4            ❌
1     4            5            ❌
2     5            1            ✅
3     1            2            ❌
4     2            3            ❌

Break count = 1 → VALID

------------------------------------------------
Invalid Example:
------------------------------------------------
[3, 1, 4, 2]

Breaks:
3 > 1
4 > 2

More than 1 break → INVALID

------------------------------------------------
Time & Space Complexity:
------------------------------------------------
Time:  O(n)
Space: O(1)

------------------------------------------------
Key Interview One-Liner:
------------------------------------------------
"A rotated sorted array can have at most one place
where the order decreases."

------------------------------------------------
Important Notes:
------------------------------------------------
✔ Already sorted array → valid
✔ Rotated array → valid
✔ Multiple drops → invalid
✔ Modulo (%) is used for circular comparison

===========================================
*/

