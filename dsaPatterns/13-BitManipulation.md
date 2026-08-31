Pattern 70: Bitwise XOR Finding Single/Missing Number

# Pattern 70: Bitwise XOR – Finding Single/Missing Number

This pattern is based on one of the most important properties of the XOR (`^`) operator. It is frequently used when numbers appear multiple times except for one unique number or when a number is missing from a sequence.

---

# Core XOR Properties

```java
a ^ a = 0
a ^ 0 = a
a ^ b ^ a = b
```

### Example

```java
2 ^ 3 ^ 2

= (2 ^ 2) ^ 3
= 0 ^ 3
= 3
```

Since duplicate numbers cancel each other out, XOR naturally leaves behind the unique element.

---

# How to Identify This Pattern Quickly

Look for keywords like:

* "Every element appears twice except one"
* "Find the unique number"
* "Find the missing number"
* "One character was added"
* "Constant space required"
* "Linear time solution"

### Quick Memory Trick

> XOR removes duplicates automatically. Whatever doesn't have a pair remains in the answer.

---

# 136. Single Number

## Problem Understanding

Given an integer array where every element appears exactly twice except for one element, find that single element.

### Example

```text
Input: [
    4,
    1,
    2,
    1,
    2
]
Output: 4
```

---

## Brute Force Approach Summary

For every number, count its occurrences.

If frequency equals 1, return that number.

### Time Complexity

```text
O(n²)
```

### Space Complexity

```text
O(1)
```

---

## Most Efficient Approach (XOR)

### Intuition

Since duplicate numbers cancel each other:

```java
a ^ a = 0
```

Only the unique number remains after XORing all elements.

---

## Algorithm

1. Initialize result = 0.
2. Traverse the array.
3. XOR each element with result.
4. Return result.

---

## Java Code

```java
class Solution {
    public int singleNumber(int[] nums) {
        int result = 0;

        for (int num : nums) {
            result ^= num;
        }

        return result;
    }
}
```

---

## Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(1)
```

---

## Interview Explanation

> Since every number appears twice except one, XOR is ideal because identical numbers cancel each other out. By XORing all elements, all duplicate pairs become zero, and only the unique number remains. This gives an O(n) solution with O(1) extra space.

---

# 137. Single Number II

## Problem Understanding

Every element appears three times except one element which appears exactly once.

Find that unique element.

### Example

```text
Input: [
    2,
    2,
    3,
    2
]
Output: 3
```

---

## Brute Force Approach Summary

Use a HashMap to count frequencies.

Return the number whose frequency is 1.

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(n)
```

---

## Most Efficient Approach (Bit Counting)

### Intuition

For each bit position (0–31):

* Count how many numbers have that bit set.
* Numbers appearing three times contribute multiples of 3.
* The remainder identifies the unique number.

---

## Algorithm

1. Initialize answer = 0.
2. For each bit position:

   * Count set bits.
3. If count % 3 != 0:

   * Set that bit in answer.
4. Return answer.

---

## Java Code

```java
class Solution {
    public int singleNumber(int[] nums) {
        int result = 0;

        for (int i = 0; i < 32; i++) {

            int count = 0;

            for (int num : nums) {

                if (((num >> i) & 1) == 1) {
                    count++;
                }
            }

            if (count % 3 != 0) {
                result |= (1 << i);
            }
        }

        return result;
    }
}
```

---

## Complexity Analysis

### Time Complexity

```text
O(32 × n) = O(n)
```

### Space Complexity

```text
O(1)
```

---

## Pattern to Remember

When:

```text
Every number appears k times except one
```

Think:

```text
Bit Counting + Modulo k
```

---

## Interview Explanation

> XOR alone cannot solve this because numbers appear three times rather than twice. Instead, we count set bits at each position. Since repeating numbers contribute multiples of three, taking modulo 3 removes them and reconstructs the unique number.

---

# 268. Missing Number

## Problem Understanding

Given an array containing distinct numbers from:

```text
[
    0, n
]
```

one number is missing.

Find the missing number.

### Example

```text
Input: [
    3,
    0,
    1
]
Output: 2
```

---

