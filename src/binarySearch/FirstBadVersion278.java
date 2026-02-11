package binarySearch;

/*
You are a product manager and currently leading a team to develop a new product.
Unfortunately, the latest version of your product fails the quality check. Since each version is developed based on the previous version, all the versions after a bad version are also bad.

Suppose you have n versions [1, 2, ..., n] and you want to find out the first bad one,
which causes all the following ones to be bad.

You are given an API bool isBadVersion(version) which returns whether version is bad.
Implement a function to find the first bad version. You should minimize the number of calls to the API
Example 1:

Input: n = 5, bad = 4
Output: 4
Explanation:
call isBadVersion(3) -> false
call isBadVersion(5) -> true
call isBadVersion(4) -> true
Then 4 is the first bad version.
*/
public class FirstBadVersion278 {
    /* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

    public class Solution extends VersionControl {

        // Function to find the first bad version
        public int firstBadVersion(int n) {

            int left = 1;          // Lowest possible version
            int right = n;         // Highest possible version

            // Binary search to find first bad version
            while (left < right) {

                int mid = left + (right - left) / 2;   // Safe mid calculation

                boolean result = isBadVersion(mid);    // Check if mid is bad

                if (!result) {
                    left = mid + 1;     // mid is good → first bad must be after mid
                }
                else {
                    right = mid;        // mid is bad → first bad is at mid or before
                }
            }

            return right;   // left == right → first bad version
        }
    }

}
/*
* First Bad Version — Visual Cheat-Sheet
Example:
Versions = [1,2,3,4,5,6,7]
First bad version = 4

1️⃣ Step 1: Identify Pattern
- Versions are monotonic: good → good → good → bad → bad → ...
- Want first index where condition becomes true
- Use binary search on answer space

2️⃣ Step 2: Initialize Pointers
- left = 1
- right = n

3️⃣ Step 3: Binary Search Rules
While left < right:
- mid = (left + right) / 2
- If isBadVersion(mid) is false → left = mid + 1
- Else → right = mid

4️⃣ Step 4: Dry Run Example
n = 7, first bad = 4

left=1, right=7 → mid=4 → isBadVersion(4)=true → right=4
left=1, right=4 → mid=2 → isBadVersion(2)=false → left=3
left=3, right=4 → mid=3 → isBadVersion(3)=false → left=4

left=right=4 → answer = 4

5️⃣ Step 5: Edge Cases
- First version is bad → return 1
- No bad versions → not possible as per problem guarantee

6️⃣ Step 6: Complexities

Brute Force:
- Time Complexity: O(n)
- Space Complexity: O(1)

Optimized (Binary Search):
- Time Complexity: O(log n)
- Space Complexity: O(1)

7️⃣ One-liner trick:
“Find the first true in a false→true monotonic array using binary search.”
*/
