package binarySearch;/*
Given a sorted integer array arr, two integers k and x, return the k closest integers to x in the array.
The result should also be sorted in ascending order.
An integer a is closer to x than an integer b if:
|a - x| < |b - x|, or
|a - x| == |b - x| and a < b

Example 1:
Input: arr = [1,2,3,4,5], k = 4, x = 3
Output: [1,2,3,4]
Example 2:
Input: arr = [1,1,2,3,4,5], k = 4, x = -1
Output: [1,1,2,3]*/

import java.util.ArrayList;
import java.util.List;

public class FindKClosestElements658 {
    class Solution {

        // Function to find k closest elements to x in a sorted array
        public List<Integer> findClosestElements(int[] arr, int k, int x) {

            int left = 0;                    // Start index of sliding window
            int right = arr.length - k;     // Last possible start index of window size k
            List<Integer> list = new ArrayList<>();

            // Binary search to find the best window of size k
            while (left < right) {

                int mid = left + (right - left) / 2;

                // Compare distance of two possible windows:
                // Window starting at mid vs window starting at mid+1
                if ((arr[mid + k] - x) < (x - arr[mid])) {
                    left = mid + 1;         // Shift window to the right
                }
                else {
                    right = mid;            // Keep or move window to the left
                }
            }

            // Collect k elements starting from the optimal left index
            for (int i = left; i < left + k; i++) {
                list.add(arr[i]);
            }

            return list;
        }
    }

}
/*
* Find K Closest Elements — Visual Cheat-Sheet
Example:
arr = [1,2,3,4,5], k = 4, x = 3 → answer = [1,2,3,4]

1️⃣ Step 1: Identify Pattern
- Array is sorted
- Want a contiguous window of size k with minimum distance from x
- Binary search on the starting index of the window

2️⃣ Step 2: Search Space
- left = 0
- right = n - k (last valid start index for window of size k)

3️⃣ Step 3: Binary Search Rule
Compare two windows:
Window A: [mid ... mid+k-1]
Window B: [mid+1 ... mid+k]

If arr[mid+k] is closer to x than arr[mid], shift right.

Rule:
If (arr[mid+k] - x) < (x - arr[mid]) → left = mid + 1
Else → right = mid

4️⃣ Step 4: Dry Run Example
arr=[1,2,3,4,5], k=4, x=3

left=0, right=1
mid=0

Compare:
arr[mid]=1 → |1-3|=2
arr[mid+k]=arr[4]=5 → |5-3|=2

Equal → move left window → right=mid=0

Window starts at 0 → answer=[1,2,3,4]

5️⃣ Step 5: Edge Cases
- x smaller than all elements → return first k elements
- x larger than all elements → return last k elements
- k = array length → return entire array

6️⃣ Step 6: Complexities

Brute Force:
- Time Complexity: O(n*k) → check all windows
- Space Complexity: O(1)

Optimized (Binary Search Window):
- Time Complexity: O(log(n-k) + k)
- Space Complexity: O(1) (excluding output list)

7️⃣ One-liner trick:
“Binary search the starting index of the k-window using distance comparison.”
*/
