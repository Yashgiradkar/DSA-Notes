Pattern 59: On Sorted Array/List



# Pattern 93: Binary Search on Answer / Search Space Reduction

These problems are among the most frequently asked Binary Search interview questions.

### Problems in this Pattern

1. **35. Search Insert Position**
2. **69. Sqrt(x)**
3. **74. Search a 2D Matrix**
4. **278. First Bad Version**
5. **374. Guess Number Higher or Lower**

---

# Core Binary Search Recognition

Whenever you see:

```text id="bs1"
Sorted Array
Sorted Matrix
Search Target
Find Position
Find Boundary
Minimum/Maximum Valid Value
```

Think:

```text id="bs2"
Binary Search
```

---

# 35. Search Insert Position

## 1. Problem Understanding

Given a sorted array and a target:

* Return its index if found.
* Otherwise return the position where it should be inserted.

### Example

```text id="sip1"
nums = [
    1,
    3,
    5,
    6
]
target = 5

Output = 2
```

```text id="sip2"
nums = [
    1,
    3,
    5,
    6
]
target = 2

Output = 1
```

---

## 2. Brute Force Approach

### Idea

Traverse the array.

Find first element:

```text id="sip3"
>= target
```

Return its index.

### Time Complexity

```text id="sip4"
O(n)
```

### Space Complexity

```text id="sip5"
O(1)
```

---

## 3. Most Efficient Approach

### Intuition

Since the array is sorted:

```text id="sip6"
Use Binary Search
```

If target isn't found:

```text id="sip7"
left pointer becomes insertion index
```

---

## 4. Java Code (Optimal)

```java
class Solution {
    public int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
}
```

---

## 5. Algorithm

1. Initialize left and right.
2. Perform binary search.
3. If target found, return index.
4. Otherwise update search range.
5. When loop ends, return left.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Lower Bound Binary Search**

### Recognition Clues

```text id="sip8"
Sorted array
Find insertion position
First valid index
```

### Quick Memory Trick

```text id="sip9"
Not Found?

Return left
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="sip10"
O(log n)
```

### Space Complexity

```text id="sip11"
O(1)
```

---

## 8. Interview Explanation

> Since the array is sorted, binary search is the natural choice. If the target exists, I return its index. Otherwise, the search eventually converges to the exact location where the target should be inserted while maintaining sorted order. At that point, the left pointer represents the insertion position.

---

# 69. Sqrt(x)

## 1. Problem Understanding

Given a non-negative integer `x`, return:

```text id="sqrt1"
floor(sqrt(x))
```

### Example

```text id="sqrt2"
x = 8

Output = 2
```

Because:

```text id="sqrt3"
sqrt(8) = 2.828...
```

---

## 2. Brute Force Approach

Check:

```text id="sqrt4"1²
2²
3²
...
```

until square exceeds x.

### Time Complexity

```text id="sqrt5"
O(√x)
```

---

## 3. Most Efficient Approach

### Intuition

Search answer between:

```text id="sqrt6"1 and x
```

Binary search on possible answers.

Condition:

```text id="sqrt7"
mid * mid <= x
```

Store valid answer and move right.

---

## 4. Java Code (Optimal)

```java
class Solution {

    public int mySqrt(int x) {

        if (x < 2) {
            return x;
        }

        long left = 1;
        long right = x;

        int answer = 0;

        while (left <= right) {

            long mid = left + (right - left) / 2;

            if (mid * mid <= x) {

                answer = (int) mid;
                left = mid + 1;
            } else {

                right = mid - 1;
            }
        }

        return answer;
    }
}
```

---

## 5. Algorithm

1. Search from 1 to x.
2. Compute mid.
3. If mid² ≤ x:

   * Save answer.
   * Search larger values.
4. Else:

   * Search smaller values.
5. Return answer.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Binary Search on Answer**

### Recognition Clues

```text id="sqrt8"
Maximum valid value
Floor value
Square root
```

### Quick Memory Trick

```text id="sqrt9"
Need Largest Valid Answer

=> Binary Search
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="sqrt10"
O(log x)
```

### Space Complexity

```text id="sqrt11"
O(1)
```

---

## 8. Interview Explanation

> Instead of checking every possible value up to √x, I binary search the answer space. If mid² is less than or equal to x, then mid is a valid square root candidate, and I try larger values. Otherwise, I search the smaller half. The final stored candidate gives the floor of the square root.

---

# 74. Search a 2D Matrix

## 1. Problem Understanding

Matrix properties:

```text id="m1"
Rows sorted
First element of next row
greater than last element of previous row
```

Find target.

### Example

```text id="m2"[
    [
        1,
        3,
        5,
        7
    ],
    [
        10,
        11,
        16,
        20
    ],
    [
        23,
        30,
        34,
        60
    ]
]
```

---

## 2. Brute Force Approach

Scan every element.

### Time Complexity

```text id="m3"
O(m × n)
```

---

## 3. Most Efficient Approach

### Intuition

Treat matrix as a sorted 1D array.

Index mapping:

```text id="m4"
row = mid / cols
col = mid % cols
```

Perform standard binary search.

---

## 4. Java Code (Optimal)

```java
class Solution {
    public boolean searchMatrix(int[][] matrix,int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int left = 0;
        int right = rows * cols - 1;
        while (left <= right) {

            int mid = left + (right - left) / 2;
            // Treat matrix as a sorted 1D array
            int row = mid / cols;  // Number of complete rows before this index
            int col = mid % cols;  // Position within the current row

            int value = matrix[row][col];
            if (value == target) {
                return true;
            }
            if (value < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }
}
```



### One-line intuition

```java
row = mid / cols;
```

> **How many complete rows have been passed before reaching index `mid`?**

---

```java
col = mid % cols;
```

> **After filling complete rows, what is the remaining position inside the current row?**

---

### Quick Example

Matrix (`cols = 4`):

```text
1  2  3  4
5  6  7  8
9 10 11 12
```

Treat as 1D:

```text
Index: 0 1 2 3 4 5 6 7 8 9 10 11
Value: 1 2 3 4 5 6 7 8 9 10 11 12
```

Suppose:

```java
mid = 9;
```

Then:

```java
row = 9 / 4 = 2;
col = 9 % 4 = 1;
```

Meaning:

```text
matrix[
    2
][
    1
] = 10
```

---

### Interview Summary

* `mid / cols` → **which row does the flattened index belong to?**
* `mid % cols` → **which column inside that row?**

This lets us perform **binary search on a 2D sorted matrix as if it were a single sorted 1D array**.


---

## 5. Algorithm

1. Treat matrix as a virtual sorted array.
2. Binary search from 0 to rows×cols−1.
3. Convert mid into row and column.
4. Compare value with target.
5. Return result.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Binary Search on Flattened Matrix**

### Recognition Clues

```text id="m5"
Matrix sorted globally
Search target
```

### Quick Memory Trick

```text id="m6"2D Matrix
→ Convert to 1D Index
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="m7"
O(log(m × n))
```

### Space Complexity

```text id="m8"
O(1)
```

---

## 8. Interview Explanation

> Because each row starts with a value greater than the previous row's last value, the entire matrix behaves like one sorted array. I perform binary search on the virtual array and map each index back to its row and column coordinates. This reduces the search complexity to O(log(m×n)).

---

# 278. First Bad Version

## 1. Problem Understanding

Find:

```text
First Bad Version
```

---

## 2. Brute Force Approach

Check versions sequentially.

### Time Complexity

```text
O(n)
```

---

## 3. Most Efficient Approach

### Intuition

Versions form:

```text id="fbv4"
Good Good Good Bad Bad Bad
```

Find first bad occurrence.

Classic boundary binary search.

---

## 4. Java Code (Optimal)

```java
public class Solution extends VersionControl {

    public int firstBadVersion(int n) {

        int left = 1;
        int right = n;

        while (left < right) {

            int mid =
                left + (right - left) / 2;

            if (isBadVersion(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}
```

---

## 5. Algorithm

1. Search range [
    1, n
].
2. If mid is bad:

   * Search left half including mid.
3. Otherwise:

   * Search right half.
4. Return boundary.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**First True / Boundary Binary Search**

### Recognition Clues

```text id="fbv5"
First occurrence
Boundary
Good → Bad transition
```

### Quick Memory Trick

```text id="fbv6"
FFFFTTTT

Find First T
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="fbv7"
O(log n)
```

### Space Complexity

```text id="fbv8"
O(1)
```

---

## 8. Interview Explanation

> The versions exhibit a monotonic property: once a version becomes bad, all subsequent versions are also bad. This creates a Good-to-Bad transition point. Binary search is ideal for locating this boundary efficiently, reducing the complexity from O(n) to O(log n).

---

# 374. Guess Number Higher or Lower

## 1. Problem Understanding

You need to guess a hidden number.

API:

```java
guess(num)
```

returns:

```text id="gn1"-1 => Too High
 1 => Too Low
 0 => Correct
```

---

## 2. Brute Force Approach

Guess sequentially.

### Time Complexity

```text id="gn2"
O(n)
```

---

## 3. Most Efficient Approach

### Intuition

Each guess eliminates half the search space.

Classic binary search.

---

## 4. Java Code (Optimal)

```java
public class Solution extends GuessGame {

    public int guessNumber(int n) {

        int left = 1;
        int right = n;

        while (left <= right) {

            int mid =
                left + (right - left) / 2;

            int result = guess(mid);

            if (result == 0) {
                return mid;
            }

            if (result == 1) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}
```

---

## 5. Algorithm

1. Initialize search range.
2. Guess middle value.
3. Use API response.
4. Remove half of the search space.
5. Continue until found.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Classic Binary Search**

### Recognition Clues

```text id="gn3"
Higher or lower
Sorted range
Eliminate half
```

### Quick Memory Trick

```text id="gn4"
Guess Middle
Discard Half
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="gn5"
O(log n)
```

### Space Complexity

```text id="gn6"
O(1)
```

---

## 8. Interview Explanation

> Every API response tells us whether the hidden number lies to the left or right of the current guess. Since one comparison eliminates half of the remaining search space, binary search finds the answer in O(log n) time.

---

# Pattern Summary

| Problem                           | Binary Search Type               |
| --------------------------------- | -------------------------------- |
| 35. Search Insert Position        | Lower Bound                      |
| 69. Sqrt(x)                       | Binary Search on Answer          |
| 74. Search a 2D Matrix            | Binary Search on Flattened Array |
| 278. First Bad Version            | First True Boundary Search       |
| 374. Guess Number Higher or Lower | Classic Binary Search            |

## Interview Recognition Cheat Sheet

```text id="finalbs1"
Sorted Array?
→ Binary Search

Find Insert Position?
→ Lower Bound

Maximum Valid Answer?
→ Binary Search on Answer

Good → Bad Transition?
→ First True

Matrix Sorted Globally?
→ Flatten Matrix

Higher / Lower Feedback?
→ Classic Binary Search
```

## Ultimate Memory Formula

```text id="finalbs2"
Binary Search Family

Search Exact Value
→ 374

Search Position
→ 35

Search Boundary
→ 278

Search Answer
→ 69

Search Matrix
→ 74
```

These five questions collectively cover almost every foundational binary search variation asked in coding interviews.


----------------------------------------------------------------------------------------------

# Pattern 94: Binary Search on Sorted Arrays

These problems are classic Binary Search interview questions where the search space is a sorted array.

### Problems in this Pattern

1. **704. Binary Search**
2. **540. Single Element in a Sorted Array**
3. **1539. Kth Missing Positive Number**

