package Arrays;

public class MergeSortedArray88 {
    class Solution {
        public void merge(int[] nums1, int m, int[] nums2, int n) {

            // Pointer for last valid element in nums1
            int p1 = m - 1;

            // Pointer for last element in nums2
            int p2 = n - 1;

            // Traverse from the end of nums1 array
            for (int i = m + n - 1; i >= 0; i--) {

                // If all elements of nums2 are already merged, stop
                if (p2 < 0) {
                    break;
                }

                // Compare elements from nums1 and nums2
                // Place the larger element at the current position
                if (p1 >= 0 && nums1[p1] > nums2[p2]) {
                    nums1[i] = nums1[p1];
                    p1--;   // move pointer in nums1
                }
                else {
                    nums1[i] = nums2[p2];
                    p2--;   // move pointer in nums2
                }
            }
        }
    }

}

/*
===========================================
LEETCODE 88 – MERGE SORTED ARRAY
(Why Forward Merging Fails)
===========================================

Problem Summary:
You are given two sorted arrays:
- nums1 (size m + n) → contains m valid elements + extra space
- nums2 (size n)
Merge nums2 into nums1 in sorted order (in-place).

-------------------------------------------
Why Forward Merging DOES NOT Work
-------------------------------------------

If we start merging from index 0:

Example:
nums1 = [1, 3, 5, 0, 0, 0]
nums2 = [2, 4, 6]

Step 1:
Compare 1 and 2 → place 1 at index 0 (OK)

Step 2:
Place 2 at index 1 → overwrites 3

❌ Problem:
- Value 3 is lost before it is compared
- Forward merging destroys unprocessed elements
- Causes incorrect output

-------------------------------------------
Main Issue with Forward Merge
-------------------------------------------
❌ Overwrites values in nums1
❌ Loses elements before comparison
❌ Cannot safely shift elements
❌ Leads to wrong result

-------------------------------------------
Correct Approach: Backward Merging
-------------------------------------------

Start filling from the END of nums1.

Why it works:
✔ Extra space is at the end
✔ No useful data is overwritten
✔ Largest values placed first
✔ Safe in-place merge

-------------------------------------------
Algorithm (Backward Merge)
-------------------------------------------

1. Set pointers:
   p1 = m - 1  → last valid element of nums1
   p2 = n - 1  → last element of nums2
   i  = m + n - 1 → last index of nums1

2. While p2 >= 0:
   - If p1 >= 0 AND nums1[p1] > nums2[p2]
       → nums1[i] = nums1[p1]
       → p1--
   - Else
       → nums1[i] = nums2[p2]
       → p2--
   - i--

-------------------------------------------
Why Backward Merge Works
-------------------------------------------
✔ No overwriting of useful values
✔ Uses empty space efficiently
✔ Time complexity: O(m + n)
✔ Space complexity: O(1)

-------------------------------------------
Key Interview Line
-------------------------------------------
"Forward merging overwrites values in nums1, so we merge from the back to preserve unprocessed elements."

-------------------------------------------
Common Mistakes
-------------------------------------------
❌ Using forward merge
❌ Wrong pointer initialization (n-2 instead of n-1)
❌ Accessing nums1[p1] before checking p1 >= 0
❌ Forgetting nums1 has extra space at end

===========================================

*/