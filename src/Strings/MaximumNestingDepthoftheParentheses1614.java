package Strings;

public class MaximumNestingDepthoftheParentheses1614 {
    class Solution {
        public int maxDepth(String s) {

            // Variable to track current number of open parentheses
            int opening = 0;

            // Variable to store maximum depth found so far
            int result = 0;

            // Loop through each character of the string
            for (int i = 0; i < s.length(); i++) {

                // If opening bracket found, increase depth
                if (s.charAt(i) == '(') {
                    opening++;
                }

                // If closing bracket found, decrease depth
                else if (s.charAt(i) == ')') {
                    opening--;
                }

                // Update maximum depth at each step
                result = Math.max(result, opening);
            }

            // Return maximum depth of nested parentheses
            return result;
        }
    }

}
/*
=====================================================
LEETCODE 1614 – MAXIMUM NESTING DEPTH OF PARENTHESES
(DETAILED NOTES WITH BRUTE FORCE + OPTIMIZED)
=====================================================

Problem Summary:
-----------------------------------------------------
Given a valid parentheses string, find the
maximum nesting depth of parentheses.

Depth increases when:
    '(' appears

Depth decreases when:
    ')' appears

-----------------------------------------------------
BRUTE FORCE APPROACH:
-----------------------------------------------------

Idea:
- For every '(' in the string
- Traverse forward and calculate depth until it balances
- Track the maximum depth found

-----------------------------------------------------
Brute Force Steps:
-----------------------------------------------------
1. For each character in string:
      If '(' found:
         → Start a new traversal
         → Maintain a temporary counter
         → Increment on '('
         → Decrement on ')'
         → Track max depth for this segment

2. Store the maximum depth among all checks

-----------------------------------------------------
Brute Force Example:
-----------------------------------------------------
String: "((1+(2*3))+((8)/4))"

Start from first '('
→ Count nested parentheses
→ Repeat for next '('
→ Track maximum

-----------------------------------------------------
Brute Force Complexity:
-----------------------------------------------------
Time Complexity  : O(n²) ❌
Space Complexity : O(1)

❌ Inefficient for large inputs
❌ Repeated traversal

-----------------------------------------------------
OPTIMIZED APPROACH:
-----------------------------------------------------

Idea:
- Traverse string once
- Maintain a running counter for open brackets
- Track maximum value reached

-----------------------------------------------------
Optimized Algorithm:
-----------------------------------------------------
1. Initialize:
      opening = 0
      result = 0

2. Traverse string:
      If '(' → opening++
      If ')' → opening--

3. After every step:
      result = Math.max(result, opening)

4. Return result

-----------------------------------------------------
Why This Works:
-----------------------------------------------------
- '(' increases depth
- ')' decreases depth
- Maximum depth reached at any moment is the answer
- No need for stack or nested loops

-----------------------------------------------------
Code Logic:
-----------------------------------------------------
opening → current nesting depth
result  → maximum depth found

-----------------------------------------------------
Dry Run Example:
-----------------------------------------------------
Input: "((1+(2*3))+((8)/4))"

Char   opening   result
(         1         1
(         2         2
1         2         2
+         2         2
(         3         3
2         3         3
*         3         3
3         3         3
)         2         3
)         1         3
+         1         3
(         2         3
(         3         3
8         3         3
)         2         3
/         2         3
4         2         3
)         1         3
)         0         3

Final Answer = 3

-----------------------------------------------------
Time & Space Complexity:
-----------------------------------------------------
Optimized:
Time  → O(n)
Space → O(1)

Brute Force:
Time  → O(n²)
Space → O(1)

-----------------------------------------------------
Key Interview One-Liner:
-----------------------------------------------------
"The maximum nesting depth is the maximum number
of open parentheses at any point during traversal."

-----------------------------------------------------
Important Notes:
-----------------------------------------------------
✔ No stack required
✔ Works in single pass
✔ Efficient and interview-friendly
✔ Uses Math.max()
✔ Better than brute force

=====================================================
*/
