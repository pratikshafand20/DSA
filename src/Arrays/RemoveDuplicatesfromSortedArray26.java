package Arrays;

public class RemoveDuplicatesfromSortedArray26 {
    class Solution {
        public int removeDuplicates(int[] nums) {
            // 'pointer' keeps track of the last unique element's index
            int pointer = 0;

            // Loop through all elements in the array
            for (int i = 0; i < nums.length; i++) {
                // If current element is different from the last unique element
                if (nums[i] != nums[pointer]) {
                    // Move the unique element pointer to next index and place next unique to element there
                    nums[pointer + 1] = nums[i];

                    // Update the pointer to the new last unique element
                    pointer++;
                }
            }

            // Return the count of unique elements (pointer index + 1)
            return pointer + 1;
        }
    }

}
/*
===========================================
LEETCODE 26 – REMOVE DUPLICATES FROM SORTED ARRAY
===========================================

Problem Summary:
Given a sorted array, remove duplicates in-place such that
each element appears only once and return the number of
unique elements.

------------------------------------------------
Approach:
------------------------------------------------

1. Use Two Pointer Technique:
   - One pointer (pointer) keeps track of last unique element.
   - Another pointer (i) traverses the array.

2. Compare Current Element:
   - If nums[i] != nums[pointer]:
       → Found a new unique element
       → Move it to pointer + 1 position

3. Update Pointer:
   - Increment pointer after placing unique element.

4. Final Answer:
   - Number of unique elements = pointer + 1

------------------------------------------------
Why This Works:
------------------------------------------------
✔ Array is already sorted
✔ Duplicates appear next to each other
✔ We only shift unique values forward
✔ No extra space required

------------------------------------------------
Dry Run Example:
------------------------------------------------
Input: [1, 1, 2, 2, 3]

Step-by-step:
pointer = 0

i = 1 → nums[1] == nums[0] → skip
i = 2 → nums[2] != nums[0] → move to index 1
i = 3 → nums[3] == nums[1] → skip
i = 4 → nums[4] != nums[1] → move to index 2

Final array: [1, 2, 3, _, _]
Return: 3

------------------------------------------------
Time & Space Complexity:
------------------------------------------------
Time:  O(n)
Space: O(1)

------------------------------------------------
Key Interview Points:
------------------------------------------------
✔ Works only for sorted arrays
✔ In-place solution
✔ Uses two-pointer technique
✔ No extra memory used

------------------------------------------------
One-Line Interview Trick:
------------------------------------------------
"Use two pointers to overwrite duplicates and keep only unique elements in-place."

------------------------------------------------
Common Mistakes:
------------------------------------------------
❌ Forgetting that array must be sorted
❌ Returning pointer instead of pointer + 1
❌ Using extra space unnecessarily

===========================================
*/
