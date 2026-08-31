Pattern 64: Valid Parentheses Matching	

These three problems belong to the **Parentheses + Stack family**, but each requires a different level of observation.

---

# 20. Valid Parentheses

## 1. Problem Understanding (Short)

We are given a string containing only `'('`, `')'`, `'{'`, `'
}'`, `'['`, and `'
]'`.

We need to determine whether every opening bracket has:

1. A corresponding closing bracket.
2. The correct bracket type.
3. The correct order of closing.

Return `true` if valid, otherwise `false`.

---

## 2. Brute Force Approach Summary

For every closing bracket:

* Search backwards for its matching opening bracket.
* Mark matched pairs.
* Continue until the string ends.

This involves repeated scanning.

### Complexity

* Time: **O(N²)**
* Space: **O(N)**

Not efficient because we repeatedly search for matching brackets.

---

# 3. Most Efficient Approach

### Intuition

Whenever we encounter an opening bracket, we must remember it because its matching closing bracket may appear later.

A **Stack** naturally supports this:

* Push opening brackets.
* On closing bracket:

  * Stack must not be empty.
  * Top must be matching opening bracket.
* If mismatch occurs → invalid.

At the end:

* Stack should be empty.

---

## 4. Java Solution

```java
class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
                    } else {

                if (stack.isEmpty()) {
                    return false;
                        }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == '
                    }' && top != '{') ||
                    (ch == '
                    ]' && top != '[')) {
                    return false;
                        }
                    }
                }

        return stack.isEmpty();
            }
        }
```

---

## 5. Algorithm

1. Create an empty stack.
2. Traverse the string.
3. If opening bracket:

   * Push into stack.
4. If closing bracket:

   * If stack empty → return false.
   * Pop top element.
   * Check matching type.
5. After traversal:

   * If stack empty → valid.
   * Otherwise invalid.

---

## 6. Complexity Analysis

### Time Complexity

```text
O(N)
```

### Space Complexity

```text
O(N)
```

---

## 7. Pattern to Identify and Remember Quickly

### Pattern

**Stack + Matching Symbols**

### Recognition Clues

* Balanced brackets
* Nested structures
* Matching pairs
* Correct ordering

### Memory Trick

> Opening symbols are stored until their matching closing symbol arrives.

---

## 8. Interview Explanation

> The brute-force solution would repeatedly search backward for matching brackets, leading to O(N²) complexity. Instead, I use a stack because parentheses follow a Last-In-First-Out relationship. Every opening bracket is pushed onto the stack, and when a closing bracket appears, I verify whether it matches the most recent opening bracket. If any mismatch occurs or the stack becomes invalid, I return false. Finally, the stack must be empty for the string to be valid. This gives O(N) time complexity.

---

# 32. Longest Valid Parentheses

## 1. Problem Understanding (Short)

Given a string containing only `'('` and `')'`.

Return the length of the **longest contiguous valid parentheses substring**.

Example:

```text
Input: "()(()"
Output: 2
```

The longest valid substring is `"()"`.

---

## 2. Brute Force Approach Summary

Generate all possible substrings.

For each substring:

* Check if it is valid.
* Keep maximum valid length.

### Complexity

* Substrings = O(N²)
* Validation = O(N)

Total:

```text
O(N³)
```

Very inefficient.

---

# 3. Most Efficient Approach

### Key Observation

We need length, not the actual substring.

Store indices in a stack.

### Why Indices?

Length calculation requires positions.

We maintain:

```text
stack = [
            -1
        ]
```

`-1` acts as a base boundary.

### Logic

* `'('` → push index.
* `')'` → pop.
* If stack becomes empty:

  * push current index as new boundary.
* Otherwise:

  * valid length = currentIndex - stack.peek()

Keep maximum.

---

## 4. Java Solution

```java
class Solution {
    public int longestValidParentheses(String s) {

        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                stack.push(i);
                    } else {

                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(i);
                        } else {
                    maxLength = Math.max(
                        maxLength,
                        i - stack.peek()
                    );
                        }
                    }
                }

        return maxLength;
            }
        }
```

---

## 5. Algorithm

1. Push `-1` into stack.
2. Traverse string.
3. If `'('`:

   * Push index.
4. Else:

   * Pop stack.
5. If stack empty:

   * Push current index.
6. Else:

   * Calculate valid length:
     `i - stack.peek()`
7. Maintain maximum length.
8. Return maximum.

---

## 6. Complexity Analysis

### Time Complexity

```text
O(N)
```

### Space Complexity

```text
O(N)
```

---

## 7. Pattern to Identify and Remember Quickly

### Pattern

**Stack + Index Tracking**

### Recognition Clues

* Longest valid parentheses
* Contiguous substring
* Length calculation
* Matching parentheses

### Memory Trick

> Store boundaries, not characters. The distance between current index and last unmatched index gives valid length.

---

## 8. Interview Explanation

> A brute-force approach checks every substring and validates it, resulting in O(N³) complexity. To optimize, I use a stack of indices. The stack stores unmatched opening parentheses and boundaries. I initialize it with -1 so that valid lengths can be calculated correctly from the beginning of the string. When encountering a closing parenthesis, I pop the stack. If the stack becomes empty, I push the current index as the new boundary. Otherwise, the current valid substring length is the difference between the current index and the stack's top. This achieves O(N) time complexity.

---

# 921. Minimum Add to Make Parentheses Valid

## 1. Problem Understanding (Short)

Given a string consisting only of `'('` and `')'`.

Find the minimum number of parentheses that must be inserted so the entire string becomes valid.

Example:

```text
Input: "()))(("
Output: 4
```

---

## 2. Brute Force Approach Summary

Use a stack:

* Push `'('`
* Match `')'`
* Count unmatched parentheses

Answer:

```text
unmatched opening + unmatched closing
```

### Complexity

* Time: O(N)
* Space: O(N)

Can be optimized further.

---

# 3. Most Efficient Approach

### Observation

We only need counts.

