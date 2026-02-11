package binarySearch;/*
You are given an integer mountain array arr of length n where the values increase to a peak element and then decrease.
Return the index of the peak element.
Your task is to solve it in O(log(n)) time complexity.

Example 1:
Input: arr = [0,1,0]
Output: 1
Example 2:
Input: arr = [0,2,1,0]
Output: 1
*/

public class PeakIndexinaMountainArray852 {
    class Solution {

        // Function to find the peak index in a mountain array
        public int peakIndexInMountainArray(int[] arr) {

            int left = 0;                    // Start of the array
            int right = arr.length - 1;     // End of the array

            // Binary search loop
            while (left < right) {

                int mid = left + (right - left) / 2;  // Safe mid calculation

                // If slope is increasing, peak lies on the right side
                if (arr[mid + 1] > arr[mid]) {
                    left = mid + 1;
                }
                // If slope is decreasing, peak lies on the left side or at mid
                else {
                    right = mid;
                }
            }

            return left;   // left == right → peak index
        }
    }

}

/*
* Peak Index in a Mountain Array — Visual Cheat-Sheet
Example:
arr = [1,3,5,7,6,4,2] → peak index = 3 (value 7)

1️⃣ Step 1: Identify Pattern
- Array increases then decreases (mountain shape)
- Peak is where arr[i-1] < arr[i] > arr[i+1]
- Use binary search on slope

2️⃣ Step 2: Binary Search Idea
At mid:
- If arr[mid] < arr[mid+1] → we are on increasing slope → go right
- Else → we are on decreasing slope → go left or stay

3️⃣ Step 3: Movement Rules
If arr[mid+1] > arr[mid] → left = mid + 1
Else → right = mid

4️⃣ Step 4: Dry Run Example
arr = [1,3,5,7,6,4,2]

left=0, right=6 → mid=3 → arr[4]=6 < arr[3]=7 → move left → right=3
left=0, right=3 → mid=1 → arr[2]=5 > arr[1]=3 → move right → left=2
left=2, right=3 → mid=2 → arr[3]=7 > arr[2]=5 → move right → left=3

left=right=3 → peak index = 3

5️⃣ Step 5: Edge Cases
- Minimum size is 3
- Peak is never at index 0 or last index

6️⃣ Step 6: Complexities

Brute Force:
- Time Complexity: O(n)
- Space Complexity: O(1)

Optimized (Binary Search):
- Time Complexity: O(log n)
- Space Complexity: O(1)

7️⃣ One-liner trick:
“Compare mid with mid+1 to know the slope direction and move toward the peak.”
*/
