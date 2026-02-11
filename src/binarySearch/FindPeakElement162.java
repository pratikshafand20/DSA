package binarySearch;/*A peak element is an element that is strictly greater than its neighbors.
Given a 0-indexed integer array nums, find a peak element, and return its index.
If the array contains multiple peaks, return the index to any of the peaks.
You may imagine that nums[-1] = nums[n] = -∞. In other words, an element is always considered to be
 strictly greater than a neighbor that is outside the array.
You must write an algorithm that runs in O(log n) time.
Example 1:
Input: nums = [1,2,3,1]
Output: 2
Explanation: 3 is a peak element and your function should return the index number 2.
*/

public class FindPeakElement162 {
    class Solution {

        // Function to find a peak element in the array
        // A peak element is one that is strictly greater than its neighbors
        public int findPeakElement(int[] nums) {

            int left = 0;                   // Start of search range
            int right = nums.length - 1;    // End of search range

            // Binary search loop until left meets right
            while (left < right) {

                int mid = left + (right - left) / 2;  // Safe mid calculation

                // If mid element is smaller than next element
                // Then peak must be in right half
                if (nums[mid] < nums[mid + 1]) {
                    left = mid + 1;
                }
                // Otherwise, peak is in left half including mid
                else {
                    right = mid;
                }
            }

            // When left == right → peak element found
            return left;
        }
    }

}

/*
* Find Peak Element — Visual Cheat-Sheet
Example:
nums = [1,2,3,1] → peak = 3 at index 2
nums = [1,2,1,3,5,6,4] → peaks = 2 or 5

1️⃣ Step 1: Identify Pattern
- Array can have multiple peaks
- A peak: nums[i] > nums[i-1] && nums[i] > nums[i+1]
- Use **binary search**:
  • Compare nums[mid] with nums[mid+1] to decide search direction

2️⃣ Step 2: Initialize Binary Search
left = 0
right = n - 1

3️⃣ Step 3: Binary Search Rules
While left < right:

- mid = left + (right - left)/2

Compare nums[mid] with nums[mid+1]:
1. If nums[mid] < nums[mid+1] → peak is in right half → left = mid + 1
2. Else → peak is in left half including mid → right = mid

4️⃣ Step 4: Dry Run Example
nums = [1,2,3,1]

left=0, right=3, mid=1 → nums[1]=2, nums[2]=3 → nums[mid]<nums[mid+1] → left=mid+1=2
left=2, right=3, mid=2 → nums[2]=3, nums[3]=1 → nums[mid]>nums[mid+1] → right=mid=2

Loop ends → left=right=2 → peak=3 at index 2

5️⃣ Step 5: Edge Cases
- Single element array → peak = nums[0]
- Strictly increasing → peak = last element
- Strictly decreasing → peak = first element

6️⃣ Step 6: Complexities

Brute Force:
- Time Complexity: O(n) → scan all elements
- Space Complexity: O(1)

Optimized (Binary Search):
- Time Complexity: O(log n)
- Space Complexity: O(1)

7️⃣ One-liner trick:
“Compare mid with next element: if increasing → search right, else → search left including mid.”
*/