Maintain:

```text
open = unmatched '('
additions = required insertions
```

### Rules

If `'('`:

```text
open++
```

If `')'`:

* If open available:

```text
open--
```

* Otherwise:

```text
additions++
```

At the end:

```text
answer = additions + open
```

Remaining open brackets need closing brackets.

---

## 4. Java Solution

```java
class Solution {
    public int minAddToMakeValid(String s) {

        int open = 0;
        int additions = 0;

        for (char ch : s.toCharArray()) {

            if (ch == '(') {
                open++;
                    } else {

                if (open > 0) {
                    open--;
                        } else {
                    additions++;
                        }
                    }
                }

        return additions + open;
            }
        }
```

---

## 5. Algorithm

1. Initialize:

   * `open = 0`
   * `additions = 0`
2. Traverse string.
3. If `'('`:

   * Increment open.
4. If `')'`:

   * If open exists:

     * Match and decrement open.
   * Else:

     * Increment additions.
5. Return:

   * `additions + open`

---

## 6. Complexity Analysis

### Time Complexity

```text
O(N)
```

### Space Complexity

```text
O(1)
```

---

## 7. Pattern to Identify and Remember Quickly

### Pattern

**Greedy Counting / Parentheses Balance**

### Recognition Clues

* Minimum insertions
* Parentheses balancing
* Only count needed
* No need to track positions

### Memory Trick

> Track unmatched '(' and count extra ')' that appear before any matching opening bracket.

---

## 8. Interview Explanation

> Although a stack can solve this problem, it is unnecessary because we only need the number of insertions. I maintain a count of unmatched opening parentheses. When a closing parenthesis appears, I either match it with an available opening parenthesis or count it as a required insertion if no opening parenthesis exists. After processing the string, any remaining unmatched opening parentheses require closing parentheses to be added. This results in O(N) time and O(1) space complexity.

---

### Quick Interview Pattern Mapping

| Problem                                         | Pattern               | Core Idea                                        |
| ----------------------------------------------- | --------------------- | ------------------------------------------------ |
| 20. Valid Parentheses                           | Stack                 | Match opening and closing brackets               |
| 32. Longest Valid Parentheses                   | Stack + Indices       | Track boundaries to compute longest valid length |
| 921. Minimum Add to Make Parentheses Valid      | Greedy Counting       | Count unmatched open and close parentheses       |
| 1249. Minimum Remove to Make Valid Parentheses  | Stack                 | Remove invalid indices                           |
| 678. Valid Parenthesis String                   | Greedy Range Tracking | Maintain min/max possible balance                |
| 1541. Minimum Insertions to Balance Parentheses | Greedy                | Track required closing brackets                  |


----------------------------------------------------------------------------------------------

----------------------------------------------------------------------------------------------
Pattern 65: Monotonic Stack	
----------------------------------------------------------------------------------------------


# Pattern 65: Monotonic Stack

A **Monotonic Stack** maintains elements in either increasing or decreasing order. It is commonly used when a problem asks for:

* Next Greater Element
* Next Smaller Element
* Previous Greater Element
* Previous Smaller Element
* Removing elements greedily while maintaining optimal order

### Recognition Clues

If the problem contains phrases such as:

```text id="w4x6j1"
- Next greater/smaller element
- First larger element on left/right
- Remove digits to get smallest number
- Nearest greater/smaller element
- Stock span type problems
```

Think:

```text id="9m8v2a"
Monotonic Stack
```

---

# 402. Remove K Digits

## 1. Problem Understanding (Short)

Given a non-negative integer represented as a string `num` and an integer `k`.

Remove exactly `k` digits such that the resulting number is the smallest possible.

### Example

```text id="y7f3n8"
Input:
num = "1432219"
k = 3

Output: "1219"
```

---

# 2. Brute Force Approach

## Idea

Try all possible ways of removing `k` digits and choose the smallest resulting number.

## Steps

1. Generate every combination of removing `k` digits.
2. Construct resulting numbers.
3. Compare all candidates.
4. Return minimum.

## Complexity

* Time Complexity: `O(C(n,k) * n)`
* Space Complexity: Exponential

## Why It Is Not Optimal

Huge number of combinations.

Not feasible for large inputs.

---

# 3. Most Efficient Approach (Monotonic Increasing Stack)

## Core Intuition

To obtain the smallest number:

Whenever we see a smaller digit after a larger digit, we should remove the larger digit.

Example:

```text id="r2p6m1"1432

4 > 3
Remove 4

Result becomes smaller immediately.
```

Maintain a stack in increasing order.

While:

```text id="d5t8q4"
stack top > current digit
and k > 0
```

remove stack top.

---

## Pattern Used

**Monotonic Increasing Stack + Greedy**

Keep digits increasing.

Remove larger previous digits whenever a smaller digit appears.

---

## Java Code

```java id="f8v3j9"
class Solution {
    public String removeKdigits(String num, int k) {

        Stack<Character> stack = new Stack<>();

        for (char digit : num.toCharArray()) {

            while (!stack.isEmpty()
                    && k > 0
                    && stack.peek() > digit) {

                stack.pop();
                k--;
            }

            stack.push(digit);
        }

        while (k > 0) {
            stack.pop();
            k--;
        }

        StringBuilder sb = new StringBuilder();

        for (char ch : stack) {
            sb.append(ch);
        }

        while (sb.length() > 0 && sb.charAt(0) == '0') {
            sb.deleteCharAt(0);
        }

        return sb.length() == 0 ? "0": sb.toString();
    }
}
```

---

## Complexity Analysis

* Time Complexity: `O(n)`
* Space Complexity: `O(n)`

---

# 4. Algorithm

```text id="p1c7x5"
1. Create an empty stack.
2. Traverse digits.
3. While stack top > current digit and k > 0:
      pop stack.
4. Push current digit.
5. If k remains:
      remove from end.
6. Build number.
7. Remove leading zeros.
8. Return result.
```

---

# 5. Pattern to Identify & Remember Quickly

