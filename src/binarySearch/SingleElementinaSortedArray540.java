package binarySearch;/*
You are given a sorted array consisting of only integers where every element appears exactly twice,
 except for one element which appears exactly once.
Return the single element that appears only once.
Your solution must run in O(log n) time and O(1) space.
Example 1:
Input: nums = [1,1,2,3,3,4,4,8,8]
Output: 2
Example 2:
Input: nums = [3,3,7,7,10,11,11]
Output: 10
*/

public class SingleElementinaSortedArray540 {
    class Solution {

        // Function to find the single non-duplicate element in a sorted array
        // Array contains all elements twice except for one single element
        public int singleNonDuplicate(int[] arr) {

            int left = 0;                   // Start of search range
            int right = arr.length - 1;     // End of search range

            while (left <= right) {

                int mid = left + (right - left) / 2;  // Safe mid calculation
                int leftCount = 0;                    // Count of elements on left side of mid

                // Check if mid itself is the single element
                if ((mid == 0 || arr[mid] != arr[mid - 1]) &&
                        (mid == arr.length - 1 || arr[mid] != arr[mid + 1])) {
                    return arr[mid];                 // Found the single element
                }

                // If mid forms a pair with previous element
                if (mid > 0 && arr[mid] == arr[mid - 1]) {
                    leftCount = mid - 1 - left;     // Number of elements to the left of the pair

                    // Check parity to decide which side contains the single element
                    if (leftCount % 2 == 1) {
                        right = mid - 2;            // Single element on left side
                    } else {
                        left = mid + 1;             // Single element on right side
                    }
                }
                // If mid forms a pair with next element
                else if (mid < arr.length - 1 && arr[mid] == arr[mid + 1]) {
                    leftCount = mid - left;         // Number of elements to the left of the pair

                    // Check parity to decide which side contains the single element
                    if (leftCount % 2 == 1) {
                        right = mid - 1;            // Single element on left side
                    } else {
                        left = mid + 2;             // Single element on right side
                    }
                }
                // This else is redundant, but safe
                else {
                    return arr[mid];
                }
            }

            // Should never reach here if input guarantees one single element
            return arr[left];
        }
    }

}


/*
* Single Element in a Sorted Array — Visual Cheat-Sheet
Example:
arr = [1,1,2,3,3,4,4,8,8] → single = 2

1️⃣ Step 1: Identify Pattern
- Array is sorted, all elements appear twice except one single element
- Use **binary search with index parity**:
    • Left side of pair has even number of elements → single on right
    • Left side of pair has odd number of elements → single on left

2️⃣ Step 2: Initialize Binary Search
left = 0
right = n - 1

3️⃣ Step 3: Binary Search Rules
While left <= right:

- mid = left + (right - left)/2

Check if mid is single element:
- If arr[mid] != arr[mid-1] and arr[mid] != arr[mid+1] → return arr[mid]

Else check which side the single element lies using **parity**:

1. If arr[mid] == arr[mid-1] → pair is left
   leftCount = mid-1-left
   - If leftCount % 2 == 1 → single on left → right = mid-2
   - Else → single on right → left = mid+1

2. If arr[mid] == arr[mid+1] → pair is right
   leftCount = mid-left
   - If leftCount % 2 == 1 → single on left → right = mid-1
   - Else → single on right → left = mid+2

4️⃣ Step 4: Dry Run Example
arr = [1,1,2,3,3,4,4,8,8]

Iteration 1:
left=0, right=8, mid=4 → arr[4]=3, arr[3]=3 → pair on left
leftCount=3 → odd → single on left → right=mid-2=2

Iteration 2:
left=0, right=2, mid=1 → arr[1]=1, arr[0]=1 → pair on left
leftCount=0 → even → single on right → left=mid+1=2

Iteration 3:
left=2, right=2 → arr[2]=2 → single found

5️⃣ Step 5: Edge Cases
- Single element at start or end
- Array of size 1 → return arr[0]

6️⃣ Step 6: Complexities

Brute Force:
- Time Complexity: O(n) → scan array
- Space Complexity: O(1)

Optimized (Binary Search with parity):
- Time Complexity: O(log n)
- Space Complexity: O(1)

7️⃣ One-liner trick:
“Check mid with neighbors, use index parity to decide which half contains the single element.”
*/

