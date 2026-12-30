# LeetCode Java Solutions

DSA problems I practise, solved in Java, with the main idea and complexity for each one.

## Problems

### Topic: Arrays

| # | Problem | Difficulty | Idea | Time | Space | Code |
|---|---|---|---|---|---|---|
| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | Two pointers, move the shorter line inwards | O(n) | O(1) | [Java](arrays/0011-container-with-most-water/Solution.java) |
| 26 | [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | Easy | Two pointers, compare with the last unique element | O(n) | O(1) | [Java](arrays/0026-remove-duplicates-from-sorted-array/Solution.java) |
| 56 | [Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | Sort by start, then extend or close the current interval | O(n log n) | O(n) | [Java](arrays/0056-merge-intervals/Solution.java) |
| 128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | HashSet, count only from the start of each sequence | O(n) | O(n) | [Java](arrays/0128-longest-consecutive-sequence/Solution.java) |
| 238 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Prefix product pass, then suffix product pass | O(n) | O(1) | [Java](arrays/0238-product-of-array-except-self/Solution.java) |
| 283 | [Move Zeroes](https://leetcode.com/problems/move-zeroes/) | Easy | Two pointers, swap each non-zero element forward | O(n) | O(1) | [Java](arrays/0283-move-zeroes/Solution.java) |
| 560 | [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) | Medium | Prefix sum with a HashMap of earlier sums | O(n) | O(n) | [Java](arrays/0560-subarray-sum-equals-k/Solution.java) |
| 904 | [Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/) | Medium | Sliding window with at most two distinct values | O(n) | O(n) | [Java](arrays/0904-fruit-into-baskets/Solution.java) |
| 2053 | [Kth Distinct String in an Array](https://leetcode.com/problems/kth-distinct-string-in-an-array/) | Easy | Count with a HashMap, then walk the array in order | O(n) | O(n) | [Java](arrays/2053-kth-distinct-string-in-an-array/Solution.java) |
| 3842 | [Toggle Light Bulbs](https://leetcode.com/problems/toggle-light-bulbs/) | Easy | Boolean array, flip the state on every occurrence | O(n) | O(1) | [Java](arrays/3842-toggle-light-bulbs/Solution.java) |
| 3964 | [Minimum Lights to Illuminate a Road](https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/) | Medium | Difference array for lit positions, then greedy placement | O(n) | O(n) | [Java](arrays/3964-minimum-lights-to-illuminate-a-road/Solution.java) |
| - | Rotate Array Left (left variant of [189](https://leetcode.com/problems/rotate-array/)) | Medium | Reverse the first k elements, the rest, then the whole array | O(n) | O(1) | [Java](arrays/rotate-array-left/Solution.java) |

### Topic: Strings

| # | Problem | Difficulty | Idea | Time | Space | Code |
|---|---|---|---|---|---|---|
| 3 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | Sliding window with a HashSet | O(n) | O(k) | [Java](strings/0003-longest-substring-without-repeating-characters/Solution.java) |
| 76 | [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) | Hard | Sliding window, shrink from the left while every character of t is covered | O(m + n) | O(1) | [Java](strings/0076-minimum-window-substring/Solution.java) |
| 424 | [Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | Medium | Sliding window, valid while length minus the highest letter count is at most k | O(n) | O(1) | [Java](strings/0424-longest-repeating-character-replacement/Solution.java) |
| 1021 | [Remove Outermost Parentheses](https://leetcode.com/problems/remove-outermost-parentheses/) | Easy | Depth counter, skip brackets at depth zero | O(n) | O(n) | [Java](strings/1021-remove-outermost-parentheses/Solution.java) |
| 1358 | [Number of Substrings Containing All Three Characters](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/) | Medium | Sliding window, every start before left is valid for the current end | O(n) | O(1) | [Java](strings/1358-number-of-substrings-containing-all-three-characters/Solution.java) |

### Topic: Linked List

| # | Problem | Difficulty | Idea | Time | Space | Code |
|---|---|---|---|---|---|---|
| 2 | [Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) | Medium | Add digit by digit with a carry, build the answer behind a dummy node | O(max(m, n)) | O(1) | [Java](linked-list/0002-add-two-numbers/Solution.java) |
| 206 | [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Easy | Point each node back to the previous one in a single pass | O(n) | O(1) | [Java](linked-list/0206-reverse-linked-list/Solution.java) |
| 237 | [Delete Node in a Linked List](https://leetcode.com/problems/delete-node-in-a-linked-list/) | Medium | Copy the next node's value, then skip the next node | O(1) | O(1) | [Java](linked-list/0237-delete-node-in-a-linked-list/Solution.java) |
| 328 | [Odd Even Linked List](https://leetcode.com/problems/odd-even-linked-list/) | Medium | Split into odd and even chains, then attach the even chain at the end | O(n) | O(1) | [Java](linked-list/0328-odd-even-linked-list/Solution.java) |

### Topic: Backtracking

| # | Problem | Difficulty | Idea | Time | Space | Code |
|---|---|---|---|---|---|---|
| 22 | [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | Medium | Add ( while open < n, add ) while close < open | O(4^n / sqrt(n)) | O(n) | [Java](backtracking/0022-generate-parentheses/Solution.java) |
| 39 | [Combination Sum](https://leetcode.com/problems/combination-sum/) | Medium | Take or skip, stay on the same index after taking | Exponential | O(target / min + n) | [Java](backtracking/0039-combination-sum/Solution.java) |
| 40 | [Combination Sum II](https://leetcode.com/problems/combination-sum-ii/) | Medium | Sort, take or skip, skip all equal values together | O(n * 2^n) | O(n) | [Java](backtracking/0040-combination-sum-ii/Solution.java) |
| 78 | [Subsets](https://leetcode.com/problems/subsets/) | Medium | Take or skip every element | O(n * 2^n) | O(n) | [Java](backtracking/0078-subsets/Solution.java) |
| 90 | [Subsets II](https://leetcode.com/problems/subsets-ii/) | Medium | Sort, take or skip, skip all equal values together | O(n * 2^n) | O(n) | [Java](backtracking/0090-subsets-ii/Solution.java) |
| 216 | [Combination Sum III](https://leetcode.com/problems/combination-sum-iii/) | Medium | Take or skip numbers 1 to 9 until k are chosen | O(2^9 * k) | O(9) | [Java](backtracking/0216-combination-sum-iii/Solution.java) |

### Topic: Math

| # | Problem | Difficulty | Idea | Time | Space | Code |
|---|---|---|---|---|---|---|
| 50 | [Pow(x, n)](https://leetcode.com/problems/powx-n/) | Medium | Binary exponentiation, take the reciprocal at the end | O(log n) | O(1) | [Java](math/0050-powx-n/Solution.java) |
| 319 | [Bulb Switcher](https://leetcode.com/problems/bulb-switcher/) | Medium | Only perfect squares have an odd number of factors | O(1) | O(1) | [Java](math/0319-bulb-switcher/Solution.java) |
| 672 | [Bulb Switcher II](https://leetcode.com/problems/bulb-switcher-ii/) | Medium | At most 8 states, so handle small n and presses by case | O(1) | O(1) | [Java](math/0672-bulb-switcher-ii/Solution.java) |
| 1922 | [Count Good Numbers](https://leetcode.com/problems/count-good-numbers/) | Medium | 5^(even positions) * 4^(odd positions) with modular power | O(log n) | O(1) | [Java](math/1922-count-good-numbers/Solution.java) |
| 3894 | [Traffic Signal Color](https://leetcode.com/problems/traffic-signal-color/) | Easy | Direct condition checks | O(1) | O(1) | [Java](math/3894-traffic-signal-color/Solution.java) |

### Topic: Bit Manipulation

| # | Problem | Difficulty | Idea | Time | Space | Code |
|---|---|---|---|---|---|---|
| 136 | [Single Number](https://leetcode.com/problems/single-number/) | Easy | XOR cancels every pair | O(n) | O(1) | [Java](bit-manipulation/0136-single-number/Solution.java) |
| 191 | [Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) | Easy | n & (n - 1) removes the lowest set bit | O(set bits) | O(1) | [Java](bit-manipulation/0191-number-of-1-bits/Solution.java) |
| 231 | [Power of Two](https://leetcode.com/problems/power-of-two/) | Easy | A power of two has exactly one set bit | O(1) | O(1) | [Java](bit-manipulation/0231-power-of-two/Solution.java) |
| 2220 | [Minimum Bit Flips to Convert Number](https://leetcode.com/problems/minimum-bit-flips-to-convert-number/) | Easy | Count the set bits of start XOR goal | O(set bits) | O(1) | [Java](bit-manipulation/2220-minimum-bit-flips-to-convert-number/Solution.java) |

### Topic: Dynamic Programming

| # | Problem | Difficulty | Idea | Time | Space | Code |
|---|---|---|---|---|---|---|
| 3530 | [Maximum Profit from Valid Topological Order in DAG](https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/) | Hard | Bitmask DP over processed nodes, take a node once its prerequisites are in the mask | O(2^n * n) | O(2^n) | [Java](dynamic-programming/3530-maximum-profit-from-valid-topological-order-in-dag/Solution.java) |

Space excludes the returned output for the backtracking problems, Product of Array Except Self and Add Two Numbers.

## Layout

Problems are grouped by topic. Each one has its own folder with a `Solution.java` that can be pasted straight into the LeetCode editor. Linked list solutions use the `ListNode` class that LeetCode provides.