### Recognition Clues

```text id="n6r2k8"
Remove elements to get lexicographically
or numerically smallest result.
```

### Quick Memory Trick

```text id="m4v9q7"
Smaller digit arrives?

Kick out bigger previous digits.
```

---

# 6. Interview Explanation

> To minimize the number, larger digits appearing before smaller digits should be removed first. I maintain a monotonic increasing stack. Whenever the current digit is smaller than the stack top and removals are still available, I pop the larger digit. This greedily ensures the smallest possible prefix. After processing all digits, if removals remain, I remove digits from the end because they contribute most to the value. The solution runs in O(n) time.

---

---

# 496. Next Greater Element I

## 1. Problem Understanding (Short)

Given:

```text id="z3b7r1"
nums1 ⊆ nums2
```

For each element in `nums1`, find the first greater element appearing to its right in `nums2`.

If none exists, return `-1`.

---

# 2. Brute Force Approach

## Idea

For each element in `nums1`:

1. Locate it in `nums2`.
2. Scan right.
3. Find first greater value.

## Complexity

* Time Complexity: `O(n²)`
* Space Complexity: `O(1)`

---

# 3. Most Efficient Approach (Monotonic Decreasing Stack)

## Core Intuition

Process `nums2`.

Maintain stack in decreasing order.

When a larger number arrives:

```text id="h8k5t2"
Current > stack top
```

Then current becomes the next greater element for stack top.

Store mapping.

---

## Pattern Used

**Next Greater Element Template**

Monotonic decreasing stack.

---

## Java Code

```java id="q7m4x6"
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        Map<Integer, Integer> map = new HashMap<>();
        Stack<Integer> stack = new Stack<>();

        for (int num : nums2) {

            while (!stack.isEmpty()
                    && stack.peek() < num) {

                map.put(stack.pop(), num);
            }

            stack.push(num);
        }

        int[] ans = new int[nums1.length
        ];

        for (int i = 0; i < nums1.length; i++) {
            ans[i
            ] = map.getOrDefault(nums1[i
            ],
            -1);
        }

        return ans;
    }
}
```

---

## Complexity Analysis

* Time Complexity: `O(n)`
* Space Complexity: `O(n)`

---

# 4. Algorithm

```text id="c9w2j4"
1. Traverse nums2.
2. Maintain decreasing stack.
3. While current > stack top:
      current becomes NGE.
4. Store mapping.
5. Build answer using map.
```

---

# 5. Pattern to Identify & Remember Quickly

### Recognition Clues

```text id="t5n8p1"
First greater element on right.
```

### Quick Memory Trick

```text id="k2r7m9"
Next Greater Element
=
Monotonic Decreasing Stack.
```

---

# 6. Interview Explanation

> I process nums2 once using a decreasing stack. Whenever a larger value appears, it becomes the next greater element for all smaller values waiting on the stack. I store these relationships in a hashmap. Then I simply look up answers for nums1. Each element is pushed and popped at most once, giving O(n) complexity.

---

---

# 503. Next Greater Element II

## 1. Problem Understanding (Short)

Same as Next Greater Element, but now the array is circular.

After reaching the last index, we continue searching from the beginning.

### Example

```text id="g1x4r8"
nums = [
    1,
    2,
    1
]

Output = [
    2,
    -1,
    2
]
```

---

# 2. Brute Force Approach

## Idea

For each index:

1. Search right.
2. If end reached, continue from beginning.
3. Find first greater element.

## Complexity

* Time Complexity: `O(n²)`
* Space Complexity: `O(1)`

---

# 3. Most Efficient Approach (Circular Monotonic Stack)

## Core Intuition

Circular array means every element may need information from the beginning.

A common trick:

```text id="u7p3k6"
Traverse 2*n times.
```

This simulates circular behavior.

Maintain a decreasing stack storing indices.

---

## Pattern Used

**Circular Next Greater Element**

Monotonic decreasing stack + double traversal.

---

## Java Code

```java id="j4v8n2"
class Solution {
    public int[] nextGreaterElements(int[] nums) {

        int n = nums.length;

        int[] ans = new int[n
        ];
        Arrays.fill(ans,
        -1);

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < 2 * n; i++) {

            int num = nums[i % n
            ];

            while (!stack.isEmpty()
                    && nums[stack.peek()
            ] < num) {

                ans[stack.pop()
                ] = num;
            }

            if (i < n) {
                stack.push(i);
            }
        }

        return ans;
    }
}
```

---

## Complexity Analysis

* Time Complexity: `O(n)`
* Space Complexity: `O(n)`

---

# 4. Algorithm

```text id="v8m1q5"
1. Create answer array initialized with -1.
2. Maintain decreasing stack of indices.
3. Traverse from 0 to 2*n-1.
4. Use i % n to simulate circular array.
5. While current value is greater:
      update answers.
6. Push indices only in first pass.
7. Return answer.
```

---

# 5. Pattern to Identify & Remember Quickly

### Recognition Clues

```text id="b3r6x9"
Next Greater Element
+
Circular Array
```

### Quick Memory Trick

```text id="s7k2p4"
Circular array?

Run the NGE template twice.
```

---

# 6. Interview Explanation

> This is a circular version of Next Greater Element. The standard monotonic stack still works, but elements near the end may need answers from the beginning of the array. To simulate circular traversal, I iterate 2*n times and use i % n. The stack stores indices whose next greater element has not been found yet. Whenever a larger value appears, I update answers for smaller values waiting in the stack. Each index is pushed and popped once, resulting in O(n) time complexity.

---

# Monotonic Stack Cheat Sheet

| Problem                          | Stack Type       | Purpose                       |
| -------------------------------- | ---------------- | ----------------------------- |
| 402 Remove K Digits              | Increasing Stack | Remove larger previous digits |
| 496 Next Greater Element I       | Decreasing Stack | Find first greater on right   |
| 503 Next Greater Element II      | Decreasing Stack | Circular NGE                  |
| General Next Smaller Element     | Increasing Stack | Find smaller on right         |
| General Previous Greater Element | Decreasing Stack | Find greater on left          |

