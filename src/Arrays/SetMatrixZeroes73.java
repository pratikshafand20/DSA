package Arrays;

public class SetMatrixZeroes73 {

}
//brute force solution-- this solution have problem for below matrix =
 /*
    //[[-2147483648],[2],[3]]
    //Output
    //[[0],[2],[3]]
    Expected
    [[-2147483648],[2],[3]]

    class Solution {
        public void setZeroes(int[][] matrix) {

            // Number of rows in the matrix
            int m = matrix.length;

            // Number of columns in the matrix
            int n = matrix[0].length;

            // Temporary marker value used to mark cells
            // Integer.MIN_VALUE is chosen because it will not conflict
            // with valid matrix values (as per constraints)
            int MARKER = Integer.MIN_VALUE;

            // First pass: Traverse the entire matrix
            // Whenever a 0 is found, mark all non-zero elements
            // in the corresponding row and column with MARKER
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {

                    // If the current cell is 0
                    if (matrix[i][j] == 0) {

                        // Mark all non-zero elements in the same row
                        for (int col = 0; col < n; col++) {
                            // Do not overwrite existing zeros
                            if (matrix[i][col] != 0) {
                                matrix[i][col] = MARKER;
                            }
                        }

                        // Mark all non-zero elements in the same column
                        for (int row = 0; row < m; row++) {
                            // Do not overwrite existing zeros
                            if (matrix[row][j] != 0) {
                                matrix[row][j] = MARKER;
                            }
                        }
                    }
                }
            }

            // Second pass: Convert all marked cells to 0
            // This finalizes the result without affecting original zeros
            for (int k = 0; k < m; k++) {
                for (int l = 0; l < n; l++) {
                    if (matrix[k][l] == MARKER) {
                        matrix[k][l] = 0;
                    }
                }
            }
        }
    }

*/

//Better Approach--uses extra space to mark the rows and columns with 0
//Instead of marking directly in the matrix, keep two extra arrays:
//One to track which rows need to be zeroed.
//One to track which columns need to be zeroed.
/*
class Solution {
    public void setZeroes(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        // Arrays to mark rows and columns that need to be zeroed
        boolean[] rowZero = new boolean[m];
        boolean[] colZero = new boolean[n];

        // First pass: identify rows and columns that contain 0
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 0) {
                    rowZero[i] = true;
                    colZero[j] = true;
                }
            }
        }

        // Second pass: set cells to 0 based on marked rows and columns
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (rowZero[i] || colZero[j]) {
                    matrix[i][j] = 0;
                }
            }
        }
    }
}

*/