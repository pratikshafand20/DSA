package binarySearch;/*
Suppose an array of length n sorted in ascending order is rotated between 1 and n times.
For example, the array nums = [0,1,2,4,5,6,7] might become:
[4,5,6,7,0,1,2] if it was rotated 4 times.
[0,1,2,4,5,6,7] if it was rotated 7 times.
Notice that rotating an array [a[0], a[1], a[2], ..., a[n-1]] 1 time results in the array [a[n-1], a[0], a[1], a[2], ..., a[n-2]].
Given the sorted rotated array nums of unique elements, return the minimum element of this array.

You must write an algorithm that runs in O(log n) time.
Example 1:
Input: nums = [3,4,5,1,2]
Output: 1
Explanation: The original array was [1,2,3,4,5] rotated 3 times.
Example 2:
Input: nums = [4,5,6,7,0,1,2]
Output: 0
Explanation: The original array was [0,1,2,4,5,6,7] and it was rotated 4 times.*/


public class FindMinimuminRotatedSortedArray {
    class Solution {

        // Function to find the minimum element in a rotated sorted array (no duplicates)
        public int findMin(int[] nums) {

            int left = 0;                   // Start of search range
            int right = nums.length - 1;    // End of search range

            // Binary search loop until search space reduces to one element
            while (left < right) {

                int mid = left + (right - left) / 2;  // Safe mid calculation

                // If middle element is greater than right → minimum must be in right half
                if (nums[mid] > nums[right]) {
                    left = mid + 1;
                }
                // Otherwise, minimum is in left half including mid
                else {
                    right = mid;
                }
            }

            // When left == right → minimum element found
            return nums[left];
        }
    }

}
/*
* Find Minimum in Rotated Sorted Array (No Duplicates) — Visual Cheat-Sheet
Example:
nums = [4,5,6,7,0,1,2]

1️⃣ Step 1: Identify Pattern
- Array is sorted but rotated
- Minimum element = pivot point after rotation
- Use **binary search**:
  • Compare mid with right to decide search direction

2️⃣ Step 2: Initialize Binary Search
left = 0
right = n - 1

3️⃣ Step 3: Binary Search Rules
While left < right:

- mid = left + (right-left)/2

Compare nums[mid] with nums[right]:
1. If nums[mid] > nums[right] → minimum in right half → left = mid + 1
2. Else (nums[mid] <= nums[right]) → minimum in left half including mid → right = mid

4️⃣ Step 4: Dry Run Example
nums = [4,5,6,7,0,1,2]

left=0, right=6, mid=3 → nums[3]=7, nums[6]=2 → nums[mid]>nums[right] → left=mid+1=4
left=4, right=6, mid=5 → nums[5]=1, nums[6]=2 → nums[mid]<=nums[right] → right=mid=5
left=4, right=5, mid=4 → nums[4]=0, nums[5]=1 → nums[mid]<=nums[right] → right=mid=4

Loop ends → left=right=4 → min=0

5️⃣ Step 5: Edge Cases
- Already sorted array → min = first element
- Single element array → left = 0 → min = nums[0]

6️⃣ Step 6: Complexities

Brute Force:
- Time Complexity: O(n) → scan all elements
- Space Complexity: O(1)

Optimized (Binary Search):
- Time Complexity: O(log n)
- Space Complexity: O(1)

7️⃣ One-liner trick:
“Compare mid with right: if mid > right → search right, else search left including mid.”
*/