### Fast Interview Rule

```text id="e6t9v3"
Need next/previous greater or smaller?
→ Monotonic Stack.

Need smallest lexicographical result after removals?
→ Monotonic Increasing Stack + Greedy.

Need circular next greater?
→ Monotonic Stack + 2*n traversal.
```

# 739. Daily Temperatures

## 1. Problem Understanding (Short)

Given an array `temperatures`, for each day determine how many days you have to wait until a warmer temperature occurs.

If no warmer day exists, return `0`.

### Example

```text
Input: [
    73,
    74,
    75,
    71,
    69,
    72,
    76,
    73
]

Output: [
    1,
    1,
    4,
    2,
    1,
    1,
    0,
    0
]
```

For temperature `75`, the next warmer temperature is `76`, which occurs after 4 days.

---

# 2. Brute Force Approach

## Idea

For every day, scan all future days until a warmer temperature is found.

## Steps

1. Fix current day `i`.
2. Traverse days `j = i+1` onward.
3. Find first temperature greater than current.
4. Store `j - i`.

## Complexity

* Time Complexity: `O(n²)`
* Space Complexity: `O(1)`

## Why It Is Not Optimal

Every element may scan the remaining array.

---

# 3. Most Efficient Approach (Monotonic Decreasing Stack)

## Core Intuition

The problem is essentially:

```text
Find the Next Greater Element on the right.
```

Store indices in a decreasing stack.

Whenever a warmer temperature arrives:

```text
Current Temperature > Stack Top Temperature
```

we have found the answer for the stack top.

---

## Pattern Used

**Monotonic Decreasing Stack (Next Greater Element)**

---

## Java Code

```java
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        int n = temperatures.length;
        int[] ans = new int[n
        ];

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {

            while (!stack.isEmpty()
                    && temperatures[i
            ] > temperatures[stack.peek()
            ]) {

                int idx = stack.pop();
                ans[idx
                ] = i - idx;
            }

            stack.push(i);
        }

        return ans;
    }
}
```

---

## Complexity Analysis

* Time Complexity: `O(n)`
* Space Complexity: `O(n)`

---

# 4. Algorithm

```text
1. Create answer array.
2. Create stack storing indices.
3. Traverse temperatures.
4. While current temperature is greater than stack top:
      pop index.
      store distance.
5. Push current index.
6. Return answer.
```

---

# 5. Pattern to Identify & Remember Quickly

## Recognition Clues

```text
Next warmer day
Next larger value
First greater element on right
```

## Quick Memory Trick

```text
Warmer day = Next Greater Element

Next Greater Element
→ Monotonic Decreasing Stack
```

---

# 6. Interview Explanation

> The problem asks for the next day having a higher temperature, which is a classic Next Greater Element problem. I maintain a decreasing stack of indices. Whenever a higher temperature is encountered, it becomes the answer for all smaller temperatures waiting on the stack. Each index is pushed and popped at most once, giving O(n) time complexity.

---

---

# 901. Online Stock Span

## 1. Problem Understanding (Short)

Design a class that returns the stock span for each incoming stock price.

Span is defined as:

```text
Number of consecutive days
(including today)
for which price <= today's price.
```

### Example

```text
Prices: 100,
80,
60,
70,
60,
75,
85

Spans: 1,
1,
1,
2,
1,
4,
6
```

---

# 2. Brute Force Approach

## Idea

For every new price:

Move backward until a larger price is found.

Count the number of days.

## Complexity

For each query:

* Time Complexity: `O(n)`

For n queries:

* Time Complexity: `O(n²)`

---

# 3. Most Efficient Approach (Monotonic Stack)

## Core Intuition

For current price:

All previous prices smaller than or equal to it can be merged into today's span.

Instead of storing individual prices:

Store:

```text
(price, span)
```

When a larger price arrives:

```text
Pop smaller/equal prices
Add their spans
```

This avoids repeated calculations.

---

## Pattern Used

**Monotonic Decreasing Stack with Aggregation**

---

## Java Code

```java
class StockSpanner {

    Stack<int[]> stack;

    public StockSpanner() {
        stack = new Stack<>();
    }

    public int next(int price) {

        int span = 1;

        while (!stack.isEmpty()
                && stack.peek()[
            0
        ] <= price) {

            span += stack.pop()[
                1
            ];
        }

        stack.push(new int[]{price, span
        });

        return span;
    }
}
```

---

## Complexity Analysis

### Amortized Analysis

Each price:

* Pushed once
* Popped once

Therefore:

* Time Complexity: `O(1)` amortized
* Space Complexity: `O(n)`

---

# 4. Algorithm

```text
1. Maintain stack of (price, span).
2. New price arrives.
3. Initialize span = 1.
4. While stack top <= current price:
      add its span.
      pop it.
5. Push (price, span).
6. Return span.
```

---

# 5. Pattern to Identify & Remember Quickly

## Recognition Clues

```text
Consecutive previous elements
Greater element breaks sequence
Online queries
```

## Quick Memory Trick

```text
Need previous greater element?

Use decreasing stack.

Need count too?

Store (value, count).
```

---

# 6. Interview Explanation

> Instead of checking previous prices repeatedly, I maintain a decreasing stack containing pairs of price and span. When a new price arrives, any smaller or equal prices are no longer useful because the current price dominates them. I pop them and accumulate their spans. This allows every price to be processed only once, resulting in O(1) amortized complexity per operation.

---

---

# 907. Sum of Subarray Minimums

## 1. Problem Understanding (Short)

Given an array `arr`.

For every possible subarray:

1. Find its minimum element.
2. Sum all minimum values.

Return the total sum modulo `10⁹ + 7`.

### Example

