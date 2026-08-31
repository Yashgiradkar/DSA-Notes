# difference between coins change II and combination sum IV is coins change is unordered means find all sequences and combination sum require ordered sequences
A simple rule to remember

When you see:

for (amount)
    for (choice)

Think:

"I'm building every possible ordered sequence."

When you see:

for (choice)
    for (amount)

Think:

"I'm building combinations where order doesn't matter."

Even though both algorithms use the same recurrence,


A rule to remember

The operation tells you the type of DP:

dp += ... → Count all possibilities.
Math.min(...) → Choose the best (minimum).
Math.max(...) → Choose the best (maximum).
|| → Check if at least one way exists.


--------------

What is the dp[] array?

Think of dp[] as a notebook of solved subproblems.

Suppose you're solving a huge problem.

Instead of solving it all at once, you divide it into smaller problems.

Example:

Need answer for n = 10

Break it into

1
2
3
4
5
...
10

Store each answer.

dp[1]
dp[2]
dp[3]
...
dp[10]

So

dp[i] = answer for subproblem i

That's all.

The most important question is:

What does dp[i] represent?


--------------------

Rule for finding the state

Ask yourself:

What information changes as I solve the problem?

Those changing values usually become the state.

Examples:

Problem	State
Climbing stairs	current stair
Coin Change	current amount
House Robber	current house
LCS	two indices
Knapsack	item index + remaining capacity
Grid paths	row + column

---------------------------

Memoization vs Memorization

People confuse these because the words sound similar.

Memorization (English word)

Means

Learning something by heart.

Example

I memorized the multiplication table.

This has nothing to do with DP.

Memoization (Computer Science)

Comes from the word memo (note).

Meaning

Store previously computed answers so you don't compute them again.

Example

Without memoization:

fib(5)

calls

fib(4)
fib(3)

fib(4) calls fib(3)

Now fib(3) is computed twice.

That's wasteful.

With memoization:

fib(3)

is computed once.

Store it.

Next time:

return dp[3];

Done.

One sentence to remember

A state identifies a unique subproblem, dp[state] stores the answer to that subproblem, and memoization is the technique of caching those answers so the same subproblem is never solved twice.

--------------------

The rule to remember

The recurrence is determined entirely by your state definition.

Ask yourself:

If dp[i] means "answer up to i" or "answer to reach i", you'll often look backward (i-1, i-2).
If dp[i] means "answer starting from i" or "answer for the suffix beginning at i", you'll often look forward (i+1, i+2).


----------------------------------------------------------------------------------------------
**Pattern 30: Fibonacci Style**
----------------------------------------------------------------------------------------------


 # 70. Climbing Stairs

## 1. Problem Understanding

You are given an integer `n` representing the number of stairs. You can climb either **1 step** or **2 steps** at a time.

Return the **total number of distinct ways** to reach the top.

### Example

```
Input: n = 3

Ways:
1 + 1 + 1
1 + 2
2 + 1

Output = 3
```

### Key Observation

To reach stair `n`:

* You can come from stair `n-1` (taking 1 step).
* You can come from stair `n-2` (taking 2 steps).

Therefore,

```
ways(n) = ways(n-1) + ways(n-2)
```

This is exactly the **Fibonacci sequence**.

---

# 2. Brute Force Approach (Recursion)

### Intuition

From every stair, try taking

* 1 step
* 2 steps

Recursively count all possibilities.

```
f(n)
├── f(n-1)
│   ├── ...
└── f(n-2)
```

Many subproblems are solved repeatedly.

Example:

```
f(5)
├── f(4)
│   ├── f(3)
└── f(3)
```

`f(3)` is computed twice.

### Why it works

It explores every possible valid path.

### Complexity

**Time:** O(2^n)

**Space:** O(n) recursion stack

Not efficient due to overlapping subproblems.

---

# 3. Most Efficient Approach (Dynamic Programming - Space Optimized)

## Intuition

Since

```
dp[i] = dp[i-1] + dp[i-2]
```

Only the previous two values are required.

Instead of storing the whole DP array, store only:

```
prev2 = dp[i-2]
prev1 = dp[i-1]
```

Update them while iterating.

### Example

```
n = 5

dp0 = 1
dp1 = 1

i=2 → 2
i=3 → 3
i=4 → 5
i=5 → 8
```

Answer = 8

---

# 4. Java Solution

```java
class Solution {
    public int climbStairs(int n) {

        if (n <= 1)
            return 1;

        int prev2 = 1;
        int prev1 = 1;

        for (int i = 2; i <= n; i++) {
            int current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}
```

---

# 5. Algorithm

1. If `n <= 1`, return `1`.
2. Initialize:

   * `prev2 = 1`
   * `prev1 = 1`
3. Iterate from `2` to `n`.
4. Compute `current = prev1 + prev2`.
5. Update:

   * `prev2 = prev1`
   * `prev1 = current`
6. Return `prev1`.

---

# 6. Pattern to Identify and Remember

### Pattern

**Dynamic Programming (Fibonacci DP)**

### Recognition

Whenever:

* Count total ways
* Two previous states determine current state
* Choices are fixed (1 or 2 steps)

Think:

```
Current = Previous + Previous Previous
```

Similar problems:

* Fibonacci Number
* Min Cost Climbing Stairs
* House Robber
* Tribonacci Number

---

# 7. Complexity Analysis

### Time Complexity

```
O(n)
```

Single traversal.

### Space Complexity

```
O(1)
```

Only three variables are used.

---

# 8. Interview Explanation

> "The recursive solution works but recomputes many overlapping subproblems, leading to exponential time. Since the number of ways to reach stair `i` depends only on the previous two stairs, I use Dynamic Programming. Furthermore, because only the last two states are needed, I optimize the space from O(n) to O(1) by maintaining two variables. This results in an O(n) time and O(1) space solution."

---

# 91. Decode Ways

## 1. Problem Understanding

A string of digits represents encoded letters:

```
'A' -> 1
'B' -> 2
...
'Z' -> 26
```

Return the number of ways to decode the given string.

### Examples

```
Input:
"12"

Output:
2

AB (1,2)
L  (12)
```

```
Input:
"226"

Output:
3

2,2,6
22,6
2,26
```

### Important Rules

* `'0'` cannot be decoded alone.
* Valid two-digit numbers are from `10` to `26`.

---

# 2. Brute Force Approach (Recursion)

### Intuition

At each index:

* Decode one digit (if valid).
* Decode two digits (if valid).

Recursively count both possibilities.

Example:

```
226

2 | 26

22 | 6
```

Lots of repeated work occurs.

### Complexity

**Time:** O(2^n)

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let:

```
dp[i]
```

be the number of ways to decode the substring starting at index `i`.

Transition:

### One digit

If

```
s[i] != '0'
```

then

```
dp[i] += dp[i+1]
```

### Two digits

If

```
10 <= value <= 26
```

then

```
dp[i] += dp[i+2]
```

Build the solution from right to left.

### Example

```
226

dp[3]=1

i=2
6
dp=1

i=1
2
26
dp=2

i=0
2
22
dp=3
```

Answer = 3

---

# 4. Java Solution

```java
class Solution {
    public int numDecodings(String s) {
        int n = s.length();

        int[] dp = new int[n + 1];
        dp[n] = 1;

        for (int i = n - 1; i >= 0; i--) {

            if (s.charAt(i) == '0') {
                dp[i] = 0;
                continue;
            }

            dp[i] = dp[i + 1];

            if (i + 1 < n) {
                int num = (s.charAt(i) - '0') * 10 + (s.charAt(i + 1) - '0');

                if (num >= 10 && num <= 26) {
                    dp[i] += dp[i + 2];
                }
            }
        }

        return dp[0];
    }
}
```

---

# 5. Algorithm

1. Let `n = s.length()`.
2. Create a DP array of size `n + 1`.
3. Initialize `dp[n] = 1`.
4. Traverse from right to left.
5. If the current character is `'0'`, set `dp[i] = 0`.
6. Otherwise, set `dp[i] = dp[i + 1]`.
7. If the next two digits form a number between `10` and `26`, add `dp[i + 2]`.
8. Return `dp[0]`.

---

# 6. Pattern to Identify and Remember

### Pattern

**Dynamic Programming (String DP / Decision DP)**

### Recognition

Think of this pattern when:

* You need to count the number of valid ways.
* At each index, you have one or more valid choices.
* The result depends on future positions in the string.

Similar problems:

* Word Break
* Coin Change (count ways)
* Unique Paths
* Restore IP Addresses (decision/backtracking variant)

---

# 7. Complexity Analysis

### Time Complexity

```
O(n)
```

Each character is processed once.

### Space Complexity

```
O(n)
```

DP array of size `n + 1`.

> **Space Optimization:** This can be reduced to **O(1)** because each state depends only on `dp[i+1]` and `dp[i+2]`.

---

# 8. Interview Explanation

> "A recursive solution would branch into one-digit and two-digit decoding choices, but it repeatedly solves the same suffixes, leading to exponential complexity. To avoid this, I use Dynamic Programming where `dp[i]` stores the number of ways to decode the substring starting at index `i`. For each position, if the current digit is non-zero, I add the ways from the next index. If the current and next digits form a valid number between 10 and 26, I also add the ways from two indices ahead. Processing from right to left computes every state once, giving an O(n) time solution."



------------------------------------

# 198. House Robber

## 1. Problem Understanding

You are given an array `nums` where `nums[i]` is the amount of money in the `i-th` house.

**Constraint:** You **cannot rob two adjacent houses**, otherwise the alarm will be triggered.

Return the **maximum amount of money** you can rob.

### Example

```text
Input: nums = [2,7,9,3,1]

Output: 12

Rob house 1 (2)
Rob house 3 (9)
Rob house 5 (1)

Total = 12
```

### Key Observation

At every house, there are only **two choices**:

* **Rob it** → Skip the previous house.
* **Skip it** → Take the best value from the previous house.

This makes it a classic **Dynamic Programming** problem.

---

# 2. Brute Force Approach (Recursion)

## Intuition

For every house:

* Rob it → Move to `i + 2`
* Skip it → Move to `i + 1`

Return the maximum of both choices.

```text
rob(i)

          rob(0)
        /        \
    Rob          Skip
   rob(2)       rob(1)
```

### Why it works

It explores every valid combination.

### Problem

Many subproblems are solved repeatedly.

### Complexity

**Time:** O(2ⁿ)

**Space:** O(n) recursion stack

---

# 3. Most Efficient Approach (Dynamic Programming - Space Optimized)

## Intuition

Let

```text
dp[i] = Maximum money till house i
```

For every house:

### Option 1

Don't rob current house.

```text
dp[i-1]
```

### Option 2

Rob current house.

```text
nums[i] + dp[i-2]
```

Transition:

```text
dp[i] = max(dp[i-1], nums[i] + dp[i-2])
```

Since only the previous two states are required, we optimize to **O(1) space**.

---

## Example

```text
nums = [2,7,9,3,1]

prev2 = 2
prev1 = 7

House 2
max(7,2+9)=11

House 3
max(11,7+3)=11

House 4
max(11,11+1)=12
```

Answer = **12**

---

# 4. Java Solution

```java
class Solution {
    public int rob(int[] nums) {

        int n = nums.length;

        if (n == 1)
            return nums[0];

        int prev2 = nums[0];
        int prev1 = Math.max(nums[0], nums[1]);

        for (int i = 2; i < n; i++) {
            int current = Math.max(prev1, nums[i] + prev2);
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}
```

---

# 5. Algorithm

1. If only one house exists, return its value.
2. Initialize:

   * `prev2 = nums[0]`
   * `prev1 = max(nums[0], nums[1])`
3. Traverse from house `2` to `n-1`.
4. Compute:

   * Skip current → `prev1`
   * Rob current → `nums[i] + prev2`
5. Store the maximum.
6. Update previous states.
7. Return `prev1`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming – Pick / Not Pick**

### Recognition

Whenever you see:

* Maximize profit/value
* Adjacent elements cannot both be chosen
* At each position, choose between taking or skipping

Think:

```text
DP = max(Take, Not Take)
```

### Similar Problems

* House Robber II
* Delete and Earn
* Maximum Sum of Non-Adjacent Elements
* Paint House

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n)
```

One pass through the array.

### Space Complexity

```text
O(1)
```

Only three variables are used.

---

# 8. Interview Explanation

> "A recursive solution tries robbing or skipping every house, leading to exponential time due to overlapping subproblems. Since each decision depends only on the best answers for the previous one or two houses, I use Dynamic Programming. The recurrence is `dp[i] = max(dp[i-1], nums[i] + dp[i-2])`. Because only the last two DP values are needed, I optimize the space to O(1), resulting in an O(n) time and O(1) space solution."

---

# 213. House Robber II

## 1. Problem Understanding

This problem is the same as House Robber **except**:

The houses are arranged in a **circle**.

```text
1 - 2 - 3 - 4 - 5
|               |
---------------
```

This means:

* First and last houses are adjacent.
* You cannot rob both.

Return the maximum money that can be robbed.

### Example

```text
Input:
[2,3,2]

Output:
3
```

Because you cannot rob both first and last houses.

---

# 2. Brute Force Approach

## Intuition

Try every valid combination while ensuring:

* No adjacent houses.
* First and last are not both selected.

### Why it works

It checks every possible subset.

### Complexity

**Time:** O(2ⁿ)

**Space:** O(n)

Too slow.

---

# 3. Most Efficient Approach

## Key Observation

Since the first and last houses cannot both be robbed, every valid solution falls into one of two cases:

### Case 1

Rob from

```text
0 ... n-2
```

Exclude the last house.

### Case 2

Rob from

```text
1 ... n-1
```

Exclude the first house.

Now each case becomes the original **House Robber** problem.

Final answer:

```text
max(
HouseRobber(0,n-2),
HouseRobber(1,n-1)
)
```

---

## Example

```text
nums = [2,3,2]

Case 1

[2,3]

Answer = 3

Case 2

[3,2]

Answer = 3

Final = 3
```

---

# 4. Java Solution

```java
class Solution {

    public int rob(int[] nums) {

        int n = nums.length;

        if (n == 1)
            return nums[0];

        return Math.max(
                robRange(nums, 0, n - 2),
                robRange(nums, 1, n - 1));
    }

    private int robRange(int[] nums, int start, int end) {

        int prev2 = 0;
        int prev1 = 0;

        for (int i = start; i <= end; i++) {
            int current = Math.max(prev1, nums[i] + prev2);
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}
```

---

# 5. Algorithm

1. If only one house exists, return its value.
2. Compute the maximum money excluding the last house.
3. Compute the maximum money excluding the first house.
4. For each range, use the standard House Robber DP:

   * Current = `max(previousBest, currentValue + bestTwoBack)`
5. Return the maximum of the two results.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming + Circular Array**

### Recognition

Whenever:

* Array is circular.
* First and last elements conflict.
* Original problem works on a linear array.

Think:

```text
Break Circle Into Two Linear Problems
```

Usually solve:

```text
Exclude First

OR

Exclude Last
```

### Similar Problems

* House Robber I
* Pizza With 3n Slices
* Circular Maximum Subarray variants
* Circular scheduling problems

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n)
```

Two linear DP passes.

### Space Complexity

```text
O(1)
```

Constant extra space.

---

# 8. Interview Explanation

> "The only additional constraint compared to House Robber I is that the first and last houses are adjacent. Therefore, any valid solution must exclude either the first house or the last house. I solve the original House Robber problem twice: once for the range `[0, n-2]` and once for `[1, n-1]`, then return the larger result. Each pass uses the optimized DP recurrence `max(skip, take)` with only two variables, giving an overall time complexity of O(n) and space complexity of O(1)."



# 403. Frog Jump (Hard)

## 1. Problem Understanding

A frog is crossing a river by jumping on stones.

* The stones are given in **sorted order**.
* The frog starts on the first stone.
* The first jump **must be 1**.
* If the previous jump was `k`, the next jump can be:

  * `k - 1`
  * `k`
  * `k + 1`
* The frog can only jump forward and must land on existing stones.

Return **true** if the frog can reach the last stone; otherwise return **false**.

### Example

```text
Input:
[0,1,3,5,6,8,12,17]

Output:
true
```

### Key Observation

The state depends on **both**:

* Current stone.
* Previous jump length.

This is a **2D Dynamic Programming / Memoization** problem.

---

# 2. Brute Force Approach

## Intuition

At every stone, try:

* Jump `k-1`
* Jump `k`
* Jump `k+1`

Recursively continue until reaching the last stone.

### Why it works

Explores every possible valid jump sequence.

### Problem

The same `(stone, jump)` state is visited many times.

### Complexity

**Time:** Exponential

**Space:** O(n)

---

# 3. Most Efficient Approach (DFS + Memoization)

## Intuition

Memoize each state:

```text
(currentStoneIndex, previousJump)
```

If we've already computed whether this state can reach the end, reuse the result.

Use a `HashMap` to quickly find the index of the next stone.

### State

```text
dfs(index, lastJump)
```

For each possible next jump:

```text
lastJump-1
lastJump
lastJump+1
```

If a corresponding stone exists, recursively continue.

---

# 4. Java Solution

```java
class Solution {

    private Map<Integer, Integer> stoneIndex = new HashMap<>();
    private Map<String, Boolean> memo = new HashMap<>();

    public boolean canCross(int[] stones) {

        for (int i = 0; i < stones.length; i++) {
            stoneIndex.put(stones[i], i);
        }

        return dfs(stones, 0, 0);
    }

    private boolean dfs(int[] stones, int index, int jump) {

        if (index == stones.length - 1)
            return true;

        String key = index + "," + jump;

        if (memo.containsKey(key))
            return memo.get(key);

        for (int nextJump = jump - 1; nextJump <= jump + 1; nextJump++) {

            if (nextJump <= 0)
                continue;

            int nextStone = stones[index] + nextJump;

            if (stoneIndex.containsKey(nextStone)) {

                if (dfs(stones, stoneIndex.get(nextStone), nextJump)) {
                    memo.put(key, true);
                    return true;
                }
            }
        }

        memo.put(key, false);
        return false;
    }
}
```

---

# 5. Algorithm

1. Store each stone's position in a `HashMap`.
2. Start DFS from the first stone with jump length `0`.
3. Try jumps of `k-1`, `k`, and `k+1`.
4. Ignore jumps less than or equal to `0`.
5. If the target stone exists, recursively continue.
6. Memoize each `(index, jump)` state.
7. Return whether the last stone can be reached.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming on States (DFS + Memoization)**

### Recognition

Use this pattern when:

* Future decisions depend on multiple variables.
* States can be revisited.
* You need to determine reachability.

Similar problems:

* Word Break
* Knight Probability
* Cherry Pickup
* Jump Game variants

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n²)
```

At most `n × n` unique `(stone, jump)` states.

### Space Complexity

```text
O(n²)
```

For memoization and recursion stack.

---

# 8. Interview Explanation

> "A naive recursive solution revisits the same `(stone, jump)` combinations repeatedly, resulting in exponential time. I model the problem as a state defined by the current stone and the previous jump length. Using DFS with memoization and a `HashMap` for constant-time stone lookups, each state is computed only once, reducing the complexity to O(n²)."

---

# 509. Fibonacci Number

## 1. Problem Understanding

Given an integer `n`, return the `n`th Fibonacci number.

The Fibonacci sequence is:

```text
F(0) = 0
F(1) = 1

F(n) = F(n-1) + F(n-2)
```

### Example

```text
Input:
4

Output:
3

Sequence:
0 1 1 2 3
```

---

# 2. Brute Force Approach

## Intuition

Use the recursive definition directly.

```text
fib(5)

fib(4)+fib(3)

fib(4)

fib(3)+fib(2)
```

Many values are recomputed.

### Complexity

**Time:** O(2ⁿ)

**Space:** O(n)

---

# 3. Most Efficient Approach (Space-Optimized DP)

## Intuition

Each Fibonacci number depends only on the previous two numbers.

Instead of storing the whole array:

```text
prev2
prev1
```

Update them iteratively.

---

# 4. Java Solution

```java
class Solution {