---

# Core Recognition

If the question contains:

```text id="bsa1"
Sorted Array
Search Target
Unique Element
Missing Number
Find Position
```

Think:

```text id="bsa2"
Binary Search
```

---

# 704. Binary Search

## 1. Problem Understanding

Given a sorted array and a target value, return its index.

If not found:

```java id="bsa3"
return -1;
```

### Example

```text id="bsa4"
nums = [
    -1,
    0,
    3,
    5,
    9,
    12
]
target = 9

Output = 4
```

---

## 2. Brute Force Approach

### Idea

Traverse the array and compare each element.

### Time Complexity

```text id="bsa5"
O(n)
```

### Space Complexity

```text id="bsa6"
O(1)
```

---

## 3. Most Efficient Approach

### Intuition

Since the array is sorted:

```text id="bsa7"
Discard half of the search space
after every comparison.
```

---

## 4. Java Code (Optimal)

```java id="bsa8"
class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }

            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}
```

---

## 5. Algorithm

1. Initialize left and right.
2. Calculate mid.
3. Compare with target.
4. Search left or right half.
5. Return index if found.
6. Otherwise return -1.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Classic Binary Search**

### Recognition Clues

```text id="bsa9"
Sorted array
Search target
```

### Quick Memory Trick

```text id="bsa10"
Middle Element
Discard Half
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="bsa11"
O(log n)
```

### Space Complexity

```text id="bsa12"
O(1)
```

---

## 8. Interview Explanation

> Since the array is sorted, binary search is the optimal solution. At every step, I compare the middle element with the target and eliminate half of the remaining search space. This reduces the complexity from O(n) to O(log n).

---

# 540. Single Element in a Sorted Array

## 1. Problem Understanding

Every element appears exactly twice except one element that appears only once.

Find that single element.

### Example

```text id="sea1"[
    1,
    1,
    2,
    3,
    3,
    4,
    4,
    8,
    8
]

Output = 2
```

### Key Observation

Before the single element:

```text id="sea2"
Pairs start at even indices

(0,
1)
(2,
3)
(4,
5)
```

After the single element:

```text id="sea3"
Pair pattern shifts

Odd-Even pairing
```

---

## 2. Brute Force Approach

### Idea

Use XOR.

```java id="sea4"
ans ^= num;
```

### Time Complexity

```text id="sea5"
O(n)
```

### Space Complexity

```text id="sea6"
O(1)
```

---

## 3. Most Efficient Approach

### Intuition

Binary Search on pairing structure.

Force mid to be even:

```java id="sea7"
if (mid % 2 == 1) {
    mid--;
}
```

Check:

```text id="sea8"
nums[mid
] == nums[mid + 1
]
```

If true:

```text id="sea9"
Single element lies right
```

Else:

```text id="sea10"
Single element lies left
```

---

## 4. Java Code (Optimal)

```java id="sea11"
class Solution {
    public int singleNonDuplicate(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;
            // If mid is odd, move it back to the previous even index.
            if (mid % 2 == 1) {
                mid--;
            }
            // Check whether the pair is intact
            if (nums[mid] == nums[mid + 1]) {
                left = mid + 2;
            } else {
                right = mid;
            }
        }
        return nums[left];
    }
}
```

---

## 5. Algorithm

1. Compute mid.
2. Make mid even.
3. Compare pair:

   * nums[mid
]
   * nums[mid+1
]
4. If pair valid:

   * Search right.
5. Otherwise:

   * Search left.
6. Return remaining element.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Binary Search on Pair Structure**

### Recognition Clues

```text id="sea12"
Sorted array
Pairs
One unique element
```

### Quick Memory Trick

```text id="sea13"
Before Single
→ Even Pairing

After Single
→ Pairing Breaks
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="sea14"
O(log n)
```

### Space Complexity

```text id="sea15"
O(1)
```

---

## 8. Interview Explanation

> A linear XOR solution exists, but because the array is sorted, we can exploit its structure. Before the unique element, pairs start at even indices. After the unique element, this pattern breaks. By checking whether a valid pair exists around an even-indexed midpoint, we can determine which half contains the single element and achieve O(log n) time complexity.

---

# 1539. Kth Missing Positive Number

## 1. Problem Understanding

Given a sorted positive integer array and integer `k`, find the kth missing positive number.

### Example

```text id="kmp1"
arr = [
    2,
    3,
    4,
    7,
    11
]
k = 5

Missing: 1,
5,
6,
8,
9,...

Output = 9
```

---

## 2. Brute Force Approach

### Idea

Generate positive numbers one by one and count missing values.

### Time Complexity

```text id="kmp2"
O(answer)
```

Can be large.

---

## 3. Most Efficient Approach

### Key Observation

At index `i`:

```text id="kmp3"
Expected value = i + 1
```

Missing numbers until index `i`:

```text id="kmp4"
arr[i
] - (i + 1)
```

Example:

```text id="kmp5"
arr = [
    2,
    3,
    4,
    7,
    11
]

Index 0: 2 - 1 = 1 missing

Index 3: 7 - 4 = 3 missing

Index 4: 11 - 5 = 6 missing
```

This missing count is monotonic.

Perfect for Binary Search.

---

## 4. Java Code (Optimal)

```java id="kmp6"
class Solution {
    public int findKthPositive(int[] arr, int k) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int missing = arr[mid] - (mid + 1);

            if (missing < k) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left + k;
    }
}
```

---

## 5. Algorithm

1. Binary search on indices.
2. Calculate missing count:

```text id="kmp7"
arr[mid
] - (mid + 1)
```

3. If missing count < k:

   * Move right.
4. Otherwise:

   * Move left.
5. Return:

```text id="kmp8"
left + k
```

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Binary Search on Missing Count**

### Recognition Clues

```text id="kmp9"
Sorted positive array
Kth missing
Missing numbers count
```

### Quick Memory Trick

```text id="kmp10"
Missing Until Index i

=
arr[i
] - (i+1)
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="kmp11"
O(log n)
```

### Space Complexity

```text id="kmp12"
O(1)
```

---

## 8. Interview Explanation

> The key insight is that for a perfectly continuous sequence, the value at index i should be i + 1. Therefore, the number of missing elements before arr[i
] is arr[i
] - (i + 1). Since this missing count increases monotonically, binary search can be used to find the first index where the missing count becomes at least k. Once that boundary is found, the answer can be computed directly as left + k.

---

# Pattern Summary

| Problem                             | Binary Search Variation         |
| ----------------------------------- | ------------------------------- |
| 704. Binary Search                  | Classic Binary Search           |
| 540. Single Element in Sorted Array | Binary Search on Pair Structure |
| 1539. Kth Missing Positive Number   | Binary Search on Missing Count  |

---

# Interview Recognition Guide

### If the question says:

```text id="sum1"
Search target in sorted array
```

Think:

```text id="sum2"
Classic Binary Search
```

---

### If the question says:

```text id="sum3"
Sorted array
Pairs
One unique element
```

Think:

```text id="sum4"
Pair Structure Binary Search
```

---

### If the question says:

```text id="sum5"
Kth missing
Missing numbers
Sorted positive array
```

Think:

```text id="sum6"
Binary Search on Missing Count
```

---

# Ultimate Memory Formula

```text id="sum7"704
→ Search Exact Value

540
→ Search Broken Pair Pattern

1539
→ Search Missing Count Boundary
```

These problems teach three important binary-search mindsets:

```text id="sum8"
Search Value
Search Structure
Search Answer
```

Mastering these variations makes it much easier to solve advanced binary search interview problems.

----------------------------------------------------------------------------------------------


# Pattern 60: Find Min/Max in Rotated Sorted Array

This is one of the most frequently tested Binary Search patterns in coding interviews.

### Problems in this Pattern

1. **33. Search in Rotated Sorted Array**
2. **81. Search in Rotated Sorted Array II**
3. **153. Find Minimum in Rotated Sorted Array**

---

# Core Recognition

Whenever you see:

```text id="rsa1"
Originally sorted array
Rotated at some pivot
Search target
Find minimum
```

Think:

```text id="rsa2"
Binary Search on Rotated Array
```

Example:

```text id="rsa3"
Original: [
    1,
    2,
    3,
    4,
    5,
    6,
    7
]

Rotated: [
    4,
    5,
    6,
    7,
    1,
    2,
    3
]
```

Key Observation:

```text id="rsa4"
At least one half is always sorted.
```

That property drives all solutions.

---

# 33. Search in Rotated Sorted Array

## 1. Problem Understanding

Given:

```java id="rsa5"
nums = [
    4,
    5,
    6,
    7,
    0,
    1,
    2
]
target = 0
```

Return target index.

If not found:

```java id="rsa6"
return -1;
```

---

## 2. Brute Force Approach

### Idea

Scan entire array.

### Time Complexity

```text id="rsa7"
O(n)
```

### Space Complexity

```text id="rsa8"
O(1)
```

---

## 3. Most Efficient Approach

### Intuition

At every step:

```text id="rsa9"
One side must be sorted.
```

Check:

```text id="rsa10"
nums[left
] <= nums[mid
]
```

If true:

```text id="rsa11"
Left half is sorted
```

Otherwise:

```text id="rsa12"
Right half is sorted
```

Then determine whether target belongs to the sorted half.

---

## 4. Java Code (Optimal)

```java id="rsa13"
class Solution {

    public int search(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            // Left half is sorted
            if (nums[left] <= nums[mid]) {

                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }

            } else {

                // Right half is sorted
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }
}
```

---

## 5. Algorithm

1. Compute mid.
2. Check if target found.
3. Determine sorted half.
4. Check whether target lies inside sorted half.
5. Discard the other half.
6. Repeat.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Rotated Binary Search**

### Recognition Clues

```text id="rsa14"
Rotated sorted array
Search target
Distinct values
```

### Quick Memory Trick

```text id="rsa15"
Find Sorted Half
Check Target Range
Discard Other Half
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="rsa16"
O(log n)
```

### Space Complexity

```text id="rsa17"
O(1)
```

---

## 8. Interview Explanation

> Even though the array is rotated, one side of the midpoint remains sorted. By identifying the sorted half and checking whether the target lies within that range, we can eliminate half of the search space in every iteration. This preserves the O(log n) efficiency of binary search.

---

# 81. Search in Rotated Sorted Array II

## 1. Problem Understanding

Same as Problem 33, except:

```text id="rsa18"
Duplicates are allowed.
```

Example:

```text id="rsa19"[
    2,
    5,
    6,
    0,
    0,
    1,
    2
]
```

Return:

```java id="rsa20"true/false
```

---

## 2. Brute Force Approach

Linear search.

### Time Complexity

```text id="rsa21"
O(n)
```

---

## 3. Most Efficient Approach

### Challenge

Duplicates may hide the sorted half.

Example:

```text id="rsa22"[
    1,
    1,
    1,
    1,
    3,
    1
]
```

Here:

```text id="rsa23"
nums[left
]
=
nums[mid
]
=
nums[right
]
```

We cannot determine which half is sorted.

---

### Solution

When:

```text id="rsa24"
nums[left
] == nums[mid
]
&&
nums[mid
] == nums[right
]
```

Shrink search space:

```java id="rsa25"
left++;
right--;
```

Otherwise use the same logic as Problem 33.

---

## 4. Java Code (Optimal)

```java id="rsa26"
class Solution {

    public boolean search(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return true;
            }

            if (nums[left] == nums[mid] && nums[mid] == nums[right]) {
                left++;
                right--;
            } else if (nums[left] <= nums[mid]) {

                // Left half is sorted
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }

            } else {

                // Right half is sorted
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return false;
    }
}
```

