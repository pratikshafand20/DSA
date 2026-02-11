package binarySearch;

public class GuessNumberHigherorLower374 {
    /**
     * Forward declaration of guess API.
     * @paramnum   your guess
     * @return       -1 if num is higher than the picked number
     *                1 if num is lower than the picked number
     *                0 if num is equal to the picked number
     * int guess(int num);
     */

    public class Solution extends GuessGame {

        // Function to find the picked number between 1 and n
        public int guessNumber(int n) {

            int left = 1;          // Lowest possible number
            int right = n;         // Highest possible number

            // Standard binary search
            while (right >= left) {

                int mid = left + (right - left) / 2;  // Avoid overflow

                int result = guess(mid);   // Compare mid with the picked number

                if (result == 0) {
                    return mid;             // Correct guess
                }
                else if (result < 0) {
                    right = mid - 1;        // mid is too high → move left
                }
                else {
                    left = mid + 1;         // mid is too low → move right
                }
            }

            return -1;   // Should never happen if input is valid
        }
    }

}
/*
* Guess Number Higher or Lower — Visual Cheat-Sheet
Example:
n = 10, picked = 6

1️⃣ Step 1: Identify Pattern
- Search space = [1 ... n]
- Feedback from guess(mid):
  • -1 → mid is too high
  •  1 → mid is too low
  •  0 → correct

- Use binary search to minimize guesses

2️⃣ Step 2: Initialize Pointers
- left = 1
- right = n

3️⃣ Step 3: Binary Search Rules
While left <= right:
- mid = (left + right) / 2
- Call result = guess(mid)
- If result == 0 → found → return mid
- If result < 0 → right = mid - 1
- If result > 0 → left = mid + 1

4️⃣ Step 4: Dry Run Example
n = 10, picked = 6

left=1, right=10 → mid=5 → guess(5)=1 (too low) → left=6
left=6, right=10 → mid=8 → guess(8)=-1 (too high) → right=7
left=6, right=7 → mid=6 → guess(6)=0 → found

5️⃣ Step 5: Edge Cases
- n = 1 → only possible answer is 1
- Picked number is at boundary (1 or n)
- Always guaranteed to exist

6️⃣ Step 6: Complexities

Brute Force:
- Time Complexity: O(n) → guess sequentially
- Space Complexity: O(1)

Optimized (Binary Search):
- Time Complexity: O(log n)
- Space Complexity: O(1)

7️⃣ One-liner trick:
“Binary search between 1 and n using feedback from guess(mid).”
*/