    public int fib(int n) {

        if (n <= 1)
            return n;

        int prev2 = 0;
        int prev1 = 1;

        for (int i = 2; i <= n; i++) {

            int current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}
```

---

# 5. Algorithm

1. If `n <= 1`, return `n`.
2. Initialize:

   * `prev2 = 0`
   * `prev1 = 1`
3. Iterate from `2` to `n`.
4. Compute `current = prev1 + prev2`.
5. Update the previous values.
6. Return `prev1`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming (Linear DP / Fibonacci Pattern)**

### Recognition

Use when:

* Current state depends only on the previous two states.
* A recurrence relation is provided.

Similar problems:

* Climbing Stairs
* House Robber
* Min Cost Climbing Stairs
* Tribonacci Number

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(1)
```

---

# 8. Interview Explanation

> "The recursive definition has overlapping subproblems, leading to exponential time. Since each Fibonacci number depends only on the previous two values, I compute them iteratively using two variables, achieving O(n) time and O(1) space."

---

# Count Ways to Cover a Distance

## 1. Problem Understanding

Given a distance `n`, count the number of ways to cover it if you can move:

* 1 step
* 2 steps
* 3 steps

Return the total number of distinct ways.

### Example

```text
Input:
4

Output:
7

Ways:
1+1+1+1
1+1+2
1+2+1
2+1+1
2+2
1+3
3+1
```

### Key Observation

To reach distance `n`, the last move could have been:

* 1 step from `n-1`
* 2 steps from `n-2`
* 3 steps from `n-3`

Therefore,

```text
dp[n] = dp[n-1] + dp[n-2] + dp[n-3]
```

---

# 2. Brute Force Approach

## Intuition

Recursively try taking:

* 1 step
* 2 steps
* 3 steps

until reaching distance `0`.

### Complexity

**Time:** O(3ⁿ)

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Build the solution from smaller distances.

Base cases:

```text
dp[0] = 1
dp[1] = 1
dp[2] = 2
```

Transition:

```text
dp[i] = dp[i-1] + dp[i-2] + dp[i-3]
```

---

# 4. Java Solution

```java
class Solution {

    public int countWays(int n) {

        if (n == 0)
            return 1;
        if (n == 1)
            return 1;
        if (n == 2)
            return 2;

        int first = 1;   // dp[0]
        int second = 1;  // dp[1]
        int third = 2;   // dp[2]

        for (int i = 3; i <= n; i++) {
            int current = first + second + third;
            first = second;
            second = third;
            third = current;
        }

        return third;
    }
}
```

---

# 5. Algorithm

1. Handle base cases for `n = 0`, `1`, and `2`.
2. Store the previous three DP values.
3. Iterate from `3` to `n`.
4. Compute:

   * `current = first + second + third`
5. Shift the three variables.
6. Return the last computed value.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming (Generalized Fibonacci / Tribonacci Pattern)**

### Recognition

Think of this pattern when:

* Counting the number of ways.
* Multiple jump sizes are allowed.
* The current state depends on a fixed number of previous states.

Similar problems:

* Climbing Stairs
* Tribonacci Number
* Dice Throw (fixed faces)
* Staircase problems with variable jumps

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(1)
```

---

# 8. Interview Explanation

> "The recursive solution branches into three choices at every step, causing exponential time due to repeated calculations. I use Dynamic Programming with the recurrence `dp[i] = dp[i-1] + dp[i-2] + dp[i-3]`. Since only the last three states are required, I optimize the space to O(1) by maintaining three variables while iterating through the distances."


# Dice Throw Problem (Count Ways to Reach Sum)

> **Problem:** Given `n` dice, each having `m` faces numbered `1` to `m`, count the number of ways to obtain a target sum `X`.

---

# 1. Problem Understanding

You are given:

* `n` dice
* `m` faces per die
* Target sum `X`

Find the **number of possible ways** to achieve the sum `X`.

### Example

```text
Input:
n = 2
m = 6
X = 7

Output:
6
```

Ways:

```text
1+6
2+5
3+4
4+3
5+2
6+1
```

### Key Observation

For every die, we can choose any face value from `1` to `m`.

This is a **DP on multiple choices** problem.

---

# 2. Brute Force Approach

## Intuition

For every die:

* Try every face value.
* Reduce the remaining sum.
* Continue recursively.

```text
Dice1

1
2
3
...
m
```

### Why it works

Explores every possible dice combination.

### Problem

Many states `(diceRemaining, sumRemaining)` are recalculated.

### Complexity

**Time:** O(mⁿ)

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i][j]
```

represent the number of ways to obtain sum `j` using `i` dice.

Transition:

```text
dp[i][j] += dp[i-1][j-face]
```

for every valid face value.

---

# 4. Java Solution

```java
class Solution {

    public long countWays(int n, int m, int target) {

        long[][] dp = new long[n + 1][target + 1];

        dp[0][0] = 1;

        for (int dice = 1; dice <= n; dice++) {

            for (int sum = 1; sum <= target; sum++) {

                for (int face = 1; face <= m; face++) {

                    if (sum >= face)
                        dp[dice][sum] += dp[dice - 1][sum - face];
                }
            }
        }

        return dp[n][target];
    }
}
```

---

# 5. Algorithm

1. Create DP table `dp[n+1][target+1]`.
2. Set `dp[0][0] = 1`.
3. For each dice:

   * For each target sum:

     * Try every face value.
4. Add valid previous states.
5. Return `dp[n][target]`.

---

# 6. Pattern to Identify and Remember

### Pattern

**Dynamic Programming (Count Ways)**

### Recognition

Whenever:

* Count total ways.
* Multiple choices at each step.
* Previous state contributes to the current state.

Think:

```text
DP = Sum of all possible previous states
```

Similar problems:

* Coin Change II
* Perfect Sum
* Target Sum
* Combination Sum IV

---

# 7. Complexity Analysis

**Time Complexity:** O(n × target × m)

**Space Complexity:** O(n × target)

---

# 8. Interview Explanation

> "A recursive solution tries every face value for each die, leading to exponential complexity. Since the number of ways depends only on the previous dice count and the remaining sum, I use Dynamic Programming where `dp[i][j]` stores the number of ways to obtain sum `j` using `i` dice. This computes each state once, resulting in O(n × target × m) time."

---

# Maximum Product Cutting

> **Problem:** Given a rope of length `n`, cut it into at least **two pieces** such that the product of the lengths is maximized.

---

# 1. Problem Understanding

You must cut the rope into at least **two parts**.

Return the **maximum product** obtainable.

### Example

```text
Input:
8

Output:
18

Explanation:
3 × 3 × 2 = 18
```

### Key Observation

At every cut, decide:

* Stop cutting.
* Continue cutting the remaining rope.

---

# 2. Brute Force Approach

## Intuition

Try every possible first cut.

```text
n

1 + (n-1)

2 + (n-2)

...

n-1 + 1
```

Recursively solve the remaining rope.

### Complexity

**Time:** Exponential

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i]
```

represent the maximum product obtainable from a rope of length `i`.

For every cut position:

```text
left = cut

right = i-cut
```

Compute

```text
max(
left * right,
left * dp[right]
)
```

Take the maximum over all cuts.

---

# 4. Java Solution

```java
class Solution {

    public int maxProduct(int n) {

        int[] dp = new int[n + 1];

        dp[1] = 1;

        for (int len = 2; len <= n; len++) {

            for (int cut = 1; cut < len; cut++) {

                dp[len] = Math.max(
                        dp[len],
                        Math.max(
                                cut * (len - cut),
                                cut * dp[len - cut]
                        )
                );
            }
        }

        return dp[n];
    }
}
```

---

# 5. Algorithm

1. Create DP array.
2. Iterate over all rope lengths.
3. Try every possible first cut.
4. Compute:

   * Product without further cutting.
   * Product with further cutting.
5. Store the maximum.
6. Return `dp[n]`.

---

# 6. Pattern to Identify and Remember

### Pattern

**Dynamic Programming (Partition DP)**

### Recognition

Whenever:

* Partition an object.
* Maximize/minimize a value.
* Try every split.

Think:

```text
Try Every Partition
```

Similar problems:

* Matrix Chain Multiplication
* Burst Balloons
* Integer Break
* Rod Cutting

---

# 7. Complexity Analysis

**Time Complexity:** O(n²)

**Space Complexity:** O(n)

---

# 8. Interview Explanation

> "A brute-force solution explores every possible cutting sequence, resulting in exponential time. I use Dynamic Programming where `dp[i]` stores the maximum product for a rope of length `i`. For each possible first cut, I compare stopping the cut versus recursively cutting the remaining segment. This bottom-up approach computes every subproblem once, giving O(n²) time and O(n) space."

---

# Memoization in Dynamic Programming

## 1. Problem Understanding

**Memoization** is a **top-down Dynamic Programming technique** where recursive solutions store the results of previously solved subproblems to avoid repeated computation.

Instead of solving the same state multiple times, we compute it once and reuse the stored answer.

### Example (Fibonacci)

Without memoization:

```text
fib(5)
├── fib(4)
│   ├── fib(3)
│   └── fib(2)
└── fib(3)
```

Notice that `fib(3)` is computed more than once.

With memoization, `fib(3)` is computed once and reused thereafter.

---

# 2. Brute Force Approach

## Intuition

Use plain recursion.

```text
fib(n)

=

fib(n-1)

+

fib(n-2)
```

### Problem

The same subproblems are recomputed many times.

### Complexity

**Time:** O(2ⁿ)

**Space:** O(n)

---

# 3. Most Efficient Approach (Memoization)

## Intuition

Maintain a DP array (or map) initialized with a sentinel value (e.g., `-1`).

Before solving a state:

* If already computed, return the stored value.
* Otherwise, compute it, store it, and return it.

---

# 4. Java Solution (Fibonacci Example)

```java
class Solution {

    public int fib(int n) {

        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);

        return solve(n, dp);
    }

    private int solve(int n, int[] dp) {

        if (n <= 1)
            return n;

        if (dp[n] != -1)
            return dp[n];

        dp[n] = solve(n - 1, dp) + solve(n - 2, dp);

        return dp[n];
    }
}
```

---

# 5. Algorithm

1. Create a memoization array initialized to `-1`.
2. Start recursion.
3. Check whether the current state is already computed.
4. If yes, return it immediately.
5. Otherwise, solve recursively.
6. Store the answer.
7. Return the stored value.

---

# 6. Pattern to Identify and Remember

### Pattern

**Dynamic Programming – Memoization (Top-Down DP)**

### Recognition

Use memoization when:

* The recursive solution has **overlapping subproblems**.
* The problem has **optimal substructure**.
* The recursive state can be uniquely identified (e.g., by an index, remaining sum, or current position).

Common applications:

* Fibonacci
* Climbing Stairs
* House Robber
* Coin Change
* Longest Common Subsequence
* Decode Ways

---

# 7. Complexity Analysis

For the Fibonacci example:

**Time Complexity:** O(n)

Each state is computed once.

**Space Complexity:** O(n)

* O(n) for the memoization array.
* O(n) recursion stack.

---

# 8. Interview Explanation

> "Memoization is the top-down form of Dynamic Programming. I begin with a recursive solution, identify the state that uniquely defines each subproblem, and cache the computed result. Before solving a state, I check whether it has already been computed. This eliminates repeated work caused by overlapping subproblems, often reducing exponential recursive solutions to polynomial or linear time while keeping the recursive structure easy to understand."


# Dice Throw Problem (Count Ways to Reach Sum)

> **Problem:** Given `n` dice, each having `m` faces numbered `1` to `m`, count the number of ways to obtain a target sum `X`.

---

# 1. Problem Understanding

You are given:

* `n` dice
* `m` faces per die
* Target sum `X`

Find the **number of possible ways** to achieve the sum `X`.

### Example

```text
Input:
n = 2
m = 6
X = 7

Output:
6
```

Ways:

```text
1+6
2+5
3+4
4+3
5+2
6+1
```

### Key Observation

For every die, we can choose any face value from `1` to `m`.

This is a **DP on multiple choices** problem.

---

# 2. Brute Force Approach

## Intuition

For every die:

* Try every face value.
* Reduce the remaining sum.
* Continue recursively.

```text
Dice1

1
2
3
...
m
```

### Why it works

Explores every possible dice combination.

### Problem

Many states `(diceRemaining, sumRemaining)` are recalculated.

### Complexity

**Time:** O(mⁿ)

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i][j]
```

represent the number of ways to obtain sum `j` using `i` dice.

Transition:

```text
dp[i][j] += dp[i-1][j-face]
```

for every valid face value.

---

# 4. Java Solution

```java
class Solution {

    public long countWays(int n, int m, int target) {

        long[][] dp = new long[n + 1][target + 1];

        dp[0][0] = 1;

        for (int dice = 1; dice <= n; dice++) {

            for (int sum = 1; sum <= target; sum++) {

                for (int face = 1; face <= m; face++) {

                    if (sum >= face)
                        dp[dice][sum] += dp[dice - 1][sum - face];
                }
            }
        }

        return dp[n][target];
    }
}
```

---

# 5. Algorithm

1. Create DP table `dp[n+1][target+1]`.
2. Set `dp[0][0] = 1`.
3. For each dice:

   * For each target sum:

     * Try every face value.
4. Add valid previous states.
5. Return `dp[n][target]`.

---

# 6. Pattern to Identify and Remember

### Pattern

**Dynamic Programming (Count Ways)**

### Recognition

Whenever:

* Count total ways.
* Multiple choices at each step.
* Previous state contributes to the current state.

Think:

```text
DP = Sum of all possible previous states
```

Similar problems:

* Coin Change II
* Perfect Sum
* Target Sum
* Combination Sum IV

---

# 7. Complexity Analysis

**Time Complexity:** O(n × target × m)

**Space Complexity:** O(n × target)

---

# 8. Interview Explanation

> "A recursive solution tries every face value for each die, leading to exponential complexity. Since the number of ways depends only on the previous dice count and the remaining sum, I use Dynamic Programming where `dp[i][j]` stores the number of ways to obtain sum `j` using `i` dice. This computes each state once, resulting in O(n × target × m) time."

---

# Maximum Product Cutting

> **Problem:** Given a rope of length `n`, cut it into at least **two pieces** such that the product of the lengths is maximized.

---

# 1. Problem Understanding

You must cut the rope into at least **two parts**.

Return the **maximum product** obtainable.

### Example

```text
Input:
8

Output:
18

Explanation:
3 × 3 × 2 = 18
```

### Key Observation

At every cut, decide:

* Stop cutting.
* Continue cutting the remaining rope.

---

# 2. Brute Force Approach

## Intuition

Try every possible first cut.

```text
n

1 + (n-1)

2 + (n-2)

...

n-1 + 1
```

Recursively solve the remaining rope.

### Complexity

**Time:** Exponential

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i]
```

represent the maximum product obtainable from a rope of length `i`.

For every cut position:

```text
left = cut

right = i-cut
```

Compute

```text
max(
left * right,
left * dp[right]
)
```

Take the maximum over all cuts.

---

# 4. Java Solution

```java
class Solution {

    public int maxProduct(int n) {

        int[] dp = new int[n + 1];

        dp[1] = 1;

        for (int len = 2; len <= n; len++) {

            for (int cut = 1; cut < len; cut++) {

                dp[len] = Math.max(
                        dp[len],
                        Math.max(
                                cut * (len - cut),
                                cut * dp[len - cut]
                        )
                );
            }
        }

        return dp[n];
    }
}
```

---

# 5. Algorithm

1. Create DP array.
2. Iterate over all rope lengths.
3. Try every possible first cut.
4. Compute:

   * Product without further cutting.
   * Product with further cutting.
5. Store the maximum.
6. Return `dp[n]`.

---

# 6. Pattern to Identify and Remember

### Pattern

**Dynamic Programming (Partition DP)**

### Recognition

Whenever:

* Partition an object.
* Maximize/minimize a value.
* Try every split.

Think:

```text
Try Every Partition
```

Similar problems:

* Matrix Chain Multiplication
* Burst Balloons
* Integer Break
* Rod Cutting

---

# 7. Complexity Analysis

**Time Complexity:** O(n²)

**Space Complexity:** O(n)

---

# 8. Interview Explanation

> "A brute-force solution explores every possible cutting sequence, resulting in exponential time. I use Dynamic Programming where `dp[i]` stores the maximum product for a rope of length `i`. For each possible first cut, I compare stopping the cut versus recursively cutting the remaining segment. This bottom-up approach computes every subproblem once, giving O(n²) time and O(n) space."

---


# 740. Delete and Earn

## 1. Problem Understanding

You are given an integer array `nums`.

When you pick a number `x`:

* You earn `x` points for every occurrence of `x`.
* All occurrences of `x-1` and `x+1` become unavailable.

Return the **maximum points** you can earn.

### Example

```text
Input:
nums = [3,4,2]

Output:
6

Take 2 → earn 2
Take 4 → earn 4

Total = 6
```

### Key Observation

Instead of thinking about individual elements, think about **values**.

If you take value `x`, you cannot take values `x-1` or `x+1`.

This becomes exactly the **House Robber** problem.

---

# 2. Brute Force Approach

## Intuition

For every distinct value:

* Pick it.
* Remove adjacent values (`x-1` and `x+1`).
* Recursively solve the remaining values.

### Why it works

It explores every valid combination.

### Problem

Many states are recomputed.

### Complexity

**Time:** Exponential

**Space:** O(n)

---

# 3. Most Efficient Approach (Transform to House Robber)

## Intuition

### Step 1

Calculate the total points contributed by each value.

Example:

```text
nums = [2,2,3,3,3,4]

points[2] = 4
points[3] = 9
points[4] = 4
```

Now the array becomes

```text
Value : 2 3 4

Points: 4 9 4
```

Notice:

Choosing value `3` prevents choosing `2` and `4`.

Exactly the same rule as House Robber:

* Rob current house
* Skip adjacent house

Transition:

```text
dp[i] = max(
dp[i-1],
points[i] + dp[i-2]
)
```

Space can be optimized to O(1).

---

# 4. Java Solution

```java
class Solution {

