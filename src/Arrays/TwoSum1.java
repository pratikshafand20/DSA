package Arrays;

import java.util.HashMap;
import java.util.Map;

public class TwoSum1 {
    class Solution {
        public int[] twoSum(int[] nums, int target) {
            // Create a HashMap to store numbers we've seen so far along with their indices
            Map<Integer, Integer> map = new HashMap<>();

            // Array to store the indices of the two numbers that sum to target
            int num[] = new int[2];

            // Iterate over the array
            for (int i = 0; i < nums.length; i++) {
                // Calculate the number needed to reach target with current nums[i]
                int complement = target - nums[i];

                // Check if this complement has already been seen
                if (map.containsKey(complement)) {
                    // If yes, we found the two numbers
                    num[0] = map.get(complement); // index of complement
                    num[1] = i;                   // current index
                    return num;                   // return result immediately
                }

                // Otherwise, store current number with its index for future checks
                map.put(nums[i], i);
            }

            // Problem guarantees exactly one solution, so this line will never be reached
            return num;
        }
    }

}

/*
===========================================
LEETCODE 1 – TWO SUM
===========================================

Problem Summary:
Given an array of integers 'nums' and an integer 'target', find
indices of two numbers such that they add up to target. Each
input has exactly one solution, and the same element cannot
be used twice. Return indices in any order.

------------------------------------------------
Brute Force Approach:
------------------------------------------------

1. Try all possible pairs:
   - For each index i, loop through all j > i
   - If nums[i] + nums[j] == target → return [i, j]

------------------------------------------------
Why Brute Force Works:
------------------------------------------------
✔ Checks all pairs to guarantee a solution
❌ Time-consuming for large arrays

------------------------------------------------
Brute Force Complexity:
------------------------------------------------
Time:  O(n²)
Space: O(1)

------------------------------------------------
Optimized Approach (HashMap):
------------------------------------------------

1. Initialize a HashMap<Integer, Integer> to store:
   - Key → number in array
   - Value → its index

2. Traverse array nums:
   - For each number nums[i], calculate complement = target - nums[i]
   - If complement exists in map:
       → return [map.get(complement), i]
   - Otherwise, store nums[i] in map with its index

3. Return the indices when pair is found

------------------------------------------------
Why This Works:
------------------------------------------------
✔ HashMap allows O(1) lookup for complement
✔ Only one pass is needed
✔ We only check previously seen numbers for the pair

------------------------------------------------
Dry Run Example:
------------------------------------------------
Input: nums = [3,2,4,7,5], target = 9

Step-by-step:
i=0, num=3 → complement=6 → not in map → map={3→0}
i=1, num=2 → complement=7 → not in map → map={3→0,2→1}
i=2, num=4 → complement=5 → not in map → map={3→0,2→1,4→2}
i=3, num=7 → complement=2 → 2 exists in map at index 1
Return: [1,3]

------------------------------------------------
Time & Space Complexity:
------------------------------------------------
Time:  O(n) – single pass
Space: O(n) – for HashMap

------------------------------------------------
Key Interview Points:
------------------------------------------------
✔ Use HashMap to store numbers and their indices
✔ Check complement at each step for O(1) lookup
✔ Return immediately after finding the pair
✔ One-pass solution, very efficient

------------------------------------------------
Common Mistakes:
------------------------------------------------
❌ Trying nested loops instead of HashMap
❌ Forgetting to check containsKey before get → NullPointerException
❌ Overwriting input array instead of using result array
❌ Not returning immediately after finding solution

------------------------------------------------
One-Line Interview Trick:
------------------------------------------------
"Use a HashMap to store seen numbers and their indices, check for the complement at each step."

===========================================
*/

