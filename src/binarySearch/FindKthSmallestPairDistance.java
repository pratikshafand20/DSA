package binarySearch;/*
The distance of a pair of integers a and b is defined as the absolute difference between a and b.
Given an integer array nums and an integer k, return the kth smallest distance among all th
 pairs nums[i] and nums[j] where 0 <= i < j < nums.length.
Example 1:
Input: nums = [1,3,1], k = 1
Output: 0
Explanation: Here are all the pairs:
(1,3) -> 2
(1,1) -> 0
(3,1) -> 2
Then the 1st smallest distance pair is (1,1), and its distance is 0.
*/

import java.util.Arrays;

public class FindKthSmallestPairDistance {
    class Solution {

        // Function to find the k-th smallest distance among all pairs in the array
        public int smallestDistancePair(int[] nums, int k) {

            Arrays.sort(nums);               // Sort the array to use two-pointer approach

            int low = 0;                     // Minimum possible distance
            int high = nums[nums.length - 1] - nums[0];  // Maximum possible distance

            // Binary search on distance value
            while (low < high) {
                int mid = low + (high - low) / 2;

                int count = countPairs(nums, mid); // Count pairs with distance <= mid

                if (count >= k) {  // Enough pairs → try smaller distance
                    high = mid;
                } else {           // Not enough pairs → increase distance
                    low = mid + 1;
                }
            }

            return low;  // low == high → k-th smallest distance
        }

        // Helper function: counts number of pairs with distance <= D
        private int countPairs(int[] nums, int D) {
            int count = 0;
            int n = nums.length;
            int i = 0;          // Left pointer
            int j = 1;          // Right pointer

            // Sliding window over sorted array
            while (j < n) {
                while (nums[j] - nums[i] > D) {  // Distance too large → move left pointer
                    i++;
                }
                count += j - i;   // All pairs between i..j-1 have distance <= D
                j++;
            }

            return count;         // Total pairs with distance <= D
        }
    }

}
/*
* Kth Smallest Pair Distance — Visual Cheat-Sheet
Example:
nums = [1,3,1], k=1 → sorted nums=[1,1,3] → pair distances = [0,2,2] → 1st smallest=0

1️⃣ Step 1: Identify Pattern
- Want k-th smallest distance among all pairs
- Array can be sorted → use two pointers to count pairs with distance <= mid
- Use binary search on distance value (0 to max-min)

2️⃣ Step 2: Initialize Binary Search
- low = 0 → min possible distance
- high = max(nums) - min(nums) → max possible distance

3️⃣ Step 3: Binary Search Rules
While low < high:
- mid = (low+high)/2
- count = countPairs(nums, mid)
- If count >= k → high = mid (enough pairs → try smaller distance)
- Else → low = mid + 1 (too few pairs → increase distance)

4️⃣ Step 4: Count Pairs (Two-pointer)
- Initialize i=0, j=1
- For each j:
  • While nums[j]-nums[i] > D → i++
  • count += j-i → all pairs i..j-1 have distance <= D
- Returns number of pairs ≤ D

5️⃣ Step 5: Dry Run Example
nums=[1,1,3], k=2

Sorted nums=[1,1,3]
low=0, high=2

Iteration 1:
mid=1, countPairs(mid=1)=1 < 2 → low=mid+1=2

Loop ends → kth smallest distance = 2

6️⃣ Step 6: Edge Cases
- All elements same → distance=0
- k=1 → return smallest distance
- Large array → two-pointer avoids O(n^2) brute force

7️⃣ Step 7: Complexities

Brute Force:
- Time Complexity: O(n^2 log n) → compute all distances & sort
- Space Complexity: O(n^2)

Optimized (Binary Search + Two-Pointer):
- Time Complexity: O(n log(max-min) + n log n) → n for counting, log(max-min) for binary search
- Space Complexity: O(1) → only variables used

8️⃣ One-liner trick:
“Binary search on distance → count pairs ≤ mid using two pointers → narrow down kth smallest.”
*/

