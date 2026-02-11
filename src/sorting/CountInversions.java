package sorting;/*GFG-Count Inversions

Given an array of integers arr[]. You have to find the Inversion Count of the array.
Note : Inversion count is the number of pairs of elements (i, j) such that i < j and arr[i] > arr[j].
Examples:
Input: arr[] = [2, 4, 1, 3, 5]
Output: 3
Explanation: The sequence 2, 4, 1, 3, 5 has three inversions (2, 1), (4, 1), (4, 3).
Input: arr[] = [2, 3, 4, 5, 6]
Output: 0
Explanation: As the sequence is already sorted so there is no inversion count.
*/

public class CountInversions {
    class Solution {
        static int inversionCount(int arr[]) {
            // Code Here
            int count=0;
            count=mergeSort(arr,0,arr.length-1);
            return count;
        }
        // Merge sort function
        public static int  mergeSort(int[] nums, int low, int high){
            int count=0;
            if(low>=high){
                return count;
            }
            int mid=low+(high-low)/2;
            // Count inversions in left half
            count+=mergeSort(nums,low,mid);
            // Count inversions in right half
            count+=mergeSort(nums,mid+1,high);
            // Count inversions during merge
            count+=merge(nums,low,mid,high);
            return count;
        }

        // Function to merge two halves and count inversions
        public static int merge(int[] arr, int low, int mid, int high){
            // Variable to count inversions
            int count=0;
            // Starting indices of left and right halves
            int index=0;
            int left=low;
            int right=mid+1;
            // Temporary array
            int[] result=new int[high-low+1];
            // Merge elements in sorted order
            while(left<=mid && right<=high)
            {
                if(arr[left] <= arr[right])
                {
                    result[index++]=arr[left++];
                }
                else
                {
                    result[index++]=arr[right++];
                    count+=(mid-left+1);// Count inversions
                }
            }
            // Copy remaining elements of left half
            while(left<=mid){
                result[index++]=arr[left++];
            }
            // Copy remaining elements of right half
            while(right<=high){
                result[index++]=arr[right++];
            }
            // Copy back to original array
            for(int i=0;i<result.length;i++){
                arr[low+i]=result[i];
            }
            return count;
        }
    }
}
/*Notes:
📝 Merge Sort + Inversion Count — Complete Notes
🔹 Definition
An inversion is a pair (i, j) such that:
i < j  and  arr[i] > arr[j]
Example:
[2,4,1,3,5] → inversions = (2,1), (4,1), (4,3)
Total = 3

🔹 Why Merge Sort?
Brute force takes O(n²).
Merge sort counts inversions in O(n log n) by:
Dividing the array recursively
Counting inversions inside halves
Counting cross inversions during merge

🔹 Recursive Formula
For subarray [low..high]:
inv(low,high) = inv(low,mid) + inv(mid+1,high) + crossInv(low,mid,high)

🔹 Key Observation
During merge:
If:
arr[left] > arr[right]
Then:
count += (mid - left + 1)
Because all remaining elements in left half are greater than arr[right].

🌳 Recursive Split Tree with Counts and Sorted Values
Input:
[2, 4, 1, 3, 5]
Format:
mergeSort(l,r) → inversions | sorted array

mergeSort(0,4) → 3 | [1,2,3,4,5]
├── mergeSort(0,2) → 2 | [1,2,4]
│   ├── mergeSort(0,1) → 0 | [2,4]
│   │   ├── mergeSort(0,0) → 0 | [2]
│   │   ├── mergeSort(1,1) → 0 | [4]
│   │   └── merge(0,0,1) → 0 | [2,4]
│   ├── mergeSort(2,2) → 0 | [1]
│   └── merge(0,1,2) → 2 | [1,2,4]
├── mergeSort(3,4) → 0 | [3,5]
│   ├── mergeSort(3,3) → 0 | [3]
│   ├── mergeSort(4,4) → 0 | [5]
│   └── merge(3,3,4) → 0 | [3,5]
└── merge(0,2,4) → 1 | [1,2,3,4,5]

🔢 Where counts come from
Merge Step	Compared	Inversions Added
merge(0,1,2)	2,4 vs 1	2
merge(0,2,4)	4 vs 3	1

Total = 3
🔹 Algorithm Steps
Split array into halves recursively
Sort left and right halves
Merge them:
Compare elements
If arr[left] > arr[right], add (mid-left+1)
Copy merged array back
Return inversion count

🔹 Time and Space Complexity
Metric	Complexity
Time	O(n log n)
Space	O(n)
Recursion Stack	O(log n)
Stable	Yes
In-place	No
🔹 Important Properties

✔ Counts inversions during merge, not at the end
✔ Uses sorted halves to count multiple inversions at once
✔ Works for large input sizes efficiently

🎯 One-liner Summary

"Merge sort counts inversions by adding (mid - left + 1) whenever a right element is smaller than the current left element,
 because it forms inversions with all remaining elements in the left half."*/

/*Detailed notes:
* Key Steps / Approach — Count of Smaller Numbers After Self
Initialize Index Array
index[i] = i → stores the original positions of elements in nums.
This allows us to sort positions without losing original order information.
Count Array
count[i] → stores how many smaller elements appear after nums[i] in the array.
Initially all values are 0.

Temporary Array
temp[] → used during merge to temporarily store sorted indices.
Helps avoid overwriting index[] while merging.
Modified Merge Sort
Perform merge sort on the index[] array instead of nums[].
Left and right halves are recursively sorted based on values in nums.
Merge Function (Core Logic)

Use three pointers:
left → start of left half
right → start of right half
rightCount → number of elements from right half already placed before left

Counting Logic
If nums[index[right]] < nums[index[left]]:
Place index[right] first.
Increment rightCount (this means one smaller element is before all remaining left elements).

Else:
Add rightCount to count[index[left]].
Place index[left].
Remaining Elements Handling

If left elements remain:
Add rightCount to each remaining left element’s count.

If right elements remain:
Just copy them — no counting needed.
Copy Back
Copy merged indices from temp[] back to index[] for next merge steps.

Return Result
After merge sort finishes, count[i] holds the number of smaller elements after nums[i].
Convert count[] to List<Integer> and return.

One-Line Summary
“Sort indices using merge sort and count how many right-side elements jump ahead of each left element.”

*/