## Brute Force Approach Summary

For each number from 0 to n, search the array.

### Time Complexity

```text
O(n²)
```

### Space Complexity

```text
O(1)
```

---

## Most Efficient Approach (XOR)

### Intuition

XOR all indices and all numbers.

Matching values cancel each other.

Only the missing number remains.

---

## Algorithm

1. Initialize result = n.
2. Traverse array.
3. XOR index and array value.
4. Return result.

---

## Java Code

```java
class Solution {
    public int missingNumber(int[] nums) {

        int result = nums.length;

        for (int i = 0; i < nums.length; i++) {
            result ^= i;
            result ^= nums[i
            ];
        }

        return result;
    }
}
```

---

## Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(1)
```

---

## Pattern to Remember

```text
Numbers from 0 to n
One number missing
```

Immediately think:

```text
XOR or Sum Formula
```

XOR avoids overflow and uses constant space.

---

## Interview Explanation

> The array contains all numbers from 0 to n except one. By XORing all indices and array values, every matching number cancels itself. The only value left after all cancellations is the missing number.

---

# 389. Find the Difference

## Problem Understanding

String `t` is formed by shuffling string `s` and adding one extra character.

Find the extra character.

### Example

```text
s = "abcd"
t = "abcde"

Output = 'e'
```

---

## Brute Force Approach Summary

Count character frequencies using a HashMap.

Find the character whose count differs.

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(26)
```

---

## Most Efficient Approach (XOR)

### Intuition

All matching characters cancel.

The extra character remains.

---

## Algorithm

1. Initialize result = 0.
2. XOR all characters from s.
3. XOR all characters from t.
4. Convert result back to character.

---

## Java Code

```java
class Solution {
    public char findTheDifference(String s, String t) {

        char result = 0;

        for (char c : s.toCharArray()) {
            result ^= c;
        }

        for (char c : t.toCharArray()) {
            result ^= c;
        }

        return result;
    }
}
```

---

## Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(1)
```

---

## Interview Explanation

> Since string t contains all characters of s plus one extra character, XOR is a natural fit. Every matching character cancels itself, leaving only the additional character. This provides an O(n) solution with constant extra space.

---

# Master Recognition Guide for XOR Pattern

| Problem Clue                           | Pattern                 |
| -------------------------------------- | ----------------------- |
| Every element appears twice except one | XOR                     |
| Find unique number among duplicates    | XOR                     |
| Missing number in range 0...n          | XOR                     |
| One extra character added              | XOR                     |
| Duplicate pairs cancel each other      | XOR                     |
| Constant space required                | XOR                     |
| Numbers appear k times except one      | Bit Counting + Modulo k |

### Interview Shortcut

When you see:

```text
Duplicates cancel out
Unique element remains
```

Think immediately:

```text
XOR (^)
```

Because:

```java
a ^ a = 0
a ^ 0 = a
```

This is the foundation behind **Single Number, Missing Number, Find the Difference, and many bit manipulation interview questions**.



----------------------------------------------------------------------------------------------
Pattern 71:Bitwise AND - Counting Set Bits 
----------------------------------------------------------------------------------------------

# Pattern 71: Bitwise AND – Counting Set Bits (Hamming Weight)

This pattern revolves around using the **Bitwise AND (`&`)** operator to inspect individual bits and efficiently count the number of set bits (`1`s) in a binary representation.

It is commonly used in:

* Counting set bits
* Checking powers of two
* Hamming Distance problems
* Bit Manipulation optimization questions

---

# Core Bitwise AND Properties

```java
1 & 1 = 1
1 & 0 = 0
0 & 1 = 0
0 & 0 = 0
```

### Most Important Trick

```java
n & (n - 1)
```

removes the **rightmost set bit**.

### Example

```java
n = 12

Binary: 1100

n - 1: 1011

