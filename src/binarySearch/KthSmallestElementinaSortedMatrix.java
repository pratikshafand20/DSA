package binarySearch;/*
Given an n x n matrix where each of the rows and columns is sorted in ascending order,
return the kth smallest element in the matrix.
Note that it is the kth smallest element in the sorted order, not the kth distinct element.
You must find a solution with a memory complexity better than O(n2).
Example 1:
Input: matrix = [[1,5,9],[10,11,13],[12,13,15]], k = 8
Output: 13
Explanation: The elements in the matrix are [1,5,9,10,11,12,13,13,15], and the 8th smallest number is 13
*/

public class KthSmallestElementinaSortedMatrix {
    class Solution {

        // Function to find the kth smallest element in a row & column sorted matrix
        public int kthSmallest(int[][] matrix, int k) {

            int n = matrix.length;                // Size of matrix (n x n)
            int left = matrix[0][0];              // Minimum element
            int right = matrix[n-1][n-1];         // Maximum element

            // Binary search over value range, not indices
            while (left < right) {
                int mid = left + (right - left) / 2;

                int count = countLessEqual(matrix, mid);  // Count of elements <= mid

                if (count < k) {          // Too few elements → need larger numbers
                    left = mid + 1;
                } else {                  // Enough elements → maybe mid is the answer
                    right = mid;
                }
            }

            return left;  // left == right → kth smallest element
        }

        // Helper function to count elements <= mid
        public int countLessEqual(int[][] matrix, int mid) {
            int n = matrix.length;

            int row = n - 1;     // Start from bottom-left corner
            int col = 0;
            int count = 0;

            while (row >= 0 && col < n) {

                // If current element <= mid, all elements above in this column are also <= mid
                if (matrix[row][col] <= mid) {
                    count += row + 1;   // Add all elements in this column up to current row
                    col++;               // Move to next column
                }
                else {
                    row--;               // Move up if current element > mid
                }
            }

            return count;             // Total number of elements <= mid
        }
    }

}
/*
* Kth Smallest Element in a Sorted Matrix — Visual Cheat-Sheet
Example:
matrix = [
 [1, 5, 9],
 [10,11,13],
 [12,13,15]
], k=8 → kth smallest = 13

1️⃣ Step 1: Identify Pattern
- Matrix is row & column sorted
- Can do **binary search on value range**
- Count elements ≤ mid to guide search

2️⃣ Step 2: Initialize Binary Search
- left = matrix[0][0]  → smallest element
- right = matrix[n-1][n-1] → largest element

3️⃣ Step 3: Binary Search Rules
While left < right:
- mid = (left+right)/2
- count = countLessEqual(matrix, mid)
- If count < k → left = mid+1 (need larger values)
- Else → right = mid (mid might be answer)

4️⃣ Step 4: Count Function (countLessEqual)
- Start from bottom-left: row=n-1, col=0
- While row >=0 && col<n:
  • If matrix[row][col] ≤ mid → all elements above (row+1) ≤ mid → add count → move right (col++)
  • Else → move up (row--)
- Returns number of elements ≤ mid

5️⃣ Step 5: Dry Run Example
matrix = [
 [1, 5, 9],
 [10,11,13],
 [12,13,15]
], k=8

Value search range: left=1, right=15

Iteration 1:
mid=(1+15)/2=8 → countLessEqual=2 < 8 → left=9

Iteration 2:
mid=(9+15)/2=12 → count=5 < 8 → left=13

Iteration 3:
mid=(13+15)/2=14 → count=8 ≥ 8 → right=14

Iteration 4:
mid=(13+14)/2=13 → count=8 ≥ 8 → right=13

Loop ends → left=right=13 → 8th smallest element = 13

6️⃣ Step 6: Edge Cases
- k=1 → return smallest element
- k=n*n → return largest element

7️⃣ Step 7: Complexities

Brute Force:
- Time Complexity: O(n^2 log n) → flatten & sort
- Space Complexity: O(n^2)

Optimized (Binary Search + Count):
- Time Complexity: O(n * log(max-min)) → n rows traversed per binary search step
- Space Complexity: O(1)

8️⃣ One-liner trick:
“Binary search on value range → count elements ≤ mid → adjust left/right until kth smallest.”
*/

