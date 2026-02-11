package Arrays;

public class BestTimetoBuyandSellStock121 {
    class Solution {
        public int maxProfit(int[] prices) {

            // Store the minimum price seen so far (buying price)
            int min = prices[0];

            // Stores the maximum profit possible
            int maxProfit = 0;

            // Temporary variable to calculate current profit
            int profit = 0;

            // Start from second day since first day is already taken as min
            for (int i = 1; i < prices.length; i++) {

                // Update minimum price if a lower price is found
                if (prices[i] < min) {
                    min = prices[i];
                }

                // Calculate profit if sold on current day
                profit = prices[i] - min;

                // Update maximum profit if current profit is higher
                if (profit > maxProfit) {
                    maxProfit = profit;
                }
            }

            // Return the maximum profit obtained
            return maxProfit;
        }
    }
}
/*
===========================================
LEETCODE 121 – BEST TIME TO BUY AND SELL STOCK
===========================================

Problem Summary:
Given an array where prices[i] represents the stock price on day i,
find the maximum profit by choosing one day to buy and one future day
to sell. If no profit is possible, return 0.

------------------------------------------------
Brute Force Approach:
------------------------------------------------

1. Try all possible buy and sell pairs.
2. For each buy day i:
   - Try selling on every future day j > i
   - Calculate profit = prices[j] - prices[i]
3. Keep track of maximum profit.

------------------------------------------------
Why Brute Force Works:
------------------------------------------------
✔ Checks all possible combinations
✔ Guarantees correct answer
❌ Very slow for large inputs

------------------------------------------------
Brute Force Complexity:
------------------------------------------------
Time:  O(n²)
Space: O(1)

------------------------------------------------
Optimized Approach (Greedy):
------------------------------------------------

1. Initialize:
   - minPrice = prices[0]
   - maxProfit = 0

2. Traverse array from index 1:
   - If current price < minPrice → update minPrice
   - Else calculate profit = current price - minPrice
   - Update maxProfit if profit is greater

3. Return maxProfit

------------------------------------------------
Why This Works:
------------------------------------------------
✔ We always buy at the lowest price seen so far
✔ Profit is calculated only for future days
✔ No need to check all pairs
✔ Greedy works because only max profit matters

------------------------------------------------
Dry Run Example:
------------------------------------------------
Input: [7,1,5,3,6,4]

min = 7, maxProfit = 0
1 → min = 1
5 → profit = 4 → maxProfit = 4
3 → profit = 2
6 → profit = 5 → maxProfit = 5
4 → profit = 3

Output: 5

------------------------------------------------
Time & Space Complexity:
------------------------------------------------
Optimized:
Time:  O(n)
Space: O(1)

------------------------------------------------
Key Interview Points:
------------------------------------------------
✔ One transaction allowed
✔ Buy must be before sell
✔ Greedy approach
✔ Single pass solution
✔ No extra memory required

------------------------------------------------
Common Mistakes:
------------------------------------------------
❌ Trying to pre-select buy day
❌ Using nested loops unnecessarily
❌ Assuming minimum price always gives max profit
❌ Using index-based logic instead of greedy

------------------------------------------------
One-Line Interview Trick:
------------------------------------------------
"Track the minimum price so far and calculate profit at each step."

===========================================
*/