1100
&
1011
----
1000
```

The rightmost `1` is removed.

This is the foundation behind many bit manipulation interview problems.

---

# How to Identify This Pattern Quickly

Look for clues such as:

* Count number of 1s in binary representation
* Hamming Weight
* Power of Two
* Count differing bits
* Optimize bit counting
* Constant space requirement

### Quick Memory Trick

> Whenever you need to count set bits efficiently, think of repeatedly removing the rightmost set bit using:
>
> `n = n & (n - 1)`

---

# 191. Number of 1 Bits

## Problem Understanding

Given an unsigned integer, return the number of set bits (`1`s) in its binary representation.

### Example

```text
Input: 11

Binary: 1011

Output: 3
```

---

## Brute Force Approach Summary

Check all 32 bit positions.

For every position:

```java
(num >> i) & 1
```

Count how many bits are set.

### Time Complexity

```text
O(32)
```

### Space Complexity

```text
O(1)
```

---

## Most Efficient Approach (Brian Kernighan Algorithm)

### Intuition

Every operation:

```java
n = n & (n - 1)
```

removes one set bit.

So instead of checking all 32 bits, we only process existing set bits.

---

## Algorithm

1. Initialize count = 0.
2. While n is not 0:

   * Perform `n = n & (n - 1)`
   * Increment count.
3. Return count.

---

## Java Code

```java
public class Solution {
    public int hammingWeight(int n) {

        int count = 0;

        while (n != 0) {
            n = n & (n - 1);
            count++;
        }

        return count;
    }
}
```

---

## Complexity Analysis

### Time Complexity

```text
O(number of set bits)
```

Worst Case:

```text
O(32)
```

### Space Complexity

```text
O(1)
```

---

## Pattern to Identify & Remember Quickly

### Recognition Clues

* Count 1s in binary
* Hamming Weight
* Population Count

### Memory Trick

> Every iteration removes one set bit.

```java
n &= (n - 1);
```

---

## Interview Explanation

> A brute-force solution checks all 32 bit positions. A more efficient approach uses Brian Kernighan's algorithm. The expression `n & (n - 1)` removes the rightmost set bit in each iteration. Therefore, the loop runs only as many times as there are set bits, making it highly efficient while using constant extra space.

---

# 231. Power of Two

## Problem Understanding

Given an integer `n`, determine whether it is a power of two.

### Examples

```text
Input: 16
Output: true

Input: 18
Output: false
```

---

## Key Observation

A power of two contains exactly one set bit.

### Examples

```text
1  -> 0001
2  -> 0010
4  -> 0100
8  -> 1000
16 -> 10000
```

Only one bit is set.

---

## Brute Force Approach Summary

Repeatedly divide by 2 until:

```text
n == 1
```

### Time Complexity

```text
O(log n)
```

### Space Complexity

```text
O(1)
```

---

## Most Efficient Approach

### Intuition

For a power of two:

```java
n & (n - 1)
```

becomes zero because the only set bit gets removed.

Example:

```text
8 = 1000

7 = 0111

1000
&
0111
----
0000
```

---

## Algorithm

1. If n <= 0 return false.
2. Compute:

   ```java
   n & (n - 1)
   ```
3. If result is 0, return true.
4. Otherwise return false.

---

## Java Code

```java
class Solution {

    public boolean isPowerOfTwo(int n) {

        if (n <= 0) {
            return false;
        }

        return (n & (n - 1)) == 0;
    }
}
```

---

## Complexity Analysis

### Time Complexity

```text
O(1)
```

### Space Complexity

```text
O(1)
```

---

## Pattern to Identify & Remember Quickly

### Recognition Clues

* Power of Two
* Exactly one set bit
* Binary representation question

### Memory Trick

```java
(n & (n - 1)) == 0
```

means:

> "Only one bit was set."

---

## Interview Explanation

> A power of two always contains exactly one set bit. The expression `n & (n - 1)` removes the rightmost set bit. If the number is a power of two, removing that bit results in zero. Therefore, after checking that n is positive, we simply test whether `(n & (n - 1)) == 0`.

---

# 477. Total Hamming Distance

## Problem Understanding

Given an array of integers, calculate the sum of Hamming distances for every pair.

### Hamming Distance

The Hamming distance between two numbers is the number of bit positions where they differ.

### Example

```text
4 = 100
14 = 1110