```text
Input: [
    3,
    1,
    2,
    4
]

Subarrays: [
    3
] -> 3
[
    3,
    1
] -> 1
[
    3,
    1,
    2
] -> 1
[
    3,
    1,
    2,
    4
] -> 1
[
    1
] -> 1
[
    1,
    2
] -> 1
[
    1,
    2,
    4
] -> 1
[
    2
] -> 2
[
    2,
    4
] -> 2
[
    4
] -> 4

Answer = 17
```

---

# 2. Brute Force Approach

## Idea

Generate all subarrays.

Find minimum for each subarray.

Add them.

## Complexity

* Number of subarrays = `O(n²)`
* Finding minimum = `O(n)`

Total:

* Time Complexity: `O(n³)`

Optimized brute force:

* Time Complexity: `O(n²)`

Still too slow.

---

# 3. Most Efficient Approach (Monotonic Stack Contribution Technique)

## Core Intuition

Instead of finding minimum for every subarray:

Find:

```text
How many subarrays use arr[i
]
as their minimum?
```

Contribution:

```text
arr[i
] × leftCount × rightCount
```

Where:

### leftCount

Number of elements to the left until a strictly smaller element appears.

### rightCount

Number of elements to the right until a smaller-or-equal element appears.

This avoids double counting duplicates.

---

## Pattern Used

**Monotonic Increasing Stack + Contribution Technique**

---

## Key Formula

```text
Contribution of arr[i
]

= arr[i
] × leftCount × rightCount
```

---

## Java Code

```java
class Solution {

    public int sumSubarrayMins(int[] arr) {

        int n = arr.length;
        long MOD = 1_000_000_007;

        int[] left = new int[n
        ];
        int[] right = new int[n
        ];

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {

            while (!stack.isEmpty()
                    && arr[stack.peek()
            ] > arr[i
            ]) {
                stack.pop();
            }

            left[i
            ] = stack.isEmpty()
                    ? i + 1
                    : i - stack.peek();

            stack.push(i);
        }

        stack.clear();

        for (int i = n - 1; i >= 0; i--) {

            while (!stack.isEmpty()
                    && arr[stack.peek()
            ] >= arr[i
            ]) {
                stack.pop();
            }

            right[i
            ] = stack.isEmpty()
                    ? n - i
                    : stack.peek() - i;

            stack.push(i);
        }

        long ans = 0;

        for (int i = 0; i < n; i++) {

            ans = (ans +
                    (long) arr[i
            ] * left[i
            ] * right[i
            ])
                    % MOD;
        }

        return (int) ans;
    }
}
```

---

## Complexity Analysis

* Time Complexity: `O(n)`
* Space Complexity: `O(n)`

---

# 4. Algorithm

```text
1. Find Previous Smaller Element distance.
2. Find Next Smaller Element distance.
3. For each element:
      contribution =
      value × left × right
4. Sum all contributions.
5. Return modulo 1e9+7.
```

---

# 5. Pattern to Identify & Remember Quickly

## Recognition Clues

```text
Sum of all subarray minimums
Sum of all subarray maximums
Contribution of each element
Previous/Next Smaller Element
```

## Quick Memory Trick

```text
Don't generate subarrays.

Ask:

How many subarrays
consider me as minimum?
```

Formula:

```text
Contribution
=
Value × Left Choices × Right Choices
```

---

# 6. Interview Explanation

> Generating all subarrays is too expensive. Instead, I calculate how many subarrays consider each element as their minimum. Using monotonic stacks, I find the distance to the previous smaller element and the next smaller element. These distances determine how many subarrays can extend left and right while keeping the current element as the minimum. The contribution of an element becomes `arr[i
] × leftCount × rightCount`. Summing all contributions gives the final answer in O(n) time.

---

# Monotonic Stack Cheat Sheet (Part 2)

| Problem                      | Stack Type       | Core Idea                |
| ---------------------------- | ---------------- | ------------------------ |
| 739 Daily Temperatures       | Decreasing Stack | Next warmer day          |
| 901 Online Stock Span        | Decreasing Stack | Previous greater element |
| 907 Sum of Subarray Minimums | Increasing Stack | Contribution counting    |
| Next Greater Element         | Decreasing Stack | First larger element     |
| Next Smaller Element         | Increasing Stack | First smaller element    |

### Fast Interview Rule

```text
Need next greater?
→ Decreasing Stack

Need next smaller?
→ Increasing Stack

Need contribution of minimum/maximum?
→ Previous + Next Smaller/Greater

Need stock span?
→ Previous Greater Element using stack
```


----------------------------------------------------------------------------------------------
Pattern 66: Expression Evaluation 
----------------------------------------------------------------------------------------------

 # Pattern 66: Stack for Expression Evaluation

This pattern is commonly used when dealing with:

```text id="rx9e2k"
- Mathematical expressions
- Arithmetic operators
- Parentheses
- Operator precedence
- Expression parsing
- Calculator problems
```

### Recognition Clues

If the problem contains:

```text id="k4p7w1"
+, -, *, /
Parentheses
Evaluate expression
Infix/Postfix notation
```

Think:

```text id="v8m3n6"
Stack
```

---

# 150. Evaluate Reverse Polish Notation

## 1. Problem Understanding (Short)

Given an expression in **Reverse Polish Notation (Postfix Expression)**.

Evaluate the expression and return the result.

### Example

```text id="c5q2t9"
Input: [
    "2",
    "1",
    "+",
    "3",
    "*"
]

Evaluation:

(2 + 1) * 3

Output: 9
```

---

# 2. Brute Force Approach

## Idea

Simulate the postfix evaluation manually.

Whenever an operator appears:

* Take last two numbers.
* Perform operation.
* Put result back.

This is already the optimal approach.

---

# 3. Most Efficient Approach (Stack)

## Core Intuition

In postfix notation:

```text id="g7n4p2"
Numbers come first.
Operator comes later.
```

When an operator appears:

```text id="s3x8v5"
Pop second operand.
Pop first operand.
Compute.
Push result.
```

---

## Pattern Used

**Expression Evaluation Using Stack**

---

## Java Code