    public int deleteAndEarn(int[] nums) {

        int max = 0;

        for (int num : nums)
            max = Math.max(max, num);

        int[] points = new int[max + 1];

        for (int num : nums)
            points[num] += num;

        int prev2 = 0;
        int prev1 = 0;

        for (int value : points) {

            int current = Math.max(prev1, prev2 + value);

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}
```

---

# 5. Algorithm

1. Find the maximum value in the array.
2. Create a `points` array.
3. Store the total points for each value.
4. Apply the House Robber recurrence:

   * Take current value.
   * Skip current value.
5. Return the maximum points.

---

# 6. Pattern to Identify and Remember

### Pattern

**Dynamic Programming → House Robber Transformation**

### Recognition

Whenever:

* Choosing one value forbids choosing adjacent values.
* Values can be grouped.
* Maximize total score.

Think:

```text
Group Values

↓

House Robber
```

Similar Problems:

* House Robber
* Maximum Sum of Non-Adjacent Elements
* Integer Weight Selection

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n + maxValue)
```

* O(n) to build the points array.
* O(maxValue) for the DP.

### Space Complexity

```text
O(maxValue)
```

---

# 8. Interview Explanation

> "Instead of treating each occurrence independently, I first aggregate all occurrences of the same value into a single total score. After this transformation, selecting value `x` prevents selecting `x-1` and `x+1`, which matches the House Robber problem exactly. I then apply the optimized House Robber DP recurrence `max(skip, take)` using two variables, achieving O(n + maxValue) time."

---

# 746. Min Cost Climbing Stairs

## 1. Problem Understanding

You are given an array `cost`.

* `cost[i]` is the cost to step on stair `i`.
* You may climb either **1** or **2** steps.
* You may start from stair **0** or **1**.

Return the **minimum cost** to reach the top.

### Example

```text
Input:
cost = [10,15,20]

Output:
15
```

Explanation:

```text
Start at stair 1

Pay 15

Jump two steps

Reach top
```

---

# 2. Brute Force Approach

## Intuition

From every stair:

* Jump one step.
* Jump two steps.

Return the minimum total cost.

### Why it works

Explores every possible path.

### Problem

Overlapping subproblems lead to repeated calculations.

### Complexity

**Time:** O(2ⁿ)

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let:

```text
dp[i]
```

be the minimum cost required to reach stair `i`.

Transition:

```text
dp[i] = cost[i] + min(dp[i-1], dp[i-2])
```

Since only the previous two states are needed, optimize the space to O(1).

### Example

```text
cost = [10,15,20]

prev2 = 10
prev1 = 15

current = 20 + min(10,15)

30

Answer

min(15,30)

15
```

---

# 4. Java Solution

```java
class Solution {

    public int minCostClimbingStairs(int[] cost) {

        int n = cost.length;

        int prev2 = cost[0];
        int prev1 = cost[1];

        for (int i = 2; i < n; i++) {

            int current = cost[i] + Math.min(prev1, prev2);

            prev2 = prev1;
            prev1 = current;
        }

        return Math.min(prev1, prev2);
    }
}
```

---

# 5. Algorithm

1. Initialize:

   * `prev2 = cost[0]`
   * `prev1 = cost[1]`
2. Traverse from stair `2` to `n-1`.
3. Compute:

   * `current = cost[i] + min(prev1, prev2)`
4. Update previous states.
5. Return `min(prev1, prev2)`.

---

# 6. Pattern to Identify and Remember

### Pattern

**Dynamic Programming (Min Cost / Fibonacci Pattern)**

### Recognition

Whenever:

* Minimize total cost.
* Fixed jumps (1 or 2).
* Current answer depends on the previous two states.

Think:

```text
Current Cost

+

Minimum of Previous Two
```

Similar Problems:

* Climbing Stairs
* Frog Jump (minimum energy)
* Minimum Path Sum
* House Robber (similar recurrence with `max` instead of `min`)

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n)
```

One traversal.

### Space Complexity

```text
O(1)
```

Only three variables are used.

---

# 8. Interview Explanation

> "A recursive solution explores both one-step and two-step moves, causing overlapping subproblems. I use Dynamic Programming where each state represents the minimum cost to reach that stair. Since each state depends only on the previous two, I optimize the space to O(1) by storing only the last two computed values. The final answer is the minimum cost of reaching either of the last two stairs before stepping to the top."



----------------------------------------------------------------------------------------------
**Pattern 31: Kadane's Algorithm for Max/Min Subarray**
----------------------------------------------------------------------------------------------
# 53. Maximum Subarray (Kadane's Algorithm)

## 1. Problem Understanding

Given an integer array `nums`, find the **contiguous subarray** that has the **largest sum**, and return that sum.

A subarray must contain **at least one element**.

### Example

```text
Input:
nums = [-2,1,-3,4,-1,2,1,-5,4]

Output:
6

Subarray:
[4,-1,2,1]
```

### Key Observation

At every element, we have only two choices:

* **Start a new subarray** from the current element.
* **Extend the previous subarray**.

This leads to **Kadane's Algorithm**, one of the most important DP optimizations.

---

# 2. Brute Force Approach

## Intuition

Generate every possible subarray.

For each subarray:

* Calculate its sum.
* Update the maximum.

### Why it works

It checks every contiguous subarray.

### Complexity

If sums are computed directly:

**Time:** O(n³)

Using prefix sums:

**Time:** O(n²)

**Space:** O(1)

Still too slow.

---

# 3. Most Efficient Approach (Kadane's Algorithm)

## Intuition

Let

```text
currentSum
```

be the maximum subarray sum ending at the current index.

At every element:

### Option 1

Start a new subarray.

```text
nums[i]
```

### Option 2

Extend the previous subarray.

```text
currentSum + nums[i]
```

Transition:

```text
currentSum = max(nums[i], currentSum + nums[i])
```

Update the global maximum after every iteration.

---

## Example

```text
nums = [-2,1,-3,4,-1,2,1,-5,4]

current = -2
max = -2

1

max(1,-1)=1

max=1

4

max(4,2)=4

max=4

2

current=6

max=6
```

Answer = **6**

---

# 4. Java Solution

```java
class Solution {

    public int maxSubArray(int[] nums) {

        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {

            currentSum = Math.max(nums[i], currentSum + nums[i]);

            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
}
```

---

# 5. Algorithm

1. Initialize:

   * `currentSum = nums[0]`
   * `maxSum = nums[0]`
2. Traverse the array from index `1`.
3. For each element:

   * Decide whether to start a new subarray or extend the previous one.
4. Update the overall maximum.
5. Return `maxSum`.

---

# 6. Pattern to Identify and Remember

### Pattern

**Kadane's Algorithm (Dynamic Programming on Arrays)**

### Recognition

Whenever you see:

* Maximum contiguous subarray.
* Continuous segment.
* Maximize/minimize running sum.

Think:

```text
Extend

OR

Restart
```

Similar Problems:

* Maximum Circular Subarray
* Maximum Sum Rectangle
* Best Time to Buy and Sell Stock
* Maximum Difference problems

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n)
```

Single traversal.

### Space Complexity

```text
O(1)
```

Only two variables.

---

# 8. Interview Explanation

> "A brute-force approach checks every possible subarray, resulting in O(n²) or O(n³) time. Kadane's Algorithm improves this by maintaining the maximum subarray ending at the current position. At each element, I decide whether to extend the existing subarray or start a new one. This processes each element once, giving O(n) time and O(1) space."

---

# 152. Maximum Product Subarray

## 1. Problem Understanding

Given an integer array `nums`, find the **contiguous subarray** that has the **largest product**.

### Example

```text
Input:
nums = [2,3,-2,4]

Output:
6

Subarray:
[2,3]
```

### Why is this harder than Maximum Sum?

Because multiplying by a **negative number**:

* A large positive product can become negative.
* A large negative product can become positive.

Therefore, we must track **both** the maximum and minimum products.

---

# 2. Brute Force Approach

## Intuition

Generate every contiguous subarray.

Calculate its product.

Keep the maximum.

### Complexity

**Time:** O(n²)

**Space:** O(1)

Too slow.

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Maintain two values for each index:

```text
maxProductEndingHere

minProductEndingHere
```

Why?

Example:

```text
[-2,3,-4]
```

At `-4`:

```text
Negative × Negative

↓

Positive
```

So the previous minimum may become the new maximum.

### Transition

If the current number is negative, swap the maximum and minimum products.

Then update:

```text
maxEnding = max(num, maxEnding * num)

minEnding = min(num, minEnding * num)
```

Keep track of the global maximum.

---

## Example

```text
nums = [2,3,-2,4]

max = 2
min = 2
ans = 2

3

max = 6

min = 3

ans = 6

-2

swap

max = -2

min = -12

ans = 6
```

Final answer = **6**

---

# 4. Java Solution

```java
class Solution {

    public int maxProduct(int[] nums) {

        int maxEnding = nums[0];
        int minEnding = nums[0];
        int answer = nums[0];

        for (int i = 1; i < nums.length; i++) {

            if (nums[i] < 0) {
                int temp = maxEnding;
                maxEnding = minEnding;
                minEnding = temp;
            }

            maxEnding = Math.max(nums[i], maxEnding * nums[i]);
            minEnding = Math.min(nums[i], minEnding * nums[i]);

            answer = Math.max(answer, maxEnding);
        }

        return answer;
    }
}
```

---

# 5. Algorithm

1. Initialize:

   * `maxEnding`
   * `minEnding`
   * `answer`
2. Traverse the array.
3. If the current number is negative, swap `maxEnding` and `minEnding`.
4. Update:

   * Maximum product ending at the current index.
   * Minimum product ending at the current index.
5. Update the global answer.
6. Return the answer.

---

# 6. Pattern to Identify and Remember

### Pattern

**Dynamic Programming (Maintain Max & Min States)**

### Recognition

Whenever:

* Products are involved.
* Negative numbers can flip the result.
* Current state depends on the sign of previous results.

Think:

```text
Positive

AND

Negative
```

Always maintain:

* Maximum ending here.
* Minimum ending here.

Similar Problems:

* Maximum Product Path
* Maximum Product of Three Numbers
* DP problems with sign changes

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n)
```

Single traversal.

### Space Complexity

```text
O(1)
```

Only three variables.

---

# 8. Interview Explanation

> "Unlike the maximum subarray sum problem, products are affected by negative numbers. A negative value can turn the smallest product into the largest, so I maintain both the maximum and minimum product ending at each position. Whenever I encounter a negative number, I swap these two values before updating them. This allows me to correctly handle sign changes while processing the array in O(n) time using O(1) extra space."


# Cutting a Rod (Rod Cutting Problem)

## 1. Problem Understanding

You are given:

* A rod of length `n`.
* An array `price[]`, where `price[i]` represents the price of a rod of length `i + 1`.

You can cut the rod into any number of pieces.

Return the **maximum obtainable value**.

### Example

```text
Input:

Length = 8

price = [1,5,8,9,10,17,17,20]

Output:

22
```

Explanation:

```text
Cut into:

2 + 6

Price = 5 + 17 = 22
```

which is better than selling the entire rod for `20`.

### Key Observation

For every rod length, try every possible **first cut**.

This is an **Unbounded Knapsack** problem because every rod length can be used multiple times.

---

# 2. Brute Force Approach

## Intuition

For every possible first cut:

```text
Length

↓

1 + (n-1)

2 + (n-2)

...

n
```

Recursively solve the remaining rod.

### Why it works

Explores every valid cutting combination.

### Problem

Many rod lengths are solved repeatedly.

### Complexity

**Time:** Exponential

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i]
```

be the maximum obtainable price for a rod of length `i`.

Transition:

For every possible first cut:

```text
dp[len] = max(
dp[len],
price[cut-1] + dp[len-cut]
)
```

---

## Example

```text
Length = 4

Cuts:

1 + 3

2 + 2

3 + 1

4
```

Take the maximum.

---

# 4. Java Solution

```java
class Solution {

    public int cutRod(int[] price, int n) {

        int[] dp = new int[n + 1];

        for (int len = 1; len <= n; len++) {

            for (int cut = 1; cut <= len; cut++) {

                dp[len] = Math.max(
                        dp[len],
                        price[cut - 1] + dp[len - cut]
                );
            }
        }

        return dp[n];
    }
}
```

---

# 5. Algorithm

1. Create DP array.
2. Iterate over every rod length.
3. Try every possible first cut.
4. Compute:

   * `price[firstCut] + bestRemainingRod`
5. Store the maximum.
6. Return `dp[n]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Unbounded Knapsack**

### Recognition

Whenever:

* Unlimited reuse of an item.
* Maximize profit/value.
* Partition into smaller pieces.

Think:

```text
Unlimited Choices

↓

Unbounded Knapsack
```

Similar Problems:

* Coin Change
* Integer Break
* Ribbon Cutting
* Maximum Product Cutting

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n²)
```

### Space Complexity

```text
O(n)
```

---

# 8. Interview Explanation

> "The recursive solution tries every possible first cut, causing repeated calculations. I use Dynamic Programming where `dp[i]` stores the maximum revenue for a rod of length `i`. For each length, I evaluate every possible first cut and combine its price with the optimal solution for the remaining rod. This computes each subproblem once, resulting in O(n²) time and O(n) space."

---

# 322. Coin Change

## 1. Problem Understanding

You are given:

* `coins[]` containing coin denominations.
* An integer `amount`.

Return the **minimum number of coins** needed to make the amount.

Return `-1` if it's impossible.

Each coin can be used **unlimited times**.

### Example

```text
Input:

coins = [1,2,5]

amount = 11

Output:

3
```

Explanation

```text
5 + 5 + 1
```

---

# 2. Brute Force Approach

## Intuition

At every step:

Try every coin.

```text
Amount

↓

Amount-1

Amount-2

Amount-5
```

Recursively find the minimum.

### Why it works

Explores every possible combination.

### Problem

Many remaining amounts are solved repeatedly.

### Complexity

**Time:** Exponential

**Space:** O(amount)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i]
```

be the minimum number of coins required to make amount `i`.

Initialize:

```text
dp[0] = 0

Others = Infinity
```

Transition:

For every coin:

```text
dp[i]

=

min(
dp[i],
dp[i-coin]+1
)
```

---

## Example

```text
coins = [1,2,5]

amount = 5

dp[0]=0

dp[1]=1

dp[2]=1

dp[3]=2

dp[4]=2

dp[5]=1
```

---

# 4. Java Solution

```java
class Solution {

    public int coinChange(int[] coins, int amount) {

        int[] dp = new int[amount + 1];

        Arrays.fill(dp, amount + 1);

        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {

            for (int coin : coins) {

                if (coin <= i) {

                    dp[i] = Math.min(
                            dp[i],
                            dp[i - coin] + 1
                    );
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }
}
```

---

# 5. Algorithm

1. Create a DP array of size `amount + 1`.
2. Initialize all values to a large number (`amount + 1`).
3. Set `dp[0] = 0`.
4. For each amount from `1` to `amount`:

   * Try every coin.
   * Update the minimum number of coins.
5. If `dp[amount]` is still unreachable, return `-1`.
6. Otherwise, return `dp[amount]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Unbounded Knapsack (Minimum Coins)**

### Recognition

Whenever:

* Unlimited use of items.
* Find the **minimum** number of items.
* Target amount or capacity must be achieved.

Think:

```text
Unlimited Coins

↓

Unbounded Knapsack

↓

Minimum DP
```

### Similar Problems

* Rod Cutting
* Perfect Squares
* Minimum Cost Tickets
* Coin Change II (count ways instead of minimum coins)

---

# 7. Complexity Analysis

### Time Complexity

```text
O(amount × numberOfCoins)
```

### Space Complexity

```text
O(amount)
```

---

# 8. Interview Explanation

> "A recursive solution tries every coin for every remaining amount, leading to exponential complexity because the same amounts are recomputed. I use bottom-up Dynamic Programming where `dp[i]` represents the minimum number of coins needed to make amount `i`. For each amount, I try all coin denominations and update the minimum using previously computed states. Since each amount is processed once for every coin, the solution runs in O(amount × numberOfCoins) time with O(amount) space."


# 377. Combination Sum IV

## 1. Problem Understanding

You are given:

* An array `nums` of **distinct positive integers**.
* A target integer `target`.

Return the **number of possible combinations** that add up to `target`.

**Important:** Different orders are counted as **different combinations**.

### Example

```text
Input:
nums = [1,2,3]

target = 4

Output:
7
```

Combinations:

```text
1+1+1+1

1+1+2

1+2+1

2+1+1

2+2

1+3

3+1
```

Notice:

```text
1+3

3+1
```

are counted separately.

### Key Observation

For every remaining target, we can choose **any number** from `nums`.

This is an **Unbounded Knapsack (Permutation DP)** problem.

---

# 2. Brute Force Approach

## Intuition

For every remaining target:

Try every number.

```text
Target

↓

Target-1

Target-2

Target-3
```

Continue recursively until:

* Target becomes `0` → one valid combination.
* Target becomes negative → invalid.

### Why it works

It explores every possible ordered combination.

### Problem

The same target values are solved repeatedly.

### Complexity

**Time:** Exponential

**Space:** O(target)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i]
```

represent the number of ordered combinations that sum to `i`.

Initialize:

```text
dp[0] = 1
```

Transition:

For every target value:

```text
dp[i] += dp[i-num]
```

for every valid number.

### Why amount loop comes first?

Since order matters, we compute all ways to reach each amount by considering every possible last number.

---

# 4. Java Solution

```java
class Solution {

    public int combinationSum4(int[] nums, int target) {

        int[] dp = new int[target + 1];

        dp[0] = 1;

        for (int i = 1; i <= target; i++) {

            for (int num : nums) {

                if (num <= i)
                    dp[i] += dp[i - num];
            }
        }

        return dp[target];
    }
}
```

---

# 5. Algorithm

1. Create DP array.
2. Set `dp[0] = 1`.
3. Iterate through every target value.
4. Try every number.
5. Add all possible previous states.
6. Return `dp[target]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Unbounded Knapsack (Permutation Counting)**

### Recognition

Whenever:

* Unlimited reuse of elements.
* Count the number of ways.
* **Order matters**.

Think:

```text
Target First

↓

Numbers Second
```

### Similar Problems

* Dice Throw
* Climbing Stairs
* Decode Ways
* Integer Compositions

---

# 7. Complexity Analysis

### Time Complexity

```text
O(target × nums.length)
```

### Space Complexity

```text
O(target)
```

---

# 8. Interview Explanation

> "A recursive solution tries every number for each remaining target, leading to repeated computations. I use Dynamic Programming where `dp[i]` stores the number of ordered combinations that form sum `i`. Since order matters, I iterate over target values first and then over the numbers. Each state accumulates the ways from previously computed states, resulting in O(target × n) time and O(target) space."

---

# 518. Coin Change II

## 1. Problem Understanding

You are given:

* `coins[]`
* An integer `amount`

Return the **number of combinations** to make the amount.

Each coin may be used **unlimited times**.

**Important:** Order does **not** matter.

### Example

```text
Input:

coins = [1,2,5]

amount = 5

Output:

4
```

Combinations:

```text
5

2+2+1

2+1+1+1

1+1+1+1+1
```

Notice:

```text
2+1+1+1

1+2+1+1
```

are considered **the same combination**.

### Key Observation

Unlike Combination Sum IV,

* Order does **not** matter.

So we process **coins first**, then amounts.

---

# 2. Brute Force Approach

## Intuition

For every coin:

* Take it.
* Skip it.

Recursively solve the remaining amount.

### Why it works

Explores every possible combination.

### Problem

Many states repeat.

### Complexity

**Time:** Exponential

**Space:** O(amount)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i]
```

represent the number of combinations to make amount `i`.

Initialize:

```text
dp[0] = 1
```

Transition:

For every coin:

```text
dp[amount] += dp[amount - coin]
```

### Why coin loop comes first?

Processing each coin only once ensures that different orders of the same set of coins are **not counted multiple times**.

---

## Example

```text
coins = [1,2]

amount = 4

After coin 1

1 way for every amount

After coin 2

New combinations are added

Final answer = 3
```

Combinations:

```text
1+1+1+1

2+1+1

2+2
```

---

# 4. Java Solution

```java
class Solution {