Distance = 2
```

---

## Brute Force Approach Summary

Compare every pair.

For each pair:

```java
a ^ b
```

Count set bits.

### Time Complexity

```text
O(n² × 32)
```

### Space Complexity

```text
O(1)
```

Not feasible for large inputs.

---

## Most Efficient Approach (Bit Contribution Method)

### Intuition

Instead of comparing pairs directly:

Process one bit position at a time.

For each bit:

* Count numbers having bit = 1
* Count numbers having bit = 0

Every:

```text
1 - 0 pair
```

contributes exactly one Hamming distance.

Contribution:

```text
ones × zeros
```

---

### Example

```text
nums = [
    4,
    14,
    2
]

Bit Position 1: 4  -> 0
14 -> 1
2  -> 1

ones = 2
zeros = 1

Contribution = 2 × 1 = 2
```

Add contributions from all 32 bits.

---

## Algorithm

1. Initialize totalDistance = 0.
2. For every bit position 0 to 31:

   * Count set bits.
   * zeros = n - ones
   * Add:

     ```text
     ones × zeros
     ```
3. Return totalDistance.

---

## Java Code

```java
class Solution {

    public int totalHammingDistance(int[] nums) {

        int totalDistance = 0;
        int n = nums.length;

        for (int bit = 0; bit < 32; bit++) {

            int ones = 0;

            for (int num : nums) {

                if (((num >> bit) & 1) == 1) {
                    ones++;
                }
            }

            int zeros = n - ones;

            totalDistance += ones * zeros;
        }

        return totalDistance;
    }
}
```

---

## Complexity Analysis

### Time Complexity

```text
O(32 × n)
=
O(n)
```

### Space Complexity

```text
O(1)
```

---

## Pattern to Identify & Remember Quickly

### Recognition Clues

* Total Hamming Distance
* Sum of pair differences
* Binary bit contributions
* Pair counting optimization

### Memory Trick

Instead of:

```text
Compare pairs
```

Think:

```text
Count contribution of each bit
```

Formula:

```java
ones * zeros
```

---

## Interview Explanation

> A brute-force solution compares every pair and calculates their Hamming distance, resulting in O(n²) complexity. To optimize, we process one bit position at a time. For a given bit, if there are `ones` numbers with that bit set and `zeros` numbers without it, each `(one, zero)` combination contributes exactly one to the total Hamming distance. Therefore, the contribution of that bit is `ones × zeros`. Summing this across all 32 bit positions yields an O(n) solution with constant extra space.

---

# Master Recognition Guide for Bitwise AND Pattern

| Problem Clue             | Pattern          |
| ------------------------ | ---------------- |
| Count set bits           | Brian Kernighan  |
| Hamming Weight           | Bit Counting     |
| Power of Two             | `n & (n - 1)`    |
| Remove rightmost set bit | `n & (n - 1)`    |
| Total Hamming Distance   | Bit Contribution |
| Binary optimization      | Bitwise AND      |

## Interview Shortcut

When you see:

```text
Count 1s
Power of Two
Bit Difference
```

Immediately think:

```java
n & (n - 1)
```

because it efficiently removes the rightmost set bit and forms the basis of many high-frequency bit manipulation interview questions.


----------------------------------------------------------------------------------------------
Pattern 72: Bitwise DP - Counting Bits Optimization	
----------------------------------------------------------------------------------------------

# Pattern 72: Bitwise DP – Counting Bits Optimization

This pattern combines **Bit Manipulation** with **Dynamic Programming**.

Instead of calculating set bits repeatedly for every number, we reuse previously computed results using DP relations based on bit properties.

Common applications:

* Counting bits from `0 → n`
* State Compression DP
* Bitmask DP
* Subset Optimization Problems
* XOR Prefix Optimization

---

# Core Bitwise DP Idea

Suppose we already know:

```java id="r2vr74"
dp[x
] = number of set bits in x
```

Then:

```java id="4qu0gi"
dp[i
] = dp[i >> 1
] + (i & 1)
```

because:

* `i >> 1` removes the last bit.
* `(i & 1)` tells whether the last bit is set.

### Example

```text id="skpgpj"
i = 13

Binary: 1101