```java id="m2k8q7"
class Solution {

    public int evalRPN(String[] tokens) {

        Stack<Integer> stack = new Stack<>();

        for (String token : tokens) {

            switch (token) {

                case "+":
                    stack.push(stack.pop() + stack.pop());
                    break;

                case "-":
                    int b1 = stack.pop();
                    int a1 = stack.pop();
                    stack.push(a1 - b1);
                    break;

                case "*":
                    stack.push(stack.pop() * stack.pop());
                    break;

                case "/":
                    int b2 = stack.pop();
                    int a2 = stack.pop();
                    stack.push(a2 / b2);
                    break;

                default:
                    stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
    }
}
```

---

## Complexity Analysis

* Time Complexity: `O(n)`
* Space Complexity: `O(n)`

---

# 4. Algorithm

```text id="w6r3j1"
1. Create stack.
2. Traverse tokens.
3. If number:
      push.
4. If operator:
      pop two operands.
      evaluate.
      push result.
5. Return stack top.
```

---

# 5. Pattern to Identify & Remember Quickly

## Recognition Clues

```text id="y9u5k4"
Reverse Polish Notation
Postfix Expression
```

## Quick Memory Trick

```text id="f8d1n7"
Number → Push

Operator → Pop 2
           Compute
           Push back
```

---

# 6. Interview Explanation

> Reverse Polish Notation eliminates the need for operator precedence because operators always apply to the most recent operands. I use a stack to store numbers. When I encounter an operator, I pop the top two numbers, apply the operation, and push the result back. At the end, the stack contains the final answer.

---

---

# 224. Basic Calculator

## 1. Problem Understanding (Short)

Expression contains:

```text id="n7m4c8"
+
-
(
)
spaces
```

Need to evaluate the result.

### Example

```text id="u5k9x2""(1+(4+5+2)-3)+(6+8)"

Output: 23
```

---

# 2. Brute Force Approach

## Idea

Build an expression tree or convert to postfix and evaluate.

Works but unnecessarily complex.

---

# 3. Most Efficient Approach (Stack + Sign Management)

## Core Intuition

Only:

```text id="h4r7p6"
+
-
(
)
```

exist.

No multiplication/division.

Maintain:

```text id="e9v2m5"
result
number
sign
```

When encountering `(`:

Save current state.

When encountering `)`:

Restore previous state.

---

## Pattern Used

**Expression Parsing + Stack State Storage**

---

## Java Code

```java id="t6w3q8"
class Solution {

    public int calculate(String s) {

        Stack<Integer> stack = new Stack<>();

        int result = 0;
        int sign = 1;
        int num = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {

                num = num * 10 + (ch - '0');
            } else if (ch == '+') {

                result += sign * num;
                num = 0;
                sign = 1;
            } else if (ch == '-') {

                result += sign * num;
                num = 0;
                sign = -1;
            } else if (ch == '(') {

                stack.push(result);
                stack.push(sign);

                result = 0;
                sign = 1;
            } else if (ch == ')') {

                result += sign * num;
                num = 0;

                result *= stack.pop();
                result += stack.pop();
            }
        }

        result += sign * num;

        return result;
    }
}
```

---

## Complexity Analysis

* Time Complexity: `O(n)`
* Space Complexity: `O(n)`

---

# 4. Algorithm

```text id="b8y4k3"
1. Maintain result, sign, number.
2. Build numbers.
3. '+' and '-' finalize current number.
4. '(' saves state.
5. ')' restores state.
6. Return final result.
```

---

# 5. Pattern to Identify & Remember Quickly

## Recognition Clues

```text id="c7q2r6"
Only + and -
Contains parentheses
```

## Quick Memory Trick

```text id="m4p8w1"
Parentheses appear?

Save:
result
sign

Restore later.
```

---

# 6. Interview Explanation

> Since only addition and subtraction are present, operator precedence is not an issue. The only complexity comes from parentheses. Whenever I encounter an opening parenthesis, I save the current result and sign on a stack and start evaluating the inner expression independently. When a closing parenthesis is encountered, I combine the inner result with the previously saved state. This allows evaluation in a single pass.

---

---

# 227. Basic Calculator II

## 1. Problem Understanding (Short)

Expression contains:

```text id="x5r9v7"
+
-
*
/
```

No parentheses.

Need to respect operator precedence.

### Example

```text id="n3w8j4""3+2*2"

Output: 7
```

---

# 2. Brute Force Approach

Convert to postfix then evaluate.

Works but requires extra conversion.

---

# 3. Most Efficient Approach (Stack + Immediate * and /)

## Core Intuition

Addition and subtraction can wait.

Multiplication and division must be resolved immediately.

### Example

```text id="s7m1c5"3 + 2 * 2

When '*' appears:
Resolve immediately.

Stack: [
    3,
    4
]
```

Final sum:

```text id="k8p2y6"3 + 4 = 7
```

---

## Pattern Used

**Operator Precedence Simulation Using Stack**

---

## Java Code

```java id="d2v7m9"
class Solution {

    public int calculate(String s) {

        Stack<Integer> stack = new Stack<>();

        int num = 0;
        char op = '+';

        for (int i = 0; i <= s.length(); i++) {

            char ch = i == s.length() ? '+' : s.charAt(i);

            if (Character.isDigit(ch)) {

                num = num * 10 + (ch - '0');
            } else if (ch != ' ') {

                if (op == '+') {
                    stack.push(num);
                }
                else if (op == '-') {
                    stack.push(-num);
                }
                else if (op == '*') {
                    stack.push(stack.pop() * num);
                }
                else if (op == '/') {
                    stack.push(stack.pop() / num);
                }

                op = ch;
                num = 0;
            }
        }

        int result = 0;

        for (int val : stack) {
            result += val;
        }

        return result;
    }
}
```

---

## Complexity Analysis

* Time Complexity: `O(n)`
* Space Complexity: `O(n)`

---

# 4. Algorithm