    public int change(int amount, int[] coins) {

        int[] dp = new int[amount + 1];

        dp[0] = 1;

        for (int coin : coins) {

            for (int i = coin; i <= amount; i++) {

                dp[i] += dp[i - coin];
            }
        }

        return dp[amount];
    }
}
```

---

# 5. Algorithm

1. Create DP array.
2. Set `dp[0] = 1`.
3. Iterate through every coin.
4. Update all reachable amounts.
5. Return `dp[amount]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Unbounded Knapsack (Combination Counting)**

### Recognition

Whenever:

* Unlimited use of items.
* Count the number of ways.
* **Order does NOT matter**.

Think:

```text
Coins First

↓

Amounts Second
```

### Important Difference

| Problem            | Outer Loop | Order Matters |
| ------------------ | ---------- | ------------- |
| Coin Change II     | Coins      | ❌ No          |
| Combination Sum IV | Amount     | ✅ Yes         |

### Similar Problems

* Rod Cutting
* Perfect Sum
* Dice Throw (with different constraints)
* Coin Change (counting versions)

---

# 7. Complexity Analysis

### Time Complexity

```text
O(amount × numberOfCoins)
```

### Space Complexity

```text
O(amount)
```

---

# 8. Interview Explanation

> "The recursive solution repeatedly explores the same remaining amounts. I use a one-dimensional Dynamic Programming array where `dp[i]` stores the number of combinations to make amount `i`. Since order should not matter, I iterate over each coin first and then update all reachable amounts. This guarantees each unique combination is counted exactly once while achieving O(amount × numberOfCoins) time and O(amount) space."

---

## **Interview Tip: Combination Sum IV vs Coin Change II**

| Feature        | Combination Sum IV   | Coin Change II        |
| -------------- | -------------------- | --------------------- |
| Goal           | Count ways           | Count ways            |
| Order Matters  | ✅ Yes                | ❌ No                  |
| Coins Reusable | ✅ Yes                | ✅ Yes                 |
| Outer Loop     | Amount               | Coin                  |
| Inner Loop     | Numbers              | Amount                |
| DP Relation    | `dp[i] += dp[i-num]` | `dp[i] += dp[i-coin]` |
| Pattern        | Permutation DP       | Combination DP        |


----------------------------------------------------------------------------------------------
**Pattern 33: 0/1 Knapsack, Subset Sum Style**
----------------------------------------------------------------------------------------------

# 0-1 Knapsack

## 1. Problem Understanding

You are given:

* `n` items.
* `weight[]` where `weight[i]` is the weight of the ith item.
* `value[]` where `value[i]` is the value of the ith item.
* A knapsack with capacity `W`.

Each item can be chosen **at most once**.

Return the **maximum value** that can be obtained without exceeding the capacity.

### Example

```text
Input:

weights = [1,3,4,5]

values  = [1,4,5,7]

Capacity = 7

Output:

9
```

Explanation

```text
Take:

Weight 3 → Value 4

Weight 4 → Value 5

Total Weight = 7

Total Value = 9
```

### Key Observation

For every item, we have only **two choices**:

```text
Take it

OR

Skip it
```

This is the classic **0-1 Knapsack DP** problem.

---

# 2. Brute Force Approach

## Intuition

For each item:

* Include it.
* Exclude it.

Recursively compute the maximum value.

### Why it works

It explores every valid subset.

### Problem

Many `(item, capacity)` states are solved repeatedly.

### Complexity

**Time:** O(2ⁿ)

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[w]
```

represent the maximum value achievable with capacity `w`.

Since every item can be chosen **only once**, we process capacities **backwards**.

Transition:

```text
dp[w] = max(
dp[w],
value + dp[w-weight]
)
```

### Why traverse backwards?

If we iterate forward, the same item could be used multiple times, turning it into an **Unbounded Knapsack**.

Backward traversal ensures each item contributes at most once.

---

# 4. Java Solution

```java
class Solution {

    static int knapSack(int W, int[] wt, int[] val, int n) {

        int[] dp = new int[W + 1];

        for (int i = 0; i < n; i++) {

            for (int w = W; w >= wt[i]; w--) {

                dp[w] = Math.max(
                        dp[w],
                        val[i] + dp[w - wt[i]]
                );
            }
        }

        return dp[W];
    }
}
```

---

# 5. Algorithm

1. Create DP array of size `W + 1`.
2. Process each item.
3. Traverse capacities from `W` down to the item's weight.
4. Decide whether to take or skip the current item.
5. Return `dp[W]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → 0-1 Knapsack**

### Recognition

Whenever:

* Each item can be used **only once**.
* Maximize value or profit.
* Limited capacity or budget.

Think:

```text
Take

OR

Skip
```

### Similar Problems

* Partition Equal Subset Sum
* Target Sum
* Last Stone Weight II
* Ones and Zeroes

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n × W)
```

### Space Complexity

```text
O(W)
```

---

# 8. Interview Explanation

> "A recursive solution branches into taking or skipping each item, leading to overlapping subproblems. I use Dynamic Programming where `dp[w]` stores the maximum value achievable with capacity `w`. Since each item can be selected only once, I iterate capacities in reverse to avoid reusing the same item. This yields O(n × W) time and O(W) space."

---

# Subset Sum

## 1. Problem Understanding

You are given:

* An integer array `arr`.
* A target sum `target`.

Determine whether there exists a **subset** whose sum equals `target`.

Each element may be used **at most once**.

### Example

```text
Input:

arr = [3,34,4,12,5,2]

target = 9

Output:

true
```

Explanation

```text
Subset:

4 + 5 = 9
```

### Key Observation

For every element:

```text
Take it

OR

Skip it
```

Again, this is a **0-1 Knapsack** variant.

---

# 2. Brute Force Approach

## Intuition

For every element:

* Include it.
* Exclude it.

Recursively check whether the target can be formed.

### Why it works

Explores every possible subset.

### Problem

Repeated calculations for the same `(index, target)` states.

### Complexity

**Time:** O(2ⁿ)

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[s]
```

represent whether sum `s` can be formed.

Initialize:

```text
dp[0] = true
```

Transition:

For every number:

```text
dp[s] = dp[s] || dp[s-number]
```

Traverse sums **backwards** so each number is used only once.

---

## Example

```text
arr = [3,5]

target = 8

Initially

dp[0] = true

After 3

dp[3] = true

After 5

dp[5] = true

dp[8] = true
```

Answer:

```text
true
```

---

# 4. Java Solution

```java
class Solution {

    static Boolean isSubsetSum(int[] arr, int target) {

        boolean[] dp = new boolean[target + 1];

        dp[0] = true;

        for (int num : arr) {

            for (int sum = target; sum >= num; sum--) {

                dp[sum] = dp[sum] || dp[sum - num];
            }
        }

        return dp[target];
    }
}
```

---

# 5. Algorithm

1. Create a boolean DP array.
2. Set `dp[0] = true`.
3. Process each number.
4. Traverse sums backwards.
5. Update whether each sum is achievable.
6. Return `dp[target]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → 0-1 Knapsack (Decision Problem)**

### Recognition

Whenever:

* Use each element at most once.
* Determine if a target can be achieved.
* Answer is **Yes/No**.

Think:

```text
Take

OR

Skip
```

### Similar Problems

* Partition Equal Subset Sum
* Target Sum
* Count of Subset Sum
* Minimum Subset Sum Difference

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n × target)
```

### Space Complexity

```text
O(target)
```

---

# 8. Interview Explanation

> "The recursive approach explores every subset by deciding whether to include or exclude each element, resulting in exponential complexity. I use Dynamic Programming where `dp[s]` indicates whether sum `s` is achievable. For each number, I update the DP array in reverse order so that each element is used at most once. This reduces the complexity to O(n × target) time with O(target) space."

---

# **Interview Tip: 0-1 Knapsack vs Unbounded Knapsack**

| Feature            | 0-1 Knapsack                                     | Unbounded Knapsack                                             |
| ------------------ | ------------------------------------------------ | -------------------------------------------------------------- |
| Item Usage         | At most once                                     | Unlimited times                                                |
| Capacity Traversal | **Backward**                                     | **Forward**                                                    |
| Examples           | Knapsack, Subset Sum, Partition Equal Subset Sum | Coin Change, Rod Cutting, Combination Sum                      |
| Decision           | Take or Skip                                     | Take Multiple Times                                            |
| DP Update          | `dp[w] = max(dp[w], value + dp[w-weight])`       | `dp[w] = max(dp[w], value + dp[w-weight])` (forward iteration) |

### Easy Rule to Remember

```text
0-1 Knapsack
↓

Backward Loop
↓

Each item used once


Unbounded Knapsack
↓

Forward Loop
↓

Items reusable
```


# 416. Partition Equal Subset Sum

## 1. Problem Understanding

You are given an integer array `nums`.

Determine whether it can be divided into **two subsets** such that the sum of both subsets is equal.

### Example

```text
Input:
nums = [1,5,11,5]

Output:
true
```

Explanation

```text
Subset 1 = [11]

Subset 2 = [5,5,1]

Both sums = 11
```

### Key Observation

Let the total sum be:

```text
total = sum(nums)
```

If `total` is odd:

```text
Impossible
```

If `total` is even:

We only need to check whether a subset with sum

```text
target = total / 2
```

exists.

This directly becomes the **Subset Sum** problem.

---

# 2. Brute Force Approach

## Intuition

For every element:

* Take it.
* Skip it.

Check whether we can reach `target`.

### Why it works

Explores every possible subset.

### Problem

Many `(index, target)` states repeat.

### Complexity

**Time:** O(2ⁿ)

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[s]
```

represent whether sum `s` can be formed.

Initialize:

```text
dp[0] = true
```

Transition:

For every number:

```text
dp[s] = dp[s] || dp[s - num]
```

Traverse sums **backwards** because every element may be used only once.

---

## Example

```text
nums = [1,5,11,5]

Total = 22

Target = 11

dp[11] = true

Answer = true
```

---

# 4. Java Solution

```java
class Solution {

    public boolean canPartition(int[] nums) {

        int total = 0;

        for (int num : nums)
            total += num;

        if (total % 2 != 0)
            return false;

        int target = total / 2;

        boolean[] dp = new boolean[target + 1];

        dp[0] = true;

        for (int num : nums) {

            for (int sum = target; sum >= num; sum--) {

                dp[sum] = dp[sum] || dp[sum - num];
            }
        }

        return dp[target];
    }
}
```

---

# 5. Algorithm

1. Compute the total sum.
2. If it is odd, return `false`.
3. Set `target = total / 2`.
4. Create a boolean DP array.
5. Set `dp[0] = true`.
6. Process each number.
7. Traverse sums backwards.
8. Return `dp[target]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → 0-1 Knapsack → Subset Sum**

### Recognition

Whenever:

* Split array into two equal parts.
* Equal partition.
* Equal subset.

Think:

```text
Equal Partition

↓

Half Sum

↓

Subset Sum
```

### Similar Problems

* Subset Sum
* Target Sum
* Minimum Subset Sum Difference
* Last Stone Weight II

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n × target)
```

where `target = totalSum / 2`.

### Space Complexity

```text
O(target)
```

---

# 8. Interview Explanation

> "Since both subsets must have the same sum, I first compute the total sum. If it is odd, partitioning is impossible. Otherwise, the problem reduces to checking whether a subset with sum `total/2` exists. I solve this using the classic 0-1 Knapsack DP for Subset Sum, where `dp[s]` indicates whether sum `s` is achievable. Processing sums in reverse ensures each element is used at most once."

---

# 494. Target Sum

## 1. Problem Understanding

You are given:

* An integer array `nums`.
* A target integer `target`.

Assign either:

```text
+

or

-
```

to every number.

Return the **number of different expressions** whose result equals `target`.

### Example

```text
Input:

nums = [1,1,1,1,1]

target = 3

Output:

5
```

Example expressions:

```text
-1+1+1+1+1

1-1+1+1+1

1+1-1+1+1

1+1+1-1+1

1+1+1+1-1
```

### Key Observation

Let:

```text
Positive numbers = P

Negative numbers = N
```

We have:

```text
P - N = target
```

Also,

```text
P + N = totalSum
```

Adding both equations:

```text
2P = target + totalSum

P = (target + totalSum) / 2
```

So the problem becomes:

> **Count the subsets whose sum equals `(target + totalSum) / 2`.**

This is a **Count Subset Sum** problem.

---

# 2. Brute Force Approach

## Intuition

For every number:

* Assign `+`.
* Assign `-`.

Recursively compute the final sum.

### Why it works

Explores every possible sign assignment.

### Problem

Many states repeat.

### Complexity

**Time:** O(2ⁿ)

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

First compute:

```text
required = (target + totalSum) / 2
```

If:

* `target + totalSum` is odd, or
* `|target| > totalSum`

then return `0`.

Let

```text
dp[s]
```

represent the number of subsets with sum `s`.

Initialize:

```text
dp[0] = 1
```

Transition:

```text
dp[s] += dp[s - num]
```

Traverse sums backwards because each number is used only once.

---

## Example

```text
nums = [1,1,1,1,1]

target = 3

total = 5

required = (3+5)/2

= 4

Count subsets whose sum is 4

Answer = 5
```

---

# 4. Java Solution

```java
class Solution {

    public int findTargetSumWays(int[] nums, int target) {

        int total = 0;

        for (int num : nums)
            total += num;

        if (Math.abs(target) > total || (target + total) % 2 != 0)
            return 0;

        int required = (target + total) / 2;

        int[] dp = new int[required + 1];

        dp[0] = 1;

        for (int num : nums) {

            for (int sum = required; sum >= num; sum--) {

                dp[sum] += dp[sum - num];
            }
        }

        return dp[required];
    }
}
```

---

# 5. Algorithm

1. Compute the total sum.
2. Check whether a valid transformation is possible.
3. Compute the required subset sum.
4. Create a DP array for counting subsets.
5. Set `dp[0] = 1`.
6. Process each number.
7. Traverse sums backwards.
8. Return `dp[required]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → 0-1 Knapsack → Count Subset Sum**

### Recognition

Whenever:

* Assign `+` or `-`.
* Split numbers into positive and negative groups.
* Count valid assignments.

Think:

```text
+ Group

-

- Group

↓

Convert to

↓

Count Subset Sum
```

### Similar Problems

* Partition Equal Subset Sum
* Count of Subset Sum
* Minimum Subset Sum Difference
* Last Stone Weight II

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n × required)
```

where:

```text
required = (target + totalSum) / 2
```

### Space Complexity

```text
O(required)
```

---

# 8. Interview Explanation

> "Instead of directly assigning `+` and `-` signs recursively, I transform the problem mathematically. If `P` is the sum of positively signed numbers and `N` is the sum of negatively signed numbers, then `P - N = target` and `P + N = totalSum`. Solving these equations gives `P = (target + totalSum) / 2`. The problem then reduces to counting subsets with this required sum, which I solve using the classic 0-1 Knapsack counting DP with a one-dimensional array, achieving O(n × required) time and O(required) space."


----------------------------------------------------------------------------------------------
**Pattern 34: Word Break Style**
----------------------------------------------------------------------------------------------
# 139. Word Break

## 1. Problem Understanding

You are given:

* A string `s`.
* A dictionary `wordDict`.

Determine whether `s` can be segmented into a sequence of one or more dictionary words.

A dictionary word may be used **multiple times**.

### Example

```text
Input:

s = "leetcode"

wordDict = ["leet", "code"]

Output:

true
```

Explanation

```text
"leetcode"

↓

"leet" + "code"
```

### Key Observation

For every position in the string, try every possible ending position.

If the current substring is a dictionary word **and** the remaining suffix is breakable, then the answer is true.

---

# 2. Brute Force Approach

## Intuition

Start from index `0`.

Try every substring:

```text
l

le

lee

leet

...
```

Whenever a substring exists in the dictionary, recursively solve the remaining string.

### Why it works

Explores every possible segmentation.

### Problem

The same suffixes are solved repeatedly.

### Complexity

**Time:** Exponential

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i]
```

represent whether the substring

```text
s[0...i-1]
```

can be segmented.

Initialize

```text
dp[0] = true
```

Transition

For every ending position:

```text
dp[end] = true
```

if there exists a previous position `start` such that

```text
dp[start] == true

AND

s.substring(start, end) exists in dictionary
```

Store dictionary words in a `HashSet` for O(1) lookup.

---

## Example

```text
s = "applepenapple"

Dictionary

apple

pen

dp[0] = true

apple → dp[5]

pen → dp[8]

apple → dp[13]

Answer = true
```

---

# 4. Java Solution

```java
class Solution {

    public boolean wordBreak(String s, List<String> wordDict) {

        Set<String> set = new HashSet<>(wordDict);

        boolean[] dp = new boolean[s.length() + 1];

        dp[0] = true;

        for (int end = 1; end <= s.length(); end++) {

            for (int start = 0; start < end; start++) {

                if (dp[start] &&
                        set.contains(s.substring(start, end))) {

                    dp[end] = true;
                    break;
                }
            }
        }

        return dp[s.length()];
    }
}
```

---

# 5. Algorithm

1. Store dictionary words in a `HashSet`.
2. Create a DP array.
3. Set `dp[0] = true`.
4. For every ending index:

   * Try every starting index.
   * If the prefix is valid and the substring is in the dictionary, mark the current position as valid.
5. Return `dp[n]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → String Segmentation**

### Recognition

Whenever:

* Break a string.
* Dictionary lookup.
* Can the entire string be formed?

Think:

```text
Prefix Valid

+

Current Word Exists
```

### Similar Problems

* Decode Ways
* Concatenated Words
* Extra Characters in a String
* Palindrome Partitioning

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n²)
```

(Assuming average O(1) dictionary lookup; substring creation may add overhead depending on implementation.)

### Space Complexity

```text
O(n)
```

---

# 8. Interview Explanation

> "A recursive solution tries every possible substring, leading to repeated computations for the same suffixes. I use Dynamic Programming where `dp[i]` indicates whether the prefix ending at index `i-1` can be segmented. For each ending position, I check all possible starting positions. If the prefix before `start` is valid and the substring is present in the dictionary, I mark the current position as reachable. This solves the problem in O(n²) time."

---

# 140. Word Break II

## 1. Problem Understanding

You are given:

* A string `s`.
* A dictionary `wordDict`.

Return **all possible valid sentences** formed by inserting spaces into `s`.

A dictionary word may be reused multiple times.

### Example

```text
Input:

s = "catsanddog"

wordDict =

["cat","cats","and","sand","dog"]
```

Output

```text
[
"cats and dog",
"cat sand dog"
]
```

### Key Observation

Unlike Word Break I,

We must generate **every valid sentence**, not just determine whether one exists.

This is best solved using **DFS + Memoization**.

---

# 2. Brute Force Approach

## Intuition

Try every dictionary word as a prefix.

If it matches:

* Recursively solve the remaining suffix.
* Append the current word to every returned sentence.

### Why it works

Generates every possible sentence.

### Problem

The same suffixes are recomputed many times.

### Complexity

Exponential.

---

# 3. Most Efficient Approach (DFS + Memoization)

## Intuition

Memoize every suffix.

Define:

```text
dfs(index)
```

Returns:

```text
All valid sentences
starting from index
```

If already computed:

```text
Return memo[index]
```

Otherwise:

* Try every possible ending position.
* If the substring is in the dictionary:

  * Recursively solve the remaining suffix.
  * Combine the current word with returned sentences.

Memoization ensures every starting index is processed only once.

---

## Example

```text
catsanddog

↓

cat

↓

sand

↓

dog
```

Sentence:

```text
cat sand dog
```

Also

```text
cats

↓

and

↓

dog
```

Sentence:

```text
cats and dog
```

---

# 4. Java Solution

