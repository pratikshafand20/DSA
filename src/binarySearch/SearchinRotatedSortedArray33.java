package binarySearch;

/*
There is an integer array nums sorted in ascending order (with distinct values).

Prior to being passed to your function, nums is possibly left rotated at an unknown index k
(1 <= k < nums.length) such that the resulting array is [nums[k], nums[k+1], ..., nums[n-1], nums[0],
 nums[1], ..., nums[k-1]] (0-indexed). For example, [0,1,2,4,5,6,7] might be left rotated by 3 indices
  and become [4,5,6,7,0,1,2].

Given the array nums after the possible rotation and an integer target, return the index of target
if it is in nums, or -1 if it is not in nums.
You must write an algorithm with O(log n) runtime complexity.
Example 1:
Input: nums = [4,5,6,7,0,1,2], target = 0
Output: 4
*/
public class SearchinRotatedSortedArray33 {
    class Solution {

        // Function to search target in a rotated sorted array (no duplicates)
        public int search(int[] nums, int target) {

            int left = 0;                    // Start of array
            int right = nums.length - 1;     // End of array

            // Binary search loop
            while (right >= left) {

                int mid = left + (right - left) / 2;  // Safe mid calculation

                if (target == nums[mid]) {
                    return mid;              // Target found
                }

                // Check if left half is sorted
                if (nums[left] <= nums[mid]) {

                    // Target lies in the left sorted part
                    if (target < nums[mid] && target >= nums[left]) {
                        right = mid - 1;    // Move to left half
                    }
                    else {
                        left = mid + 1;     // Move to right half
                    }
                }
                // Otherwise, right half must be sorted
                else {

                    // Target lies in the right sorted part
                    if (target > nums[mid] && target <= nums[right]) {
                        left = mid + 1;     // Move to right half
                    }
                    else {
                        right = mid - 1;    // Move to left half
                    }
                }
            }

            return -1;   // Target not found
        }
    }

}
/*
* Search in Rotated Sorted Array — Visual Cheat-Sheet
Example:
nums = [4,5,6,7,0,1,2], target = 0 → index = 4

1️⃣ Step 1: Identify Pattern
- Array is sorted but rotated
- One half is always sorted
- Use modified binary search

2️⃣ Step 2: Binary Search Logic
At every step:
- mid = (left + right) / 2
- If nums[mid] == target → return mid

Check which half is sorted:
- If nums[left] <= nums[mid] → left half is sorted
- Else → right half is sorted

3️⃣ Step 3: Decide Where Target Lies

If left half sorted:
  - If target in [nums[left], nums[mid]) → go left
  - Else → go right

If right half sorted:
  - If target in (nums[mid], nums[right]] → go right
  - Else → go left

4️⃣ Step 4: Dry Run Example
nums = [4,5,6,7,0,1,2], target=0

left=0, right=6 → mid=3 → nums[mid]=7
Left half sorted [4,5,6,7]
Target not in it → left=mid+1=4

left=4, right=6 → mid=5 → nums[mid]=1
Left half sorted [0,1]
Target in it → right=mid-1=4

left=4, right=4 → mid=4 → nums[mid]=0 → found

5️⃣ Step 5: Edge Cases
- Array not rotated → normal binary search
- Target not present → return -1
- Single element → check directly

6️⃣ Step 6: Complexities

Brute Force:
- Time Complexity: O(n)
- Space Complexity: O(1)

Optimized (Modified Binary Search):
- Time Complexity: O(log n)
- Space Complexity: O(1)

7️⃣ One-liner trick:
“Find sorted half → check if target lies there → discard the other half.”
*/
