package binarySearch;/*
Given a non-negative integer x, return the square root of x rounded down to the nearest integer.
The returned integer should be non-negative as well.
You must not use any built-in exponent function or operator.

For example, do not use pow(x, 0.5) in c++ or x ** 0.5 in python.
Example 1:
Input: x = 4
Output: 2
Explanation: The square root of 4 is 2, so we return 2.
Example 2:
Input: x = 8
Output: 2
Explanation: The square root of 8 is 2.82842..., and since we round it down to the nearest integer,
 2 is returned.*/


public class Sqrtx69 {

    class Solution {
        public int mySqrt(int x) {

            // If x is 0 or 1, sqrt is x itself
            if (x < 2) {
                return x;
            }

            int left = 1;        // Smallest possible sqrt (other than 0)
            int right = x / 2;   // sqrt(x) cannot be more than x/2 for x >= 2

            // Binary search on the answer range [1, x/2]
            while (right >= left) {

                int mid = (left + right) / 2;

                // Use long to avoid integer overflow: mid * mid can exceed int range
                long sqrt = (long) mid * mid;

                if (x == sqrt) {
                    return mid;              // Perfect square found
                }
                else if (x > sqrt) {
                    left = mid + 1;         // mid^2 is too small → move right
                }
                else {
                    right = mid - 1;        // mid^2 is too large → move left
                }
            }

            // When loop ends, right is the integer part of sqrt(x)
            return right;
        }
    }

}
/*
* Integer Square Root — Visual Cheat-Sheet
Example: x = 10 → sqrt(10) ≈ 3.16 → answer = 3

1️⃣ Step 1: Identify Pattern
- We need floor(sqrt(x))
- sqrt(x) lies between 1 and x/2 for x ≥ 2
- Use binary search on the value range

2️⃣ Step 2: Initialize Search Space
- left = 1
- right = x / 2

3️⃣ Step 3: Binary Search Rules
While left <= right:
- mid = (left + right) / 2
- If mid * mid == x → return mid
- If mid * mid < x → move right (left = mid + 1)
- If mid * mid > x → move left (right = mid - 1)

4️⃣ Step 4: Loop Exit
- When loop ends, right points to the largest value such that right² ≤ x
- Return right

5️⃣ Step 5: Dry Run Example (x = 10)

left=1, right=5
mid=3 → 3²=9 < 10 → left=4
mid=4 → 4²=16 > 10 → right=3

Loop ends → left=4, right=3 → return right = 3

6️⃣ Step 6: Edge Cases
- x = 0 → return 0
- x = 1 → return 1
- Large x → use long for mid*mid to prevent overflow

7️⃣ Step 7: Complexities

Brute Force:
- Time Complexity: O(√x) → try all i from 1 to √x
- Space Complexity: O(1)

Optimized (Binary Search):
- Time Complexity: O(log x)
- Space Complexity: O(1)

8️⃣ One-liner trick:
“Binary search between 1 and x/2 → compare mid² with x → return right pointer.”
*/