```java
class Solution {

    public List<String> wordBreak(String s, List<String> wordDict) {

        Set<String> dict = new HashSet<>(wordDict);
        Map<Integer, List<String>> memo = new HashMap<>();

        return dfs(0, s, dict, memo);
    }

    private List<String> dfs(int start, String s,
                             Set<String> dict,
                             Map<Integer, List<String>> memo) {

        if (memo.containsKey(start))
            return memo.get(start);

        List<String> result = new ArrayList<>();

        if (start == s.length()) {
            result.add("");
            return result;
        }

        for (int end = start + 1; end <= s.length(); end++) {

            String word = s.substring(start, end);

            if (!dict.contains(word))
                continue;

            List<String> suffixes =
                    dfs(end, s, dict, memo);

            for (String suffix : suffixes) {

                if (suffix.isEmpty())
                    result.add(word);
                else
                    result.add(word + " " + suffix);
            }
        }

        memo.put(start, result);

        return result;
    }
}
```

---

# 5. Algorithm

1. Store dictionary words in a `HashSet`.
2. Memoize results for every starting index.
3. From the current index:

   * Try every possible word.
   * Recursively solve the remaining suffix.
   * Combine the current word with returned sentences.
4. Store the result in the memo map.
5. Return all generated sentences.

---

# 6. Pattern to Identify and Remember

## Pattern

**DFS + Memoization on Strings**

### Recognition

Whenever:

* Return **all possible** solutions.
* String segmentation.
* Overlapping suffixes.

Think:

```text
Try Every Prefix

↓

Solve Remaining Suffix

↓

Memoize
```

### Similar Problems

* Different Ways to Add Parentheses
* Palindrome Partitioning
* Expression Add Operators
* Restore IP Addresses

---

# 7. Complexity Analysis

### Time Complexity

```text
Exponential (output-dependent)
```

Generating all valid sentences may itself require exponential time in the worst case. Memoization avoids recomputing suffixes but cannot reduce the cost of producing the output.

### Space Complexity

```text
O(n + output)
```

* `O(n)` for recursion depth and memo keys.
* Additional space proportional to the total size of all generated sentences.

---

# 8. Interview Explanation

> "Unlike Word Break I, which only checks feasibility, this problem requires generating every valid sentence. I use DFS with memoization, where each recursive call returns all valid sentences starting from a given index. For every dictionary word that matches the current prefix, I recursively obtain all valid suffix sentences and prepend the current word. Memoization ensures each starting index is solved only once, avoiding repeated work while still generating every valid output."


----------------------------------------------------------------------------------------------
**Pattern 35: Longest Common Subsequence - LCS**
----------------------------------------------------------------------------------------------
# 115. Distinct Subsequences

## 1. Problem Understanding

You are given:

* A string `s` (source).
* A string `t` (target).

Return the **number of distinct subsequences** of `s` that equal `t`.

A subsequence is formed by deleting zero or more characters **without changing the relative order**.

### Example

```text
Input:

s = "rabbbit"

t = "rabbit"

Output:

3
```

Explanation

There are three different ways to delete one `'b'` from `"rabbbit"` to obtain `"rabbit"`.

### Key Observation

At every character in `s`, we have **two choices**:

```text
If s[i] == t[j]

↓

1. Use this character
2. Skip this character
```

If the characters do not match:

```text
Skip the current character of s
```

This naturally leads to Dynamic Programming.

---

# 2. Brute Force Approach

## Intuition

Compare characters from both strings.

For every matching character:

* Use it.
* Skip it.

Recursively count all valid possibilities.

### Why it works

It explores every valid subsequence.

### Problem

The same `(i, j)` states are solved repeatedly.

### Complexity

**Time:** Exponential

**Space:** O(m + n)

where:

* `m = s.length()`
* `n = t.length()`

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i][j]
```

represent:

> Number of ways to form the first `j` characters of `t` using the first `i` characters of `s`.

### Base Cases

If `t` is empty:

```text
dp[i][0] = 1
```

because the empty string can always be formed.

If `s` is empty but `t` is not:

```text
dp[0][j] = 0
```

### Transition

If characters match:

```text
dp[i][j] =
dp[i-1][j-1]
+
dp[i-1][j]
```

Explanation:

* Use the current character.
* Skip the current character.

If characters do not match:

```text
dp[i][j] =
dp[i-1][j]
```

---

## Example

```text
s = "babgbag"

t = "bag"
```

Possible subsequences:

```text
bag

ba(g)

b(a)g

...
```

Answer:

```text
5
```

---

# 4. Java Solution

```java
class Solution {

    public int numDistinct(String s, String t) {

        int m = s.length();
        int n = t.length();

        long[][] dp = new long[m + 1][n + 1];

        for (int i = 0; i <= m; i++)
            dp[i][0] = 1;

        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                if (s.charAt(i - 1) == t.charAt(j - 1)) {

                    dp[i][j] =
                            dp[i - 1][j - 1] +
                            dp[i - 1][j];

                } else {

                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        return (int) dp[m][n];
    }
}
```

---

# 5. Algorithm

1. Create a DP table.
2. Initialize:

   * `dp[i][0] = 1`
   * `dp[0][j] = 0`
3. Compare characters of both strings.
4. If they match:

   * Add both possibilities.
5. Otherwise:

   * Skip the current character of `s`.
6. Return `dp[m][n]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Two Strings → Counting Subsequences**

### Recognition

Whenever:

* Two strings.
* Count the number of ways.
* Characters may be skipped.

Think:

```text
Characters Match?

↓

Use

+

Skip
```

### Similar Problems

* Edit Distance
* Longest Common Subsequence
* Interleaving String
* Shortest Common Supersequence

---

# 7. Complexity Analysis

### Time Complexity

```text
O(m × n)
```

### Space Complexity

```text
O(m × n)
```

Can be optimized to:

```text
O(n)
```

using a 1D DP array.

---

# 8. Interview Explanation

> "The recursive solution repeatedly solves the same `(i, j)` states. I use Dynamic Programming where `dp[i][j]` stores the number of ways to form the first `j` characters of the target using the first `i` characters of the source. When characters match, I either use or skip the current character; otherwise, I skip it. This yields O(m × n) time and O(m × n) space."

---

# 516. Longest Palindromic Subsequence

## 1. Problem Understanding

You are given a string `s`.

Return the **length of the longest palindromic subsequence**.

A subsequence does **not** need to be contiguous.

### Example

```text
Input:

s = "bbbab"

Output:

4
```

Explanation

```text
Longest Palindromic Subsequence

"bbbb"
```

### Key Observation

Look at the two end characters.

If they match:

```text
Take both
```

Otherwise:

```text
Skip left

OR

Skip right
```

Take the better option.

---

# 2. Brute Force Approach

## Intuition

Consider the substring from `left` to `right`.

If:

```text
s[left] == s[right]
```

include both characters.

Otherwise:

Try:

* Skip the left character.
* Skip the right character.

### Why it works

Explores every valid subsequence.

### Problem

The same `(left, right)` intervals are solved repeatedly.

### Complexity

**Time:** Exponential

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i][j]
```

represent the length of the longest palindromic subsequence in the substring:

```text
s[i...j]
```

### Base Case

A single character is always a palindrome.

```text
dp[i][i] = 1
```

### Transition

If both ends match:

```text
dp[i][j] =
2 + dp[i+1][j-1]
```

Otherwise:

```text
dp[i][j] =
max(
dp[i+1][j],
dp[i][j-1]
)
```

Fill the table from smaller substrings to larger ones.

---

## Example

```text
s = "bbbab"
```

```text
Match

b ... b

↓

2 + inside answer
```

Final answer:

```text
4
```

---

# 4. Java Solution

```java
class Solution {

    public int longestPalindromeSubseq(String s) {

        int n = s.length();

        int[][] dp = new int[n][n];

        for (int i = n - 1; i >= 0; i--) {

            dp[i][i] = 1;

            for (int j = i + 1; j < n; j++) {

                if (s.charAt(i) == s.charAt(j)) {

                    dp[i][j] = 2 + dp[i + 1][j - 1];

                } else {

                    dp[i][j] = Math.max(
                            dp[i + 1][j],
                            dp[i][j - 1]
                    );
                }
            }
        }

        return dp[0][n - 1];
    }
}
```

---

# 5. Algorithm

1. Create an `n × n` DP table.
2. Set `dp[i][i] = 1`.
3. Traverse starting indices from right to left.
4. For each ending index:

   * If characters match, add 2 to the inner answer.
   * Otherwise, take the maximum after skipping one end.
5. Return `dp[0][n-1]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Interval DP (Substring DP)**

### Recognition

Whenever:

* A substring or interval is involved.
* Decisions depend on both ends.
* Expand or shrink a range.

Think:

```text
Compare Ends

↓

Match?

↓

Take Both

Else

Skip One End
```

### Similar Problems

* Palindrome Partitioning
* Longest Palindromic Substring
* Minimum Insertions to Make a Palindrome
* Burst Balloons
* Matrix Chain Multiplication

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n²)
```

### Space Complexity

```text
O(n²)
```

---

# 8. Interview Explanation

> "The recursive solution repeatedly evaluates the same substring intervals. I use Interval Dynamic Programming where `dp[i][j]` stores the length of the longest palindromic subsequence within `s[i...j]`. If the characters at both ends match, I include them and add the answer for the inner substring. Otherwise, I skip one end and take the maximum result. Filling the table from smaller intervals to larger ones gives an O(n²) time and O(n²) space solution."

# 1143. Longest Common Subsequence (LCS)

## 1. Problem Understanding

You are given two strings:

* `text1`
* `text2`

Return the **length of their Longest Common Subsequence (LCS)**.

A subsequence is obtained by deleting characters **without changing the order**.

### Example

```text
Input:

text1 = "abcde"

text2 = "ace"

Output:

3
```

Explanation

```text
Common subsequence:

a c e

Length = 3
```

### Key Observation

At every pair of indices:

If characters match:

```text
Take both characters
```

Otherwise:

```text
Skip one character

↓

Take the better answer
```

This is the classic **Two-String Dynamic Programming** problem.

---

# 2. Brute Force Approach

## Intuition

Compare characters from both strings.

If they match:

* Include them.

Otherwise:

Try both possibilities:

* Skip character from first string.
* Skip character from second string.

### Why it works

Explores every possible subsequence.

### Problem

The same `(i, j)` states are solved repeatedly.

### Complexity

**Time:** O(2^(m+n))

**Space:** O(m + n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i][j]
```

represent:

> Length of the LCS between:

```text
text1[0...i-1]

and

text2[0...j-1]
```

### Base Case

If either string is empty:

```text
dp[0][j] = 0

dp[i][0] = 0
```

### Transition

If characters match:

```text
dp[i][j]

=

1 + dp[i-1][j-1]
```

Otherwise:

```text
dp[i][j]

=

max(
dp[i-1][j],
dp[i][j-1]
)
```

---

## Example

```text
text1 = abcde

text2 = ace
```

Matching characters:

```text
a

↓

c

↓

e
```

Final answer:

```text
3
```

---

# 4. Java Solution

```java
class Solution {

    public int longestCommonSubsequence(String text1, String text2) {

        int m = text1.length();
        int n = text2.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {

                    dp[i][j] = 1 + dp[i - 1][j - 1];

                } else {

                    dp[i][j] = Math.max(
                            dp[i - 1][j],
                            dp[i][j - 1]
                    );
                }
            }
        }

        return dp[m][n];
    }
}
```

---

# 5. Algorithm

1. Create a `(m+1) × (n+1)` DP table.
2. Initialize the first row and column to `0`.
3. Compare characters from both strings.
4. If they match:

   * Add `1` to the diagonal value.
5. Otherwise:

   * Take the maximum of the top and left cells.
6. Return `dp[m][n]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Two Strings → Longest Common Subsequence**

### Recognition

Whenever:

* Two strings.
* Find the longest common sequence.
* Characters may be skipped.

Think:

```text
Characters Match?

↓

Yes → 1 + Diagonal

No → Max(Top, Left)
```

### Similar Problems

* Distinct Subsequences
* Edit Distance
* Shortest Common Supersequence
* Delete Operation for Two Strings

---

# 7. Complexity Analysis

### Time Complexity

```text
O(m × n)
```

### Space Complexity

```text
O(m × n)
```

Can be optimized to:

```text
O(n)
```

using two rows.

---

# 8. Interview Explanation

> "The recursive solution repeatedly computes the same pairs of indices. I use Dynamic Programming where `dp[i][j]` represents the length of the LCS between the first `i` characters of `text1` and the first `j` characters of `text2`. If the current characters match, I extend the LCS by one; otherwise, I take the maximum result obtained by skipping one character from either string. This results in O(m × n) time and O(m × n) space."

---

# 1312. Minimum Insertion Steps to Make a String Palindrome

## 1. Problem Understanding

You are given a string `s`.

Return the **minimum number of insertions** required to make it a palindrome.

You may insert characters at any position.

### Example

```text
Input:

s = "mbadm"

Output:

2
```

Explanation

One possible palindrome:

```text
mbdadbm
```

Two insertions are sufficient.

### Key Observation

Instead of directly finding insertions:

Find the **Longest Palindromic Subsequence (LPS)**.

Characters already in the LPS do **not** need insertion.

Therefore:

```text
Minimum Insertions

=

Length of String

-

Length of LPS
```

Since:

```text
LPS = LCS(s, reverse(s))
```

the problem reduces to an LCS problem.

---

# 2. Brute Force Approach

## Intuition

For every mismatch:

* Insert a matching character on the left.
* Insert a matching character on the right.

Recursively compute the minimum.

### Why it works

Explores every possible insertion.

### Problem

The same substring intervals are solved repeatedly.

### Complexity

**Time:** Exponential

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

1. Reverse the string.
2. Compute the LCS between:

   * Original string.
   * Reversed string.
3. The LCS gives the Longest Palindromic Subsequence.
4. The remaining characters must be inserted.

Formula:

```text
Minimum Insertions

=

n - LPS
```

---

## Example

```text
s = "leetcode"

Reverse

edocteel
```

LCS:

```text
ete
```

Length:

```text
3
```

Answer:

```text
8 - 3 = 5
```

---

# 4. Java Solution

```java
class Solution {

    public int minInsertions(String s) {

        String rev = new StringBuilder(s).reverse().toString();

        int n = s.length();

        int[][] dp = new int[n + 1][n + 1];

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n; j++) {

                if (s.charAt(i - 1) == rev.charAt(j - 1)) {

                    dp[i][j] = 1 + dp[i - 1][j - 1];

                } else {

                    dp[i][j] = Math.max(
                            dp[i - 1][j],
                            dp[i][j - 1]
                    );
                }
            }
        }

        return n - dp[n][n];
    }
}
```

---

# 5. Algorithm

1. Reverse the string.
2. Compute the LCS between the original and reversed strings.
3. Let the LCS length be `lps`.
4. Return:

```text
n - lps
```

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Palindrome → LCS Transformation**

### Recognition

Whenever:

* Make a string a palindrome.
* Minimum insertions.
* Preserve maximum existing characters.

Think:

```text
Palindrome

↓

Longest Palindromic Subsequence

↓

LCS(original, reverse)

↓

Answer = n - LPS
```

### Similar Problems

* Longest Palindromic Subsequence
* Minimum Deletions to Make a Palindrome
* Shortest Common Supersequence
* Edit Distance

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n²)
```

### Space Complexity

```text
O(n²)
```

Can be optimized to:

```text
O(n)
```

using rolling arrays for the LCS computation.

---

# 8. Interview Explanation

> "Instead of directly computing insertions, I observe that the characters already forming the Longest Palindromic Subsequence do not need to be inserted. The LPS can be found by computing the Longest Common Subsequence between the string and its reverse. If the LPS length is `L`, then the remaining `n - L` characters require insertions. Therefore, I first compute the LCS and return `n - LPS`, achieving O(n²) time and O(n²) space."


----------------------------------------------------------------------------------------------
**Pattern 36: Edit Distance / Levenshtein Distance**
----------------------------------------------------------------------------------------------
# 10. Regular Expression Matching

## 1. Problem Understanding

You are given:

* A string `s`.
* A pattern `p`.

The pattern supports:

* `.` → matches **any single character**
* `*` → matches **zero or more occurrences of the previous character**

Return `true` if the entire string matches the pattern.

### Example

```text
Input:

s = "aab"

p = "c*a*b"

Output:

true
```

Explanation

```text
c* → ""

a* → "aa"

b  → "b"
```

Entire string matches.

### Key Observation

For every pair `(i, j)`:

If the next pattern character is `*`, we have **two choices**:

```text
Skip x*

OR

Use x* (if current character matches)
```

This makes it a **Two-String Dynamic Programming** problem.

---

# 2. Brute Force Approach

## Intuition

Compare the current characters.

If:

* Normal character → move both pointers.
* `.` → matches any character.
* `*` → either:

  * Ignore it.
  * Consume one matching character.

### Why it works

Explores every valid matching possibility.

### Problem

The same `(i, j)` states repeat.

### Complexity

**Time:** Exponential

**Space:** O(m + n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i][j]
```

represent whether:

```text
s[0...i-1]

matches

p[0...j-1]
```

### Base Case

```text
dp[0][0] = true
```

Handle patterns like:

```text
a*

a*b*

a*b*c*
```

that can match an empty string.

### Transition

### Case 1: Normal character or '.'

If characters match:

```text
dp[i][j] = dp[i-1][j-1]
```

### Case 2: '*'

Two possibilities:

**Ignore previous character**

```text
dp[i][j] = dp[i][j-2]
```

OR

Use one occurrence

```text
dp[i][j] |= dp[i-1][j]
```

if previous pattern character matches the current string character.

---

# 4. Java Solution

```java
class Solution {

    public boolean isMatch(String s, String p) {

        int m = s.length();
        int n = p.length();

        boolean[][] dp = new boolean[m + 1][n + 1];

        dp[0][0] = true;

        for (int j = 2; j <= n; j++) {

            if (p.charAt(j - 1) == '*')
                dp[0][j] = dp[0][j - 2];
        }

        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                char pc = p.charAt(j - 1);

                if (pc == '.' || pc == s.charAt(i - 1)) {

                    dp[i][j] = dp[i - 1][j - 1];

                } else if (pc == '*') {

                    dp[i][j] = dp[i][j - 2];

                    char prev = p.charAt(j - 2);

                    if (prev == '.' || prev == s.charAt(i - 1))
                        dp[i][j] |= dp[i - 1][j];
                }
            }
        }

        return dp[m][n];
    }
}
```

---

# 5. Algorithm

1. Create a DP table.
2. Initialize `dp[0][0] = true`.
3. Initialize patterns that can match an empty string.
4. Compare characters.
5. Handle:

   * Normal characters.
   * `.` wildcard.
   * `*` with skip/use logic.
6. Return `dp[m][n]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Two Strings → Pattern Matching**

### Recognition

Whenever:

* Regex.
* Wildcards.
* `.` or `*`.
* Entire string must match.

Think:

```text
*

↓

Skip

OR

Consume
```

### Similar Problems

* Wildcard Matching
* Edit Distance
* Interleaving String

---

# 7. Complexity Analysis

### Time Complexity

```text
O(m × n)
```

### Space Complexity

```text
O(m × n)
```

---

# 8. Interview Explanation

> "The recursive solution repeatedly evaluates the same `(stringIndex, patternIndex)` states. I use Dynamic Programming where `dp[i][j]` indicates whether the first `i` characters of the string match the first `j` characters of the pattern. For `*`, I consider both skipping the preceding character and consuming another matching character. This solves the problem in O(m × n) time."

---

# 44. Wildcard Matching

## 1. Problem Understanding

You are given:

* A string `s`
* A pattern `p`

The pattern supports:

* `?` → matches **exactly one character**
* `*` → matches **any sequence of characters (including empty)**

Return whether the entire string matches.

### Example

```text
Input:

s = "adceb"

p = "*a*b"

Output:

true
```

Explanation

```text
*

↓

adc

a

↓

a

*

↓

e

b

↓

b
```

