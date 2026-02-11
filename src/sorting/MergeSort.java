package sorting;/*Leetcode:912
912. Sort an Array
Given an array of integers nums, sort the array in ascending order and return it.
You must solve the problem without using any built-in functions in O(nlog(n)) time complexity and with the smallest space complexity possible.
Example 1:
Input: nums = [5,2,3,1]
Output: [1,2,3,5]
Explanation: After sorting the array, the positions of some numbers are not changed (for example, 2 and 3), while the positions of other numbers are changed (for example, 1 and 5).
Example 2:
Input: nums = [5,1,1,2,0,0]
Output: [0,0,1,1,2,5]
Explanation: Note that the values of nums are not necessarily unique.
*/

public class MergeSort {
    class Solution {
        public int[] sortArray(int[] arr) {

            if(arr==null || arr.length<=1 ){
                return arr;
            }
            mergeSort(arr,0,arr.length-1);
            return arr;
        }

        public void mergeSort(int[] nums,int low, int high ){
            if(low>=high) return;
            int mid=low+(high-low)/2;
            //call the function recursively to split into subarrays
            mergeSort(nums,low,mid);
            mergeSort(nums,mid+1,high);
            merge(nums, low, mid, high);
        }
        public int[] merge(int[] nums, int low, int mid, int high){
            int left=low;
            int index=0;
            int right=mid+1;
            int[] result=new int[high-low+1];
            //loop till left reaches to mid and right reaches to high
            while(left<=mid && right<=high){
                if(nums[left] <=nums[right]){
                    result[index++]=nums[left++];
                }
                else{
                    result[index++]=nums[right++];
                }
            }
            //any elements remaianing from left array then copy it to result array
            while(left<=mid){
                result[index++]=nums[left++];
            }//any elements remaianing from right array then copy it to result array
            while(right<=high){
                result[index++]=nums[right++];
            }
            //copy sorted result array into original array
            for(int i=0;i<result.length;i++){
                nums[low+i]=result[i];
            }
            return result;
        }


    }
}
/*
* 📝 LeetCode 912 — Sort an Array (Merge Sort) — Notes
🔹 Problem
Sort an integer array in ascending order.

🔹 Approach
Use Merge Sort (Divide & Conquer):
Recursively split the array into halves.
Sort each half.
Merge the sorted halves.

🔹 Functions
sortArray(arr)
If arr == null or size ≤ 1 → return.
Call mergeSort(arr, 0, n-1).
mergeSort(nums, low, high)
If low >= high → return.
Compute mid.
Recursively sort left and right halves.
Merge them.
merge(nums, low, mid, high)
Merge two sorted halves into a temp array.
Copy temp back to original.

🔹 Time & Space Complexity
Metric	Value
Time	O(n log n)
Space	O(n)
Stable	Yes
🔹 Important Properties
✔ Divide and conquer
✔ Stable sorting
✔ Not in-place
✔ Guaranteed performance
🌳 Recursive Dry Run Tree
Example input:
[5, 2, 3, 1]
Format:

mergeSort(l,r) → sorted subarray

mergeSort(0,3)
├── mergeSort(0,1)
│   ├── mergeSort(0,0) → [5]
│   ├── mergeSort(1,1) → [2]
│   └── merge(0,0,1) → [2,5]
├── mergeSort(2,3)
│   ├── mergeSort(2,2) → [3]
│   ├── mergeSort(3,3) → [1]
│   └── merge(2,2,3) → [1,3]
└── merge(0,1,3) → [1,2,3,5]

🔍 Step-by-step merge
Merge(0,0,1)
[5] + [2] → [2,5]

Merge(2,2,3)
[3] + [1] → [1,3]

Merge(0,1,3)
[2,5] + [1,3] → [1,2,3,5]

🔹 Final Output
[1,2,3,5]

🔹 Edge Cases
Input	Output
[]	[]
[1]	[1]
[3,2]	[2,3]
🎯 One-liner Summary

“Merge sort recursively divides the array into halves, sorts each half, and merges them
to produce a fully sorted array in O(n log n) time.”
*
* ✅ Summary in 7–8 Quick Points

Uses Divide & Conquer.
Recursively splits array into halves.
Base case: one element is sorted.
Merge two sorted halves using two pointers.
Always runs in O(n log n).
Needs extra space.
Stable sorting algorithm.
Better than O(n²) for large data.*/