i >> 1 = 110 = 6

dp[
    13
]
=
dp[
    6
] + 1
=
2 + 1
=
3
```

This converts repeated bit counting into DP.

---

# How to Identify This Pattern Quickly

Look for clues such as:

* Count bits for all numbers from 0 to n
* Bitmask DP
* State Compression DP
* Subset traversal
* Repeated bit calculations
* Optimize exponential state transitions

### Quick Memory Trick

> If answers for smaller numbers can help compute answers for larger numbers using bit operations, think **Bitwise DP**.

---

# 338. Counting Bits

## Problem Understanding

Given an integer `n`, return an array where:

```text id="7j0sh4"
answer[i
]
=
number of set bits in i
```

for all:

```text id="nfkhaw"0 ≤ i ≤ n
```

### Example

```text id="39psv0"
Input: n = 5

Output: [
    0,
    1,
    1,
    2,
    1,
    2
]
```

---

## Brute Force Approach Summary

For every number:

* Count set bits individually.
* Use Brian Kernighan Algorithm.

### Time Complexity

```text id="e4i7a7"
O(n × 32)
```

### Space Complexity

```text id="ykmj53"
O(1)
```

---

## Most Efficient Approach (Bitwise DP)

### Intuition

For every number:

```java id="v4a8ob"
dp[i
] = dp[i >> 1
] + (i & 1)
```

Explanation:

* Right shift removes last bit.
* Last bit contributes either 0 or 1.

---

## Algorithm

1. Create dp array of size n+1.
2. Set dp[
    0
] = 0.
3. For every number from 1 to n:

   * Compute:

     ```java
     dp[i
] = dp[i >> 1
] + (i & 1);
     ```
4. Return dp.

---

## Java Code

```java id="i6g0ix"
class Solution {

    public int[] countBits(int n) {

        int[] dp = new int[n + 1
        ];

        for (int i = 1; i <= n; i++) {
            dp[i
            ] = dp[i >> 1
            ] + (i & 1);
        }

        return dp;
    }
}
```

---

## Complexity Analysis

### Time Complexity

```text id="z0dn5g"
O(n)
```

### Space Complexity

```text id="i42uvd"
O(n)
```

---

## Pattern to Identify & Remember Quickly

### Recognition Clues

* Count bits for every number
* Range 0 → n
* Repeated bit calculations

### Memory Trick

```java id="6p6nrs"
dp[i
] = dp[i/2
] + lastBit
```

or

```java id="s3r6ek"
dp[i
] = dp[i >> 1
] + (i & 1)
```

---

## Interview Explanation

> A brute-force solution counts set bits independently for every number. Since many computations overlap, we use dynamic programming. By removing the least significant bit using a right shift, we reuse the previously computed answer for `i >> 1`. The last bit contributes either 0 or 1, leading to the recurrence `dp[i
] = dp[i >> 1
] + (i & 1)`. This reduces the overall complexity to O(n).

---

# 1494. Parallel Courses II

## Problem Understanding

There are:

* `n` courses
* prerequisite relationships
* at most `k` courses can be taken per semester

Find the minimum number of semesters required to complete all courses.

---

## Why This Belongs to Bitwise DP

The state is:

```text id="z1ovzm"
Which courses are already completed?
```

Represent that state using a bitmask.

Example:

```text id="4y1qk6"
n = 4

