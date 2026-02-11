package binarySearch;/*
Suppose an array of length n sorted in ascending order is rotated between 1 and n times.
For example, the array nums = [0,1,4,4,5,6,7] might become:
[4,5,6,7,0,1,4] if it was rotated 4 times.
[0,1,4,4,5,6,7] if it was rotated 7 times.
Notice that rotating an array [a[0], a[1], a[2], ..., a[n-1]] 1 time results in the array [a[n-1], a[0],
 a[1], a[2], ..., a[n-2]].

Given the sorted rotated array nums that may contain duplicates, return the minimum element of this array.
You must decrease the overall operation steps as much as possible.
Example 1:
Input: nums = [1,3,5]
Output: 1
Example 2:
Input: nums = [2,2,2,0,1]
Output: 0*/


public class FindMinimuminRotatedSortedArrayII {
    class Solution {

        // Function to find the minimum element in a rotated sorted array with duplicates
        public int findMin(int[] nums) {

            int left = 0;                   // Start of search range
            int right = nums.length - 1;    // End of search range

            // Continue until search space reduces to one element
            while (left < right) {

                int mid = left + (right - left) / 2;  // Safe calculation of mid to avoid overflow

                // Case 1: Minimum is in the right half
                if (nums[mid] > nums[right]) {
                    left = mid + 1;
                }
                // Case 2: Minimum is in the left half including mid
                else if (nums[mid] < nums[right]) {
                    right = mid;
                }
                // Case 3: nums[mid] == nums[right], cannot determine which side minimum lies
                else {
                    right--;  // Reduce search space safely
                }
            }

            // When left == right, the minimum element is found
            return nums[left];
        }
    }

    /*
* Find Minimum in Rotated Sorted Array with Duplicates — Visual Cheat-Sheet
Example:
nums = [3,4,5,1,2], nums = [2,2,2,0,1]

1️⃣ Step 1: Identify Pattern
- Rotated sorted array (may contain duplicates)
- Minimum element = pivot point after rotation
- Use **modified binary search**
  • Compare mid with right to decide which side contains minimum
  • Handle duplicates carefully

2️⃣ Step 2: Initialize Binary Search
left = 0
right = n - 1

3️⃣ Step 3: Binary Search Rules
While left < right:

- mid = left + (right - left)/2

Compare nums[mid] with nums[right]:
1. If nums[mid] > nums[right] → minimum in right half → left = mid + 1
2. If nums[mid] < nums[right] → minimum in left half including mid → right = mid
3. If nums[mid] == nums[right] → cannot determine → right--

4️⃣ Step 4: Dry Run Example
nums = [2,2,2,0,1]

left=0, right=4, mid=2 → nums[2]=2, nums[4]=1 → nums[mid]>nums[right] → left=mid+1=3
left=3, right=4, mid=3 → nums[3]=0, nums[4]=1 → nums[mid]<nums[right] → right=mid=3

Loop ends → left=right=3 → min=0

5️⃣ Step 5: Edge Cases
- All elements same → reduce right until left==right
- Single element → left=0
- Already sorted → returns first element

6️⃣ Step 6: Complexities

Brute Force:
- Time Complexity: O(n) → scan all elements
- Space Complexity: O(1)

Optimized (Modified Binary Search):
- Time Complexity: O(log n) average
- Worst-case O(n) → if many duplicates hide order
- Space Complexity: O(1)

7️⃣ One-liner trick:
“Compare mid with right: if greater → min in right, if smaller → min in left including mid, if equal → shrink right.”
*/


}
