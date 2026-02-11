package Arrays;

public class ProductofArrayExceptSelf238UsingDivision {
    class Solution {
        public int[] productExceptSelf(int[] nums) {

            // Length of the input array
            int len = nums.length;

            // Result array to store final answers
            int res[] = new int[len];

            // Will store product of all non-zero elements
            int product = 1;

            // Count how many zeros are present in the array
            int count = 0;

            // First pass: calculate product of non-zero elements
            // and count number of zeros
            for (int num : nums) {
                if (num == 0) {
                    count++;           // track zero count
                } else {
                    product *= num;    // multiply only non-zero values
                }
            }

            // Second pass: build the result array
            for (int i = 0; i < len; i++) {
                int num = nums[i];

                // Case 1: current element is NOT zero
                if (num != 0) {
                    // If there is at least one zero elsewhere,
                    // product except self will be 0
                    if (count > 0) {
                        res[i] = 0;
                    }
                    // No zero in array → safe to divide
                    else {
                        res[i] = product / num;
                    }
                }

                // Case 2: current element IS zero
                else {
                    // If more than one zero exists,
                    // product except self will always be 0
                    if (count > 1) {
                        res[i] = 0;
                    }
                    // Only one zero exists → product of all non-zero values
                    else {
                        res[i] = product;
                    }
                }
            }

            // Return final result array
            return res;
        }
    }

}

/*
===========================================
LEETCODE 238 – PRODUCT OF ARRAY EXCEPT SELF
===========================================

Problem Summary:
Given an integer array nums, return an array answer such that
answer[i] is the product of all elements of nums except nums[i].

The product of any prefix or suffix is guaranteed to fit in 32-bit integer.

------------------------------------------------
Brute Force Approach:
------------------------------------------------
1. For each index i:
   - Initialize product = 1
   - Traverse the array again
   - Multiply all elements except nums[i]

------------------------------------------------
Why Brute Force Works:
------------------------------------------------
✔ Calculates correct product for every index
❌ Very slow for large arrays
❌ Time complexity is O(n²)

------------------------------------------------
Brute Force Complexity:
------------------------------------------------
Time:  O(n²)
Space: O(1)

------------------------------------------------
Optimized Approach (Using Division & Zero Handling):
------------------------------------------------

1. Traverse array and:
   - Count number of zeros
   - Multiply all non-zero elements into `product`

2. Traverse array again:
   - If element ≠ 0:
        - If zero count > 0 → answer = 0
        - Else → answer = product / element
   - If element == 0:
        - If zero count > 1 → answer = 0
        - Else → answer = product

------------------------------------------------
Why This Works:
------------------------------------------------
✔ Handles zero cases correctly
✔ Avoids repeated multiplication
✔ Uses only two passes
✔ Works in linear time

------------------------------------------------
Code Logic:
------------------------------------------------
- Maintain:
    → product of all non-zero numbers
    → count of zeros
- If more than one zero → all results = 0
- If one zero → only that index gets product
- If no zero → divide product by current element

------------------------------------------------
Dry Run Example:
------------------------------------------------
Input: nums = [1, 2, 0, 4]

First pass:
product = 8
zero count = 1

Second pass:
i = 0 → 0
i = 1 → 0
i = 2 → 8
i = 3 → 0

Output: [0, 0, 8, 0]

------------------------------------------------
Time & Space Complexity:
------------------------------------------------
Time:  O(n)
Space: O(1)   (excluding output array)

------------------------------------------------
Key Interview Points:
------------------------------------------------
✔ Handles zero efficiently
✔ Better than brute force
✔ Uses constant extra space
✔ Simple and clean logic

------------------------------------------------
Common Mistakes:
------------------------------------------------
❌ Forgetting to handle zero case
❌ Dividing when zero exists
❌ Using nested loops
❌ Returning wrong value for zero index

------------------------------------------------
One-Line Interview Trick:
------------------------------------------------
"Multiply all non-zero elements, count zeros,
and divide only when safe to do so."

===========================================
*/