1011
```

means:

```text id="kg9cbp"
Course 1 completed
Course 2 completed
Course 4 completed
```

---

## Brute Force Approach Summary

Try every possible course selection semester by semester.

Huge number of combinations.

### Time Complexity

```text id="e4kyg8"
Exponential
```

Not feasible.

---

## Most Efficient Approach

### Pattern

```text id="bl6h2n"
Bitmask DP + BFS
```

or

```text id="qzj06z"
State Compression DP
```

---

## Intuition

State:

```java id="r0o7q8"
mask
```

where:

```text id="yrmp2j"
mask bit = 1
```

means course completed.

For each state:

1. Find available courses.
2. Generate valid subsets of size ≤ k.
3. Move to next state.
4. Use BFS/DP to minimize semesters.

---

## State Definition

```java id="rvbhw6"
dp[mask
]
```

=

```text id="g9pvkm"
minimum semesters needed
```

to reach that state.

---

## Complexity Analysis

### Time Complexity

```text id="vmmnjs"
O(2ⁿ × n)
```

### Space Complexity

```text id="dgk9n4"
O(2ⁿ)
```

---

## Pattern to Identify & Remember Quickly

### Recognition Clues

* n ≤ 15
* Choose subsets
* Course scheduling
* State of completed items

### Memory Trick

Whenever:

```text id="vjlwmc"
n ≤ 15 or 20
```

and states represent:

```text id="7sjlrx"
completed/not completed
```

Think:

```text id="u8kgcm"
Bitmask DP
```

---

## Interview Explanation

> Since each course can either be completed or not completed, the entire state can be represented using a bitmask. Each mask represents a unique set of completed courses. We use state compression DP or BFS over masks, generating valid course subsets that satisfy prerequisites and semester limits. This significantly reduces the search space compared to brute-force recursion.

---

# 1442. Count Triplets That Can Form Two Arrays of Equal XOR

## Problem Understanding

Find triplets:

```text id="u4u5ud"
(i, j, k)
```

such that:

```text id="l6s31z"
arr[i
] ^ ... ^ arr[j - 1
]
=
arr[j
] ^ ... ^ arr[k
]
```

---

## Key Observation

Let:

```text id="0g6jii"
left XOR = right XOR
```

Then:

```text id="0xoq5r"
left XOR ^ right XOR = 0
```

which means:

```text id="wz3m9r"
arr[i
] ^ ... ^ arr[k
] = 0
```

Therefore:

```text id="nspv7n"
If XOR(i..k)=0
```

then every valid:

```text id="9s9vlk"
j
```

between them contributes a triplet.

---

## Brute Force Approach Summary

Generate:

```text id="r2ywr9"
i, j, k
```

and compute XOR.

### Time Complexity

```text id="x3utyl"
O(n³)
```

or

```text id="s14z0z"
O(n⁴)
```

depending on implementation.

---

## Most Efficient Approach

### Intuition

Use Prefix XOR.

Define:

```java id="xbvdtm"
prefix[i
]
```

=

```text id="ks2r13"
XOR from 0 to i-1
```

Then:

```java id="b1ovgs"
XOR(i..k)
=
prefix[k+1
] ^ prefix[i
]
```

If:

```java id="9b9v2v"
prefix[i
] == prefix[k+1
]
```

then:

```text id="t2w35s"
XOR(i..k)=0
```

and all positions:

```text id="32g7kx"
j ∈ (i+1 ... k)
```

form valid triplets.

---

## Optimized Formula

Whenever:

```java id="c9dkql"
prefix[i
] == prefix[k + 1
]
```

add:

```java id="9k6ab4"
(k - i)
```

to answer.

---

## Algorithm

1. Compute prefix XOR.
2. For every pair `(i, k)`:

   * Check if prefix values match.
   * Add `(k - i)` to result.
3. Return result.

---

## Java Code

```java id="0rqn1n"
class Solution {

