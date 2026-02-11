package sorting;/* Given an integer array nums, return an integer array counts where
counts[i] is the number of smaller elements to the right of nums[i].
Example 1:

Input: nums = [5,2,6,1]
Output: [2,1,1,0]
Explanation:
To the right of 5 there are 2 smaller elements (2 and 1).
To the right of 2 there is only 1 smaller element (1).
To the right of 6 there is 1 smaller element (1).
To the right of 1 there is 0 smaller element.*/

import java.util.ArrayList;
import java.util.List;

public class CountOfSmallerNumbersAfterSelf315 {
    class Solution {

        public List<Integer> countSmaller(int[] nums) {
            int n = nums.length;

            // Stores the current order of indices (to track original positions)
            int[] index = new int[n];

            // Stores the final count of smaller elements after each index
            int[] count = new int[n];

            // Temporary array used during merging
            int[] temp = new int[n];

            // Initialize index array to original positions
            for (int i = 0; i < n; i++) index[i] = i;

            // Perform modified merge sort on the indices
            mergeSort(nums, index, temp, count, 0, n - 1);

            // Convert the count array to a List<Integer> to return
            List<Integer> res = new ArrayList<>();
            for (int c : count) res.add(c);
            return res;
        }

        // Recursive merge sort function
        private void mergeSort(int[] nums, int[] index, int[] temp, int[] count, int low, int high) {
            if (low >= high) return; // Base case: single element

            int mid = low + (high - low) / 2; // Find mid-point

            // Recursively sort left half
            mergeSort(nums, index, temp, count, low, mid);

            // Recursively sort right half
            mergeSort(nums, index, temp, count, mid + 1, high);

            // Merge left and right halves and count smaller elements
            merge(nums, index, temp, count, low, mid, high);
        }

        // Merge function that counts smaller elements
        private void merge(int[] nums, int[] index, int[] temp, int[] count, int low, int mid, int high) {
            int left = low;       // Pointer for left subarray
            int right = mid + 1;  // Pointer for right subarray
            int pos = low;        // Pointer for temp array
            int rightCount = 0;   // Counts number of right elements smaller than current left

            // Merge elements while both subarrays have elements
            while (left <= mid && right <= high) {
                if (nums[index[right]] < nums[index[left]]) {
                    // Right element is smaller → moves ahead of left element
                    temp[pos++] = index[right++];  // Place right element in temp
                    rightCount++;                  // Increment count for left elements
                } else {
                    // Left element is smaller or equal → add number of smaller right elements
                    count[index[left]] += rightCount;
                    temp[pos++] = index[left++];   // Place left element in temp
                }
            }

            // Copy remaining left elements, adding any counted right elements
            while (left <= mid) {
                count[index[left]] += rightCount;
                temp[pos++] = index[left++];
            }

            // Copy remaining right elements (no count needed)
            while (right <= high) {
                temp[pos++] = index[right++];
            }

            // Copy sorted indices back to index array for next merge
            for (int i = low; i <= high; i++) {
                index[i] = temp[i];
            }
        }
    }

}

