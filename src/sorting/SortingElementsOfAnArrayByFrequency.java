package sorting;

import java.util.*;

public class SortingElementsOfAnArrayByFrequency {
   // Import all utility classes like Scanner, HashMap, List, Collections

    class Solution {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in); // Create Scanner object to read input

            int T = sc.nextInt(); // Read number of test cases

            // Loop through all test cases
            while (T-- > 0) {

                int N = sc.nextInt(); // Read size of array

                int[] arr = new int[N]; // Create array of size N

                // Read N elements into array
                for (int i = 0; i < N; i++) {
                    arr[i] = sc.nextInt();
                }

                // Step 1: Create a HashMap to store frequency of each number
                Map<Integer, Integer> freq = new HashMap<>();

                // Count frequency of each element
                for (int num : arr) {
                    // If num is not present, getOrDefault returns 0, then add 1
                    freq.put(num, freq.getOrDefault(num, 0) + 1);
                }

                // Step 2: Convert array into a List for sorting
                List<Integer> list = new ArrayList<>();

                // Add all array elements into the list
                for (int num : arr) {
                    list.add(num);
                }

                // Step 3: Sort the list using a custom comparator
                Collections.sort(list, (a, b) -> {

                    // If frequency of a and b are different
                    if (!freq.get(a).equals(freq.get(b))) {

                        // Sort by frequency in descending order (higher first)
                        return freq.get(b) - freq.get(a);
                    }

                    // If frequencies are equal, sort by value in ascending order
                    return a - b;
                });

                // Step 4: Print the sorted result
                for (int num : list) {
                    System.out.print(num + " "); // Print each number followed by space
                }

                System.out.println(); // Move to next line after each test case output
            }

            sc.close(); // Close the scanner
        }
    }

}
/*Notes
📘 Problem: Sorting Elements of an Array by Frequency
Given an array A[] of integers, sort the array such that:
Elements with higher frequency come first.
If two elements have the same frequency, the smaller element comes first.

🔹 Pattern
Frequency Map + Custom Sort

🔹 Brute Force Approach
For each element, count how many times it appears by scanning the entire array. Then sort based on:
Frequency descending
Value ascending if frequencies are equal

Steps
For each element A[i], loop through the array and count frequency.
Store (value, frequency) pairs.
Sort pairs using custom comparator.
Print the sorted values.

Time Complexity: O(N²)
Space Complexity: O(N)

Why it's inefficient
Repeated frequency counting for same elements.

🔹 Optimal Approach
Idea :Count frequencies once using HashMap, then sort using a comparator.

Steps
Traverse array and build frequency map.
Convert array into a list.
Sort list with comparator:
Higher frequency first
Smaller value first if tie
Print result.

Time Complexity: O(N log N)
Space Complexity: O(N)

🔹 Comparator Logic
If freq(a) != freq(b) → sort by freq descending → freq(b) - freq(a)
Else → sort by value ascending → a - b

🔹 Dry Example
Input:[5, 5, 4, 6, 4]
Frequency:
4 → 2, 5 → 2 , 6 → 1
Sorted:
[4, 4, 5, 5, 6]

🔹 Key Learnings
Use HashMap to avoid repeated frequency calculation.
Comparator controls sorting behavior.
b - a means descending order, a - b means ascending order.
:*/
