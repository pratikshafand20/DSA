package Arrays;

public class MaximumSubarray53 {
    class Solution {
        public int maxSubArray(int[] nums) {

            // Stores the sum of the current subarray
            int sum = 0;

            // Stores the maximum subarray sum found so far
            // Initialized to MIN_VALUE to handle all-negative arrays
            int max = Integer.MIN_VALUE;

            // Traverse through the array
            for (int i = 0; i < nums.length; i++) {

                // Add current element to the running sum
                sum = sum + nums[i];

                // Update max if current sum is greater
                if (sum > max) {
                    max = sum;
                }

                // If sum becomes negative, reset it
                // because negative sum cannot help future subarrays
                if (sum < 0) {
                    sum = 0;
                }
            }

            // Return the maximum subarray sum
            return max;
        }
    }

}
/*
===========================================
LEETCODE 53 – MAXIMUM SUBARRAY
===========================================

Problem Summary:
Given an integer array nums, find the contiguous subarray
(containing at least one number) which has the largest sum
and return that sum.

------------------------------------------------
Approach:
------------------------------------------------

1. Use Kadane’s Algorithm.
2. Maintain two variables:
   - sum → current subarray sum
   - max → maximum subarray sum found so far
3. Traverse the array:
   - Add current element to sum
   - Update max if sum is greater
   - If sum becomes negative, reset it to 0
4. Return max at the end.

------------------------------------------------
Why This Works:
------------------------------------------------
✔ A negative sum will never help form a maximum subarray
✔ Resetting sum removes useless negative prefix
✔ Works efficiently in a single pass
✔ Handles both positive and negative values

------------------------------------------------
Dry Run Example:
------------------------------------------------
Input: [-2, 1, -3, 4, -1, 2, 1, -5, 4]

Step-by-step:

sum = 0, max = -∞

i=0 → sum = -2 → max = -2 → reset sum
i=1 → sum = 1  → max = 1
i=2 → sum = -2 → reset
i=3 → sum = 4  → max = 4
i=4 → sum = 3
i=5 → sum = 5  → max = 5
i=6 → sum = 6  → max = 6
i=7 → sum = 1
i=8 → sum = 5

Final Answer = 6
Subarray = [4, -1, 2, 1]

------------------------------------------------
Time & Space Complexity:
------------------------------------------------
Time:  O(n)
Space: O(1)

------------------------------------------------
Key Interview Points:
------------------------------------------------
✔ Uses Kadane’s Algorithm
✔ Works even if all numbers are negative
✔ Single traversal
✔ No extra space used

------------------------------------------------
One-Line Interview Trick:
------------------------------------------------
"If current sum becomes negative, discard it because it cannot
contribute to a maximum subarray."

------------------------------------------------
Common Mistakes:
------------------------------------------------
❌ Initializing max with Integer.MAX_VALUE
❌ Forgetting to reset sum when it becomes negative
❌ Not handling all-negative arrays
❌ Using nested loops (O(n²))

===========================================
*/
