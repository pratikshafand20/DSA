package binarySearch;/*Problem:
* Given an array of integers nums sorted in non-decreasing order, find the starting and ending position of a given target value.
If target is not found in the array, return [-1, -1].
You must write an algorithm with O(log n) runtime complexity.
Example 1:
Input: nums = [5,7,7,8,8,10], target = 8
Output: [3,4]
Example 2:
Input: nums = [5,7,7,8,8,10], target = 6
Output: [-1,-1]*/

public class FindFirstandLastPositionofElementinSortedArray {
    class Solution {

        // Main function to find the first and last position of target in sorted array
        public int[] searchRange(int[] nums, int target) {

            int n = nums.length;                  // Store length of array

            if (n == 0) return new int[]{-1, -1}; // If array is empty, target cannot exist

            int lb = lowerBound(nums, n, target); // Find first index where value >= target
            int ub = upperBound(nums, n, target); // Find first index where value > target

            // If lower bound is out of array OR element at lb is not target → target not present
            if (lb == n || nums[lb] != target) {
                return new int[]{-1, -1};         // Return [-1, -1] if target not found
            }

            // Otherwise, lb is first occurrence and ub-1 is last occurrence
            return new int[]{lb, ub - 1};
        }

        // Function to find first index where nums[index] >= target
        public int lowerBound(int[] nums, int n, int target) {

            int left = 0;     // Left pointer of binary search
            int right = n - 1;// Right pointer of binary search
            int ans = n;      // Default answer is n (means "not found yet")

            while (left <= right) {               // Standard binary search loop

                int mid = left + (right - left) / 2; // Prevent overflow while calculating mid

                if (nums[mid] >= target) {        // If current element is >= target
                    ans = mid;                    // Store this index as a potential answer
                    right = mid - 1;              // Try to find smaller index on left side
                } else {
                    left = mid + 1;               // Move right if nums[mid] < target
                }
            }

            return ans;                            // Return first position where nums[i] >= target
        }

        // Function to find first index where nums[index] > target
        public int upperBound(int[] nums, int n, int target) {

            int left = 0;      // Left pointer
            int right = n - 1; // Right pointer
            int ans = n;       // Default answer

            while (left <= right) {               // Binary search loop

                int mid = left + (right - left) / 2; // Calculate mid safely

                if (nums[mid] > target) {         // If element is strictly greater than target
                    ans = mid;                    // Store index as potential upper bound
                    right = mid - 1;              // Search on left for smaller index
                } else {
                    left = mid + 1;               // Move right if nums[mid] <= target
                }
            }

            return ans;                            // Return first index where nums[i] > target
        }
    }

}

/*Detailed Notes:
/*
* Find First & Last Position in Sorted Array — Visual Cheat-Sheet
Example:
nums = [1,2,2,2,3,4], target = 2

1️⃣ Step 1: Idea (Binary Search Twice)
We don’t scan linearly.
We use two binary searches:
• lowerBound → first index where value >= target
• upperBound → first index where value > target

Range = [lowerBound, upperBound - 1]

2️⃣ Step 2: Find lowerBound (first >= target)
Binary search rules:
left = 0, right = n-1, ans = n

If nums[mid] >= target:
    ans = mid (possible answer)
    move left → right = mid - 1
Else:
    move right → left = mid + 1

Example:
nums = [1,2,2,2,3,4], target = 2
mid at index 2 → nums[2] = 2 >= 2 → ans = 2 → go left
mid at index 1 → nums[1] = 2 >= 2 → ans = 1 → go left
mid at index 0 → nums[0] = 1 < 2 → go right

lowerBound = 1

3️⃣ Step 3: Find upperBound (first > target)
Binary search rules:
left = 0, right = n-1, ans = n

If nums[mid] > target:
    ans = mid
    move left → right = mid - 1
Else:
    move right → left = mid + 1

Example:
nums = [1,2,2,2,3,4], target = 2
mid at index 2 → nums[2] = 2 <= 2 → go right
mid at index 4 → nums[4] = 3 > 2 → ans = 4 → go left

upperBound = 4

4️⃣ Step 4: Build Answer
If lowerBound == n OR nums[lowerBound] != target:
    target not present → return [-1, -1]
Else:
    first = lowerBound
    last = upperBound - 1

Result = [1, 3]

5️⃣ Key Points to Remember
lowerBound → first occurrence
upperBound → index after last occurrence
Final range = [lb, ub-1]
Binary search avoids linear scanning

Brute Force:
Scan from left until target found → mark first
Scan from right until target found → mark last
Time: O(n), Space: O(1)

Optimized:
Two binary searches
Time: O(log n), Space: O(1)

One-liner trick:
“First >= target gives start, first > target minus one gives end.”
*/
