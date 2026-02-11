package Arrays;

public class ProductofArrayExceptSelf238WithoutDivision {
    class Solution {
        public int[] productExceptSelf(int[] nums) {

            // Length of the input array
            int n = nums.length;

            // Result array to store final answer
            int result[] = new int[n];

            // Step 1: Prefix product initialization
            // result[i] will store product of all elements to the LEFT of i
            result[0] = 1;   // No elements to the left of index 0 so product will be 1 by default

            // Build prefix product array
            for (int i = 1; i < n; i++) {
                // Multiply previous prefix with previous element
                result[i] = result[i - 1] * nums[i - 1];
            }

            // Step 2: Suffix product calculation
            // rightProduct stores product of elements to the RIGHT of current index
            int rightProduct = 1;

            // Traverse from right to left
            for (int i = n - 1; i >= 0; i--) {

                // Multiply prefix product with right product
                result[i] = result[i] * rightProduct;

                // Update rightProduct for next iteration
                rightProduct = rightProduct * nums[i];
            }

            // Final result array
            return result;
        }
    }

}
/*
===========================================
LEETCODE 238 – PRODUCT OF ARRAY EXCEPT SELF
===========================================

Problem Summary:
Given an integer array nums, return an array answer such that
answer[i] is equal to the product of all elements of nums except nums[i].

Constraint:
- Must run in O(n) time
- Division operation is NOT allowed

------------------------------------------------
Brute Force Approach:
------------------------------------------------
1. For each index i:
   - Multiply all elements except nums[i]
2. Store result in output array

------------------------------------------------
Why Brute Force Works:
------------------------------------------------
✔ Produces correct output
❌ Time complexity is O(n²)
❌ Not efficient for large inputs

------------------------------------------------
Brute Force Complexity:
------------------------------------------------
Time:  O(n²)
Space: O(1)

------------------------------------------------
Optimized Approach (Prefix + Suffix Method):
------------------------------------------------

Idea:
- Compute product of elements to the LEFT of each index
- Compute product of elements to the RIGHT of each index
- Multiply both to get final answer

------------------------------------------------
Steps:
------------------------------------------------

1. Create result array
2. Store prefix product:
   result[i] = product of all elements before index i

3. Traverse from right:
   Maintain a variable rightProduct
   Multiply it with result[i]

------------------------------------------------
Why This Works:
------------------------------------------------
✔ Every element’s result = left product × right product
✔ No division used
✔ Works even when array contains zero
✔ Only two passes required

------------------------------------------------
Code Logic:
------------------------------------------------
1. result[0] = 1
2. For i = 1 to n-1:
      result[i] = result[i-1] * nums[i-1]

3. rightProduct = 1
4. Traverse from right:
      result[i] = result[i] * rightProduct
      rightProduct *= nums[i]

------------------------------------------------
Dry Run Example:
------------------------------------------------
Input: nums = [1, 2, 3, 4]

Prefix pass:
result = [1, 1, 2, 6]

Suffix pass:
rightProduct = 1
i = 3 → result[3] = 6 * 1 = 6
i = 2 → result[2] = 2 * 4 = 8
i = 1 → result[1] = 1 * 12 = 12
i = 0 → result[0] = 1 * 24 = 24

Output:
[24, 12, 8, 6]

------------------------------------------------
Time & Space Complexity:
------------------------------------------------
Time:  O(n)
Space: O(1)   (excluding output array)

------------------------------------------------
Key Interview Points:
------------------------------------------------
✔ No division used
✔ Optimal O(n) solution
✔ Uses prefix + suffix concept
✔ Very commonly asked in interviews

------------------------------------------------
Common Mistakes:
------------------------------------------------
❌ Forgetting to initialize result[0] = 1
❌ Updating rightProduct before using it
❌ Using extra arrays unnecessarily
❌ Using division (not allowed)

------------------------------------------------
One-Line Interview Trick:
------------------------------------------------
"Store prefix products in result array and multiply them
with suffix products computed from right side."

===========================================
*/