    public int countTriplets(int[] arr) {

        int n = arr.length;
        int[] prefix = new int[n + 1
        ];

        for (int i = 0; i < n; i++) {
            prefix[i + 1
            ] = prefix[i
            ] ^ arr[i
            ];
        }

        int result = 0;

        for (int i = 0; i < n; i++) {

            for (int k = i + 1; k < n; k++) {

                if (prefix[i
                ] == prefix[k + 1
                ]) {
                    result += (k - i);
                }
            }
        }

        return result;
    }
}
```

---

## Complexity Analysis

### Time Complexity

```text id="z4vptm"
O(n²)
```

### Space Complexity

```text id="nxttv6"
O(n)
```

---

## Pattern to Identify & Remember Quickly

### Recognition Clues

* XOR subarray
* Equal XOR
* Prefix XOR
* Count pairs/triplets

### Memory Trick

If:

```java id="aygwwf"
prefix[a
] == prefix[b
]
```

then:

```text id="n0gqht"
XOR between them = 0
```

This observation solves many XOR range problems.

---

## Interview Explanation

> The key observation is that if the XOR of the left segment equals the XOR of the right segment, then the XOR of the entire range from `i` to `k` must be zero. Using Prefix XOR, we can check this condition in O(1). Whenever `prefix[i
] == prefix[k + 1
]`, every position between them can act as a valid split point, contributing `k - i` triplets. This reduces the complexity from cubic to quadratic.

---

# Master Recognition Guide for Bitwise DP Pattern

| Problem Clue                   | Pattern                 |
| ------------------------------ | ----------------------- |
| Count bits from 0 to n         | Bitwise DP              |
| Reuse smaller bit answers      | DP + Bit Manipulation   |
| n ≤ 15–20                      | Bitmask DP              |
| Completed/Not Completed state  | State Compression       |
| Course Scheduling with small n | Bitmask DP              |
| XOR range equality             | Prefix XOR              |
| Equal XOR partitions           | Prefix XOR Optimization |

## Interview Shortcut

When you see:

```text
Need answers for every number
OR
State represented by bits
OR
Small n with subset selection
```

Think immediately:

```java
Bitwise DP
```

Key formulas to remember:

```java
dp[i
] = dp[i >> 1
] + (i & 1)
```

```java
mask | (1 << bit)
```

```java
prefix[r + 1
] ^ prefix[l
]
```

These three formulas cover a large percentage of Bitwise DP and State Compression questions asked in coding interviews.


----------------------------------------------------------------------------------------------
Pattern 73: Bitwise Operations - Power of Two/Four Check
----------------------------------------------------------------------------------------------

# Pattern 73: Bitwise Operations – Power of Two / Power of Four Check

This pattern uses **bit manipulation** to determine whether a number can be represented as a power of 2 or a power of 4.

These questions are extremely common because they test:

* Binary representation understanding
* Bitwise AND operations
* Mathematical observations
* Constant-time optimization

---

# Core Observation

A power of two has exactly **one set bit**.

### Examples

```text
1  = 0001 = 2⁰
2  = 0010 = 2¹
4  = 0100 = 2²
8  = 1000 = 2³
16 = 10000 = 2⁴
```

All contain exactly one `1`.

---

# Most Important Formula

```java
n & (n - 1)
```

removes the rightmost set bit.

For a power of two:

```java
(n & (n - 1)) == 0
```

because there is only one set bit to remove.

---

# How to Identify This Pattern Quickly

Look for phrases such as:

* Power of Two
* Power of Four
* Binary representation
* Exactly one set bit
* Constant time solution
* No loops preferred

### Quick Memory Trick

```text
Power of Two
=
Exactly one set bit
```

```java
(n & (n - 1)) == 0
```

---

# 231. Power of Two

## Problem Understanding

Given an integer `n`, determine whether it is a power of two.

### Example

```text
Input: 16
Output: true

Input: 18
Output: false
```

---

## Brute Force Approach Summary

Repeatedly divide by 2 until:

```text
n == 1
```

or

```text
n becomes odd
```

### Time Complexity

```text
O(log n)
```

### Space Complexity

```text
O(1)
```

---

## Most Efficient Approach (Bit Manipulation)

### Intuition

Power of two numbers contain exactly one set bit.

Using:

```java
n & (n - 1)
```

that set bit gets removed.

Result becomes:

```text
0
```

only for powers of two.

---

### Example

```text
n = 16

10000
01111
-----
00000
```

---

## Algorithm

1. If `n <= 0`, return false.
2. Check:

   ```java
   (n & (n - 1)) == 0
   ```
3. Return result.

---

## Java Code

```java
class Solution {