```text id="j5u3x8"
1. Build numbers.
2. Track previous operator.
3. Resolve * and / immediately.
4. Store + and - values.
5. Sum stack at end.
```

---

# 5. Pattern to Identify & Remember Quickly

## Recognition Clues

```text id="w2c7m9"
Contains *, /
No parentheses
Need precedence
```

## Quick Memory Trick

```text id="f3r8k1"
* and / cannot wait.

Resolve immediately.

+ and - can wait.
```

---

# 6. Interview Explanation

> The challenge is handling operator precedence. Addition and subtraction can be deferred, so I push values into a stack. However, multiplication and division must be evaluated immediately with the most recent value. After processing the entire expression, the stack contains values that only need summation, giving an O(n) solution.

---

---

# 772. Basic Calculator III

## 1. Problem Understanding (Short)

Expression contains:

```text id="p6v2q7"
+
-
*
/
(
)
```

Need full expression evaluation with:

* Operator precedence
* Nested parentheses

### Example

```text id="h8n4m3"2*(5+5*2)/3+(6/2+8)

Output: 21
```

---

# 2. Brute Force Approach

Convert infix → postfix → evaluate.

Works but requires multiple passes.

---

# 3. Most Efficient Approach (Recursive Expression Evaluation)

## Core Intuition

This problem combines:

```text id="z1w7k5"224 (parentheses)
+
227 (precedence)
```

Whenever:

```text id="t4q9m2"
(
```

appears,

recursively evaluate that sub-expression.

Inside each level:

```text id="v3p6c8"
Use Calculator-II logic
for operator precedence.
```

---

## Pattern Used

**Recursion + Stack + Expression Parsing**

---

## Java Code

```java id="n7x5r4"
class Solution {

    int index = 0;

    public int calculate(String s) {
        return evaluate(s);
    }

    private int evaluate(String s) {

        Stack<Integer> stack = new Stack<>();

        long num = 0;
        char op = '+';

        while (index < s.length()) {

            char ch = s.charAt(index);

            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }

            if (ch == '(') {
                index++;
                num = evaluate(s);
            }

            if ((!Character.isDigit(ch) && ch != ' ')
                    || index == s.length() - 1) {

                if (op == '+') {
                    stack.push((int) num);
                }
                else if (op == '-') {
                    stack.push((int) -num);
                }
                else if (op == '*') {
                    stack.push(stack.pop() * (int) num);
                }
                else if (op == '/') {
                    stack.push(stack.pop() / (int) num);
                }

                op = ch;
                num = 0;
            }

            if (ch == ')') {
                break;
            }

            index++;
        }

        int result = 0;

        for (int val : stack) {
            result += val;
        }

        return result;
    }
}
```

---

## Complexity Analysis

* Time Complexity: `O(n)`
* Space Complexity: `O(n)`

---

# 4. Algorithm

```text id="y7n4p8"
1. Parse expression left to right.
2. Use stack for precedence handling.
3. On '(':
      recursively solve sub-expression.
4. On ')':
      return current result.
5. Sum stack values.
```

---

# 5. Pattern to Identify & Remember Quickly

## Recognition Clues

```text id="q9m2v6"
+, -, *, /
Parentheses
Nested expressions
```

## Quick Memory Trick

```text id="r3x8c5"224 handles parentheses.

227 handles precedence.

772 = 224 + 227
```

---

# 6. Interview Explanation

> This problem combines operator precedence with nested parentheses. I recursively evaluate expressions inside parentheses. At each recursion level, I use the same logic as Basic Calculator II: addition and subtraction are deferred into a stack, while multiplication and division are resolved immediately. When a closing parenthesis is reached, the current sub-expression result is returned to the caller. This evaluates the entire expression in a single traversal.

---

# Calculator Problems Cheat Sheet

| Problem                  | Operators | Parentheses | Core Pattern            |
| ------------------------ | --------- | ----------- | ----------------------- |
| 150 Evaluate RPN         | All       | No          | Stack Evaluation        |
| 224 Basic Calculator     | +, -      | Yes         | Stack + Sign Management |
| 227 Basic Calculator II  | +,-,*,/   | No          | Stack + Precedence      |
| 772 Basic Calculator III | +,-,*,/   | Yes         | Recursion + Stack       |

### Fast Interview Rule

```text id="v6n1m9"
RPN?
→ Stack

Only + and - ?
→ Save result/sign

Has * and / ?
→ Resolve immediately

Has Parentheses + Precedence ?
→ Recursion + Stack
```

### One-Line Memory Formula

```text id="w8q3r7"150 = Stack Evaluation

224 = Stack + Sign

227 = Stack + Precedence

772 = 224 + 227
```


----------------------------------------------------------------------------------------------
Pattern 67:  Simulation / Backtracking Helper	71. Simplify Path, 394. Decode String, 735. Asteroid Collision



Pattern 68: Min Stack Design	155. Min Stack, 895. Maximum Frequency Stack, 901. Online Stock Span

----------------------------------------------------------------------------------------------

Pattern 69: Largest Rectangle in Histogram

84. Largest Rectangle in Histogram
1. Problem Understanding (Short)

Given an array heights.

Each element represents the height of a histogram bar.

Find the area of the largest rectangle that can be formed.

Example
heights = [
    2,
    1,
    5,
    6,
    2,
    3
]

Output = 10

Rectangle:

Height = 5

Bars: 5,
6

Width = 2

Area = 5 × 2 = 10
2. Brute Force Approach
Idea

Treat every bar as the minimum height.

Expand left and right until a smaller bar appears.

Calculate area.

Complexity
Time Complexity: O(n²)
Space Complexity: O(1)
3. Most Efficient Approach (Monotonic Increasing Stack)
Core Intuition

For every bar:

We want:

Previous Smaller Element
Next Smaller Element

These determine the maximum width where the current bar remains the minimum height.

Area Formula
Area = Height × Width

Width =
Next Smaller Index
-
Previous Smaller Index
-
1

