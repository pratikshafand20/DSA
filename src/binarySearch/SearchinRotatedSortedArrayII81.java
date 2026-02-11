package binarySearch;/*
There is an integer array nums sorted in non-decreasing order (not necessarily with distinct values).
Before being passed to your function, nums is rotated at an unknown pivot index k (0 <= k < nums.length)
 such that the resulting array is [nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]]
  (0-indexed).
For example, [0,1,2,4,4,4,5,6,6,7] might be rotated at pivot index 5 and become [4,5,6,6,7,0,1,2,4,4].
Given the array nums after the rotation and an integer target, return true if target is in nums, or false if it is not in nums.
You must decrease the overall operation steps as much as possible.

Example 1:
Input: nums = [2,5,6,0,0,1,2], target = 0
Output: true
Example 2:
Input: nums = [2,5,6,0,0,1,2], target = 3
Output: false
*/

public class SearchinRotatedSortedArrayII81 {
    class Solution {

        // Function to search target in a rotated sorted array with duplicates
        public boolean search(int[] arr, int target) {

            int left = 0;                  // Start of search range
            int right = arr.length - 1;    // End of search range

            while (left <= right) {        // Continue while search space is valid

                int mid = (left + right) / 2;  // Middle index

                if (arr[mid] == target) {      // Target found
                    return true;
                }

                // If left, mid, and right are all equal, we cannot tell which side is sorted
                if (arr[left] == arr[mid] && arr[mid] == arr[right]) {
                    left++;     // Reduce search space from left
                    right--;    // Reduce search space from right
                    continue;   // Continue to next iteration
                }

                // Check if left part is sorted
                if (arr[left] <= arr[mid]) {
                    // If target lies within left sorted part
                    if (target >= arr[left] && target < arr[mid]) {
                        right = mid - 1;      // Search left
                    } else {
                        left = mid + 1;       // Search right
                    }
                }
                // Right part must be sorted
                else {
                    // If target lies within right sorted part
                    if (target > arr[mid] && target <= arr[right]) {
                        left = mid + 1;       // Search right
                    } else {
                        right = mid - 1;      // Search left
                    }
                }
            }

            return false;  // Target not found
        }
    }

}

/*
* Search in Rotated Sorted Array with Duplicates — Visual Cheat-Sheet
Example:
arr = [2,5,6,0,0,1,2], target = 0

1️⃣ Step 1: Identify Pattern
- Rotated sorted array (with possible duplicates)
- Binary search needs adjustment for rotation and duplicates
- Idea: at least one side (left or right) is sorted

2️⃣ Step 2: Initialize Binary Search
left = 0, right = n-1

3️⃣ Step 3: Binary Search Rules
While left <= right:
- mid = (left+right)/2
- If arr[mid] == target → return true

Handle duplicates:
- If arr[left] == arr[mid] == arr[right] → cannot determine sorted side
    → shrink both ends (left++, right--)

Check sorted sides:
- If left to mid is sorted (arr[left] <= arr[mid]):
    - If target in left..mid → right = mid-1
    - Else → left = mid+1
- Else (mid to right is sorted):
    - If target in mid..right → left = mid+1
    - Else → right = mid-1

4️⃣ Step 4: Example Dry Run
arr = [2,5,6,0,0,1,2], target = 0

left=0, right=6, mid=3 → arr[3]=0 → target found → return true

5️⃣ Step 5: Edge Cases
- Duplicates like [1,0,1,1,1] → shrink ends if left==mid==right
- Single element array
- Target not in array → return false

6️⃣ Step 6: Complexities

Brute Force:
- Time Complexity: O(n) → scan each element
- Space Complexity: O(1)

Optimized (Modified Binary Search):
- Time Complexity: O(log n) average
    * Worst-case O(n) if many duplicates (e.g., all elements equal)
- Space Complexity: O(1)

7️⃣ One-liner trick:
“Identify sorted side, check if target lies in it, else search other side. Shrink ends if duplicates hide the order.”
*/