---

## 5. Algorithm

1. Compute mid.
2. If found, return true.
3. Handle duplicate ambiguity.
4. Identify sorted half.
5. Check target range.
6. Continue search.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Rotated Binary Search + Duplicates**

### Recognition Clues

```text id="rsa27"
Rotated array
Duplicates present
Search target
```

### Quick Memory Trick

```text id="rsa28"
Can't Identify Sorted Half?

left++
right--
```

---

## 7. Complexity Analysis

### Average Case

```text id="rsa29"
O(log n)
```

### Worst Case

```text id="rsa30"
O(n)
```

Because duplicates can force shrinking one element at a time.

### Space Complexity

```text id="rsa31"
O(1)
```

---

## 8. Interview Explanation

> The solution is similar to the distinct-element version. However, duplicates can make it impossible to determine which side is sorted. When the left, middle, and right values are identical, I shrink the search space from both ends. Otherwise, I use the standard rotated binary search logic to identify the sorted half and decide which side to search.

---

# 153. Find Minimum in Rotated Sorted Array

## 1. Problem Understanding

Find the minimum element in a rotated sorted array.

### Example

```text id="rsa32"[
    3,
    4,
    5,
    1,
    2
]

Output = 1
```

---

## 2. Brute Force Approach

Traverse array and find minimum.

### Time Complexity

```text id="rsa33"
O(n)
```

---

## 3. Most Efficient Approach

### Intuition

Minimum lies at the pivot.

Compare:

```text id="rsa34"
nums[mid
]
with
nums[right
]
```

If:

```text id="rsa35"
nums[mid
] > nums[right
]
```

Minimum lies right.

Otherwise:

```text id="rsa36"
Minimum lies left including mid.
```

---

## 4. Java Code (Optimal)

```java id="rsa37"
class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return nums[left];
    }
}
```

---

## 5. Algorithm

1. Initialize search range.
2. Compute mid.
3. Compare with right boundary.
4. Determine which side contains minimum.
5. Narrow search space.
6. Return final element.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Binary Search on Rotation Pivot**

### Recognition Clues

```text id="rsa38"
Rotated array
Find minimum
Pivot element
```

### Quick Memory Trick

```text id="rsa39"
mid > right

→ Minimum Right

Else

→ Minimum Left
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="rsa40"
O(log n)
```

### Space Complexity

```text id="rsa41"
O(1)
```

---

## 8. Interview Explanation

> In a rotated sorted array, the minimum element is the pivot where rotation occurred. By comparing the middle element with the right boundary, I can determine which side contains the pivot. If nums[mid
] is greater than nums[right
], the minimum must be to the right. Otherwise, it lies in the left half including mid. This reduces the search space by half each iteration and achieves O(log n) complexity.

---

# Pattern Summary

| Problem                                   | Binary Search Variation        |
| ----------------------------------------- | ------------------------------ |
| 33. Search in Rotated Sorted Array        | Search Target in Rotated Array |
| 81. Search in Rotated Sorted Array II     | Rotated Search with Duplicates |
| 153. Find Minimum in Rotated Sorted Array | Find Rotation Pivot            |

---

# Interview Recognition Guide

### If the question says:

```text id="rsa42"
Rotated sorted array
Find target
```

Think:

```text id="rsa43"
Find Sorted Half
```

---

### If the question says:

```text id="rsa44"
Rotated array
Duplicates
```

Think:

```text id="rsa45"
Handle Ambiguous Mid
```

---

### If the question says:

```text id="rsa46"
Find minimum
Find pivot
```

Think:

```text id="rsa47"
Compare Mid with Right
```

---

# Ultimate Memory Formula

```text id="rsa48"33
→ Search Target

81
→ Search Target + Duplicates

153
→ Find Pivot / Minimum
```

### Master Rule for Rotated Arrays

```text id="rsa49"
One Half Is Always Sorted

Identify It
Use It
Discard The Other Half
```

This single observation solves most rotated-array binary search problems asked in coding interviews.

# Pattern 96: Peak Element / Mountain Array Binary Search

This pattern is based on the idea that the array first increases and then decreases, or that we need to find a local maximum (peak).

### Problems in this Pattern

1. **162. Find Peak Element**
2. **852. Peak Index in a Mountain Array**
3. **1095. Find in Mountain Array**

---

# Core Recognition

Whenever you see:

```text id="peak1"
Peak Element
Mountain Array
Increasing then Decreasing
Local Maximum
```

Think:

```text id="peak2"
Binary Search on Slope
```

### Key Observation

Instead of comparing with target:

```text id="peak3"
Compare mid with mid+1
```

This tells us which direction the peak lies.

---

# 162. Find Peak Element

## 1. Problem Understanding

A peak element is an element strictly greater than its neighbors.

Return the index of **any peak element**.

### Example

```text id="peak4"
nums = [
    1,
    2,
    3,
    1
]

Output = 2
```

Because:

```text id="peak5"3 > 2
3 > 1
```

---

## 2. Brute Force Approach

### Idea

Check every element.

### Time Complexity

```text id="peak6"
O(n)
```

### Space Complexity

```text id="peak7"
O(1)
```

---

## 3. Most Efficient Approach

### Intuition

Compare:

```text id="peak8"
nums[mid
]
nums[mid + 1
]
```

Case 1:

```text id="peak9"
nums[mid
] < nums[mid+1
]
```

We are on an ascending slope.

Peak must exist on the right.

---

Case 2:

```text id="peak10"
nums[mid
] > nums[mid+1
]
```

We are on a descending slope.

Peak exists on the left including mid.

---

## 4. Java Code (Optimal)

```java id="peak11"
class Solution {

    public int findPeakElement(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < nums[mid + 1]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
```

---

## 5. Algorithm

1. Compute mid.
2. Compare mid and mid+1.
3. If ascending:

   * Move right.
4. If descending:

   * Move left including mid.
5. Continue until one element remains.
6. Return peak index.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Binary Search on Slope**

### Recognition Clues

```text id="peak12"
Peak element
Local maximum
```

### Quick Memory Trick

```text id="peak13"
Ascending?
→ Go Right

Descending?
→ Go Left
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="peak14"
O(log n)
```

### Space Complexity

```text id="peak15"
O(1)
```

---

## 8. Interview Explanation

> Instead of searching for a specific value, I use the slope around the midpoint. If nums[mid
] is smaller than nums[mid+1
], the sequence is increasing, so a peak must exist to the right. Otherwise, a peak exists to the left including mid. This allows binary search to locate a peak in O(log n) time.

---

# 852. Peak Index in a Mountain Array

## 1. Problem Understanding

A mountain array:

```text id="mount1"
Strictly Increasing
then
Strictly Decreasing
```

Find the peak index.

### Example

```text id="mount2"[
    0,
    2,
    5,
    3,
    1
]

Output = 2
```

---

## 2. Brute Force Approach

Find maximum element.

### Time Complexity

```text id="mount3"
O(n)
```

---

## 3. Most Efficient Approach

### Intuition

Exactly the same logic as Problem 162.

Compare:

```text id="mount4"
arr[mid
]
arr[mid+1
]
```

Ascending:

```text id="mount5"
Peak right
```

Descending:

```text id="mount6"
Peak left including mid
```

---

## 4. Java Code (Optimal)

```java id="mount7"
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] < arr[mid + 1]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
```

---

## 5. Algorithm

1. Binary search.
2. Compare mid with mid+1.
3. Ascending → right.
4. Descending → left.
5. Return peak index.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Mountain Peak Binary Search**

### Recognition Clues

```text id="mount8"
Mountain array
Peak index
Increasing then decreasing
```

### Quick Memory Trick

```text id="mount9"
Mountain
=
Find Turning Point
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="mount10"
O(log n)
```

### Space Complexity

```text id="mount11"
O(1)
```

---

## 8. Interview Explanation

> A mountain array increases and then decreases, meaning the peak acts as a turning point. By comparing adjacent elements around the midpoint, I determine whether I am on the increasing side or decreasing side of the mountain and narrow the search accordingly. This finds the peak in logarithmic time.

---

# 1095. Find in Mountain Array

## 1. Problem Understanding

Given:

```text id="mount12"
Mountain Array
Target
```

Find target index.

Return:

```text id="mount13"-1 if not found
```

### Constraint

Only access elements through:

```java id="mount14"
mountainArr.get(i)
```

---

## 2. Brute Force Approach

Scan entire array.

### Time Complexity

```text id="mount15"
O(n)
```

Not acceptable.

---

## 3. Most Efficient Approach

### Intuition

Three steps:

### Step 1

Find peak.

```text id="mount16"
Binary Search
```

---

### Step 2

Binary search left side.

```text id="mount17"
Ascending order
```

---

### Step 3

Binary search right side.

```text id="mount18"
Descending order
```

---

## 4. Java Code (Optimal)

```java id="mount19"
class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length();
        int peak = findPeak(mountainArr, n);

        int leftResult = binarySearch(mountainArr, 0, peak, target, true);
        if (leftResult != -1) return leftResult;

        return binarySearch(mountainArr, peak + 1, n - 1, target, false);
    }

    private int findPeak(MountainArray arr, int n) {
        int left = 0, right = n - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr.get(mid) < arr.get(mid + 1)) left = mid + 1;
            else right = mid;
        }

        return left;
    }

    private int binarySearch(MountainArray arr, int left, int right, int target, boolean ascending) {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int value = arr.get(mid);

            if (value == target) return mid;

            if (ascending) {
                if (value < target) left = mid + 1;
                else right = mid - 1;
            } else {
                if (value < target) right = mid - 1;
                else left = mid + 1;
            }
        }

        return -1;
    }
}
```

---

## 5. Algorithm

### Phase 1

Find peak.

### Phase 2

Binary search left half.

### Phase 3

Binary search right half.

### Phase 4

Return answer.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Peak + Two Binary Searches**

### Recognition Clues

```text id="mount20"
Mountain array
Search target
Increasing then decreasing
```

### Quick Memory Trick

```text id="mount21"
Find Peak

Search Left

Search Right
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="mount22"
O(log n)
```

Peak Search:

```text id="mount23"
O(log n)
```

Left Search:

```text id="mount24"
O(log n)
```

Right Search:

```text id="mount25"
O(log n)
```

Total:

```text id="mount26"
O(log n)
```

---

## 8. Interview Explanation

> Since the array is strictly increasing and then strictly decreasing, the first step is to locate the peak using binary search on the slope. Once the peak is known, the array is divided into two sorted portions: an ascending section and a descending section. I perform a standard binary search on the ascending half and, if necessary, a modified binary search on the descending half. This yields an overall O(log n) solution.

---

# Pattern Summary

| Problem                           | Core Idea                  |
| --------------------------------- | -------------------------- |
| 162. Find Peak Element            | Binary Search on Slope     |
| 852. Peak Index in Mountain Array | Find Turning Point         |
| 1095. Find in Mountain Array      | Peak + Two Binary Searches |

---

# Interview Recognition Guide

### If the question says:

```text id="guide1"
Peak
Local Maximum
```

Think:

```text id="guide2"
Compare Mid and Mid+1
```

---

### If the question says:

```text id="guide3"
Mountain Array
```

Think:

```text id="guide4"
Find Peak First
```

---

### If the question says:

```text id="guide5"
Search Target in Mountain Array
```

Think:

```text id="guide6"
Peak Search
+
Ascending Binary Search
+
Descending Binary Search
```

---

# Ultimate Memory Formula

```text id="guide7"162
→ Find Any Peak

852
→ Find Mountain Peak

1095
→ Peak + Search Both Sides
```f

### Golden Rule

```text id="guide8"
nums[mid
] < nums[mid+1
]

→ Peak Right

nums[mid
] > nums[mid+1
]

→ Peak Left
```

This single slope-based observation is the foundation of nearly all Peak Element and Mountain Array binary-search problems.


----------------------------------------------------------------------------------------------
Pattern 61: On Answer / Condition Function	
----------------------------------------------------------------------------------------------

Interview Rule
Goal	Pattern
Minimize answer	if(feasible) high = mid
Maximize answer	if(feasible) low = mid

Because:

Minimize → search for the first valid value.
Maximize → search for the last valid value.

That's the real reason, not the word "maximize" itself. The underlying idea is whether a successful mid should make you search left (smaller answers) or right (larger answers).

# **Binary Search on Answer: Aggressive Cows & Painter's Partition**

Both problems are important Binary Search on Answer patterns for coding interviews.

The most important thing is to understand that **both problems use binary search, but their optimization goals are opposite.**

Problem 1

**Aggressive Cows**

# **Maximize the minimum distance**

Place cows in stalls such that the minimum distance between any two cows is as large as possible.

Problem 2

**Painter's Partition**

# **Minimize the maximum workload**

Divide boards among painters such that the maximum workload assigned to any painter is as small as possible.

Let's understand both problems using the same DSA learning structure: problem understanding, brute force, optimized approach, intuition, algorithm, Java code, dry run, and complexity.

# **1. Aggressive Cows**

## **A. Understand the problem**

You are given an array representing the positions of stalls and an integer `k` representing the number of cows.

You need to place `k` cows in these stalls such that the **minimum distance between any two cows is maximized**.

Important conditions:

- Each stall can accommodate at most one cow.
- Cows must be placed in different stalls.
- We want to maximize the minimum distance between cows.

Example:

```
int[] stalls = {1, 2, 4, 8, 9};
int k = 3;
```

We have 5 stalls and need to place 3 cows.

