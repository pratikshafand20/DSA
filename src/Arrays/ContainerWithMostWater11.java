package Arrays;

public class ContainerWithMostWater11 {
    class Solution {
        public int maxArea(int[] height) {

            // To store the maximum water that can be contained
            int maxWater = 0;

            // Two pointers: start and end of the array
            int p1 = 0;
            int p2 = height.length - 1;

            // Continue until both pointers meet
            while (p2 > p1) {

                // Width between the two lines
                int width = p2 - p1;

                // Height is limited by the shorter line
                int h = Math.min(height[p1], height[p2]);

                // Area formed between the two lines
                int area = h * width;

                // Move the pointer pointing to the smaller height
                // because it limits the container height
                if (height[p1] < height[p2]) {
                    p1++;
                } else {
                    p2--;
                }

                // Update maximum area found so far
                if (area > maxWater) {
                    maxWater = area;
                }
            }

            // Return the maximum water that can be stored
            return maxWater;
        }
    }
}
/*
===========================================
LEETCODE 11 – CONTAINER WITH MOST WATER
===========================================

Problem Summary:
Given an integer array height[] where each element represents the height
of a vertical line, find two lines that together with the x-axis form a
container such that the container holds the maximum amount of water.

------------------------------------------------
Brute Force Approach:
------------------------------------------------
1. Use two nested loops.
2. For every pair (i, j):
   - Calculate width = j - i
   - Height = min(height[i], height[j])
   - Area = width × height
3. Track the maximum area.

------------------------------------------------
Why Brute Force Works:
------------------------------------------------
✔ Tries all possible containers
❌ Very slow for large inputs

------------------------------------------------
Brute Force Complexity:
------------------------------------------------
Time:  O(n²)
Space: O(1)

------------------------------------------------
Optimized Approach (Two Pointer Technique):
------------------------------------------------
1. Initialize two pointers:
   - left = 0
   - right = n - 1
2. Calculate area using:
   - width = right - left
   - height = min(height[left], height[right])
3. Store maximum area.
4. Move the pointer with smaller height:
   - If height[left] < height[right] → left++
   - Else → right--
5. Repeat until left < right.

------------------------------------------------
Why This Works:
------------------------------------------------
✔ Width decreases as pointers move inward
✔ To increase area, height must increase
✔ Only the smaller height limits water storage
✔ Moving the larger height never helps

------------------------------------------------
Code Logic:
------------------------------------------------
- Use two pointers
- Calculate area at each step
- Update maximum area
- Move the pointer pointing to smaller height

------------------------------------------------
Dry Run Example:
------------------------------------------------
Input: height = [1,8,6,2,5,4,8,3,7]

left = 0, right = 8
width = 8, height = 1 → area = 8

Move left →
left = 1, right = 8
width = 7, height = 7 → area = 49 ✅

Maximum area = 49

------------------------------------------------
Time & Space Complexity:
------------------------------------------------
Time:  O(n)
Space: O(1)

------------------------------------------------
Key Interview Points:
------------------------------------------------
✔ Uses Two Pointer technique
✔ Greedy approach
✔ Always move smaller height pointer
✔ Optimal solution compared to brute force

------------------------------------------------
Common Mistakes:
------------------------------------------------
❌ Moving pointer based on index instead of height
❌ Using nested loops
❌ Forgetting min(height[left], height[right])
❌ Updating pointer before calculating area

------------------------------------------------
One-Line Interview Trick:
------------------------------------------------
"Use two pointers and always move the pointer with smaller height
because it limits the container’s water capacity."

===========================================
*/

