package binarySearch;

/*Problem:
Given a sorted array of distinct integers and a target value, return the index if the target is found.
If not, return the index where it would be if it were inserted in order.
You must write an algorithm with O(log n) runtime complexity.
Example 1:
Input: nums = [1,3,5,6], target = 5
Output: 2
Example 2:
Input: nums = [1,3,5,6], target = 2
Output: 1*/
public class SearchInsertPosition35 {
    class Solution {

        // Function to find insertion index of target in sorted array
        // This is effectively a Lower Bound implementation
        public int searchInsert(int[] nums, int target) {

            int left = 0;                     // Left pointer
            int right = nums.length - 1;      // Right pointer
            int ans = nums.length;            // Default answer (insert at end)

            // Binary search to find lower bound
            while (left <= right) {

                int mid = left + (right - left) / 2;

                // Lower bound logic:
                // first index where nums[mid] >= target
                if (nums[mid] >= target) {
                    ans = mid;                // Potential lower bound
                    right = mid - 1;          // Search left side for earlier occurrence
                } else {
                    left = mid + 1;           // Continue right
                }
            }

            return ans;                       // Final insertion index (lower bound)
        }
    }

}

/*
/*
* Search Insert Position — Visual Cheat-Sheet (Lower Bound Version)
Example:
nums = [1,3,5,6], target = 5

1️⃣ Step 1: Identify Pattern
This is a **Lower Bound Problem**:
Find the first index where nums[index] >= target

- If target exists → returns its index
- If target doesn't exist → returns index where it should be inserted

2️⃣ Step 2: Initialize Binary Search
left = 0
right = n-1
ans = n  (default insert at end)

3️⃣ Step 3: Binary Search Rules (Lower Bound Logic)
If nums[mid] >= target → store mid as potential answer, move left
Else → move right

4️⃣ Step 4: Dry Run Example
nums = [1,3,5,6], target = 5

left=0, right=3
mid=1 → nums[1]=3 < 5 → left=2
mid=2 → nums[2]=5 >= 5 → ans=2, right=1

Loop ends → ans = 2 → index to insert target

5️⃣ Step 5: Edge Cases
target smaller than all → returns 0
target larger than all → returns n
target exists → returns its index

6️⃣ Step 6: Complexities

Brute Force:
- Time Complexity: O(n) → scan array linearly
- Space Complexity: O(1) → no extra space

Optimized (Lower Bound):
- Time Complexity: O(log n) → binary search
- Space Complexity: O(1) → constant space

7️⃣ One-liner trick:
“Lower Bound → first index where value >= target gives insertion point.”
*/