### Key Observation

Unlike Regular Expression Matching,

Here `*` can match **any sequence**, not repetitions of the previous character.

---

# 2. Brute Force Approach

## Intuition

For every `*`:

Try matching:

* Zero characters.
* One character.
* Two characters.
* ...

### Why it works

Explores every possible expansion.

### Problem

Huge overlap of states.

### Complexity

**Time:** Exponential

**Space:** O(m + n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i][j]
```

represent whether:

```text
s[0...i-1]

matches

p[0...j-1]
```

### Base Case

```text
dp[0][0] = true
```

Leading `*` can match an empty string.

### Transition

### Normal match

```text
dp[i][j] = dp[i-1][j-1]
```

if:

```text
?

or

characters equal
```

### '*'

Two choices:

Match empty:

```text
dp[i][j-1]
```

Match one more character:

```text
dp[i-1][j]
```

Hence:

```text
dp[i][j] = dp[i][j-1] || dp[i-1][j]
```

---

# 4. Java Solution

```java
class Solution {

    public boolean isMatch(String s, String p) {

        int m = s.length();
        int n = p.length();

        boolean[][] dp = new boolean[m + 1][n + 1];

        dp[0][0] = true;

        for (int j = 1; j <= n; j++) {

            if (p.charAt(j - 1) == '*')
                dp[0][j] = dp[0][j - 1];
        }

        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                char pc = p.charAt(j - 1);

                if (pc == '?' || pc == s.charAt(i - 1)) {

                    dp[i][j] = dp[i - 1][j - 1];

                } else if (pc == '*') {

                    dp[i][j] =
                            dp[i][j - 1] ||
                            dp[i - 1][j];
                }
            }
        }

        return dp[m][n];
    }
}
```

---

# 5. Algorithm

1. Create DP table.
2. Initialize empty-string cases.
3. Compare characters.
4. Handle:

   * `?`
   * Normal character.
   * `*`
5. Return final answer.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Wildcard Matching**

### Recognition

Whenever:

* `?`
* `*`
* Full-string matching.

Think:

```text
*

↓

Empty

OR

Extend Match
```

### Similar Problems

* Regular Expression Matching
* Edit Distance
* LCS

---

# 7. Complexity Analysis

### Time Complexity

```text
O(m × n)
```

### Space Complexity

```text
O(m × n)
```

---

# 8. Interview Explanation

> "I use Dynamic Programming where `dp[i][j]` tells whether the first `i` characters of the string match the first `j` characters of the pattern. A `?` behaves like an exact character match, while `*` either matches nothing or extends to cover one more character. Each state is computed once, giving O(m × n) time and space."

---

# 72. Edit Distance

## 1. Problem Understanding

You are given two strings:

* `word1`
* `word2`

Return the **minimum number of operations** needed to convert `word1` into `word2`.

Allowed operations:

* Insert
* Delete
* Replace

### Example

```text
Input:

word1 = "horse"

word2 = "ros"

Output:

3
```

Explanation

```text
horse

↓

rorse   (Replace h → r)

↓

rose    (Delete r)

↓

ros     (Delete e)
```

### Key Observation

At every mismatch, we have three choices:

```text
Insert

Delete

Replace
```

Choose the minimum.

---

# 2. Brute Force Approach

## Intuition

Compare current characters.

If they match:

Move both pointers.

Otherwise:

Try:

* Insert.
* Delete.
* Replace.

Take the minimum result.

### Why it works

Explores every valid transformation.

### Problem

The same `(i, j)` states repeat.

### Complexity

**Time:** Exponential

**Space:** O(m + n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i][j]
```

represent the minimum operations required to convert:

```text
word1[0...i-1]

to

word2[0...j-1]
```

### Base Cases

If one string is empty:

```text
dp[i][0] = i

dp[0][j] = j
```

### Transition

If characters match:

```text
dp[i][j] = dp[i-1][j-1]
```

Otherwise:

```text
dp[i][j] =
1 +
min(

Insert,

Delete,

Replace
)
```

Specifically:

```text
Insert  = dp[i][j-1]

Delete  = dp[i-1][j]

Replace = dp[i-1][j-1]
```

---

## Example

```text
word1 = horse

word2 = ros
```

Optimal operations:

```text
Replace

Delete

Delete
```

Answer:

```text
3
```

---

# 4. Java Solution

```java
class Solution {

    public int minDistance(String word1, String word2) {

        int m = word1.length();
        int n = word2.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++)
            dp[i][0] = i;

        for (int j = 0; j <= n; j++)
            dp[0][j] = j;

        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {

                    dp[i][j] = dp[i - 1][j - 1];

                } else {

                    dp[i][j] = 1 + Math.min(
                            dp[i - 1][j - 1],
                            Math.min(
                                    dp[i - 1][j],
                                    dp[i][j - 1]
                            )
                    );
                }
            }
        }

        return dp[m][n];
    }
}
```

---

# 5. Algorithm

1. Create a DP table.
2. Initialize the first row and first column.
3. Compare current characters.
4. If equal:

   * Copy the diagonal value.
5. Otherwise:

   * Compute insert, delete, and replace costs.
   * Store `1 + minimum`.
6. Return `dp[m][n]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Two Strings → Minimum Operations**

### Recognition

Whenever:

* Convert one string into another.
* Minimum edits.
* Insert/Delete/Replace operations.

Think:

```text
Characters Equal?

↓

Yes → Diagonal

No →

1 + min(

Insert,

Delete,

Replace
)
```

### Similar Problems

* LCS
* Delete Operation for Two Strings
* Regular Expression Matching
* Distinct Subsequences

---

# 7. Complexity Analysis

### Time Complexity

```text
O(m × n)
```

### Space Complexity

```text
O(m × n)
```

Can be optimized to:

```text
O(n)
```

using rolling arrays.

---

# 8. Interview Explanation

> "The recursive solution explores all possible edit sequences, causing repeated computations. I use Dynamic Programming where `dp[i][j]` represents the minimum operations needed to convert the first `i` characters of `word1` into the first `j` characters of `word2`. When characters match, I copy the diagonal value. Otherwise, I consider insert, delete, and replace operations and choose the minimum. This computes each subproblem once, resulting in O(m × n) time and O(m × n) space."


----------------------------------------------------------------------------------------------
**Pattern 37: Unique Paths on Grid**
----------------------------------------------------------------------------------------------
# 62. Unique Paths

## 1. Problem Understanding

You are given an `m × n` grid.

A robot starts at the **top-left** corner and wants to reach the **bottom-right** corner.

The robot can only move:

* Right
* Down

Return the **number of unique paths**.

### Example

```text
Input:

m = 3

n = 7

Output:

28
```

### Example Grid

```text
S → → →
↓
↓
↓      E
```

### Key Observation

To reach a cell `(i, j)`, the robot can only come from:

* Above `(i-1, j)`
* Left `(i, j-1)`

Therefore,

```text
Paths(i,j)

=

Top

+

Left
```

---

# 2. Brute Force Approach

## Intuition

From every cell:

* Move Right.
* Move Down.

Count all valid paths.

### Why it works

Explores every possible route.

### Problem

The same cells are visited repeatedly.

### Complexity

**Time:** Exponential

**Space:** O(m + n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i][j]
```

represent:

> Number of unique paths to reach cell `(i, j)`.

### Base Cases

The first row:

```text
Only move right
```

The first column:

```text
Only move down
```

So,

```text
dp[0][j] = 1

dp[i][0] = 1
```

### Transition

For every other cell:

```text
dp[i][j]

=

dp[i-1][j]

+

dp[i][j-1]
```

---

## Example

```text
3 × 3 grid
```

DP table:

```text
1 1 1

1 2 3

1 3 6
```

Answer:

```text
6
```

---

# 4. Java Solution

```java
class Solution {

    public int uniquePaths(int m, int n) {

        int[][] dp = new int[m][n];

        for (int i = 0; i < m; i++)
            dp[i][0] = 1;

        for (int j = 0; j < n; j++)
            dp[0][j] = 1;

        for (int i = 1; i < m; i++) {

            for (int j = 1; j < n; j++) {

                dp[i][j] =
                        dp[i - 1][j]
                      + dp[i][j - 1];
            }
        }

        return dp[m - 1][n - 1];
    }
}
```

---

# 5. Algorithm

1. Create an `m × n` DP table.
2. Initialize the first row with `1`.
3. Initialize the first column with `1`.
4. Fill remaining cells using:

   * Top + Left.
5. Return the bottom-right value.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Grid DP → Counting Paths**

### Recognition

Whenever:

* Count paths.
* Move in fixed directions.
* Reach the last cell.

Think:

```text
Current Cell

↓

Top

+

Left
```

### Similar Problems

* Unique Paths II
* Minimum Path Sum
* Cherry Pickup
* Dungeon Game

---

# 7. Complexity Analysis

### Time Complexity

```text
O(m × n)
```

### Space Complexity

```text
O(m × n)
```

Can be optimized to:

```text
O(n)
```

using a single DP row.

---

# 8. Interview Explanation

> "I use Dynamic Programming where `dp[i][j]` stores the number of ways to reach cell `(i, j)`. Since movement is restricted to right and down, every cell can only be reached from its top or left neighbor. Therefore, the number of paths to the current cell is the sum of the paths to those two neighbors. This gives an O(m × n) solution."

---

# 64. Minimum Path Sum

## 1. Problem Understanding

You are given an `m × n` grid.

Each cell contains a non-negative cost.

Starting from the **top-left**, move only:

* Right
* Down

Find the **minimum path sum** to reach the **bottom-right**.

### Example

```text
Input:

[
 [1,3,1],
 [1,5,1],
 [4,2,1]
]

Output:

7
```

Explanation

Optimal path:

```text
1 → 3 → 1
        ↓
        1
        ↓
        1
```

Total:

```text
7
```

### Key Observation

Every cell can only be reached from:

* Top
* Left

Instead of counting paths, choose the **minimum cost**.

---

# 2. Brute Force Approach

## Intuition

At every cell:

* Go right.
* Go down.

Return the minimum total cost.

### Why it works

Explores every valid path.

### Problem

The same cells are solved repeatedly.

### Complexity

**Time:** Exponential

**Space:** O(m + n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i][j]
```

represent:

> Minimum cost to reach cell `(i, j)`.

### Base Cases

Starting cell:

```text
dp[0][0] = grid[0][0]
```

First row:

```text
Only move right
```

First column:

```text
Only move down
```

### Transition

For every other cell:

```text
dp[i][j]

=

grid[i][j]

+

min(

Top,

Left
)
```

Specifically:

```text
dp[i][j] =
grid[i][j]
+
min(
dp[i-1][j],
dp[i][j-1]
)
```

---

## Example

```text
Grid

1 3 1

1 5 1

4 2 1
```

DP table:

```text
1 4 5

2 7 6

6 8 7
```

Answer:

```text
7
```

---

# 4. Java Solution

```java
class Solution {

    public int minPathSum(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        dp[0][0] = grid[0][0];

        for (int i = 1; i < m; i++)
            dp[i][0] = dp[i - 1][0] + grid[i][0];

        for (int j = 1; j < n; j++)
            dp[0][j] = dp[0][j - 1] + grid[0][j];

        for (int i = 1; i < m; i++) {

            for (int j = 1; j < n; j++) {

                dp[i][j] =
                        grid[i][j]
                      + Math.min(
                            dp[i - 1][j],
                            dp[i][j - 1]
                        );
            }
        }

        return dp[m - 1][n - 1];
    }
}
```

---

# 5. Algorithm

1. Create a DP table.
2. Initialize the starting cell.
3. Fill the first row.
4. Fill the first column.
5. For every remaining cell:

   * Current value + minimum of top and left.
6. Return the bottom-right value.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Grid DP → Minimum Cost Path**

### Recognition

Whenever:

* Grid.
* Move only right/down.
* Minimize path cost.

Think:

```text
Current Cost

+

min(

Top,

Left
)
```

### Similar Problems

* Unique Paths
* Triangle
* Dungeon Game
* Minimum Falling Path Sum

---

# 7. Complexity Analysis

### Time Complexity

```text
O(m × n)
```

### Space Complexity

```text
O(m × n)
```

Can be optimized to:

```text
O(n)
```

or even **O(1)** extra space by updating the input grid in place.

---

# 8. Interview Explanation

> "I use Dynamic Programming where `dp[i][j]` represents the minimum cost to reach cell `(i, j)`. Since movement is restricted to right and down, each cell can only be reached from its top or left neighbor. I initialize the first row and first column separately because they have only one possible path. For every other cell, I add its value to the minimum of the top and left costs, resulting in an O(m × n) solution."


# 1277. Count Square Submatrices with All Ones

## 1. Problem Understanding

You are given a binary matrix containing only `0`s and `1`s.

Return the **total number of square submatrices** whose elements are all `1`.

### Example

```text
Input:

[
 [0,1,1,1],
 [1,1,1,1],
 [0,1,1,1]
]

Output:

15
```

Explanation

```text
10 squares of size 1×1

4 squares of size 2×2

1 square of size 3×3

Total = 15
```

### Key Observation

Suppose a cell is the **bottom-right corner** of a square.

If we know the largest square ending at:

* Top
* Left
* Top-left diagonal

then we can determine the largest square ending at the current cell.

---

# 2. Brute Force Approach

## Intuition

Treat every cell as the top-left corner.

Expand square sizes one by one.

Check whether all elements are `1`.

### Why it works

Checks every possible square.

### Problem

Repeatedly scans the same cells.

### Complexity

**Time:** O((m × n) × min(m, n)²)

**Space:** O(1)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i][j]
```

represent:

> The side length of the **largest square of 1s ending at cell `(i, j)`**.

### Base Case

If:

```text
matrix[i][j] == 0
```

Then:

```text
dp[i][j] = 0
```

For the first row or first column:

```text
dp[i][j] = matrix[i][j]
```

because no larger square can be formed.

### Transition

If the current cell is `1`:

```text
dp[i][j] =
1 +
min(
Top,
Left,
Top-Left
)
```

Specifically:

```text
dp[i][j] =
1 +
min(
dp[i-1][j],
dp[i][j-1],
dp[i-1][j-1]
)
```

### Why does this work?

If the smallest neighboring square has side `k`, then all three neighbors can support only a square of size `k`. Adding the current `1` extends it to a square of size `k + 1`.

### Counting Squares

Every `dp[i][j]` contributes:

* `1` square of size `1`
* `1` square of size `2`
* ...
* `1` square of size `dp[i][j]`

Therefore:

```text
Answer = Sum of all dp[i][j]
```

---

## Example

```text
Matrix

1 1 1

1 1 1

1 1 1
```

DP Table

```text
1 1 1

1 2 2

1 2 3
```

Total squares

```text
1+1+1
+1+2+2
+1+2+3

=14
```

---

# 4. Java Solution

```java
class Solution {

    public int countSquares(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        int[][] dp = new int[m][n];

        int count = 0;

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (matrix[i][j] == 1) {

                    if (i == 0 || j == 0) {

                        dp[i][j] = 1;

                    } else {

                        dp[i][j] = 1 + Math.min(
                                dp[i - 1][j],
                                Math.min(
                                        dp[i][j - 1],
                                        dp[i - 1][j - 1]
                                )
                        );
                    }

                    count += dp[i][j];
                }
            }
        }

        return count;
    }
}
```

---

# 5. Algorithm

1. Create a DP table.
2. Traverse every cell.
3. If the current cell is `0`, continue.
4. If on the first row or first column:

   * Set `dp[i][j] = 1`.
5. Otherwise:

   * Compute `1 + min(top, left, diagonal)`.
6. Add `dp[i][j]` to the answer.
7. Return the total count.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Grid DP → Largest Square**

### Recognition

Whenever:

* Binary matrix.
* Square of `1`s.
* Count all squares.

Think:

```text
Current Cell = 1

↓

1 + min(

Top,

Left,

Diagonal
)
```

### Similar Problems

* Maximal Square
* Largest Plus Sign
* Maximal Rectangle

---

# 7. Complexity Analysis

### Time Complexity

```text
O(m × n)
```

### Space Complexity

```text
O(m × n)
```

Can be optimized to **O(n)** using a rolling array.

---

# 8. Interview Explanation

> "I use Dynamic Programming where `dp[i][j]` represents the side length of the largest square ending at cell `(i, j)`. If the current cell contains `1`, its square size depends on the minimum of the top, left, and top-left neighbors. Every square of side `k` also contains valid squares of sizes `1` through `k`, so adding all DP values gives the total number of square submatrices."

---

# 221. Maximal Square

## 1. Problem Understanding

You are given a binary matrix.

Return the **area** of the largest square containing only `1`s.

### Example

```text
Input:

[
 ["1","0","1","0","0"],
 ["1","0","1","1","1"],
 ["1","1","1","1","1"],
 ["1","0","0","1","0"]
]

Output:

4
```

Explanation

Largest square:

```text
1 1

1 1
```

Side = 2

Area = 4

### Key Observation

This is almost identical to **Count Square Submatrices with All Ones**.

The only difference is:

* Problem 1277 → Sum all square sizes.
* Problem 221 → Keep only the maximum square size.

---

# 2. Brute Force Approach

## Intuition

Try every cell as the top-left corner.

Expand the square while all elements remain `1`.

### Why it works

Checks every possible square.

### Problem

Repeated scanning.

### Complexity

**Time:** O((m × n) × min(m, n)²)

**Space:** O(1)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i][j]
```

represent:

> Side length of the largest square ending at `(i, j)`.

### Base Cases

If:

```text
matrix[i][j] == '0'
```

Then:

```text
dp[i][j] = 0
```

If first row or column:

```text
dp[i][j] = 1
```

when the cell is `1`.

### Transition

If current cell is `1`:

```text
dp[i][j] =
1 +
min(
Top,
Left,
Diagonal
)
```

Keep track of the largest side length.

Answer:

```text
maxSide × maxSide
```

---

## Example

```text
DP Table

1 0 1 0

1 0 1 1

1 1 1 2

1 0 0 1
```

Largest side

```text
2
```

Area

```text
4
```

---

# 4. Java Solution

```java
class Solution {

    public int maximalSquare(char[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        int[][] dp = new int[m][n];

        int maxSide = 0;

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (matrix[i][j] == '1') {

                    if (i == 0 || j == 0) {

                        dp[i][j] = 1;

                    } else {

                        dp[i][j] = 1 + Math.min(
                                dp[i - 1][j],
                                Math.min(
                                        dp[i][j - 1],
                                        dp[i - 1][j - 1]
                                )
                        );
                    }

                    maxSide = Math.max(maxSide, dp[i][j]);
                }
            }
        }

        return maxSide * maxSide;
    }
}
```

---

# 5. Algorithm

1. Create a DP table.
2. Traverse each cell.
3. If the current cell is `0`, continue.
4. If on the first row or first column:

   * Set `dp[i][j] = 1`.
5. Otherwise:

   * Compute `1 + min(top, left, diagonal)`.
6. Track the maximum side length.
7. Return `maxSide × maxSide`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Grid DP → Largest Square**

### Recognition

Whenever:

* Binary matrix.
* Largest square.
* Area of the largest square.

Think:

```text
Current Cell = 1

↓

