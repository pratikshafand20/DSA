package binarySearch;/* GFG:
Given an array arr[] of integers, where each element arr[i] represents the number of pages in the
i-th book. You also have an integer k representing the number of students. The task is to allocate
books to each student such that:
Each student receives atleast one book.
Each student is assigned a contiguous sequence of books.
No book is assigned to more than one student.
The objective is to minimize the maximum number of pages assigned to any student.
In other words, out of all possible allocations, find the arrangement where the student who receives
the most pages still has the smallest possible maximum.

Note: If it is not possible to allocate books to all students, return -1.
Examples:
Input: arr[] = [12, 34, 67, 90], k = 2
Output: 113
Explanation: Allocation can be done in following ways:
=> [12] and [34, 67, 90] Maximum Pages = 191
=> [12, 34] and [67, 90] Maximum Pages = 157
=> [12, 34, 67] and [90] Maximum Pages = 113.
The third combination has the minimum pages assigned to a student which is 113.
Input: arr[] = [15, 17, 20], k = 5
Output: -1
Explanation: Since there are more students than total books, it's impossible to allocate a book to each student.
* */



import java.util.Arrays;

public class AllocateMinimumPages {
    class Solution {

        // Main function to find the minimum possible maximum pages
        public int findPages(int[] arr, int k) {

            int n = arr.length;                  // total number of books
            if (k > n) return -1;                // impossible if students > books

            // Binary search range
            int low = Arrays.stream(arr).max().getAsInt(); // minimum possible max pages = largest single book
            int high = Arrays.stream(arr).sum();           // maximum possible max pages = sum of all books

            // Binary search on the answer (minimize maximum pages)
            while (low <= high) {

                int mid = low + (high - low) / 2;         // candidate max pages
                int studentsNeeded = countStudents(arr, mid); // check how many students required for mid

                if (studentsNeeded > k) {                 // too many students needed → increase limit
                    low = mid + 1;
                } else {                                  // allocation possible → try smaller maximum
                    high = mid - 1;
                }
            }

            return low;  // minimum feasible maximum pages
        }

        // Helper function: returns number of students required if each student can get at most maxPages
        private int countStudents(int[] arr, int maxPages) {

            int students = 1;        // start with the first student
            int currentPages = 0;    // pages assigned to current student

            for (int pages : arr) {  // go through all books
                if (currentPages + pages <= maxPages) {   // if current book fits in current student
                    currentPages += pages;               // assign book to current student
                } else {                                  // else assign book to new student
                    students++;                           // increase student count
                    currentPages = pages;                 // assign book to new student
                }
            }

            return students; // total students required for this maxPages
        }
    }

}
/*
📘 Allocate Minimum Pages — Complete Notes
🔹 1. Concept Notes
Problem Idea

We are given:
A list of books where each value represents pages in that book.
A number k representing students.
Books must be assigned contiguously.
Each student must get at least one book.
Goal: Minimize the maximum number of pages assigned to any student.

Key Insight
Instead of directly trying all possible allocations, we binary search on the answer space (possible maximum pages).

Why binary search?
The answer lies between:
The largest single book (minimum possible).
The sum of all pages (maximum possible).
We check if a given maximum page limit is feasible using a greedy assignment.

Feasibility Check Logic
We try to assign books in order:
Add books to the current student until adding another book would exceed the limit.
If exceeded, assign the book to the next student.
Count how many students are required.
If students required > k → limit too small (not feasible).
If students required ≤ k → limit works (feasible).

Time and Space
Time: O(n log(sum))
Space: O(1) extra

🔹 3. Dry Run (Tabular)
Input
Books = [25, 46, 28, 49, 24]
Students = 4

Initial:
low = 49, high = 172

Binary Search Steps
Step	low	high	mid	studentsNeeded	Condition	Action
1	49	172	110	2	2 ≤ 4	high = 109
2	49	109	79	3	3 ≤ 4	high = 78
3	49	78	63	4	4 ≤ 4	high = 62
4	49	62	55	5	5 > 4	low = 56
5	56	62	59	4	4 ≤ 4	high = 58
6	56	58	57	5	5 > 4	low = 58
7	58	58	58	4	4 ≤ 4	high = 57

Stop when low > high.

✅ Answer = 58
Feasibility Check Example (mid = 63)
Book	currentPages	Condition	students	Action
25	0 → 25	0+25 ≤ 63	1	add
46	25+46 > 63	exceed	2	new student
28	46+28 > 63	exceed	3	new student
49	28+49 > 63	exceed	4	new student
24	49+24 > 63	exceed	5	new student

Students = 5 → ❌ Not feasible

🔹 4. Final Summary
Search space = [maxBook, totalPages]
Use binary search to find minimum feasible maximum pages.
Use greedy check to count students for a given limit.
If more than k students needed → increase limit.
Otherwise → try smaller limit.
The first feasible minimum value is the answer.

✅ Very Simple Feasibility Pseudocode
students = 1
current = 0

for book in arr:
    if book > X:
        return false

    if current + book > X:
        students = students + 1
        current = book
    else:
        current = current + book

if students <= m:
    return true
else:
    return false
*/

/*Refer this section for detailed notes:
* Allocate Minimum Pages Notes

Problem: Allocate n books to m students such that:
Each student gets at least one book
Each book is assigned to only one student
Contiguous allocation only
*
Objective: Minimize the maximum number of pages assigned to a student

Approach
Edge Case:

If students m > n → allocation impossible → return -1.
Binary Search on Maximum Pages:
Search space: low = max(pages in a single book), high = sum of all pages.
Use binary search to find the minimum feasible maximum pages.

Feasibility Check (Can Allocate?):
Start allocating books to a student until current sum exceeds mid (candidate max pages).
When exceeded → move to next student, start sum from current book.

If students used > m → allocation not feasible.
Else → feasible.

Update Binary Search:
If feasible → try smaller max pages (high = mid - 1)
If not feasible → try larger max pages (low = mid + 1)

Return Minimum Maximum Pages:
After binary search → low is the minimum maximum pages achievable.

Key Difference from Brute Force:
Brute force: Check all possible allocations → exponential time
Optimized: Binary search + greedy allocation → O(n log(sum-max))

Complexity:
Time: O(n log(sum-max))
Space: O(1)

Key Trick / One-liner:
“Binary search the answer + greedily allocate books → minimize the maximum pages”

Dry Run (Example)
Books: [25, 46, 28, 49, 24], Students: 4

Book	Current Pages	Students	Action / Condition
25	0 → 25	1	Add to current student
46	25 + 46 = 71	1	Add (≤ candidate max)
28	71 + 28 = 99	1 → 2	Exceeds candidate max → new student, current = 28
49	28 + 49 = 77	2	Add (≤ candidate max)
24	77 + 24 = 101	2 → 3	Exceeds candidate max → new student, current = 24

Candidate Max Pages: Varies per binary search iteration → final answer: 71*/