[Aggressive Cows Leetcode Solution](https://images.openai.com/static-rsc-4/Mf5tpNgFq93kO21A4fEJKBd4EiWmqYqJs_Hrl-HGjykpMmiJQEMo5nb_HyHOG_vVFHK5Qe8yvIa3QCIWcxfXdBCsgeUHfpEQ0k_i_w70KCYtSZMobr0s7JJiJLPmVfRvJcSOgQQVhDVImxhfIKk9oHp21qWlUyOMNJHvg5AdgDU?purpose=inline)

[read.learnyard.com](https://read.learnyard.com/dsa/aggressive-cows-leetcode-solution/?utm_source=chatgpt.com)

One possible arrangement:

```
Position:  1   2   4   8   9
Cow:       C       C       C
```

Cows are placed at positions:

```
1, 4, 8
```

Distances:

```
4 - 1 = 3
8 - 4 = 4
```

Minimum distance:

```
min(3, 4) = 3
```

Our objective is to maximize this minimum distance.

**Answer = 3**

## **B. Brute Force Approach**

### **Intuition**

What are we actually trying to find?

We are trying to find the largest minimum distance possible between cows.

Instead of immediately using binary search, we can try every possible distance.

For example:

```
Distance = 1 → Can we place 3 cows? Yes
Distance = 2 → Can we place 3 cows? Yes
Distance = 3 → Can we place 3 cows? Yes
Distance = 4 → Can we place 3 cows? No
```

Therefore, the maximum valid distance is 3.

### **Algorithm**

1. Sort the stall positions.
2. Find the maximum possible distance: `max(stalls) - min(stalls)`.
3. Try every distance from 1 to maximum distance.
4. For each distance, greedily check whether we can place all `k` cows.
5. Keep the largest valid distance.

### **Java Code — Brute Force**

```

import java.util.Arrays;

class Solution {

    public int aggressiveCows(int[] stalls, int k) {

        Arrays.sort(stalls);

        int maxDistance =
            stalls[stalls.length - 1] - stalls[0];

        int answer = 0;

        for (int distance = 1;
             distance <= maxDistance;
             distance++) {

            if (canPlace(stalls, k, distance)) {
                answer = distance;
            } else {
                break;
            }
        }

        return answer;
    }

    private boolean canPlace(
        int[] stalls,
        int k,
        int distance
    ) {
        int cowsPlaced = 1;
        int lastPosition = stalls[0];

        for (int i = 1; i < stalls.length; i++) {

            if (stalls[i] - lastPosition >= distance) {

                cowsPlaced++;
                lastPosition = stalls[i];
            }

            if (cowsPlaced >= k) {
                return true;
            }
        }

        return false;
    }
}

```

**Why greedy placement?**

We place the first cow in the first stall, then place every next cow in the earliest stall that satisfies the required distance.

Why earliest?

Because placing a cow as early as possible leaves maximum available space for the remaining cows.

### **Complexity**

Let:

- `n` = number of stalls.
- `D` = maximum distance between the first and last stall.

| Operation            | Complexity             |
| -------------------- | ---------------------- |
| Sorting              | O(n log n)             |
| Trying all distances | O(D)                   |
| Feasibility check    | O(n)                   |
| Total time           | O(n log n + D × n)     |
| Auxiliary space      | O(1) excluding sorting |

This brute force approach is inefficient when stall positions are very large.

## **C. Efficient Approach — Binary Search on Answer**

### **Intuition**

Instead of checking every possible distance, we use binary search.

Ask yourself:

**If I can place all cows with a minimum distance of 3, can I also place them with a minimum distance of 2?**

Yes.

**If I cannot place all cows with a minimum distance of 4, can I place them with a minimum distance of 5?**

No.

This gives us a monotonic pattern.

**Feasibility pattern**

**1**

**2**

**3**

**4**

**5**

**6**

**7**

**8**

Possible

Not possible

Green = valid distance. Red = invalid distance.

Therefore, binary search can find the maximum valid distance.

### **Binary Search range**

```
int low = 1;
int high = stalls[n - 1] - stalls[0];
```

Why?

- Minimum distance is 1 because stalls are distinct integer positions.
- Maximum distance cannot exceed the distance between the first and last stall.

### **Java Code — Optimized**

```

import java.util.Arrays;

class Solution {

    public int aggressiveCows(int[] stalls, int k) {

        Arrays.sort(stalls);

        int low = 1;
        int high = stalls[stalls.length - 1] - stalls[0];

        int answer = 0;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (canPlace(stalls, k, mid)) {

                answer = mid;
                low = mid + 1;

            } else {

                high = mid - 1;
            }
        }

        return answer;
    }

    private boolean canPlace(
        int[] stalls,
        int k,
        int distance
    ) {

        int cowsPlaced = 1;
        int lastPosition = stalls[0];

        for (int i = 1; i < stalls.length; i++) {

            if (stalls[i] - lastPosition >= distance) {

                cowsPlaced++;
                lastPosition = stalls[i];
            }

            if (cowsPlaced >= k) {
                return true;
            }
        }

        return false;
    }
}

```

### **Understand&#x20;**`canPlace()`**&#x20;deeply**

```
int cowsPlaced = 1;
int lastPosition = stalls[0];
```

Why start with 1 cow?

Because we automatically place the first cow in the first stall.

Why `lastPosition`?

We need to remember where we placed the previous cow so that we can calculate the distance from the next cow.

```
if (stalls[i] - lastPosition >= distance)
```

This checks whether the current stall is far enough from the previous cow.

If yes:

```
cowsPlaced++;
lastPosition = stalls[i];
```

We place another cow and update the last position.

**Important:** We update `lastPosition` only when a cow is actually placed.

### **Dry Run**

Input:

```
stalls = [1, 2, 4, 8, 9]
k = 3
```

Sorted stalls:

```
[1, 2, 4, 8, 9]
```

| Iteration | Low | High | Mid | Feasible? | Action              |
| --------- | --- | ---- | --- | --------- | ------------------- |
| 1         | 1   | 8    | 4   | No        | high = 3            |
| 2         | 1   | 3    | 2   | Yes       | answer = 2, low = 3 |
| 3         | 3   | 3    | 3   | Yes       | answer = 3, low = 4 |

Loop stops.

Final answer: 3

### **Complexity**

| Complexity        | Value                  |
| ----------------- | ---------------------- |
| Sorting           | O(n log n)             |
| Binary search     | O(log D)               |
| Feasibility check | O(n)                   |
| Total time        | O(n log n + n log D)   |
| Auxiliary space   | O(1) excluding sorting |

# **2. Painter's Partition Problem**

Now let's understand the opposite optimization problem.

## **A. Understand the problem**

You are given:

- An array representing the length of boards.
- An integer `k` representing the number of painters.

Each painter can paint only **contiguous boards**.

All painters work at the same speed, and the time required to paint a board is proportional to its length.

Your task is to divide the boards among `k` painters such that the **maximum workload assigned to any painter is minimized**.

Important conditions:

- Each painter gets a continuous sequence of boards.
- A board cannot be divided between painters.
- Every board must be painted.
- We want to minimize the maximum total length assigned to a painter.

### **Example**

```
int[] boards = {10, 20, 30, 40};
int k = 2;
```

We have:

- 4 boards.
- 2 painters.
- Both painters must receive contiguous boards.

One possible distribution:

**Painter 1**

# **10**

# **20**

# **30**

Total workload = 10 + 20 + 30 = 60

**Painter 2**

# **40**

Total workload = 40

**Maximum workload**

# **60**

Our objective is to minimize:

\\[ \max(60,40)=60 \\]

**Answer = 60**

## **B. Brute Force Approach**

### **Intuition**

What are we trying to minimize?

The maximum workload assigned to any painter.

Let's try different maximum workload limits.

```
Maximum workload = 40 → Not possible
Maximum workload = 50 → Not possible
Maximum workload = 60 → Possible
Maximum workload = 70 → Possible
Maximum workload = 80 → Possible
```

The smallest valid maximum workload is 60.

### **How do we check whether a workload is possible?**

Suppose:

```
boards = [10, 20, 30, 40];
k = 2;
maxWorkload = 60;
```

We assign boards sequentially.

```
Painter 1:
10 + 20 + 30 = 60

Painter 2:
40
```

Two painters are sufficient.

Now suppose:

```
maxWorkload = 50;
```

```
Painter 1:
10 + 20 = 30

Painter 2:
30

Painter 3:
40
```

We need 3 painters, but only 2 are available.

Therefore, 50 is not possible.

### **Algorithm**

1. Find the maximum board length.
2. Find the sum of all board lengths.
3. Try every possible maximum workload from `max(boards)` to `sum(boards)`.
4. For each workload, calculate how many painters are required.
5. If the required painters are at most `k`, save the answer.
6. Return the minimum valid workload.

### **Java Code — Brute Force**

```

class Solution {

    public long painterPartition(int[] boards, int k) {

        long low = 0;
        long high = 0;

        for (int board : boards) {
            low = Math.max(low, board);
            high += board;
        }

        long answer = high;

        for (long limit = low; limit <= high; limit++) {

            if (canPaint(boards, k, limit)) {
                answer = limit;
                break;
            }
        }

        return answer;
    }

    private boolean canPaint(
        int[] boards,
        int k,
        long limit
    ) {

        int painters = 1;
        long currentWorkload = 0;

        for (int board : boards) {

            if (currentWorkload + board <= limit) {

                currentWorkload += board;

            } else {

                painters++;
                currentWorkload = board;
            }

            if (painters > k) {
                return false;
            }
        }

        return true;
    }
}

```

### **Complexity**

Let:

- `n` = number of boards.
- `S` = sum of all board lengths.
- `M` = maximum board length.

| Operation             | Complexity             |
| --------------------- | ---------------------- |
| Finding range         | O(n)                   |
| Trying every workload | O(S - M + 1)           |
| Feasibility check     | O(n)                   |
| Total time            | O(n + (S - M + 1) × n) |
| Auxiliary space       | O(1)                   |

This is inefficient when the sum of board lengths is large.

## **C. Efficient Approach — Binary Search on Answer**

### **Intuition**

Instead of checking every possible workload, we use binary search.

Think about this:

**If we can paint all boards using 2 painters with a maximum workload of 60, can we also do it with a maximum workload of 70?**

Yes.

**If we cannot paint all boards with a maximum workload of 50, can we do it with a maximum workload of 40?**

No.

The pattern is:

- Smaller maximum workload → More painters required.
- Larger maximum workload → Fewer painters required.

This gives us a monotonic property.

**Feasibility pattern**

**40**

**50**

**60**

**70**

**80**

**90**

**100**

Not possible

Possible

We need the minimum feasible workload, so we search for the first valid value.

This is the opposite of Aggressive Cows.

### **Binary Search Range**

```
long low = max(boards);
long high = sum(boards);
```

**Why&#x20;**`low = maximum board length`**?**

Because a board cannot be divided between painters.

If the largest board is 40, at least one painter must paint all 40 units of that board.

Therefore, the maximum workload cannot be less than 40.

**Why&#x20;**`high = sum(boards)`**?**

In the worst case, one painter paints every board.

So the maximum workload cannot exceed the sum of all boards.

### **Java Code — Optimized**

```

class Solution {

    public long painterPartition(int[] boards, int k) {

        long low = 0;
        long high = 0;

        for (int board : boards) {

            low = Math.max(low, board);
            high += board;
        }

        long answer = high;

        while (low <= high) {

            long mid = low + (high - low) / 2;

            if (canPaint(boards, k, mid)) {

                answer = mid;
                high = mid - 1;

            } else {

                low = mid + 1;
            }
        }

        return answer;
    }

    private boolean canPaint(
        int[] boards,
        int k,
        long limit
    ) {

        int painters = 1;
        long currentWorkload = 0;

        for (int board : boards) {

            if (currentWorkload + board <= limit) {

                currentWorkload += board;

            } else {

                painters++;
                currentWorkload = board;
            }

            if (painters > k) {
                return false;
            }
        }

        return true;
    }
}

```

### **Understand&#x20;**`canPaint()`**&#x20;deeply**

This function answers:

**Can we paint all boards using at most&#x20;**`k`**&#x20;painters if each painter can handle a maximum workload of&#x20;**`limit`**?**

Let's understand each statement.

**1. Initialize painters**

```
int painters = 1;
long currentWorkload = 0;
```

We start with one painter and zero assigned workload.

**2. Check whether the current board fits**

```
if (currentWorkload + board <= limit) {
    currentWorkload += board;
}
```

If the current painter can handle the next board without exceeding the limit, assign it to that painter.

Example:

```
limit = 60

Current workload = 30
Next board = 20

30 + 20 = 50 <= 60
```

So we assign that board to the current painter.

**3. If the board does not fit, assign it to another painter**

```
else {
    painters++;
    currentWorkload = board;
}
```

Example:

```
limit = 50

Current workload = 30
Next board = 30

30 + 30 = 60 > 50
```

The current painter cannot paint this board.

We assign it to a new painter.

Notice that we reset:

```
currentWorkload = board;
```

We don't reset it to zero because the current board is already assigned to the new painter.

**4. Check whether we exceeded the available painters**

```
if (painters > k) {
    return false;
}
```

If we need more painters than available, the current workload limit is not feasible.

Otherwise, after processing every board, return true.

## **D. Complete Dry Run**

Input:

```
boards = [10, 20, 30, 40];
k = 2;
```

Initial range:

```
low = 40
high = 100
```

**Binary search iterations**

**Iteration 1**

Possible

low = 40, high = 100

# **mid = 70**

Painter 1: 10 + 20 + 30 = 60

Painter 2: 40

2 painters needed → Save 70

Search left: high = 69

**Iteration 2**

Not possible

low = 40, high = 69

# **mid = 54**

Painter 1: 10 + 20 = 30

Painter 2: 30

Painter 3: 40

3 painters needed → Not possible

Search right: low = 55

**Iteration 3**

Possible

low = 55, high = 69

# **mid = 62**

Painter 1: 10 + 20 + 30 = 60

Painter 2: 40

2 painters needed → Save 62

Search left: high = 61

**Iteration 4**

Not possible

low = 55, high = 61

# **mid = 58**

Painter 1: 10 + 20 = 30

Painter 2: 30

Painter 3: 40

3 painters needed → Not possible

Search right: low = 59

**Iteration 5**

Possible

low = 59, high = 61

# **mid = 60**

Painter 1: 10 + 20 + 30 = 60

Painter 2: 40

2 painters needed → Save 60

Search left: high = 59

**Final answer**

# **60**

Loop terminates because low = 59 and high = 59? Actually after the last iteration, high becomes 59, so low = 59 and high = 59. One final check at 59 is required.

**Correction to the iteration sequence:** At the last step, 59 is checked next. With a limit of 59, the painters need 3 painters, so it is infeasible. Then `low = 60`, `high = 59`, and the loop terminates. The final answer remains 60.

### **Complexity**

| Complexity           | Value                 |
| -------------------- | --------------------- |
| Finding search range | O(n)                  |
| Binary search        | O(log(S - M + 1))     |
| Feasibility check    | O(n)                  |
| Total time           | O(n × log(S - M + 1)) |
| Auxiliary space      | O(1)                  |

Where `S` is the sum of boards and `M` is the maximum board length.

# **3. Most Important: Compare Both Problems**

This is where you should develop pattern recognition for interviews.

## **Aggressive Cows vs Painter's Partition**

| Concept                        | Aggressive Cows                  | Painter's Partition        |
| ------------------------------ | -------------------------------- | -------------------------- |
| Objective                      | Maximize minimum distance        | Minimize maximum workload  |
| Binary search                  | Maximum feasible                 | Minimum feasible           |
| Search direction if possible   | Right                            | Left                       |
| Search direction if impossible | Left                             | Right                      |
| Search range                   | 1 to max position − min position | Max board to sum of boards |
| Feasibility condition          | Cows placed ≥ k                  | Painters needed ≤ k        |
| Greedy strategy                | Place cows as early as possible  | Fill painter until limit   |
| Sorting                        | Required                         | Not required               |

## **4. The binary search template to remember**

**Pattern 1: Find maximum feasible answer**

Used in:

- Aggressive Cows
- Maximum Candies Allocated to K Children
- Magnetic Force Between Two Balls

```
while (low <= high) {

    int mid = low + (high - low) / 2;

    if (isPossible(mid)) {

        answer = mid;
        low = mid + 1;  // Search right

    } else {

        high = mid - 1; // Search left
    }
}
```

**Pattern 2: Find minimum feasible answer**

Used in:

- Painter's Partition
- Book Allocation
- Split Array Largest Sum
- Capacity to Ship Packages Within D Days

```
while (low <= high) {

    int mid = low + (high - low) / 2;

    if (isPossible(mid)) {

        answer = mid;
        high = mid - 1; // Search left

    } else {

        low = mid + 1;  // Search right
    }
}
```

## **5. How to identify Binary Search on Answer in an interview?**

Ask yourself these four questions:

1. Am I trying to maximize or minimize some value?
2. Can I guess an answer and write a function to check whether it is possible?
3. If one answer is possible, are all larger or smaller answers also possible?
4. Can I efficiently check feasibility using greedy logic?

If the answer to these questions is yes, Binary Search on Answer is a strong candidate.

## **6. Important edge cases to remember**

| Problem             | Edge case          | Expected behavior                          |
| ------------------- | ------------------ | ------------------------------------------ |
| Aggressive Cows     | `k = 2`            | Maximum distance between two stalls        |
| Aggressive Cows     | `k = n`            | Minimum gap between adjacent sorted stalls |
| Aggressive Cows     | Unsorted positions | Sort before checking                       |
| Painter's Partition | `k = 1`            | One painter paints all boards              |
| Painter's Partition | `k = n`            | Each painter paints one board              |
| Painter's Partition | Largest board      | Cannot assign less than the largest board  |
| Painter's Partition | Large sum          | Use `long` to prevent overflow             |

**Important distinction:** The painter feasibility function checks whether we need *at most* `k` painters. For the standard problem, where `1 <= k <= n` and board lengths are positive, this is equivalent to using exactly `k` painters because a contiguous group can be split further.

---
---

# 10. Split Array Largest Sum (LeetCode 410)

## 1. Problem Understanding

We are given an array `nums` and an integer `k`.

We need to split the array into exactly `k` non-empty contiguous subarrays such that the **largest subarray sum is minimized**.

Return the minimum possible value of that largest subarray sum.

### Example

```text
nums = [
    7,
    2,
    5,
    10,
    8
], k = 2

Possible Split: [
    7,
    2,
    5
] [
    10,
    8
]

Largest Sum = max(14,
18) = 18
```

Answer = `18`

---

## 2. Brute Force Approach Summary

Generate all possible ways to divide the array into `k` subarrays.

For each partition:

* Calculate sum of every subarray.
* Find the largest sum.
* Keep track of minimum among all possibilities.

### Complexity

```text
Time Complexity: Exponential
Space Complexity: O(k)
```

Not feasible for large inputs.

---

## 3. Most Efficient Approach

### Binary Search on Answer

Instead of finding the partition directly, we binary search the answer.

The answer must lie between:

```text
max(nums)        ← minimum possible answer
sum(nums)        ← maximum possible answer
```

For a candidate value `mid`:

* Check whether array can be divided into at most `k` subarrays
* Such that no subarray sum exceeds `mid`.

If possible:

```text
Try smaller answer
```

Else:

```text
Need larger answer
```

---

## 4. Java Code

```java
class Solution {
    public int splitArray(int[] nums, int k) {

        int low = 0;
        long high = 0;

        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }

        while (low < high) {

            long mid = low + (high - low) / 2;

            if (canSplit(nums, k, mid)) {
                high = mid;
            } else {
                low = (int)mid + 1;
            }
        }

        return low;
    }

    private boolean canSplit(int[] nums, int k, long maxSum) {

        int count = 1;
        long currentSum = 0;

        for (int num : nums) {

            if (currentSum + num > maxSum) {
                count++;
                currentSum = num;

                if (count > k)
                    return false;
            } else {
                currentSum += num;
            }
        }

        return true;
    }
}
```

---

## 5. Algorithm

1. Set:

   * `low = maximum element`
   * `high = total array sum`
2. Perform Binary Search.
3. For each `mid`:

   * Form subarrays greedily.
   * Whenever sum exceeds `mid`, start a new subarray.
4. If required subarrays ≤ `k`

   * Try smaller answer.
5. Else

   * Increase answer.
6. Return `low`.

---

## 6. Complexity Analysis

### Time Complexity

```text
O(n × log(sum(nums)))
```

### Space Complexity

```text
O(1)
```

---

## 7. Pattern to Identify & Remember Quickly

### Pattern

**Binary Search on Answer**

### Recognition Clues

* Need to minimize maximum value.
* Answer range exists.
* Feasibility check can be performed.

### Memory Trick

> Whenever you see:
>
> "Minimize the maximum"
>
> Think:
>
> "Can I binary search the answer?"

---

## 8. Interview Explanation

> The brute force solution tries every possible partition, which is exponential. Instead, I binary search the largest allowed subarray sum. The minimum answer can never be smaller than the maximum element, and the maximum answer is the total array sum. For every candidate sum, I greedily form subarrays and count how many partitions are required. If I can split the array into at most k parts, I try a smaller answer; otherwise, I increase the limit. This gives an O(n log(sum)) solution.

---

# 774. Minimize Max Distance to Gas Station

## 1. Problem Understanding

We are given existing gas station positions and can add `k` new stations.

Goal:

Minimize the maximum distance between adjacent gas stations.

Return the smallest possible maximum distance.

---

## 2. Brute Force Approach Summary

Repeatedly place a station in the largest gap.

After each insertion:

* Recalculate all gaps.
* Continue until `k` stations are inserted.

### Complexity

```text
Time Complexity: O(k × n)
```

Still expensive for large constraints.

---

## 3. Most Efficient Approach

### Binary Search on Distance

Instead of deciding positions directly:

Binary search the maximum allowed distance `D`.

For every gap:

```text
gap = stations[i] - stations[i-1]
```

Number of stations needed:

```text
(gap / D)
```

More precisely:

```java
(int)(gap / D)
```

adjusted when perfectly divisible.

If required stations ≤ k:

```text
Distance D is achievable.
```

Try smaller distance.

---

## 4. Java Code

```java
class Solution {
    public double minmaxGasDist(int[] stations, int k) {
        double low = 0;
        double high = 0;
        for (int i = 1; i < stations.length; i++) {
            high = Math.max(high, stations[i] - stations[i - 1]);
        }
        while (high - low > 1e-6) {
            double mid = low + (high - low) / 2;

            if (canPlace(stations, k, mid)) {
                high = mid;
            } else {
                low = mid;
            }
        }
        return high;
    }

    private boolean canPlace(int[] stations, int k, double dist) {
        int required = 0;
        for (int i = 1; i < stations.length; i++) {
            double gap = stations[i] - stations[i - 1];

            required += (int) (gap / dist);

            if (gap % dist == 0) {
                required--;
            }
            if (required > k) {
                return false;
            }
        }
        return true;
    }
}
```

---

## 5. Algorithm

1. Find maximum existing gap.
2. Binary search possible answer distance.
3. For each distance:

   * Calculate stations required.
4. If required ≤ k:

   * Try smaller distance.
5. Else:

   * Increase distance.
6. Continue until precision reached.

---

## 6. Complexity Analysis

### Time Complexity

```text
O(n × log(MaxGap / Precision))
```

### Space Complexity

```text
O(1)
```

---

## 7. Pattern to Identify & Remember Quickly

### Pattern

**Binary Search on Decimal Answer**

### Recognition Clues

* Minimize maximum distance.
* Continuous/decimal answer.
* Feasibility can be checked.

### Memory Trick

> Integer answer → Binary Search on integers
>
> Decimal answer → Binary Search on doubles

---

## 8. Interview Explanation

> The key observation is that we are minimizing the maximum gap. This suggests binary search on the answer. For a candidate maximum distance D, I calculate how many additional stations are required so that no gap exceeds D. If the required stations are within k, then D is feasible and I try a smaller value. Otherwise, I increase D. This produces an O(n log(range/precision)) solution.

---

# 875. Koko Eating Bananas

## 1. Problem Understanding

Koko has several piles of bananas.

She can eat:

```text
k bananas/hour
```

Need to find the minimum eating speed such that all bananas are finished within `h` hours.

---

## 2. Brute Force Approach Summary

Try every possible speed:

```text
1,
2,
3,
4 ... maxPile
```

For each speed:

* Compute total hours needed.

Return first valid speed.

### Complexity

```text
O(maxPile × n)
```

Too slow.

---

## 3. Most Efficient Approach

### Binary Search on Answer

Possible speed range:

```text
1 → maxPile
```

For speed `mid`:

Calculate total hours:

```java
hours += ceil(pile / mid)
```

If total hours ≤ h:

```text
Speed is sufficient
```

Try smaller speed.

Else:

```text
Need faster speed
```

---

## 4. Java Code

```java
class Solution {

    public int minEatingSpeed(int[] piles, int h) {

        int low = 1;
        int high = 0;

        for (int pile : piles) {
            high = Math.max(high, pile);
        }

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (canEat(piles, h, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    private boolean canEat(int[] piles, int h, int speed) {

        long hours = 0;

        for (int pile : piles) {
            hours += (pile + speed - 1) / speed;
        }

        return hours <= h;
    }
}
```

---

## 5. Algorithm

1. Set:

   * `low = 1`
   * `high = maximum pile`
2. Binary search eating speed.
3. Calculate hours required.
4. If hours ≤ h:

   * Try smaller speed.
5. Else:

   * Increase speed.
6. Return minimum valid speed.

---

## 6. Complexity Analysis

### Time Complexity

```text
O(n × log(maxPile))
```

### Space Complexity

```text
O(1)
```

---

## 7. Pattern to Identify & Remember Quickly

### Pattern

**Binary Search on Answer**

### Recognition Clues

* Find minimum rate/speed/capacity.
* Feasibility checking exists.
* Answer range is monotonic.

### Memory Trick

Questions containing:

```text
Minimum Speed
Minimum Capacity
Minimum Rate
Minimum Time
```

usually indicate:

```text
Binary Search on Answer
```

---

## 8. Interview Explanation

> A brute force approach would test every possible eating speed from 1 to the largest pile size. Instead, I binary search the speed. For a candidate speed, I calculate the total hours required using ceiling division. If Koko can finish within h hours, I try a smaller speed; otherwise, I increase the speed. Since feasibility is monotonic, binary search works efficiently and reduces the complexity to O(n log(maxPile)).
----------------------------------------------------------------------------------------------


# 2064. Minimized Maximum of Products Distributed to Any Store

## 1. Problem Understanding

We are given:

* `n` stores.
* `quantities[i
]` represents the number of products of the `i-th` type.
* A store can receive products of only one type.
* A product type can be distributed across multiple stores.

We need to distribute all products such that the **maximum number of products assigned to any store is minimized**.

---

## 2. Brute Force Approach

Try every possible maximum product limit per store from:

```java
1 to max(quantities)
```

For each limit:

* Calculate how many stores are needed.
* Check whether total stores required ≤ `n`.

Return the smallest valid limit.

### Complexity

Let:

```java
M = max(quantities)
```

**Time Complexity:** `O(M × k)`

where `k = quantities.length`

**Space Complexity:** `O(1)`

Not efficient when quantities are large.

---

# 3. Optimal Approach (Binary Search on Answer)

### Observation

Suppose a store can hold at most `X` products.

For a product type having:

```java
quantity = q
```

Stores required:

```java
ceil(q / X)
```

If total stores required ≤ `n`, then distribution is possible.

Also:

* If `X` works,
* Any larger value also works.

This is a monotonic search space.

Therefore, Binary Search can be applied.

---

## Java Code

```java
class Solution {

    public int minimizedMaximum(int n, int[] quantities) {

        int low = 1;
        int high = 0;

        for (int quantity : quantities) {
            high = Math.max(high, quantity);
        }

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (canDistribute(quantities, n, mid)) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    private boolean canDistribute(int[] quantities,
                                  int stores,
                                  int maxProductsPerStore) {

        long requiredStores = 0;

        for (int quantity : quantities) {

            requiredStores +=
                (quantity + maxProductsPerStore - 1)
                / maxProductsPerStore;
        }

        return requiredStores <= stores;
    }
}
```

---

## 4. Algorithm

1. Search Space:

```java
[
    1, max(quantities)
]
```

2. Pick middle value `mid`.

3. Calculate stores needed:

```java
ceil(quantity / mid)
```

4. If stores needed ≤ `n`:

   * Distribution possible.
   * Try smaller answer.

5. Else:

   * Increase limit.

6. Return minimum valid limit.

---

## 5. Pattern to Identify Quickly

### Clues

* Minimize maximum value.
* Fixed resource (`n` stores).
* Feasibility check exists.
* Larger answer is always easier.

### Pattern

**Binary Search on Answer**

```text
Max Products Per Store ↑
Stores Required ↓
```

Monotonic relationship.

---

## 6. Interview Explanation

> The goal is to minimize the maximum number of products assigned to any store. Instead of trying all distributions, I binary search the answer. For a candidate maximum value `X`, I calculate how many stores are required to distribute each product type. If the total required stores are within `n`, then `X` is feasible and I try a smaller value. Otherwise, I increase the limit. Since every larger value remains feasible, Binary Search on Answer is applicable.

### Complexity

**Time:** `O(k log(maxQuantity))`

**Space:** `O(1)`

---

# 2226. Maximum Candies Allocated to K Children

## 1. Problem Understanding

We are given:

* `candies[i
]` = candies in the `i-th` pile.
* `k` children.

Rules:

* Each child must receive the same number of candies.
* Candies for one child must come from a single pile.
* A pile can be split into multiple smaller piles.

We need to find the **maximum candies each child can receive**.

---

## 2. Brute Force Approach

Try every possible candy count from:

```java
1 to max(candies)
```

For each value:

* Calculate how many children can be served.
* Return the largest valid value.

### Complexity

**Time Complexity:** `O(N × MaxCandy)`

**Space Complexity:** `O(1)`

Not feasible for large constraints.

---

# 3. Optimal Approach (Binary Search on Answer)

### Observation

Suppose every child receives:

```java
X candies
```

From a pile:

```java
candies[i
]
```

Number of children served:

```java
candies[i
] / X
```

Total children served:

```java
Σ(candies[i
] / X)
```

If we can serve at least `k` children:

* `X` is valid.

If `X` is valid:

* Any smaller value is also valid.

This creates a monotonic search space.

---

## Java Code

```java
class Solution {
    public int maximumCandies(int[] candies, long k) {
        int low = 1;
        int high = 0;

        for (int candy : candies) {
            high = Math.max(high, candy);
        }
        int answer = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (canAllocate(candies, k, mid)) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return answer;
    }
    private boolean canAllocate(int[] candies, long k, int candiesPerChild) {
        long childrenServed = 0;

        for (int candy : candies) {
            childrenServed += candy / candiesPerChild;
            if (childrenServed >= k) {
                return true;
            }
        }
        return false;
    }
}
```

---

## 4. Algorithm

1. Search Space:

```java
[
    1, max(candies)
]
```

2. Choose candidate value `mid`.

3. Count children that can receive:

```java
candies[i
] / mid
```

4. If children served ≥ `k`:

   * Valid answer.
   * Try larger value.

5. Else:

   * Reduce answer.

6. Return maximum valid value.

---

## 5. Pattern to Identify Quickly

### Clues

* Maximize minimum/equal allocation.
* Feasibility check exists.
* Smaller allocations are always easier.

### Pattern

**Binary Search on Answer**

```text
Candies Per Child ↑
Children Served ↓
```

Monotonic relationship.

---

## 6. Interview Explanation

> We need to maximize the number of candies each child receives while ensuring at least `k` children can be served. For a candidate value `X`, each pile can contribute `candies[i
] / X` children. Summing across all piles tells us whether `X` is feasible. If we can serve at least `k` children, we try a larger value; otherwise, we decrease it. Because feasibility changes monotonically, Binary Search on Answer is the optimal solution.

### Complexity

**Time:** `O(N log(max(candies)))`

**Space:** `O(1)`

---

# Master Pattern Summary

| Problem                  | Goal                  | Feasibility Check               |
| ------------------------ | --------------------- | ------------------------------- |
| 1011 Ship Packages       | Min Capacity          | Can ship within D days?         |
| 1482 Bouquets            | Min Day               | Can make M bouquets?            |
| 1760 Balls in Bag        | Min Penalty           | Can reduce within operations?   |
| 2064 Products to Stores  | Min Maximum Products  | Can distribute within N stores? |
| 2226 Candies to Children | Max Candies Per Child | Can serve at least K children?  |

### Recognition Formula

If you see:

```text
Find Minimum X
or
Find Maximum X
```

and can write a function:

```java
boolean isPossible(X)
```

where feasibility changes monotonically, then the solution is:

### Binary Search on Answer

```text
Search Space + Feasibility Function + Monotonic Property
= Binary Search on Answer
```

This is one of the most frequently tested interview patterns in medium and hard-level problems.
----------------------------------------------------------------------------------------------


# Binary Search on Answer — Master Helper Function Cheat Sheet

For all these problems, the hardest part is not Binary Search itself. The real challenge is designing the **boolean feasibility function (`isPossible()`)**.

A useful interview mindset is:

```text
Binary Search finds the answer.
Helper Function validates the answer.
```

The entire pattern becomes:

```java
while(low <= high){

    mid = low + (high - low)/2;

    if(isPossible(mid)){
        // answer works
    }else{
        // answer doesn't work
    }
}
```

The only thing that changes from problem to problem is the logic inside `isPossible(mid)`.

---

# 1. 410. Split Array Largest Sum

## Question Translation

```text
Can we split the array into at most k subarrays
such that no subarray sum exceeds mid?
```

---

## Helper Logic

Treat `mid` as the maximum allowed subarray sum.

Keep adding elements.

Whenever:

```java
currentSum + nums[i
] > mid
```

start a new subarray.

Count total subarrays formed.

---

## Feasibility Function

```java
boolean isPossible(int[] nums, int k, int maxSum)
```

### Logic

```text
subarrays = 1

Keep accumulating.

If sum exceeds maxSum:
    create new subarray
    increment count

Finally:
return subarrays <= k
```

---

## Pattern

```text
mid = maximum allowed subarray sum

Need:
Required Subarrays <= k
```

---

# 2. 774. Minimize Max Distance to Gas Station

## Question Translation

```text
Can we make every gap <= mid
using at most k new stations?
```

---

## Helper Logic

For every gap:

```java
gap = stations[i+1
] - stations[i
]
```

Find how many stations are required.

Formula:

```java
requiredStations += (int)(gap / mid);
```

Special handling:

```java
if(gap % mid == 0)
    requiredStations--;
```

Alternative safer formula:

```java
requiredStations += Math.ceil(gap / mid) - 1;
```

---

## Feasibility Function

```java
boolean isPossible(double mid)
```

### Logic

```text
Calculate total stations needed.

return neededStations <= k
```

---

## Pattern

```text
mid = maximum allowed distance

Need:
Required Stations <= k
```

---

# 3. 875. Koko Eating Bananas

## Question Translation

```text
Can Koko finish all bananas
if she eats mid bananas/hour?
```

---

## Helper Logic

For every pile:

```java
hours += ceil(pile / mid)
```

Total hours needed.

---

## Feasibility Function

```java
boolean isPossible(int speed)
```

### Logic

```text
hours = Σ ceil(pile/speed)

return hours <= h
```

---

## Pattern

```text
mid = eating speed

Need:
Hours Required <= h
```

---

# 4. 1011. Capacity To Ship Packages Within D Days

## Question Translation

```text
Can all packages be shipped
using capacity = mid?
```

---

## Helper Logic

Simulate loading.

Whenever:

```java
currentLoad + weight > mid
```

start next day.

Count days.

---

## Feasibility Function

```java
boolean isPossible(int capacity)
```

### Logic

```text
days = 1

Keep loading.

If capacity exceeded:
    days++

return days <= D
```

---

## Pattern

```text
mid = ship capacity

Need:
Required Days <= D
```

---

# 5. 1482. Minimum Number of Days to Make m Bouquets

## Question Translation

```text
Can we make m bouquets
by day = mid?
```

---

## Helper Logic

A flower is usable if:

```java
bloomDay[i
] <= mid
```

Count consecutive bloomed flowers.

Whenever count reaches:

```java
k
```

make bouquet.

Reset count.

---

## Feasibility Function

```java
boolean isPossible(int day)
```

### Logic

```text
flowers = 0
bouquets = 0

If flower bloomed:
    flowers++

Else:
    flowers = 0

If flowers == k:
    bouquets++
    flowers = 0

return bouquets >= m
```

---

## Pattern

```text
mid = candidate day

Need:
Bouquets Formed >= m
```

---

# 6. 1760. Minimum Limit of Balls in a Bag

## Question Translation

```text
Can every bag be reduced
to at most mid balls
using maxOperations?
```

---

## Helper Logic

For one bag:

```java
operations = (num - 1) / mid
```

Sum operations.

---

## Feasibility Function

```java
boolean isPossible(int penalty)
```

### Logic

```text
operations += (num-1)/penalty

return operations <= maxOperations
```

---

## Pattern

```text
mid = maximum balls allowed

Need:
Operations Required <= maxOperations
```

---

# 7. 2064. Minimized Maximum of Products Distributed to Any Store

## Question Translation

```text
Can all products be distributed
if no store gets more than mid products?
```

---

## Helper Logic

For each quantity:

```java
storesNeeded += ceil(quantity / mid)
```

Sum required stores.

---

## Feasibility Function

```java
boolean isPossible(int maxProducts)
```

### Logic

```text
stores += ceil(quantity/maxProducts)

return stores <= n
```

---

## Pattern

```text
mid = max products/store

Need:
Stores Required <= n
```

---

# 8. 2226. Maximum Candies Allocated to K Children

## Question Translation

```text
Can every child receive
mid candies?
```

---

## Helper Logic

For each pile:

```java
children += pile / mid
```

Count total children served.

---

## Feasibility Function

```java
boolean isPossible(int candiesPerChild)
```

### Logic

```text
children += pile/mid

return children >= k
```

---

## Pattern

```text
mid = candies per child

Need:
Children Served >= k
```

---

# Master Observation Table

| Problem                     | mid Represents     | Calculate           | Valid When                    |
| --------------------------- | ------------------ | ------------------- | ----------------------------- |
| 410 Split Array Largest Sum | Max Subarray Sum   | Required Subarrays  | `subarrays <= k`              |
| 774 Gas Station             | Max Distance       | Required Stations   | `stationsNeeded <= k`         |
| 875 Koko Bananas            | Eating Speed       | Required Hours      | `hours <= h`                  |
| 1011 Ship Packages          | Ship Capacity      | Required Days       | `days <= D`                   |
| 1482 Bouquets               | Day                | Bouquets Formed     | `bouquets >= m`               |
| 1760 Balls in Bag           | Max Balls Allowed  | Operations Required | `operations <= maxOperations` |
| 2064 Products Distribution  | Max Products/Store | Stores Required     | `stores <= n`                 |
| 2226 Candies Allocation     | Candies Per Child  | Children Served     | `children >= k`               |

---

# Ultimate Binary Search on Answer Recognition Rule

Whenever you see:

```text
Find Minimum X
or
Find Maximum X
```

Ask:

### Step 1

```text
Can I verify whether a candidate answer X works?
```

If YES →

Create:

```java
boolean isPossible(X)
```

---

### Step 2

Check monotonicity.

```text
If X works,
do all larger values work?
```

OR

```text
If X works,
do all smaller values work?
```

If YES →

Apply Binary Search on Answer.

---

# Interview One-Liner

> In Binary Search on Answer problems, the key is to convert the optimization problem into a feasibility problem. Instead of directly finding the minimum or maximum answer, I binary search the answer space and design a helper function that determines whether a candidate answer is valid. Once the feasibility condition becomes monotonic, Binary Search can efficiently find the optimal answer.


----------------------------------------------------------------------------------------------
Pattern 62: Find First/Last Occurrence
----------------------------------------------------------------------------------------------
# 34. Find First and Last Position of Element in Sorted Array

## Problem Understanding

Given a sorted array `nums` and a target value, return the starting and ending position of the target.

If the target is not present, return `[
    -1,
    -1
]`.

Since the array is sorted, a logarithmic time solution is expected.

---

## Brute Force Approach

### Idea

Traverse the entire array and find:

* First occurrence of target.
* Last occurrence of target.

### Steps

1. Iterate through the array.
2. Whenever target is found:

   * Update first occurrence if not already set.
   * Continuously update last occurrence.
3. Return both indices.

### Complexity

* Time: **O(n)**
* Space: **O(1)**

### Limitation

Does not utilize the sorted property of the array.

---

# Optimal Approach: Binary Search Twice

### Intuition

Since the array is sorted:

* Use Binary Search to find the **first occurrence**.
* Use Binary Search again to find the **last occurrence**.

This reduces the search space by half every iteration.

---

## Algorithm

### Find First Occurrence

1. Perform Binary Search.
2. If target found:

   * Store index.
   * Move left (`high = mid - 1`) to find earlier occurrence.
3. Return stored index.

### Find Last Occurrence

1. Perform Binary Search.
2. If target found:

   * Store index.
   * Move right (`low = mid + 1`) to find later occurrence.
3. Return stored index.

---

## Java Code (Optimal)

```java
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = findFirst(nums, target);
        int last = findLast(nums, target);
        return new int[]{first, last};
    }

    private int findFirst(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        int ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                ans = mid;
                high = mid - 1;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }

    private int findLast(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        int ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                ans = mid;
                low = mid + 1;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }
}
```

---

## Pattern to Identify & Remember Quickly

### Pattern

**Binary Search on Boundaries**

### Recognition Clues

* Sorted array.
* Need first occurrence, last occurrence, lower bound, upper bound.
* Expected complexity around `O(log n)`.

### Memory Trick

> Whenever you hear "first position",
"last position",
"range of target", think: Binary Search for Left Boundary + Right Boundary.

---

## Complexity Analysis

### Time Complexity

```text
O(log n) + O(log n) = O(log n)
```

### Space Complexity

```text
O(1)
```

---

## Interview Explanation

> Since the array is sorted, a linear scan would work but takes O(n). We can leverage Binary Search to find the leftmost occurrence and rightmost occurrence separately. Whenever the target is found, instead of returning immediately, we continue searching on the left side for the first occurrence and on the right side for the last occurrence. This gives an O(log n) solution with constant extra space.

---

# 658. Find K Closest Elements

## Problem Understanding

Given:

* A sorted array `arr`
* An integer `k`
* A value `x`

Return the `k` closest elements to `x`.

Rules:

* If two elements are equally close, choose the smaller element.
* Final answer must be sorted in ascending order.

---

## Brute Force Approach

### Idea

Compute distance of every element from `x`.

### Steps

1. Store `(distance, value)` pairs.
2. Sort based on:

   * Smaller distance first.
   * Smaller value if distance is same.
3. Pick first `k` elements.
4. Sort selected elements.

### Complexity

* Time: **O(n log n)**
* Space: **O(n)**

---

# Optimal Approach: Binary Search on Window Start

### Key Observation

The answer will always form a **contiguous window of size k**.

Instead of finding individual elements:

Find the starting index of that window.

Possible window starts:

```text
0 to n-k
```

---

## Intuition

Compare:

```text
arr[mid
]
arr[mid + k
]
```

For a window of size `k`.

If:

```text
x - arr[mid
] > arr[mid + k
] - x
```

Then the right side is closer.

Move right.

Otherwise move left.

---

## Algorithm

1. Set:

   * `left = 0`
   * `right = n - k`
2. Binary search on window start.
3. Compare:

   ```text
   x - arr[mid
]
   arr[mid + k
] - x
   ```
4. Move search space accordingly.
5. Window starts at `left`.
6. Return `arr[left ... left+k-1
]`.

---

## Java Code (Optimal)

```
class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {

        int left = 0;
        int right = arr.length - k;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (x - arr[mid
            ] > arr[mid + k
            ] - x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        List<Integer> result = new ArrayList<>();

        for (int i = left; i < left + k; i++) {
            result.add(arr[i
            ]);
        }

        return result;
    }
}
```

---

## Pattern to Identify & Remember Quickly

### Pattern

**Binary Search on Answer / Window**

### Recognition Clues

* Sorted array.
* Need contiguous block/window.
* Need closest, minimum, maximum, feasible range.
* Better than sliding window because search space is monotonic.

### Memory Trick

> If the answer is a fixed-size window inside a sorted array, think about Binary Search on the window's starting index.

---
```

## Complexity Analysis

### Time Complexity

```text
Binary Search: O(log(n-k))
Building Answer: O(k)

Overall: O(log(n-k) + k)
```

### Space Complexity

```text
O(k)
```

(Required for returning the result.)

---

## Interview Explanation

> Since the array is already sorted, the k closest elements must form a contiguous window. Instead of checking every element, I binary search the starting index of the window. For a candidate window starting at `mid`, I compare the distance of `x` from the left boundary `arr[mid
]` and the element just outside the window `arr[mid + k
]`. If the right side is closer, I move the window right; otherwise, I keep it on the left. This efficiently finds the optimal window in O(log(n-k)) time, after which I collect the k elements.
----------------------------------------------------------------------------------------------

----------------------------------------------------------------------------------------------
Pattern 63: Median / Kth across Two Sorted Arrays
----------------------------------------------------------------------------------------------

# 4. Median of Two Sorted Arrays

## Problem Understanding

Given two sorted arrays `nums1` and `nums2` of sizes `m` and `n`, return the median of the combined sorted array.

The challenge is to achieve **O(log(min(m,n)))** time complexity instead of merging both arrays.

---

## Brute Force Approach

### Idea

Merge both sorted arrays into a new sorted array and then find the median.

### Steps

1. Merge using two pointers.
2. Find:

   * Middle element if total length is odd.
   * Average of two middle elements if even.

### Complexity

* Time: **O(m + n)**
* Space: **O(m + n)**

### Limitation

Does not satisfy the required logarithmic complexity.

---

# Optimal Approach: Binary Search on Partition

## Intuition

Instead of merging arrays, partition both arrays such that:

```text
Left Half Elements = Right Half Elements
```

And:

```text
max(left partition)
<=
min(right partition)
```

Once the correct partition is found:

### Odd Length

```text
Median = max(left partition)
```

### Even Length

```text
Median =
(max(left) + min(right)) / 2
```

Always perform binary search on the smaller array.

---

## Algorithm

1. Ensure `nums1` is the smaller array.
2. Binary search on partition index of `nums1`.
3. Calculate corresponding partition in `nums2`.
4. Find:

   * left1
   * right1
   * left2
   * right2
5. Check partition validity:

   * `left1 <= right2`
   * `left2 <= right1`
6. Compute median.
7. Otherwise adjust partition.

---

## Java Code (Optimal)

```java
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        if (nums1.length > nums2.length)
            return findMedianSortedArrays(nums2, nums1);

        int m = nums1.length;
        int n = nums2.length;

        int low = 0;
        int high = m;

        while (low <= high) {

            int cut1 = low + (high - low) / 2;
            int cut2 = (m + n + 1) / 2 - cut1;

            int left1 = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1
            ];
            int right1 = (cut1 == m) ? Integer.MAX_VALUE : nums1[cut1
            ];

            int left2 = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1
            ];
            int right2 = (cut2 == n) ? Integer.MAX_VALUE : nums2[cut2
            ];

            if (left1 <= right2 && left2 <= right1) {

                if ((m + n) % 2 == 0) {
                    return (Math.max(left1, left2)
                           + Math.min(right1, right2)) / 2.0;
                }

                return Math.max(left1, left2);
            }

            if (left1 > right2) {
                high = cut1 - 1;
            } else {
                low = cut1 + 1;
            }
        }

        return 0.0;
    }
}
```

---

## Pattern to Identify & Remember Quickly

### Pattern

**Binary Search on Partition**

### Recognition Clues

* Two sorted arrays.
* Need median/kth element.
* Logarithmic complexity required.
* Combined array concept without merging.

### Memory Trick

> Whenever two sorted arrays and median/kth element appear together, think "partition both arrays into valid left and right halves."

---

## Complexity Analysis

### Time Complexity

```text
O(log(min(m,n)))
```

### Space Complexity

```text
O(1)
```

---

## Interview Explanation

> Since both arrays are sorted, merging them would take O(m+n). Instead, I binary search on the smaller array to find a partition where every element on the left side is less than or equal to every element on the right side. Once this valid partition is found, the median can be derived directly from boundary elements. This achieves O(log(min(m,n))) time and O(1) space.

---

# 719. Find K-th Smallest Pair Distance

## Problem Understanding

Given an array `nums` and an integer `k`, find the k-th smallest absolute difference among all possible pairs.

Example:

```text
nums = [
    1,
    3,
    1
]

