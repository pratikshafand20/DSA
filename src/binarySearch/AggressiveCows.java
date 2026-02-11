package binarySearch;

import java.util.Arrays;
/*You are given an array with unique elements of stalls[], which denote the positions of stalls.
You are also given an integer k which denotes the number of aggressive cows. The task is to assign
stalls to k cows such that the minimum distance between any two of them is the maximum possible.
Examples:
Input: stalls[] = [1, 2, 4, 8, 9], k = 3
Output: 3
Explanation: The first cow can be placed at stalls[0],
the second cow can be placed at stalls[2] and
the third cow can be placed at stalls[3].
The minimum distance between cows in this case is 3, which is the largest among all possible ways.
Input: stalls[] = [10, 1, 2, 7, 5], k = 3
Output: 4
Explanation: The first cow can be placed at stalls[0],
the second cow can be placed at stalls[1] and
the third cow can be placed at stalls[4].
The minimum distance between cows in this case is 4, which is the largest among all possible ways.
*/
public class AggressiveCows {
    class Solution {
        // Function to maximize minimum distance
        public int aggressiveCows(int[] stalls, int k) {
            // Sort stalls
            Arrays.sort(stalls);
            // Define search space
            int n=stalls.length;
            int low=1;
            int ans=0;
            int high=stalls[n-1] - stalls[0];
            // Binary search
            while(low<=high){
                // Find mid distance
                int mid=low+(high-low)/2;
                // If placement possible
                if(canWePlace(stalls, mid, k)==true){
                    // Store answer
                    ans=mid;
                    // Try bigger distance
                    low=mid+1;
                }
                else{
                    // Try smaller distance
                    high=mid-1;
                }
            }
            // Return result
            return ans;

        }
        // Function to check if cows can be placed with distance d
        public static boolean canWePlace(int[] arr, int dist, int cows){
            // Place first cow at first stall
            int countCows=1;
            int lastCowsPos=arr[0];
            // Loop through stalls
            for(int i=1;i<arr.length;i++){
                // If stall is at least d away from last placed cow
                if(arr[i] - lastCowsPos >=dist){
                    // Place cow here
                    countCows++;
                    // Update last position
                    lastCowsPos=arr[i];
                }
                // If all cows are placed successfully
                if(countCows>=cows) return true;
            }
            // Could not place all cows
            return false;
        }
    }
}
/*Notes:
🐄 Aggressive Cows — Notes
🔹 Problem Summary
You are given positions of stalls and k cows.
You must place the cows in stalls such that the minimum distance between any two cows is as large as possible.

🔹 Key Observation
The answer is a distance.
If we can place cows with distance d, then we can also place them with any distance < d.
This gives a monotonic function → suitable for binary search on answer.

🔹 Approach Used
👉 Binary Search on Answer + Greedy Checking
We binary search on the minimum distance d and check if placement is possible.

🔹 Brute Force Approach (for understanding)
Idea:
Try all possible distances from 1 to max(stall) - min(stall) and check for each if placement is possible.

Steps:
Sort stalls.
For d = 1 to maxDistance:
Check if we can place all cows with distance d.
Time Complexity: O(N * D) where D = maxDistance
Not efficient for large inputs.

🔹 Optimized Approach (Your Code)
1️⃣ Sort stalls
So distances are meaningful.
Arrays.sort(stalls);

2️⃣ Define binary search space
Variable	Meaning
low = 1	Minimum possible distance
high = stalls[n-1] - stalls[0]	Maximum possible distance
ans	Stores best valid distance
3️⃣ Binary search loop
while(low <= high){
    int mid = low + (high - low)/2;
    if(canWePlace(stalls, mid, k)){
        ans = mid;
        low = mid + 1;
    } else {
        high = mid - 1;
    }
}

If we can place cows with distance mid, try larger distance.
Otherwise, try smaller distance.

4️⃣ Greedy placement check
public static boolean canWePlace(int[] arr, int dist, int cows){
    int countCows = 1;
    int lastCowsPos = arr[0];
    for(int i = 1; i < arr.length; i++){
        if(arr[i] - lastCowsPos >= dist){
            countCows++;
            lastCowsPos = arr[i];
        }
        if(countCows >= cows) return true;
    }
    return false;
}

Logic:
Place first cow at first stall.
Always place next cow at the earliest stall which is at least dist away.
This greedy strategy works because placing earlier leaves more room for remaining cows.

🔹 Why Greedy + Binary Search works
Feasibility (canWePlace) is monotonic:
If distance d works → all d' < d will also work.
That monotonicity enables binary search.

🔹 Time and Space Complexity
Part	Complexity
Sorting	O(N log N)
Binary search	O(log(maxDist))
Each feasibility check	O(N)
Total	O(N log N + N log(maxDist))
Space	O(1) extra
🔹 Edge Cases
If k == 2, answer is simply stalls[n-1] - stalls[0].
If stalls have equal positions (not usually allowed), result may be 0.
Works for large inputs efficiently.

🔹 Final One-Liner
We binary search the maximum minimum distance and use greedy placement to check feasibility.

✅ Summary
Concept	Used
Binary Search on Answer	✅
Greedy Placement	✅
Sorting	✅*/

/*Detailed notes: Refer this to get concepts
* Approach
Sort Stall Positions:
Sort the array of stall positions in ascending order.
Sorting ensures we can apply binary search on distances.

Binary Search on Minimum Distance:
Search space: low = 1 (minimum possible distance), high = max(stall) - min(stall) (maximum possible distance).
Use binary search to find the largest distance d for which placement is feasible.

Feasibility Check (Can Place Cows?):
Place the first cow at the first stall.
Iterate through stalls: if the distance from the last placed cow ≥ d, place a cow.
If all k cows are placed → feasible, else not.

Update Binary Search:
If feasible → try a larger distance (low = mid + 1)
If not feasible → try smaller distance (high = mid - 1)

Return Maximum Distance:
Store mid when feasible → this is the candidate answer.
After binary search completes → return ans.

Key Difference from Brute Force:
Brute force checks all possible pairs of stalls → O(n^2)
Optimized: Binary search on answer + greedy placement → O(n log(max-min))

Complexity:
Time: O(n log(max-min))
Space: O(1)

Key Trick / One-liner:
“Binary search the minimum distance + greedily place cows → maximize minimum distance”

Dry Run (Example)

Stalls: [1, 2, 4, 8, 9], Cows: 3

Step	Distance d	Action	Cows Placed	Feasible?
1	mid=4	Place at 1 → next ≥5 → place at 8	2	❌
2	mid=2	Place at 1 → next ≥3 → place at 4 → next ≥6 → place at 8	3	✅ → store ans=2
3	mid=3	Place at 1 → next ≥4 → place at 4 → next ≥7 → place at 8	3	✅ → update ans=3

Answer: 3 → largest minimum distance achievable.*/


