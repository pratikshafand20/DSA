package sorting;/*Segregate Even and Odd numbers
Difficulty: BasicAccuracy: 42.11%Submissions: 37K+Points: 1
Given an array arr, write a program segregating even and odd numbers.
The program should put all even numbers first in sorted order, and then odd numbers in sorted order.

Note:- You don't have to return the array, you have to modify it in-place.

Example:

Input: arr[] = [12, 34, 45, 9, 8, 90, 3]
Output: [8, 12, 34, 90, 3, 9, 45]
Explanation: Even numbers are 12, 34, 8 and 90. Rest are odd numbers.
Input: arr[] = [0, 1, 2, 3, 4]
Output: [0, 2, 4, 1, 3]
Explanation: 0 2 4 are even and 1 3 are odd numbers. */

public class SegregateEvenAndOddNumbers {
    class Solution {

        // Main function to segregate even and odd numbers and sort them
        void segregateEvenOdd(int[] arr) {
            if (arr == null || arr.length == 0) return;  // Edge case: empty array

            // Step 1: Partition the array into evens (left) and odds (right)
            sortEvenOdd(arr);

            // Step 2: Find the first odd index after partition
            int partitionIndex = findFirstOdd(arr);

            // Step 3: Sort the even numbers portion (from start to partitionIndex-1)
            mergeSort(arr, 0, partitionIndex - 1);

            // Step 4: Sort the odd numbers portion (from partitionIndex to end)
            mergeSort(arr, partitionIndex, arr.length - 1);
        }

        // Partition array so that evens are on left, odds on right
        public void sortEvenOdd(int[] arr) {
            int left = 0, right = arr.length - 1;

            // Continue until pointers cross
            while (left < right) {
                // Move left forward while current element is even
                while (left < right && arr[left] % 2 == 0) left++;

                // Move right backward while current element is odd
                while (left < right && arr[right] % 2 == 1) right--;

                // Swap elements if out-of-place
                if (left < right) {
                    int temp = arr[left];
                    arr[left] = arr[right];
                    arr[right] = temp;
                    left++;   // Move pointers after swap
                    right--;
                }
            }
        }

        // Find the index of first odd number after partition
        private int findFirstOdd(int[] arr) {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] % 2 == 1) return i;  // first odd found
            }
            return arr.length; // No odd numbers in array
        }

        // Merge Sort function to sort a portion of array
        public void mergeSort(int[] nums, int low, int high) {
            if (low >= high) return;  // Base case: single element is sorted

            int mid = low + (high - low) / 2;  // Find middle index

            mergeSort(nums, low, mid);        // Sort left half
            mergeSort(nums, mid + 1, high);   // Sort right half
            merge(nums, low, mid, high);      // Merge sorted halves
        }

        // Merge function used by merge sort
        public void merge(int[] arr, int low, int mid, int high) {
            int[] temp = new int[high - low + 1];  // Temporary array to hold merged elements
            int left = low;       // Pointer for left subarray
            int right = mid + 1;  // Pointer for right subarray
            int index = 0;        // Pointer for temp array

            // Merge elements from both halves in sorted order
            while (left <= mid && right <= high) {
                if (arr[left] <= arr[right]) temp[index++] = arr[left++];
                else temp[index++] = arr[right++];
            }

            // Copy remaining elements from left half (if any)
            while (left <= mid) temp[index++] = arr[left++];

            // Copy remaining elements from right half (if any)
            while (right <= high) temp[index++] = arr[right++];

            // Copy merged elements back into original array
            for (int i = 0; i < temp.length; i++) {
                arr[low + i] = temp[i];
            }
        }
    }

}