Pairs:
(1,
1) -> 0
(1,
3) -> 2
(1,
3) -> 2

Distances = [
    0,
    2,
    2
]

k = 1

Answer = 0
```

---

## Brute Force Approach

### Idea

Generate every pair.

### Steps

1. Generate all pair distances.
2. Store in list.
3. Sort distances.
4. Return kth smallest.

### Complexity

* Time: **O(n² log n²)**
* Space: **O(n²)**

### Limitation

Impossible for large constraints.

---

# Optimal Approach: Binary Search on Answer

## Key Observation

Distance range:

```text
Minimum = 0
Maximum = max(nums) - min(nums)
```

Instead of finding the distance directly:

Binary search on possible distance value.

---

## Intuition

For a candidate distance `mid`:

Count how many pairs have:

```text
distance <= mid
```

If count ≥ k:

```text
Answer could be smaller
```

Otherwise:

```text
Need larger distance
```

This monotonic behavior allows binary search.

---

## Counting Pairs

Sort array first.

Use sliding window:

For every right pointer:

Move left pointer until:

```text
nums[right
] - nums[left
] <= mid
```

Number of valid pairs:

```text
right - left
```

---

## Algorithm

1. Sort array.
2. Binary search distance range.
3. Count pairs having distance ≤ mid.
4. If count ≥ k:

   * Search smaller distance.
5. Else:

   * Search larger distance.
6. Return answer.

---

## Java Code (Optimal)

```java
class Solution {

