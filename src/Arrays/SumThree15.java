package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SumThree15 {
    class Solution {
        public List<List<Integer>> threeSum(int[] nums) {

            // This will store the final unique triplets
            List<List<Integer>> result = new ArrayList<>();

            // Step 1: Sort the array (Required for two-pointer + duplicate handling)
            Arrays.sort(nums);

            int n = nums.length;

            // Step 2: Fix one element and find the other two using two pointers
            for(int i = 0; i < n - 2; i++){

                // Skip duplicate values for i to avoid duplicate triplets
                if(i > 0 && nums[i] == nums[i-1]) continue;

                // Two pointers
                int left = i + 1;
                int right = n - 1;

                // Step 3: Use two-pointer technique
                while(left < right){

                    int sum = nums[i] + nums[left] + nums[right];

                    // Case 1: Found a valid triplet
                    if(sum == 0){

                        // Add the triplet to result
                        result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                        // ---- Duplicate Handling ----
                        // Skip duplicate values of left pointer
                        // Example: [ -1, 0, 0, 0, 1 ]
                        while(left < right && nums[left] == nums[left + 1]) {
                            left++;
                        }

                        // Skip duplicate values of right pointer
                        while(left < right && nums[right] == nums[right - 1]) {
                            right--;
                        }

                        // ---- IMPORTANT STEP ----
                        // Move BOTH pointers after using this pair.
                        // Why?
                        // Because nums[left] and nums[right] are already used with nums[i].
                        // If we don't move them, we will keep reusing the same values
                        // causing duplicate results OR infinite loop → Memory Limit Exceeded.

                        left++;   // move to next new element
                        right--;  // move to next new element
                    }

                    // Case 2: Sum is too small → need a bigger value
                    else if(sum < 0){
                        left++;   // move left forward to increase sum
                    }

                    // Case 3: Sum is too large → need a smaller value
                    else{
                        right--;  // move right backward to decrease sum
                    }
                }
            }

            return result;
        }
    }

}
//Brute force approach using nested loops
/*
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> set= new HashSet<>();

        int n=nums.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    if(nums[i]+nums[j]+nums[k]==0){
                        List<Integer> triplet= new ArrayList<>();
                        triplet.add(nums[i]);
                        triplet.add(nums[j]);
                        triplet.add(nums[k]);
                        Collections.sort(triplet);
                        set.add(triplet);
                    }
                }
            }
        }
         return new ArrayList<>(set);
    }
}
*/

//Better approach using Hashing
/*
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        // To store unique triplets only
        Set<List<Integer>> answer = new HashSet<>();

        int n = nums.length;

        // Fix first number
        for (int i = 0; i < n; i++) {

            // This set helps us find the third number quickly (Two Sum idea)
            Set<Integer> seen = new HashSet<>();

            // Pick second number
            for (int j = i + 1; j < n; j++) {

                // We calculate what third number is required to make sum = 0
                int third = -(nums[i] + nums[j]);

                // If already seen → triplet found
                if (seen.contains(third)) {

                    List<Integer> temp = new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(third);

                    // Sort so duplicates like [1,-1,0] and [-1,0,1] look same
                    Collections.sort(temp);

                    answer.add(temp);  // Set removes duplicates
                }

                // Store current number for future matching
                seen.add(nums[j]);
            }
        }

        // Convert Set to List because return type must be List
        return new ArrayList<>(answer);
    }
}

*/

//Notes
/*
===========================================
LEETCODE 15 – 3SUM
===========================================

Problem Summary:
Given an integer array nums, return all unique triplets
[nums[i], nums[j], nums[k]] such that:

nums[i] + nums[j] + nums[k] == 0
and i, j, k are all different.

The solution must NOT contain duplicate triplets.

------------------------------------------------
Brute Force Approach (3 Nested Loops):
------------------------------------------------
1. Try every possible combination of 3 elements.
2. Use three loops:
      i from 0 → n-1
      j from i+1 → n-1
      k from j+1 → n-1
3. If sum == 0 → store triplet.
4. Sort triplet before storing to avoid permutation duplicates.
5. Use a Set to remove duplicate triplets.

------------------------------------------------
Why Brute Force Works:
------------------------------------------------
✔ Checks all combinations → guarantees correctness.
❌ Very slow because we test every triplet.
❌ Needs extra space (Set) to remove duplicates.

------------------------------------------------
Brute Force Complexity:
------------------------------------------------
Time:  O(n³)
Space: O(n) (due to HashSet storing triplets)

------------------------------------------------
Better Approach (Hashing / 2Sum Idea):
------------------------------------------------
Idea:
Fix one element nums[i], and find two numbers whose sum = -nums[i].

Steps:
1. Fix i.
2. Use a HashSet to track visited elements.
3. For every j > i:
      required = -(nums[i] + nums[j])
4. If required already exists in set → triplet found.
5. Add sorted triplet into a Set to avoid duplicates.

------------------------------------------------
Why Better Than Brute:
------------------------------------------------
✔ Reduces one loop using hashing.
✔ Uses 2Sum concept.
❌ Still needs Set to handle duplicates.
❌ Slightly complex duplicate management.

------------------------------------------------
Better Approach Complexity:
------------------------------------------------
Time:  O(n²)
Space: O(n) (HashSet used)

------------------------------------------------
Optimal Approach (Sorting + Two Pointers):
------------------------------------------------
This is the MOST expected interview solution.

Idea:
After sorting, we can use the two-pointer technique
to avoid extra space and efficiently skip duplicates.

------------------------------------------------
Steps:
------------------------------------------------
1. Sort the array.

2. Fix first element (i loop):
      for i = 0 → n-3

3. Skip duplicate i values:
      if nums[i] == nums[i-1] → continue

4. Use two pointers:
      left  = i + 1
      right = n - 1

5. While left < right:
      sum = nums[i] + nums[left] + nums[right]

      If sum == 0:
          store triplet
          skip duplicate left values
          skip duplicate right values
          left++
          right--

      If sum < 0:
          left++  (need bigger sum)

      If sum > 0:
          right-- (need smaller sum)

------------------------------------------------
Why Sorting Helps:
------------------------------------------------
✔ Allows two-pointer search.
✔ Makes duplicate removal easy.
✔ Avoids using HashSet.
✔ Ensures unique triplets naturally.

------------------------------------------------
Dry Run Example:
------------------------------------------------
Input: [-1, 0, 1, 2, -1, -4]

After Sorting:
[-4, -1, -1, 0, 1, 2]

i = -4 → no pair found
i = -1 → find:
      (-1, -1, 2)
      (-1, 0, 1)

Duplicates skipped automatically.

Output:
[[-1,-1,2], [-1,0,1]]

------------------------------------------------
Time & Space Complexity:
------------------------------------------------
Time:  O(n²)
Space: O(1) (no extra DS except result)

Sorting cost: O(n log n)
Main work:    O(n²)

------------------------------------------------
Key Interview Points:
------------------------------------------------
✔ Convert 3Sum → Sorted + 2Sum problem.
✔ Two-pointer avoids extra hashing space.
✔ Duplicate skipping is CR
*/