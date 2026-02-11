package binarySearch;/*
Write an efficient algorithm that searches for a value target in an m x n integer matrix matrix.
 This matrix has the following properties:
Integers in each row are sorted in ascending from left to right.
Integers in each column are sorted in ascending from top to bottom.

Example 1:
Input: matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = 5
Output: true*/

public class Searcha2DMatrixII240 {
    class Solution {

        // Function to search a target in a row-wise and column-wise sorted matrix
        public boolean searchMatrix(int[][] matrix, int target) {

            int rows = 0;                       // Start from first row
            int column = matrix[0].length - 1;  // Start from last column (top-right corner)

            // Traverse until we go out of bounds
            while (rows < matrix.length && column >= 0) {

                if (target == matrix[rows][column]) {
                    return true;                // Target found
                }
                // If target is greater than current element → move down
                else if (target > matrix[rows][column]) {
                    rows++;
                }
                // If target is smaller than current element → move left
                else {
                    column--;
                }
            }

            return false;                       // Target not found in matrix
        }
    }

}
/*
* Search a 2D Matrix II — Visual Cheat-Sheet
Example:
matrix = [
 [1, 4, 7, 11, 15],
 [2, 5, 8, 12, 19],
 [3, 6, 9, 16, 22],
 [10,13,14,17,24],
 [18,21,23,26,30]
], target = 5 → true

1️⃣ Step 1: Identify Pattern
- Matrix is sorted row-wise and column-wise
- Top-right corner strategy:
  • If current element > target → move left
  • If current element < target → move down

2️⃣ Step 2: Initialize Pointers
- rows = 0 → first row
- column = last column (matrix[0].length-1)

3️⃣ Step 3: Search Rules
While rows < matrix.length && column >= 0:
1. If matrix[rows][column] == target → return true
2. If target > matrix[rows][column] → move down (rows++)
3. Else → move left (column--)

4️⃣ Step 4: Dry Run Example
matrix = [
 [1, 4, 7],
 [2, 5, 8],
 [3, 6, 9]
], target=5

Start: rows=0, col=2 → matrix[0][2]=7 → 7>5 → col--
rows=0, col=1 → matrix[0][1]=4 → 4<5 → rows++
rows=1, col=1 → matrix[1][1]=5 → target found → return true

5️⃣ Step 5: Edge Cases
- Single row or column → same logic applies
- Target smaller than smallest element → return false immediately
- Target larger than largest element → return false immediately

6️⃣ Step 6: Complexities

Brute Force:
- Time Complexity: O(m*n) → scan all elements
- Space Complexity: O(1)

Optimized (Top-right corner search):
- Time Complexity: O(m + n)
  • Each step moves either left or down → at most m+n steps
- Space Complexity: O(1)

7️⃣ One-liner trick:
“Start top-right → if current > target move left, if current < target move down.”
*/