    public int smallestDistancePair(int[] nums, int k) {

        Arrays.sort(nums);

        int low = 0;
        int high = nums[nums.length - 1
        ] - nums[
            0
        ];

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (countPairs(nums, mid) >= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    private int countPairs(int[] nums, int maxDistance) {

        int count = 0;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {

            while (nums[right
            ] - nums[left
            ] > maxDistance) {
                left++;
            }

            count += right - left;
        }

        return count;
    }
}
```

---

## Pattern to Identify & Remember Quickly

### Pattern

**Binary Search on Answer + Sliding Window**

### Recognition Clues

* Kth smallest/largest value.
* Answer lies in a numeric range.
* Can count how many values satisfy a condition.

### Memory Trick

> If you can answer "How many values are ≤ X?", then Binary Search on Answer is usually possible.

---

## Complexity Analysis

### Time Complexity

```text
Sorting      : O(n log n)

Binary Search: O(log W)

Counting     : O(n)

Overall:
O(n log n + n log W)
```

Where:

```text
W = max(nums) - min(nums)
```

### Space Complexity

```text
O(1)
```

---

## Interview Explanation

> The key insight is that the answer is a distance value, not a specific pair. Distances lie between 0 and max-min. For a candidate distance, I count how many pairs have distance less than or equal to it using a sliding window. Since the count increases monotonically with distance, binary search can efficiently find the smallest distance whose count is at least k.

---

# 378. Kth Smallest Element in a Sorted Matrix

## Problem Understanding

Given an `n × n` matrix where:

* Rows are sorted.
* Columns are sorted.

Return the kth smallest element.

Example:

```text
1  5  9
10 11 13
12 13 15

k = 8

Answer = 13
```

---

## Brute Force Approach

### Idea

Flatten matrix into array.

### Steps

1. Copy all elements.
2. Sort.
3. Return kth element.

### Complexity

* Time: **O(n² log n²)**
* Space: **O(n²)**

---

# Optimal Approach: Binary Search on Value Space

## Key Observation

Search range:

```text
low = matrix[
    0
][
    0
]
high = matrix[n-1
][n-1
]
```

We binary search on values, not indices.

---

## Intuition

For a candidate value `mid`:

Count how many elements are:

```text
<= mid
```

If count ≥ k:

```text
Answer could be smaller
```

Else:

```text
Need larger values
```

---

## Efficient Counting

Start from bottom-left.

```text
If matrix[row
][col
] <= mid

all elements above are also <= mid
```

Add:

```text
row + 1
```

Move right.

Otherwise move up.

Counting becomes O(n).

---

## Algorithm

1. Binary search value range.
2. Count elements ≤ mid.
3. If count ≥ k:

   * Search left half.
4. Else:

   * Search right half.
5. Return low.

---

## Java Code (Optimal)

```java
class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;

        int low = matrix[0][0];
        int high = matrix[n - 1][n - 1];

        while (low < high) {
            int mid = low + (high - low) / 2;
            int count = countLessOrEqual(matrix, mid);

            if (count >= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    private int countLessOrEqual(int[][] matrix, int target) {
        int n = matrix.length;

        int row = n - 1;
        int col = 0;
        int count = 0;
        while (row >= 0 && col < n) {
            if (matrix[row][col] <= target) {
                count += row + 1;
                col++;
            } else {
                row--;
            }
        }
        return count;
    }
}
```

---

## Pattern to Identify & Remember Quickly

### Pattern

**Binary Search on Answer**

### Recognition Clues

* Matrix rows and columns sorted.
* Kth smallest/largest element.
* Can count elements ≤ X efficiently.

### Memory Trick

> If the matrix is sorted in both directions and asks for kth smallest, think "Binary Search on Value + Count ≤ Mid".

---

## Complexity Analysis

### Time Complexity

```text
Binary Search Range : O(log(max-min))

Counting Per Step   : O(n)

Overall:
O(n log(max-min))
```

### Space Complexity

```text
O(1)
```

---

## Interview Explanation

> Instead of extracting elements in sorted order, I binary search on the value range between the smallest and largest matrix elements. For each candidate value, I efficiently count how many elements are less than or equal to it by traversing from the bottom-left corner. Since this count is monotonic, binary search can locate the kth smallest value in O(n log(max-min)) time with constant extra space.
----------------------------------------------------------------------------------------------