A monotonic increasing stack helps find these boundaries efficiently.

Pattern Used

Previous Smaller + Next Smaller Element

Java Code
class Solution {

    public int largestRectangleArea(int[] heights) {

        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        int n = heights.length;

        for (int i = 0; i <= n; i++) {

            int currentHeight =
                    (i == n) ? 0 : heights[i
            ];

            while (!stack.isEmpty()
                    && currentHeight < heights[stack.peek()
            ]) {

                int height = heights[stack.pop()
                ];

                int right = i;

                int left =
                        stack.isEmpty()
                        ? -1
                        : stack.peek();

                int width = right - left - 1;

                maxArea = Math.max(
                        maxArea,
                        height * width
                );
            }

            stack.push(i);
        }

        return maxArea;
    }
}
Dry Run
[
    2,
    1,
    5,
    6,
    2,
    3
]

For height = 5

Previous Smaller = index 1

Next Smaller = index 4

Width =
4 - 1 - 1

= 2

Area =
5 × 2

= 10
Complexity Analysis
Time Complexity: O(n)
Space Complexity: O(n)
4. Algorithm
1. Maintain increasing stack.
2. Traverse histogram.
3. If current height is smaller:
      pop bars.
4. Calculate width using:
      previous smaller
      next smaller
5. Update maximum area.
6. Return answer.
5. Pattern to Identify & Remember Quickly
Recognition Clues
Largest rectangle
Histogram
Expand width while minimum remains fixed
Quick Memory Trick
Each bar asks:

How far left?
How far right?

until a smaller bar appears.
6. Interview Explanation

For each bar, I treat it as the minimum height of a rectangle and determine how far it can expand left and right before encountering a smaller bar. A monotonic increasing stack efficiently provides these boundaries. When a smaller height appears, I know the current bar's right boundary, and the stack gives its left boundary. Using these limits, I calculate the maximum area in O(n) time.

85. Maximal Rectangle
1. Problem Understanding (Short)

Given a binary matrix:

'0' and '1'

Find the largest rectangle containing only 1s.

Example
1 0 1 0 0
1 0 1 1 1
1 1 1 1 1
1 0 0 1 0

Output = 6
2. Brute Force Approach
Idea

Generate all possible rectangles.

Check whether every cell inside is 1.

Complexity

Very large:

Time Complexity: O(m² × n²)

Not feasible.

3. Most Efficient Approach (Histogram Conversion)
Core Intuition

This problem is an extension of:

84. Largest Rectangle in Histogram

Treat every row as the base of a histogram.

Example

Matrix: 1 0 1 1
1 1 1 1

Histogram heights:

Row 1

[
    1,
    0,
    1,
    1
]

Row 2

[
    2,
    1,
    2,
    2
]

For each row:

Build histogram

Run Largest Rectangle Histogram

Take maximum.

Pattern Used

Histogram Transformation + Monotonic Stack

Java Code
class Solution {

    public int maximalRectangle(char[][] matrix) {

        if (matrix == null
                || matrix.length == 0) {
            return 0;
        }

        int rows = matrix.length;
        int cols = matrix[
            0
        ].length;

        int[] heights = new int[cols
        ];

        int maxArea = 0;

        for (int r = 0; r < rows; r++) {

            for (int c = 0; c < cols; c++) {

                if (matrix[r
                ][c
                ] == '1') {
                    heights[c
                    ]++;
                } else {
                    heights[c
                    ] = 0;
                }
            }

            maxArea = Math.max(
                    maxArea,
                    largestRectangleArea(heights)
            );
        }

        return maxArea;
    }

    private int largestRectangleArea(int[] heights) {

        Stack<Integer> stack = new Stack<>();

        int maxArea = 0;
        int n = heights.length;

        for (int i = 0; i <= n; i++) {

            int current =
                    (i == n) ? 0 : heights[i
            ];

            while (!stack.isEmpty()
                    && current < heights[stack.peek()
            ]) {

                int height = heights[stack.pop()
                ];

                int right = i;

                int left =
                        stack.isEmpty()
                        ? -1
                        : stack.peek();

                int width = right - left - 1;

                maxArea = Math.max(
                        maxArea,
                        height * width
                );
            }

            stack.push(i);
        }

        return maxArea;
    }
}
Complexity Analysis

Let:

Rows = m
Cols = n

For each row:

Largest Histogram = O(n)

Total:

Time Complexity: O(m × n)
Space Complexity: O(n)
4. Algorithm
1. Create heights array.
2. Traverse row by row.
3. If cell == 1:
      heights[col
]++
4. Else:
      heights[col
] = 0
5. Treat heights as histogram.
6. Run Largest Rectangle Histogram.
7. Update maximum area.
8. Return answer.
5. Pattern to Identify & Remember Quickly
Recognition Clues
Largest rectangle of 1s
Binary matrix
Rectangle area
Quick Memory Trick
Matrix Rectangle

↓

Convert rows into Histograms

↓

Solve Histogram Problem
6. Interview Explanation
f
The key observation is that every row can be treated as the base of a histogram. For each column, I maintain the consecutive count of 1s ending at the current row. This converts the matrix row into a histogram. Then I apply the Largest Rectangle in Histogram algorithm to find the largest rectangle ending at that row. Repeating this for all rows yields the global maximum rectangle in O(m × n) time.

Histogram Stack Cheat Sheet
Problem	Core Idea	Stack Type
84 Largest Rectangle in Histogram	Previous Smaller + Next Smaller	Increasing Stack
85 Maximal Rectangle	Convert Matrix → Histogram	Increasing Stack
907 Sum of Subarray Minimums	Contribution Technique	Increasing Stack
1475 Final Prices	Next Smaller Element	Increasing Stack
Fast Interview Rule
Need maximum area?

Find boundaries.

Boundaries =
Previous Smaller
+
Next Smaller

Use Increasing Stack.
One-Line Memory Formula
Histogram Area

=
Height × Width

Width

=
Next Smaller
-
Previous Smaller
-
1