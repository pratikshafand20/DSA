package Arrays;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement169 {
    class Solution
    {
        public int majorityElement(int[] nums)
        {
            // Step 1: Create a HashMap to store frequency of each number
            Map<Integer, Integer> map = new HashMap<>();

            // Step 2: Count frequency of each element
            for (int i = 0; i < nums.length; i++) {
                // If number not present, add it with count 1
                if (!map.containsKey(nums[i])) {
                    map.put(nums[i], 1);
                }
                // If number already present, increase its count
                else {
                    map.put(nums[i], map.get(nums[i]) + 1);
                }
            }

            // Step 3: Find the element whose count is greater than n/2
            for (int key : map.keySet()) {
                if (map.get(key) > nums.length / 2) {
                    return key; // majority element found
                }
            }

            // Step 4: This line will never be reached as problem guarantees a majority element
            return -1;
        }
    }

}
/*
===========================================
LEETCODE 169 – MAJORITY ELEMENT
===========================================

Problem Summary:
Given an integer array nums of size n, find the element that appears
more than ⌊n / 2⌋ times. The majority element always exists in the array.

        ------------------------------------------------
Brute Force Approach:
        ------------------------------------------------
        1. For each element, count its occurrences using nested loops.
        2. If any element appears more than n/2 times, return it.

------------------------------------------------
Why Brute Force Works:
        ------------------------------------------------
        ✔ Checks all possible counts
❌ Very slow for large inputs

------------------------------------------------
Brute Force Complexity:
        ------------------------------------------------
Time:  O(n²)
Space: O(1)

------------------------------------------------
Optimized Approach (Using HashMap):
        ------------------------------------------------

        1. Create a HashMap to store:
        - Key → array element
   - Value → frequency of that element

2. Traverse the array:
        - If element is not present → add with count 1
        - If already present → increment its count

3. Traverse the map:
        - If any element has count > n/2 → return it

------------------------------------------------
Why This Works:
        ------------------------------------------------
        ✔ HashMap gives O(1) lookup and update
✔ We count frequency in a single pass
✔ Guaranteed majority element ensures valid answer

------------------------------------------------
Code Logic:
        ------------------------------------------------
        - Use map.getOrDefault() or containsKey()
        - Store frequency of each number
- Check which number occurs more than n/2 times

------------------------------------------------
Dry Run Example:
        ------------------------------------------------
Input: nums = [2,2,1,1,1,2,2]

Step-by-step:
        2 → 1
        2 → 2
        1 → 1
        1 → 2
        1 → 3
        2 → 3
        2 → 4

n = 7 → n/2 = 3
        2 appears 4 times → answer = 2

        ------------------------------------------------
Time & Space Complexity:
        ------------------------------------------------
Time:  O(n)
Space: O(n)

------------------------------------------------
Key Interview Points:
        ------------------------------------------------
        ✔ HashMap used for frequency counting
✔ Only one traversal required
✔ Works because majority element is guaranteed
✔ Clean and easy to understand approach

------------------------------------------------
Common Mistakes:
        ------------------------------------------------
        ❌ Forgetting to check count > n/2
        ❌ Using nested loops (TLE)
❌ Not using HashMap properly
❌ Returning index instead of value

------------------------------------------------
One-
Line Interview Trick:
        ------------------------------------------------
        "Count frequencies using HashMap and return the element
whose count is greater than n/2."

        ===========================================
*/