1 + min(

Top,

Left,

Diagonal
)
```

### Similar Problems

* Count Square Submatrices with All Ones
* Maximal Rectangle
* Largest Plus Sign

---

# 7. Complexity Analysis

### Time Complexity

```text
O(m × n)
```

### Space Complexity

```text
O(m × n)
```

Can be optimized to **O(n)** using a rolling array.

---

# 8. Interview Explanation

> "I use Dynamic Programming where `dp[i][j]` stores the side length of the largest square ending at the current cell. A larger square can only be formed if the top, left, and top-left neighbors also support squares, so I take the minimum of those three values and add one. I track the maximum side length during the traversal and return its area. The solution runs in O(m × n) time with O(m × n) space."



----------------------------------------------------------------------------------------------
**Pattern 38: Interval DP**
----------------------------------------------------------------------------------------------
# Egg Dropping

## 1. Problem Understanding

You are given:

* `e` eggs.
* `f` floors.

Find the **minimum number of attempts** needed in the **worst case** to determine the highest floor from which an egg can be dropped without breaking.

### Example

```text
Input:

eggs = 2

floors = 6

Output:

3
```

### Key Observation

Suppose we drop an egg from floor `k`.

There are two possibilities:

```text
Egg Breaks

↓

Need to search below

(e-1 eggs, k-1 floors)
```

OR

```text
Egg Survives

↓

Need to search above

(e eggs, f-k floors)
```

Since we want the **worst case**, we take:

```text
1 + max(breaks, survives)
```

Try every floor and choose the minimum.

---

# 2. Brute Force Approach

## Intuition

Drop the egg from every possible floor.

For every drop:

* Egg breaks.
* Egg survives.

Take the worst-case result.

### Why it works

It explores every possible first drop.

### Problem

The same `(eggs, floors)` states are solved repeatedly.

### Complexity

**Time:** Exponential

**Space:** O(f)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[e][f]
```

represent:

> Minimum attempts needed using `e` eggs and `f` floors.

### Base Cases

```text
1 floor → 1 attempt

0 floors → 0 attempts

1 egg → f attempts
```

### Transition

Try every dropping floor:

```text
dp[e][f] =
min(
1 + max(
dp[e-1][k-1],
dp[e][f-k]
)
)
```

for every `k`.

---

# 4. Java Solution

```java
class Solution {

    public int eggDrop(int eggs, int floors) {

        int[][] dp = new int[eggs + 1][floors + 1];

        for (int i = 1; i <= eggs; i++) {
            dp[i][0] = 0;
            dp[i][1] = 1;
        }

        for (int j = 1; j <= floors; j++)
            dp[1][j] = j;

        for (int e = 2; e <= eggs; e++) {

            for (int f = 2; f <= floors; f++) {

                dp[e][f] = Integer.MAX_VALUE;

                for (int k = 1; k <= f; k++) {

                    int worst =
                            1 + Math.max(
                                    dp[e - 1][k - 1],
                                    dp[e][f - k]);

                    dp[e][f] = Math.min(dp[e][f], worst);
                }
            }
        }

        return dp[eggs][floors];
    }
}
```

> **Note:** An optimized solution using binary search reduces the time complexity to **O(E × F × log F)** because the two subproblems are monotonic.

---

# 5. Algorithm

1. Create a DP table.
2. Initialize base cases.
3. For every egg count and floor count:

   * Try dropping from every floor.
   * Compute the worst-case outcome.
   * Store the minimum among all choices.
4. Return `dp[eggs][floors]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Minimax DP**

### Recognition

Whenever:

* Worst-case guarantee.
* Two outcomes after every decision.
* Minimize the maximum cost.

Think:

```text
Choose Decision

↓

Worst Case

↓

Take Minimum
```

### Similar Problems

* Guess Number Higher or Lower II
* Super Egg Drop
* Burst Balloons (Interval DP)

---

# 7. Complexity Analysis

### Time Complexity

```text
O(E × F²)
```

Optimized:

```text
O(E × F × log F)
```

### Space Complexity

```text
O(E × F)
```

---

# 8. Interview Explanation

> "I use Dynamic Programming where `dp[e][f]` stores the minimum attempts required with `e` eggs and `f` floors. For each floor, I consider the two possible outcomes—egg breaks or survives. Since we need a worst-case guarantee, I take the maximum of these two outcomes and add one for the current attempt. I try all possible dropping floors and choose the minimum worst-case value."

---

# Matrix Chain Multiplication (MCM)

## 1. Problem Understanding

You are given matrix dimensions:

```text
arr = [10,20,30,40]
```

Matrices are:

```text
A = 10×20

B = 20×30

C = 30×40
```

Find the **minimum number of scalar multiplications** required to multiply all matrices.

### Example

```text
Input:

arr = [10,20,30,40]

Output:

18000
```

### Key Observation

Matrix multiplication is associative.

Different parenthesizations produce different costs.

We need the **minimum cost**.

---

# 2. Brute Force Approach

## Intuition

Try every possible place to split the matrix chain.

Compute:

* Left cost.
* Right cost.
* Current multiplication cost.

Take the minimum.

### Why it works

Explores every parenthesization.

### Problem

Many intervals repeat.

### Complexity

**Time:** Exponential

**Space:** O(n)

---

# 3. Most Efficient Approach (Interval DP)

## Intuition

Let

```text
dp[i][j]
```

represent:

> Minimum multiplication cost for matrices from `i` to `j`.

### Base Case

```text
Single matrix

↓

Cost = 0
```

### Transition

Split at every `k`.

```text
dp[i][j] =
min(
dp[i][k]
+
dp[k+1][j]
+
arr[i-1] * arr[k] * arr[j]
)
```

---

# 4. Java Solution

```java
class Solution {

    public int matrixMultiplication(int[] arr) {

        int n = arr.length;

        int[][] dp = new int[n][n];

        for (int len = 2; len < n; len++) {

            for (int i = 1; i < n - len + 1; i++) {

                int j = i + len - 1;

                dp[i][j] = Integer.MAX_VALUE;

                for (int k = i; k < j; k++) {

                    int cost =
                            dp[i][k]
                            + dp[k + 1][j]
                            + arr[i - 1] * arr[k] * arr[j];

                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }

        return dp[1][n - 1];
    }
}
```

---

# 5. Algorithm

1. Create an interval DP table.
2. Start with chain length 2.
3. Try every split point.
4. Compute left, right, and multiplication costs.
5. Store the minimum.
6. Return the final interval cost.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Interval DP**

### Recognition

Whenever:

* Partition an interval.
* Try every split.
* Minimize or maximize cost.

Think:

```text
Interval

↓

Try Every Split

↓

Combine Answers
```

### Similar Problems

* Burst Balloons
* Minimum Cost to Cut a Stick
* Palindrome Partitioning
* Optimal BST

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n³)
```

### Space Complexity

```text
O(n²)
```

---

# 8. Interview Explanation

> "I use Interval Dynamic Programming where `dp[i][j]` represents the minimum multiplication cost for matrices `i` through `j`. For each interval, I try every possible split point and combine the left cost, right cost, and the cost of multiplying the resulting matrices. Taking the minimum over all splits gives the optimal solution in O(n³) time."

---

# 312. Burst Balloons

## 1. Problem Understanding

You are given an array of balloons.

Each balloon contains a number.

If you burst balloon `i`, you earn:

```text
nums[left] × nums[i] × nums[right]
```

where `left` and `right` are the nearest unburst balloons.

Return the **maximum coins** obtainable.

### Example

```text
Input:

nums = [3,1,5,8]

Output:

167
```

### Key Observation

Bursting the **first** balloon is difficult because its neighbors keep changing.

Instead, think:

> **Which balloon is burst last?**

The neighbors of the last balloon are fixed.

This transforms the problem into **Interval DP**.

---

# 2. Brute Force Approach

## Intuition

Try every possible balloon as the next one to burst.

Recursively compute the remaining balloons.

### Why it works

Explores every bursting order.

### Problem

Many intervals repeat.

### Complexity

**Time:** Exponential

**Space:** O(n)

---

# 3. Most Efficient Approach (Interval DP)

## Intuition

Add virtual balloons:

```text
1 ... nums ... 1
```

Let

```text
dp[left][right]
```

represent:

> Maximum coins obtainable by bursting balloons strictly between `left` and `right`.

### Base Case

```text
No balloons

↓

0 coins
```

### Transition

Assume balloon `k` is burst **last**.

```text
dp[left][right] =
max(
dp[left][k]
+
dp[k][right]
+
nums[left] * nums[k] * nums[right]
)
```

for every `k` between `left` and `right`.

---

# 4. Java Solution

```java
class Solution {

    public int maxCoins(int[] nums) {

        int n = nums.length;

        int[] arr = new int[n + 2];
        arr[0] = arr[n + 1] = 1;

        for (int i = 0; i < n; i++)
            arr[i + 1] = nums[i];

        int[][] dp = new int[n + 2][n + 2];

        for (int len = 2; len < n + 2; len++) {

            for (int left = 0; left + len < n + 2; left++) {

                int right = left + len;

                for (int k = left + 1; k < right; k++) {

                    dp[left][right] = Math.max(
                            dp[left][right],
                            dp[left][k]
                                    + dp[k][right]
                                    + arr[left] * arr[k] * arr[right]);
                }
            }
        }

        return dp[0][n + 1];
    }
}
```

---

# 5. Algorithm

1. Add virtual balloons with value `1` at both ends.
2. Create an interval DP table.
3. Process intervals from smaller to larger.
4. Assume each balloon is burst last.
5. Compute the best score.
6. Return the answer for the entire interval.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Interval DP**

### Recognition

Whenever:

* An interval changes dynamically.
* The order affects the answer.
* Choosing the first action is hard, but choosing the last is easier.

Think:

```text
Don't Choose First

↓

Choose Last

↓

Interval DP
```

### Similar Problems

* Matrix Chain Multiplication
* Minimum Cost to Cut a Stick
* Palindrome Partitioning
* Optimal BST

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n³)
```

### Space Complexity

```text
O(n²)
```

---

# 8. Interview Explanation

> "Choosing the first balloon to burst is difficult because its neighbors change after every operation. Instead, I reverse the perspective and assume each balloon is the last one to be burst within an interval. At that moment, its neighbors are fixed, making the transition straightforward. I define `dp[left][right]` as the maximum coins obtainable by bursting balloons between `left` and `right`, and try every possible last balloon in the interval. This Interval DP computes the answer in O(n³) time and O(n²) space."



----------------------------------------------------------------------------------------------
**Pattern 39: Catalan Numbers**
----------------------------------------------------------------------------------------------
# 95. Unique Binary Search Trees II

## 1. Problem Understanding

You are given an integer `n`.

Generate **all structurally unique Binary Search Trees (BSTs)** that store values from `1` to `n`.

Return the list of root nodes.

### Example

```text
Input:

n = 3
```

Output (5 unique BSTs)

```text
    1         1          2          3         3
     \         \        / \        /         /
      2         3      1   3      1         2
       \       /                    \       /
        3     2                      2     1
```

### Key Observation

A BST property says:

* Left subtree contains smaller values.
* Right subtree contains larger values.

So if we choose any number `i` as the root:

```text
Left subtree

↓

Values [start ... i-1]

Right subtree

↓

Values [i+1 ... end]
```

Generate all left and right subtrees, then combine every pair.

---

# 2. Brute Force Approach

## Intuition

Choose every value as the root.

For each root:

* Generate all possible left subtrees.
* Generate all possible right subtrees.
* Combine every left subtree with every right subtree.

### Why it works

Every valid BST has exactly one root, and recursively generating all left/right subtrees guarantees that all unique BSTs are produced.

### Problem

The same ranges (for example, `generate(2,4)`) are computed repeatedly.

### Complexity

**Time:** Exponential / Output-dependent

**Space:** O(n) recursion (excluding output)

---

# 3. Most Efficient Approach (Recursion + Memoization)

## Intuition

Define:

```text
generate(start, end)
```

Returns:

```text
All unique BSTs
containing values
[start...end]
```

### Base Case

If:

```text
start > end
```

Return:

```text
[null]
```

This represents an empty subtree.

### Transition

For every possible root:

```text
root = i
```

1. Generate all left trees.
2. Generate all right trees.
3. Combine every left tree with every right tree.

Memoize `(start, end)` so each range is generated only once.

---

## Example

```text
start = 1

end = 3
```

Choose:

```text
Root = 2
```

Left:

```text
1
```

Right:

```text
3
```

Combine:

```text
    2
   / \
  1   3
```

Repeat for roots `1` and `3`.

---

# 4. Java Solution

```java
class Solution {

    private Map<String, List<TreeNode>> memo = new HashMap<>();

    public List<TreeNode> generateTrees(int n) {

        if (n == 0)
            return new ArrayList<>();

        return build(1, n);
    }

    private List<TreeNode> build(int start, int end) {

        String key = start + "," + end;

        if (memo.containsKey(key))
            return memo.get(key);

        List<TreeNode> result = new ArrayList<>();

        if (start > end) {
            result.add(null);
            return result;
        }

        for (int root = start; root <= end; root++) {

            List<TreeNode> left = build(start, root - 1);
            List<TreeNode> right = build(root + 1, end);

            for (TreeNode l : left) {
                for (TreeNode r : right) {

                    TreeNode node = new TreeNode(root);
                    node.left = l;
                    node.right = r;

                    result.add(node);
                }
            }
        }

        memo.put(key, result);
        return result;
    }
}
```

---

# 5. Algorithm

1. Recursively choose every value as the root.
2. Generate all possible left subtrees.
3. Generate all possible right subtrees.
4. Combine every left-right pair with the chosen root.
5. Memoize each `(start, end)` range.
6. Return all generated trees.

---

# 6. Pattern to Identify and Remember

## Pattern

**Recursion + Interval DP / Divide and Conquer**

### Recognition

Whenever:

* Generate **all** BSTs.
* Every value can become the root.
* Combine left and right recursive results.

Think:

```text
Choose Root

↓

Generate Left

+

Generate Right

↓

Combine
```

### Similar Problems

* Unique Binary Search Trees
* Different Ways to Add Parentheses
* Burst Balloons
* Matrix Chain Multiplication

---

# 7. Complexity Analysis

### Time Complexity

```text
O(Cn × n)
```

where `Cn` is the **n-th Catalan number**, since every unique BST must be generated.

### Space Complexity

```text
O(Cn × n)
```

for storing all generated trees.

---

# 8. Interview Explanation

> "I recursively choose every value in the current range as the root. The values smaller than the root form the left subtree, and the larger values form the right subtree. I recursively generate all left and right subtrees and combine every pair. Since the same ranges are generated multiple times, I memoize each interval `(start, end)`. The complexity is dominated by the number of unique BSTs, which is the Catalan number."

---

# 96. Unique Binary Search Trees

## 1. Problem Understanding

You are given an integer `n`.

Return the **number of structurally unique BSTs** that can be formed using values `1` to `n`.

Unlike Problem 95, you only need the **count**, not the actual trees.

### Example

```text
Input:

n = 3

Output:

5
```

There are exactly five unique BSTs.

### Key Observation

Choose each value as the root.

If root is `i`:

```text
Left subtree

↓

i-1 nodes

Right subtree

↓

n-i nodes
```

The total number of trees for this root is:

```text
Left Ways × Right Ways
```

Add this for every possible root.

---

# 2. Brute Force Approach

## Intuition

Recursively choose every node as the root.

Count:

* Left BSTs.
* Right BSTs.

Multiply and add.

### Why it works

Every BST has exactly one root.

### Problem

The same subtree sizes are recomputed many times.

### Complexity

**Time:** Exponential

**Space:** O(n)

---

# 3. Most Efficient Approach (Dynamic Programming)

## Intuition

Let

```text
dp[i]
```

represent:

> Number of unique BSTs that can be formed using `i` nodes.

### Base Cases

```text
dp[0] = 1

dp[1] = 1
```

An empty tree and a single-node tree each have one valid structure.

### Transition

Choose every node as the root.

```text
dp[nodes] +=
dp[leftNodes]
*
dp[rightNodes]
```

where:

```text
leftNodes = root - 1

rightNodes = nodes - root
```

This is the **Catalan Number DP**.

---

## Example

```text
n = 3
```

Choose:

```text
Root = 1

Left = 0 nodes

Right = 2 nodes

Ways = 1 × 2 = 2
```

```text
Root = 2

Left = 1

Right = 1

Ways = 1 × 1 = 1
```

```text
Root = 3

Left = 2

Right = 0

Ways = 2 × 1 = 2
```

Total:

```text
2 + 1 + 2 = 5
```

---

# 4. Java Solution

```java
class Solution {