/*
* Problem: Segregate Even and Odd Numbers and Sort Them
Given: An array of integers
Task:
Move all even numbers to the left and odd numbers to the right.
Sort the even numbers in ascending order.
Sort the odd numbers in ascending order.
*
Brute Force Approach
Create two separate arrays: even[] and odd[].
Traverse original array:
If element is even → append to even[]
Else → append to odd[]
Sort even[] and odd[] individually.
Combine them: [sorted even] + [sorted odd]

Time Complexity:
Partition: O(n)
Sort evens: O(e log e)
Sort odds: O(o log o)
Combine: O(n)
Overall: O(n log n)

Space Complexity:
O(n) extra space for even and odd arrays
Cons: Uses extra memory → not in-place.

Optimal Approach (In-place + Merge Sort)
Steps:
Partition array → Evens to left, Odds to right using two pointers.
Find partition index → first odd number in array.
Sort even part using merge sort.
Sort odd part using merge sort.

Time Complexity:
Partition → O(n)
Merge sort → O(e log e + o log o) ≈ O(n log n)
Space Complexity: O(n) (merge sort temporary array)

Pseudo Code
function segregateEvenOdd(arr):
    if arr is empty: return

    // Step 1: Partition evens left, odds right
    partition(arr)

    // Step 2: Find first odd index
    firstOdd = findFirstOdd(arr)

    // Step 3: Sort even part
    mergeSort(arr, 0, firstOdd-1)

    // Step 4: Sort odd part
    mergeSort(arr, firstOdd, arr.length-1)

function partition(arr):
    left = 0, right = n-1
    while left < right:
        move left until arr[left] is odd
        move right until arr[right] is even
        if left < right:
            swap arr[left], arr[right]
            left++, right--

function findFirstOdd(arr):
    for i=0 to n-1:
        if arr[i] % 2 == 1:
            return i
    return n

Dry Run (Smaller Example)
Input:
arr = [8, 3, 12, 9, 4]

Step	Array State	Action / Explanation
Initial	[8, 3, 12, 9, 4]	Original array
Partition	[8, 4, 12, 9, 3]	Evens to left, odds to right
Find Partition Index	firstOddIndex = 3	Index of first odd number (9)
Merge Sort Evens	[4, 8, 12, 9, 3]	Even subarray [8,4,12] sorted
Merge Sort Odds	[4, 8, 12, 3, 9]	Odd subarray [9,3] sorted
Final Array	[4, 8, 12, 3, 9]	Correct output: evens sorted, odds sorted
Key Learnings

Stable partition ensures duplicates remain in correct order.
Sorting subarrays separately avoids mixing evens/odds.
Using two pointers avoids extra arrays (more optimal than brute force).
Merge sort is stable and works well on each partitioned part.

One-liner Trick
Partition + Merge Sort:
"Move evens left, odds right, then sort each part separately."

Summary Table
Approach	Time Complexity	Space Complexity	Notes
Brute Force	O(n log n)	O(n)	Extra arrays for evens and odds
Optimal	O(n log n)	O(n)	In-place partition + merge sort*/

/* IMP Notes: Differnece in normal merge sort and this
* Original Merge Sort
Call: mergeSort(arr, 0, arr.length - 1)

Inside mergeSort:
Recursively sort left half: mergeSort(arr, low, mid)
Recursively sort right half: mergeSort(arr, mid+1, high)

After both recursive calls finish, merge combines both halves into a single sorted array.
✅ Result: Entire array is fully sorted.
Even-Odd Merge Sort in this problem
First, partition the array so that evens are on the left and odds on the right.

Example: [8, 3, 12, 9, 4] → [8,12,4 | 3,9]
Call mergeSort on evens only: mergeSort(arr, 0, partitionIndex - 1)
Inside this call, recursive mergeSort works only on even numbers.
Merge combines left and right halves of evens into a temp array → copied back to original array positions.
Call mergeSort on odds only: mergeSort(arr, partitionIndex, arr.length - 1)
Recursive mergeSort works only on odd numbers.
Merge combines left and right halves of odds into a temp array → copied back to original array positions.
No merge happens between evens and odds
Because we never call mergeSort across the partition boundary.
This preserves “evens first, odds second” order, as required.

✅ Key Concept
Each merge sort works within its own boundaries.
The temp array in merge is local to that call, so evens are sorted in one temp array, odds in another temp array.
The two sorted parts are copied back to the original array separately, never merged together, which is exactly what we want for this problem. */

/*
* Even-Odd Merge Sort: Visual Cheat-Sheet
Example Array: [8, 3, 12, 9, 4]
1️⃣ Step 1: Partition Even and Odd
Use two pointers:
left moves forward while even
right moves backward while odd
Swap when arr[left] is odd and arr[right] is even
Result after partition: [8, 12, 4 | 3, 9]
partitionIndex = 3 → first odd index

2️⃣ Step 2: Sort Even Part
Call mergeSort(arr, 0, partitionIndex-1) → [8,12,4]
Recursively divide:
[8,12,4] → [8,12] + [4]
[8,12] → [8] + [12] → merge → [8,12]
merge [8,12] + [4] → [4,8,12]
Evens sorted only within indices 0–2

3️⃣ Step 3: Sort Odd Part
Call mergeSort(arr, partitionIndex, arr.length-1) → [3,9]
Recursively divide:
[3,9] → [3] + [9] → merge → [3,9]
Odds sorted only within indices 3–4

4️⃣ Step 4: Combine
No merge across evens/odds
Final array: [4,8,12,3,9] → evens first (sorted), odds next (sorted)

5️⃣ Key Points to Remember
Partition first → evens left, odds right
Recursively sort within each partition only
Merge function merges only the given indices
Evens and odds never mix in merge → preserves problem requirement

Time Complexity: O(n log n) (merge sort on n elements)
Space Complexity: O(n) (temporary array in merge)

One-liner trick: “Partition → Sort Each Partition → Keep Order”*/
