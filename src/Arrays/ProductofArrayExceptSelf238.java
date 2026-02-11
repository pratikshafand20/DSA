package Arrays;

public class ProductofArrayExceptSelf238 {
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
Given an integer array nums, return an array answer such that:
answer[i] = product of all elements of nums except nums[i].

Constraints:
- Do NOT use division (as per problem statement).
- Must run in O(n) time.
- Output array does not count as extra space.

------------------------------------------------

Brute Force Approach:
For each index i:
- Traverse the array again
- Multiply all elements except nums[i]
- Store result in answer[i]

Time Complexity: O(n²)
Space Complexity: O(1) (excluding output)

❌ Not efficient for large inputs.

------------------------------------------------

Approach 1: Using Division (Conceptual – Not Allowed in Problem)

Idea:
1. Calculate total product of all elements.
2. For each index:
   answer[i] = totalProduct / nums[i]

Important Cases:
- If array contains one zero:
  → Only that index gets non-zero value
- If array contains more than one zero:
  → All values become zero

Why This Approach Is Rejected:
❌ Division is not allowed by problem
❌ Fails edge cases with zero
❌ Risk of integer overflow

Time Complexity: O(n)
Space Complexity: O(1)

------------------------------------------------

Approach 2: Optimized Prefix & Suffix Product (Accepted)

Idea:
For each index:
answer[i] = product of elements to the left × product of elements to the right

Steps:
1. Initialize output array with 1.
2. Traverse from left → right:
   - Store prefix product till index i-1.
3. Traverse from right → left:
   - Multiply suffix product with existing value.

No division used.

------------------------------------------------

Dry Run Example:
nums = [1, 2, 3, 4]

Prefix pass:
output = [1, 1, 2, 6]

Suffix pass:
suffix = 1
i=3 → output[3] = 6 × 1 = 6
i=2 → suffix = 4 → output[2] = 2 × 4 = 8
i=1 → suffix = 12 → output[1] = 1 × 12 = 12
i=0 → suffix = 24 → output[0] = 1 × 24 = 24

Final Output:
[24, 12, 8, 6]

------------------------------------------------

Time & Space Complexity:
Time Complexity: O(n)
Space Complexity: O(1) (excluding output array)

------------------------------------------------

Key Interview Points:
- Division approach is intuitive but invalid.
- Prefix + Suffix method is optimal and safe.
- Works correctly even with zero values.
- Output array reuse saves space.

------------------------------------------------

Common Mistakes:
- Using division directly
- Forgetting to reset suffix product
- Creating unnecessary extra arrays
- Mishandling zero cases

------------------------------------------------

One-Line Trick:
“Store prefix product in result array, then multiply with suffix product.”

*/