/*Notes:
* Problem
Given an array nums[], for each element, count how many numbers after it are smaller.
Output: Array/List of counts.

Pattern / Concept
Divide & Conquer + Merge Sort
While merging, you can count “smaller elements to the right” efficiently.

Key Idea
Track original indices because merge sort reorders elements.
During merge, if a right element < left element, it moves ahead → contributes
* to the count of left element.
*
Accumulate rightCount for all remaining left elements.
Approach (Optimal)
Create:
index[] → stores original positions
count[] → stores answer
temp[] → helper array for merge
Perform standard merge sort on index[] based on values in nums[].

During merge:
Keep rightCount = 0
If right < left → increment rightCount
If left is placed → count[leftIndex] += rightCount
Continue recursively.
Return count[] as List.

Time & Space Complexity
Time: O(N log N)
Space: O(N) → for index, count, temp

One-liner / Trick
While merging, count how many smaller elements from the right cross each left element —
* that’s exactly how many elements are smaller after the left element.
mergeSort(0,3)
|
|-- mergeSort(0,1)
|   |-- mergeSort(0,0)
|   |-- mergeSort(1,1)
|   |-- merge(0,0,1) -> count = [1,0,0,0]
|
|-- mergeSort(2,3)
|   |-- mergeSort(2,2)
|   |-- mergeSort(3,3)
|   |-- merge(2,2,3) -> count = [1,0,1,0]
|
|-- merge(0,1,3) -> count = [2,1,1,0]

PSEUDO Code
Function countSmaller(nums):
    1. Initialize count array of size n with zeros
    2. Initialize index array of size n with values 0 to n-1
       // keeps track of original positions
    3. Call mergeSort(nums, index, count, low=0, high=n-1)
    4. Return count as list


Function mergeSort(nums, index, count, low, high):
    1. If low >= high, return
    2. mid = (low + high) / 2
    3. mergeSort left half (low to mid)
    4. mergeSort right half (mid+1 to high)
    5. merge left and right halves


Function merge(nums, index, count, low, mid, high):
    1. Initialize pointers for left and right subarrays
    2. Initialize rightCount = 0
       // counts number of smaller elements from right subarray
    3. While left and right have elements:
         a. If right element < left element:
              - increment rightCount
              - place right index first
         b. Else:
              - add rightCount to count[left index]
              - place left index
    4. Add remaining left elements to count using rightCount
    5. Copy merged indices back to index array
*/

/*Refer this for detailed notes:
* Count of Smaller Numbers After Self Notes

Problem:
Given an integer array nums, for each element, find the number of smaller elements to its right.
Brute Force Approach
For each element nums[i], iterate through all elements to the right (nums[i+1..n-1]).
Count the number of elements smaller than nums[i].
Store the count.

Complexity:
Time: O(n^2)
Space: O(n)

Optimized Approach (Using Merge Sort)
Idea:
Use modified merge sort on indices to count smaller elements efficiently.
While merging, we can count how many elements from the right half move before left elements — this gives the number of smaller elements to the right.

Key Steps / Approach
Initialize Index Array:
index[i] = i → stores original positions of elements in nums.
Count Array:
count[i] → stores the number of smaller elements after nums[i].

Temporary Array:
temp[] → used to hold indices during merge operations.

Modified Merge Sort:
Recursively sort left and right halves (using indices).
While merging, if a right element is smaller than a left element, increment a counter.
Add this counter to count[left] whenever left element is placed.
*
Merge Function:
Pointers left → left subarray, right → right subarray, rightCount → number of smaller right elements seen so far.
Merge elements into temp while updating count.

Return Result:
After merge sort completes, count[i] contains the answer for each element.
Convert count[] to List<Integer> and return.

Dry Run (Example)
Input: [5, 2, 6, 1]

Step	Left Index	Right Index	Action	count[]	Explanation
Merge [5,2]	0	1	2 < 5 → move right first	[1,0,0,0]	5 has 1 smaller to right
Merge [6,1]	2	3	1 < 6 → move right first	[1,0,1,0]	6 has 1 smaller to right
Merge [5,2,6,1]	0-1	2-3	Compare left and right, count smaller from right	[2,1,1,0]	5 → 2 smaller after, 2 → 1 smaller after, etc.

Output: [2, 1, 1, 0]

Key Differences from Regular Merge Sort
Instead of sorting values directly, sort indices to track original positions.
While merging, count how many right elements move ahead of left elements.
The counting logic is added during merge, not afterward.

Complexity
Time: O(n log n) → same as merge sort
Space: O(n) → temporary arrays and index array

Key Trick / One-liner
“Use merge sort + indices → count smaller elements on the right while merging.”

Important Notes to Remember
Index array keeps original positions; without it, we lose track of which element belongs where.
count[i] is updated only when left element is placed, using rightCount.
Right elements smaller than left are counted incrementally during merge.
Temporary array temp is needed to avoid overwriting indices before counting is done.
Recursive merge sort logic remains same, only extra counting step added.*/