    public boolean isPowerOfTwo(int n) {

        if (n <= 0) {
            return false;
        }

        return (n & (n - 1)) == 0;
    }
}
```

---

## Complexity Analysis

### Time Complexity

```text
O(1)
```

### Space Complexity

```text
O(1)
```

---

## Pattern to Identify & Remember Quickly

### Recognition Clues

* Power of Two
* Single set bit
* Binary representation

### Memory Trick

```java
(n & (n - 1)) == 0
```

means:

> "Only one bit exists."

---

## Interview Explanation

> A power of two contains exactly one set bit in its binary representation. The expression `n & (n - 1)` removes the rightmost set bit. Therefore, if the result becomes zero and the number is positive, it must be a power of two. This gives an O(1) solution with constant space.

---

# 342. Power of Four

## Problem Understanding

Given an integer `n`, determine whether it is a power of four.

### Examples

```text
Input: 16
Output: true

Input: 8
Output: false
```

---

## Key Observation

Every power of four is also a power of two.

### Powers of Four

```text
1   = 00000001
4   = 00000100
16  = 00010000
64  = 01000000
256 = 100000000
```

Notice:

* Exactly one set bit.
* The set bit always appears at an **even index** (0,
2,
4, 6...).

---

## Brute Force Approach Summary

Repeatedly divide by 4.

If eventually:

```text
n == 1
```

return true.

### Time Complexity

```text
O(log₄ n)
```

### Space Complexity

```text
O(1)
```

---

## Most Efficient Approach (Bit Manipulation)

### Step 1

Verify it is a power of two.

```java
(n & (n - 1)) == 0
```

---

### Step 2

Ensure the set bit lies in an even position.

Use mask:

```java
0x55555555
```

Binary:

```text
01010101010101010101010101010101
```

This mask keeps only even-position bits.

---

### Example

```text
16

00010000

Mask

01010101...

Result

00010000
```

Non-zero ⇒ valid power of four.

---

## Algorithm

1. If `n <= 0`, return false.
2. Check if power of two:

   ```java
   (n & (n - 1)) == 0
   ```
3. Check:

   ```java
   (n & 0x55555555) != 0
   ```
4. Return true if both conditions hold.

---

## Java Code

```java
class Solution {

    public boolean isPowerOfFour(int n) {

        if (n <= 0) {
            return false;
        }

        return (n & (n - 1)) == 0
                && (n & 0x55555555) != 0;
    }
}
```

---

## Complexity Analysis

### Time Complexity

```text
O(1)
```

### Space Complexity

```text
O(1)
```

---

## Alternative Mathematical Approach

Since every power of four satisfies:

```text
n % 3 == 1
```

we can write:

```java
class Solution {

    public boolean isPowerOfFour(int n) {

        return n > 0
                && (n & (n - 1)) == 0
                && (n % 3 == 1);
    }
}
```

However, interviewers generally prefer the pure bit-manipulation solution.

---

## Pattern to Identify & Remember Quickly

### Recognition Clues

* Power of Four
* Binary position matters
* Exactly one set bit

### Memory Trick

Power of Four requires:

```text
1. Power of Two
2. Bit at Even Position
```

Formula:

```java
(n & (n - 1)) == 0
&&
(n & 0x55555555) != 0
```

---

## Interview Explanation

> A power of four is a special case of a power of two. Therefore, the number must first contain exactly one set bit, which can be verified using `(n & (n - 1)) == 0`. However, powers of four place that set bit only at even positions in the binary representation. Using the mask `0x55555555`, we ensure the set bit is located at a valid position. This yields a constant-time and constant-space solution.

---

# Master Recognition Guide for Power Check Pattern

| Problem Clue               | Pattern                     |
| -------------------------- | --------------------------- |
| Power of Two               | One Set Bit                 |
| Power of Four              | One Set Bit + Even Position |
| Exactly one bit set        | `n & (n - 1)`               |
| Remove rightmost set bit   | `n & (n - 1)`               |
| Binary position validation | Bit Mask                    |
| O(1) Power Check           | Bit Manipulation            |

## Interview Shortcut

When you see:

```text
Power of Two
Power of Four
Exactly one set bit
```

Immediately think:

```java
n & (n - 1)
```

### Core Formulas

```java
Power of Two:
(n & (n - 1)) == 0
```

```java
Power of Four:
(n & (n - 1)) == 0
&&
(n & 0x55555555) != 0
```

These two formulas are among the most frequently asked bit manipulation concepts in coding interviews and often appear as follow-up optimizations after a mathematical or iterative solution.