    public int numTrees(int n) {

        int[] dp = new int[n + 1];

        dp[0] = 1;
        dp[1] = 1;

        for (int nodes = 2; nodes <= n; nodes++) {

            for (int root = 1; root <= nodes; root++) {

                int left = root - 1;
                int right = nodes - root;

                dp[nodes] += dp[left] * dp[right];
            }
        }

        return dp[n];
    }
}
```

---

# 5. Algorithm

1. Create a DP array.
2. Initialize:

   * `dp[0] = 1`
   * `dp[1] = 1`
3. For every number of nodes:

   * Try every node as the root.
   * Multiply left and right subtree counts.
   * Add the result.
4. Return `dp[n]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming → Catalan Number**

### Recognition

Whenever:

* Count BSTs.
* Count valid parenthesizations.
* Count recursive structures.
* Choose one element as the root and split into independent left/right parts.

Think:

```text
Choose Root

↓

Left Ways

×

Right Ways

↓

Sum Over All Roots
```

### Similar Problems

* Unique BST II
* Matrix Chain Multiplication
* Different Ways to Add Parentheses
* Catalan Number problems (Valid Parentheses, Polygon Triangulation)

---

# 7. Complexity Analysis

### Time Complexity

```text
O(n²)
```

### Space Complexity

```text
O(n)
```

---

# 8. Interview Explanation

> "I use Dynamic Programming where `dp[i]` represents the number of unique BSTs that can be built using `i` nodes. For each possible root, the left and right subtrees are independent, so the number of BSTs for that root is the product of the left and right subtree counts. Summing these products over all possible roots gives the Catalan recurrence. This yields an O(n²) time and O(n) space solution."



----------------------------------------------------------------------------------------------
**Pattern 40: Longest Increasing Subsequence**
----------------------------------------------------------------------------------------------

# 300. Longest Increasing Subsequence (LIS)

## 1. Problem Understanding

Given an integer array `nums`, return the **length of the longest strictly increasing subsequence**.

A **subsequence** means elements are taken **in the same order**, but not necessarily consecutively.

Example:

```
Input:
nums = [10,9,2,5,3,7,101,18]

Output:
4

Explanation:
One LIS is:
2 → 3 → 7 → 101
```

Key observations:

* Elements cannot be rearranged.
* We may skip elements.
* Need only the **length**, not the actual subsequence.

---

# 2. Brute Force Approach

## Idea

At every index we have two choices:

* Include the current element.
* Exclude the current element.

Recursively try all possibilities while ensuring the sequence remains increasing.

### Why it works

Eventually every valid subsequence is explored, so the maximum length is found.

### Time Complexity

```
O(2^n)
```

because every element has two choices.

### Space Complexity

```
O(n)
```

(recursion stack)

### Why not optimal?

Lots of repeated computations.

---

# 3. Most Efficient Approach

## Approach

Binary Search + Greedy

Time:

```
O(n log n)
```

---

## Intuition

Instead of storing the actual LIS, maintain an array called **tails**.

`tails[i]` stores the **smallest possible ending value** of an increasing subsequence of length `i+1`.

Example:

```
nums

10
9
2
5
3
7
101
18
```

Process one by one.

```
tails

10

9

2

2 5

2 3

2 3 7

2 3 7 101

2 3 7 18
```

Notice:

```
Length = 4
```

We never needed the actual subsequence.

Replacing larger endings with smaller ones gives more opportunity for future elements.

---

## Why Binary Search?

For every new number:

If

```
num > last tail
```

append.

Else

replace the **first element ≥ num**.

Finding this position is binary search.

---

# 4. Java Solution

```java
class Solution {

    public int lengthOfLIS(int[] nums) {

        int[] tails = new int[nums.length];
        int size = 0;

        for (int num : nums) {

            int left = 0;
            int right = size;

            while (left < right) {

                int mid = left + (right - left) / 2;

                if (tails[mid] < num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            tails[left] = num;

            if (left == size) {
                size++;
            }
        }

        return size;
    }
}
```

---

# 5. Algorithm

1. Create an empty array `tails`.
2. Maintain current LIS length `size`.
3. Traverse every number.
4. Binary search in `tails`.
5. Find first position whose value ≥ current number.
6. Replace it.
7. If no such position exists, append the number.
8. Return `size`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming + Binary Search**

---

### Recognition Clues

Whenever the question asks:

* Longest Increasing Subsequence
* Increasing subsequence
* Chain problems
* Envelope nesting
* Bridges
* Increasing order after sorting

think:

```
LIS
```

If

```
n ≤ 2000
```

O(n²) DP is acceptable.

If

```
n = 10^5
```

use Binary Search LIS.

---

# 7. Complexity Analysis

Time

```
O(n log n)
```

Each element performs one binary search.

Space

```
O(n)
```

for the `tails` array.

---

# 8. Interview Explanation

A concise explanation:

> "A brute-force solution explores all subsequences, which is exponential. A DP solution improves this to O(n²) by computing the LIS ending at each index. To achieve O(n log n), I maintain an array `tails`, where `tails[i]` is the minimum possible ending value of an increasing subsequence of length `i+1`. For each number, I use binary search to find the first tail greater than or equal to it and replace it. If the number is larger than all current tails, I extend the array. The final size of `tails` equals the length of the LIS."

---

When you're ready, the next problem is **1235. Maximum Profit in Job Scheduling**, which uses **sorting + binary search + dynamic programming (weighted interval scheduling)** and is a common follow-up after mastering LIS.


# 1235. Maximum Profit in Job Scheduling

## 1. Problem Understanding

You are given three arrays:

* `startTime[i]` → Start time of the ith job
* `endTime[i]` → End time of the ith job
* `profit[i]` → Profit earned from the ith job

You need to schedule **non-overlapping jobs** such that the **total profit is maximized**.

**Note:** If one job ends at time `X` and another starts at time `X`, they **do not overlap** and both can be scheduled.

### Example

```text
Input:
startTime = [1,2,3,3]
endTime   = [3,4,5,6]
profit    = [50,10,40,70]

Output:
120

Explanation:
Choose:
Job1 (1 → 3, profit 50)
Job4 (3 → 6, profit 70)

Total = 120
```

### Key Observations

* We cannot choose overlapping jobs.
* Choosing the locally highest-profit job is **not** always optimal.
* This is a classic **Weighted Interval Scheduling** problem.

---

# 2. Brute Force Approach

## Idea

For every job:

1. Take the current job and recursively find the next non-overlapping job.
2. Skip the current job.
3. Return the maximum of the two choices.

### Why it works

Every valid combination of compatible jobs is explored.

### Time Complexity

```text
O(2^n)
```

### Space Complexity

```text
O(n)
```

(recursion stack)

### Why not optimal?

Many subproblems are recomputed multiple times.

---

# 3. Most Efficient Approach

## Approach

**Sorting + Dynamic Programming + Binary Search**

### Intuition

Each job gives two choices:

### Option 1

Skip the current job.

```text
profit = DP(next job)
```

### Option 2

Take the current job.

Then jump directly to the **next job whose start time is >= current job's end time**.

```text
profit = currentProfit + DP(nextCompatibleJob)
```

Take the maximum.

---

## Why Binary Search?

After sorting jobs by start time:

Suppose we are at

```text
Job:
start = 2
end = 5
```

Instead of scanning all remaining jobs, binary search finds

```text
First job with

start >= 5
```

This reduces

```text
O(n)
```

to

```text
O(log n)
```

---

## DP State

```text
dp[i]

=

Maximum profit starting from job i
```

Transition:

```text
dp[i] = max(
    skipCurrent,
    currentProfit + dp[nextCompatible]
)
```

---

# 4. Java Solution

```java
import java.util.*;

class Solution {

    class Job {
        int start;
        int end;
        int profit;

        Job(int s, int e, int p) {
            start = s;
            end = e;
            profit = p;
        }
    }

    int[] dp;
    Job[] jobs;

    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {

        int n = startTime.length;

        jobs = new Job[n];

        for (int i = 0; i < n; i++) {
            jobs[i] = new Job(startTime[i], endTime[i], profit[i]);
        }

        Arrays.sort(jobs, (a, b) -> a.start - b.start);

        dp = new int[n];
        Arrays.fill(dp, -1);

        return solve(0);
    }

    private int solve(int index) {

        if (index >= jobs.length)
            return 0;

        if (dp[index] != -1)
            return dp[index];

        int next = binarySearch(jobs[index].end);

        int take = jobs[index].profit + solve(next);

        int skip = solve(index + 1);

        return dp[index] = Math.max(take, skip);
    }

    private int binarySearch(int target) {

        int left = 0;
        int right = jobs.length;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (jobs[mid].start < target)
                left = mid + 1;
            else
                right = mid;
        }

        return left;
    }
}
```

---

# 5. Algorithm

1. Create a `Job` object for every job.
2. Sort jobs by **start time**.
3. Use DP where:

   * `dp[i]` = maximum profit starting from job `i`.
4. For every job:

   * Binary search the next compatible job.
   * Compute:

     * Take current job.
     * Skip current job.
5. Store the maximum in DP.
6. Return `dp[0]`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Dynamic Programming + Binary Search**

Also known as:

**Weighted Interval Scheduling**

---

### Recognition Clues

If the problem contains phrases like:

* Jobs
* Meetings
* Events
* Projects
* Intervals
* Profit
* Non-overlapping
* Maximum earnings
* Scheduling

Think immediately:

```text
Sort
+
Binary Search
+
DP
```

---

### Similar Problems

* 1235. Maximum Profit in Job Scheduling
* Weighted Interval Scheduling
* Maximum Earnings From Taxi
* Maximum Number of Events II
* Russian Doll Envelopes (sorting + optimization, though solved with LIS)

---

# 7. Complexity Analysis

### Time Complexity

Sorting:

```text
O(n log n)
```

DP:

```text
n states
```

Each state performs one binary search.

```text
O(log n)
```

Overall:

```text
O(n log n)
```

---

### Space Complexity

DP array:

```text
O(n)
```

Recursion stack:

```text
O(n)
```

Total:

```text
O(n)
```

---

# 8. Interview Explanation

A clear explanation to the interviewer:

> "A brute-force solution recursively tries taking or skipping each job, but that results in exponential time due to repeated subproblems. To optimize, I first sort the jobs by their start time. For each job, I have two choices: skip it, or take it and then jump to the next compatible job. Since the jobs are sorted, I can locate the next non-overlapping job using binary search instead of a linear scan. I memoize the maximum profit starting from each index, giving an overall time complexity of **O(n log n)** and space complexity of **O(n)**."

### Common Follow-up Questions

**Q. Why sort by start time?**

* It allows binary searching for the next compatible job based on its start time.

**Q. Can we sort by end time instead?**

* Yes. An iterative DP variant sorts by end time, but the recursive memoized solution is more naturally expressed when sorting by start time.

**Q. Why use binary search instead of scanning?**

* Scanning for the next compatible job is (O(n)) per state, leading to (O(n^2)). Binary search reduces it to (O(\log n)), resulting in an overall (O(n \log n)) solution.


----------------------------------------------------------------------------------------------
**Pattern 41: Stock problems**
----------------------------------------------------------------------------------------------

# 121. Best Time to Buy and Sell Stock (LeetCode 121)

**Difficulty:** ★★★☆☆

## 1. Problem Understanding

You are given an array `prices` where `prices[i]` is the stock price on day `i`.

You may complete **only one transaction**, i.e.:

* Buy once
* Sell once
* Buy before selling

Return the **maximum profit**. If no profit is possible, return `0`.

**Example**

```
Input:
[7,1,5,3,6,4]

Output:
5

Explanation:
Buy at 1
Sell at 6
Profit = 5
```

---

# 2. Brute Force Approach

## Idea

Try every possible buying day.

For each buying day, try every possible selling day after it.

Keep track of the maximum profit.

### Why it works

Since every buy-sell pair is examined, the maximum profit is guaranteed to be found.

### Complexity

* **Time:** O(n²)
* **Space:** O(1)

---

# 3. Most Efficient Approach

## Intuition

To maximize profit:

```
Profit = Selling Price - Buying Price
```

Instead of checking all previous prices every time, maintain the **minimum price seen so far** while traversing the array.

At each day:

* Update minimum buying price.
* Calculate profit if sold today.
* Update maximum profit.

Only one traversal is required.

---

## Optimal Algorithm

Maintain:

```
minPrice
maxProfit
```

For every price:

```
minPrice = minimum(minPrice, price)

profit = price - minPrice

maxProfit = maximum(maxProfit, profit)
```

---

# 4. Java Solution

```java
class Solution {
    public int maxProfit(int[] prices) {

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {

            if (price < minPrice) {
                minPrice = price;
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }

        return maxProfit;
    }
}
```

---

# 5. Algorithm

1. Initialize `minPrice` as infinity.
2. Initialize `maxProfit = 0`.
3. Traverse the prices array.
4. Update the minimum price seen so far.
5. Calculate profit if sold today.
6. Update maximum profit.
7. Return maximum profit.

---

# 6. Pattern to Identify and Remember

## Pattern

**Running Minimum**

### Recognition

Whenever the problem asks:

* Buy before sell
* Maximum difference
* Largest increase
* Best single transaction

Think:

> Maintain the minimum value seen so far.

---

# 7. Complexity Analysis

**Time Complexity**

```
O(n)
```

Only one traversal.

**Space Complexity**

```
O(1)
```

Only two variables.

---

# 8. Interview Explanation

> I first considered checking every buy-sell pair, which takes O(n²). Since the selling day always comes after the buying day, I realized I only need the minimum stock price seen so far. While traversing the array once, I continuously update the minimum buying price and compute the profit if I sell on the current day. This reduces the time complexity to O(n) with constant extra space.

---

# 122. Best Time to Buy and Sell Stock II (LeetCode 122)

**Difficulty:** ★★★☆☆

## 1. Problem Understanding

You are given daily stock prices.

You may complete **unlimited transactions**, but:

* Buy before selling.
* You cannot hold multiple stocks simultaneously.

Return the **maximum total profit**.

**Example**

```
Input:
[7,1,5,3,6,4]

Output:
7

Explanation

Buy at 1
Sell at 5
Profit = 4

Buy at 3
Sell at 6
Profit = 3

Total = 7
```

---

# 2. Brute Force Approach

## Idea

Explore every possible sequence of buying and selling using recursion/backtracking.

### Why it works

It considers all valid transaction combinations, ensuring the optimal profit is found.

### Complexity

* **Time:** Exponential (approximately O(2ⁿ))
* **Space:** O(n) (recursion stack)

---

# 3. Most Efficient Approach

## Intuition

Whenever the price increases from one day to the next, you can safely take that profit.

For example:

```
1 → 5 → 8

Profit

(5-1) + (8-5)

= 7

Same as

8-1
```

Therefore, instead of finding global valleys and peaks, simply add every positive price difference.

---

## Greedy Observation

If

```
prices[i] > prices[i-1]
```

then add

```
prices[i] - prices[i-1]
```

---

# 4. Java Solution

```java
class Solution {

    public int maxProfit(int[] prices) {

        int profit = 0;

        for (int i = 1; i < prices.length; i++) {

            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1];
            }
        }

        return profit;
    }
}
```

---

# 5. Algorithm

1. Initialize `profit = 0`.
2. Traverse the array from index 1.
3. If today's price is greater than yesterday's price:

   * Add the difference to profit.
4. Continue until the end.
5. Return the total profit.

---

# 6. Pattern to Identify and Remember

## Pattern

**Greedy**

### Recognition

Look for phrases like:

* Unlimited transactions
* Buy and sell multiple times
* Maximize cumulative profit
* No restriction on the number of transactions (except not holding multiple stocks)

The key insight is that every upward price movement contributes to the optimal answer.

---

# 7. Complexity Analysis

**Time Complexity**

```
O(n)
```

Single traversal.

**Space Complexity**

```
O(1)
```

Only one variable is used.

---

# 8. Interview Explanation

> A recursive approach can explore all transaction combinations but is exponential. The key greedy observation is that every increase between consecutive days contributes to the maximum achievable profit. Instead of waiting for a global peak, I accumulate every positive price difference. This effectively captures the total profit from all increasing segments in a single pass, resulting in O(n) time and O(1) space.

---

These three problems are all variations of the **Stock DP** pattern. The key is to realize they all use the **same state machine**, with only the constraints changing.

| Problem | Transactions | Extra Constraint | Pattern                        |
| ------- | ------------ | ---------------- | ------------------------------ |
| **121** | 1            | None             | Greedy                         |
| **122** | Unlimited    | None             | Greedy                         |
| **123** | At most 2    | None             | DP (State Machine)             |
| **188** | At most k    | None             | DP (Generalized State Machine) |
| **309** | Unlimited    | 1-day cooldown   | DP (State Machine)             |

---

# 123. Best Time to Buy and Sell Stock III

## 1. Problem Understanding

You may complete **at most two transactions**.

Rules:

* Buy → Sell = 1 transaction.
* Cannot hold multiple stocks simultaneously.
* Maximize total profit.

Example:

```text
prices = [3,3,5,0,0,3,1,4]

Output = 6

Buy 0 Sell 3
Buy 1 Sell 4
```

---

## 2. Brute Force Approach

Try every possible first transaction.

For each first transaction:

* Try every possible second transaction.

Take maximum.

### Complexity

Time:

```text
O(n²)
```

or worse depending on implementation.

Not suitable.

---

# 3. Most Efficient Approach

## DP State

We need three things:

* Current day
* Buy/Sell state
* Remaining transactions

State:

```text
dp[day][buy][transactionsLeft]
```

Meaning:

Maximum profit from this day onward.

---

### Transitions

If we can buy:

```text
Buy

-price + solve(next day, sell, transactions)
```

or

```text
Skip
```

If we have stock:

```text
Sell

price + solve(next day, buy, transactions-1)
```

or

```text
Hold
```

---

## Java Solution

```java
class Solution {

    Integer[][][] dp;
    int[] prices;

    public int maxProfit(int[] prices) {

        this.prices = prices;
        dp = new Integer[prices.length][2][3];

        return dfs(0, 1, 2);
    }

    int dfs(int day, int buy, int trans) {

        if (day == prices.length || trans == 0)
            return 0;

        if (dp[day][buy][trans] != null)
            return dp[day][buy][trans];

        int ans;

        if (buy == 1) {

            ans = Math.max(

                    -prices[day] + dfs(day + 1, 0, trans),

                    dfs(day + 1, 1, trans)

            );

        } else {

            ans = Math.max(

                    prices[day] + dfs(day + 1, 1, trans - 1),

                    dfs(day + 1, 0, trans)

            );
        }

        return dp[day][buy][trans] = ans;
    }
}
```

---

## Pattern

DP State Machine

---

## Complexity

Time

```text
O(n)
```

States:

```text
n × 2 × 2
```

Space

```text
O(n)
```

---

## Interview Explanation

> We cannot greedily decide transactions because two transactions interact. The DP state consists of the current day, whether we can buy or must sell, and the remaining transactions. At each state we either perform the action (buy/sell) or skip it. Memoization avoids recomputation, resulting in O(n) time.

---

# 188. Best Time to Buy and Sell Stock IV

## Problem Understanding

Exactly the same as 123 except

Instead of

```text
2 transactions
```

we have

```text
k transactions
```

---

## Key Idea

Same DP.

Only change

```text
2
```

to

```text
k
```

State

```text
dp[day][buy][k]
```

Transition remains identical.

---

## Java Solution

```java
class Solution {

    Integer[][][] dp;
    int[] prices;

    public int maxProfit(int k, int[] prices) {

        this.prices = prices;

        dp = new Integer[prices.length][2][k + 1];

        return dfs(0, 1, k);
    }

    int dfs(int day, int buy, int k) {

        if (day == prices.length || k == 0)
            return 0;

        if (dp[day][buy][k] != null)
            return dp[day][buy][k];

        if (buy == 1) {

            return dp[day][buy][k] = Math.max(

                    -prices[day] + dfs(day + 1, 0, k),

                    dfs(day + 1, 1, k)

            );

        }

        return dp[day][buy][k] = Math.max(

                prices[day] + dfs(day + 1, 1, k - 1),

                dfs(day + 1, 0, k)

        );
    }
}
```

---

## Complexity

Time

```text
O(n × k)
```

Space

```text
O(n × k)
```

---

## Recognition

Whenever the question says

* At most k transactions
* Maximum profit

Immediately think

```text
Day
+
Buy/Sell
+
Transactions Left
```

---

# 309. Best Time to Buy and Sell Stock with Cooldown

## Problem Understanding

Unlimited transactions.

But after selling

```text
Must wait one day
```

before buying again.

---

## Example

```text
prices

1 2 3 0 2
```

Profit

```text
Buy 1

Sell 3

Cooldown

Buy 0

Sell 2
```

Total

```text
3
```

---

# Most Efficient Approach

State

```text
dp[day][buy]
```

Difference:

After selling

Instead of

```text
day+1
```

Go to

```text
day+2
```

because of cooldown.

Transition

Buy

```text
-price + solve(day+1,sell)
```

Sell

```text
price + solve(day+2,buy)
```

---

## Java Solution

```java
class Solution {

    Integer[][] dp;
    int[] prices;

    public int maxProfit(int[] prices) {

        this.prices = prices;

        dp = new Integer[prices.length][2];

        return dfs(0,1);
    }

    int dfs(int day,int buy){

        if(day>=prices.length)
            return 0;

        if(dp[day][buy]!=null)
            return dp[day][buy];

        if(buy==1){

            return dp[day][buy]=Math.max(

                    -prices[day]+dfs(day+1,0),

                    dfs(day+1,1)

            );
        }

        return dp[day][buy]=Math.max(

                prices[day]+dfs(day+2,1),

                dfs(day+1,0)

        );
    }
}
```

---

## Complexity

Time

```text
O(n)
```

Space

```text
O(n)
```

---

# Stock DP Cheat Sheet (Interview Pattern)

| Problem                                                       | DP State        | Special Rule                     |
| ------------------------------------------------------------- | --------------- | -------------------------------- |
| **121**                                                       | Running minimum | One transaction (Greedy)         |
| **122**                                                       | None            | Unlimited transactions (Greedy)  |
| **123**                                                       | `(day, buy, 2)` | At most 2 transactions           |
| **188**                                                       | `(day, buy, k)` | At most k transactions           |
| **309**                                                       | `(day, buy)`    | After selling, move to `day + 2` |
| **714. Best Time to Buy and Sell Stock with Transaction Fee** | `(day, buy)`    | Subtract fee when selling        |

### Interview Recognition Rule

When you see **stock buy/sell** problems, identify what constraint changes:

* **One transaction** → Greedy (track minimum price).
* **Unlimited transactions** → Greedy (sum all positive gains).
* **Limited transactions (`k`)** → DP with state `(day, buy, transactionsLeft)`.
* **Cooldown** → DP, but selling advances to `day + 2`.
* **Transaction fee** → DP, subtract the fee when selling.

This framework covers nearly every stock-buy/sell variant asked in coding interviews.
