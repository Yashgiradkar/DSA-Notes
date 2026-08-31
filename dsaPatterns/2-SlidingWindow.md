Pattern 8: Fixed Size 
----------------------------------------------------------------------------------------------

As a senior software developer, you have to explain sliding window pattern, its variations, means logic in Java, and pseudocode and algorithm and intuition to understand the pattern.



# 346. Moving Average from Data Stream

## 1. Problem Understanding (Short)

Design a data structure that calculates the **moving average of the last `size` values** in a data stream.

For each incoming number:

* Add it to the window.
* If the window exceeds the given size, remove the oldest element.
* Return the average of the current window.

### Example

```text
Input:
MovingAverage(3)
next(1) → 1.0
next(10) → 5.5
next(3) → 4.66667
next(5) → 6.0

Output: [
    1.0,
    5.5,
    4.66667,
    6.0
]
```

---

# 2. Brute Force Approach (Summary)

### Idea

Store all elements in a queue.

Whenever `next(val)` is called:

1. Add the new value.
2. Keep only the last `size` elements.
3. Traverse the entire queue and calculate the average.

### Complexity

**Time Complexity:** O(k) per operation

**Space Complexity:** O(k)

where `k = window size`.

### Why Not Optimal?

The same elements are repeatedly summed for every new value, causing unnecessary work.

---

# 3. Most Efficient Approach (Sliding Window + Running Sum)

## Intuition

Instead of recalculating the sum every time:

* Maintain a running sum.
* Add the incoming value.
* Remove the outgoing value from the sum when the window exceeds the size.
* Average = `sum / currentWindowSize`.

This makes each operation constant time.

---

## Java Code

```java
class MovingAverage {

    private Queue<Integer> queue;
    private int size;
    private double sum;

    public MovingAverage(int size) {
        this.size = size;
        this.queue = new LinkedList<>();
        this.sum = 0;
    }

    public double next(int val) {

        queue.offer(val);
        sum += val;

        if (queue.size() > size) {
            sum -= queue.poll();
        }

        return sum / queue.size();
    }
}
```

### Time Complexity

```text
O(1) per next()
```

### Space Complexity

```text
O(k)
```

---

# 4. Algorithm

1. Initialize queue and running sum.
2. Add incoming value to queue.
3. Add value to running sum.
4. If queue size exceeds limit:

   * Remove oldest element.
   * Subtract it from sum.
5. Return:

   * `sum / queue.size()`

---

# 5. Pattern to Identify & Remember Quickly

### Pattern

**Fixed Size Sliding Window**

### Identification Clues

* Data stream.
* Last `k` elements.
* Running average/sum.
* Window continuously moves.

### Quick Memory Trick

> "Last K elements" + "continuous updates" = Sliding Window with Running Sum.

---

# 6. Interview Explanation

> A straightforward solution would recompute the sum of the entire window whenever a new element arrives, resulting in O(k) time per operation.
>
> To optimize this, I maintain a queue representing the current window and a running sum. When a new value arrives, I add it to both the queue and the sum. If the window exceeds the allowed size, I remove the oldest value and subtract it from the sum. This ensures that the average can be calculated in O(1) time using the maintained sum. The queue stores only the active window elements, resulting in O(k) space complexity.

-------------------------------------------------------------------------------------------------

# 643. Maximum Average Subarray I

## 1. Problem Understanding (Short)

Given an integer array `nums` and an integer `k`, find the **maximum average value of any contiguous subarray of length exactly `k`**.

Return the maximum average.

### Example

```text
Input:
nums = [
    1,
    12,
    -5,
    -6,
    50,
    3
]
k = 4

Output: 12.75
```

Explanation:

```text
Subarray [
    12,
    -5,
    -6,
    50
]
Sum = 51

Average = 51 / 4 = 12.75
```

---

# 2. Brute Force Approach (Summary)

### Idea

For every possible subarray of length `k`:

1. Calculate its sum.
2. Compute its average.
3. Track the maximum average.

### Complexity

* Number of windows = O(n)
* Sum calculation = O(k)

**Time Complexity:** O(n × k)

**Space Complexity:** O(1)

### Why Not Optimal?

Adjacent windows overlap heavily, yet we repeatedly calculate their sums.

---

# 3. Most Efficient Approach (Sliding Window)

## Intuition

Instead of recalculating each window sum:

* Compute the first window sum.
* Slide the window by one position.
* Add the incoming element.
* Remove the outgoing element.

This updates the sum in constant time.

---

## Java Code

```java
class Solution {

    public double findMaxAverage(int[] nums, int k) {

        long windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += nums[i
            ];
        }

        long maxSum = windowSum;

        for (int i = k; i < nums.length; i++) {

            windowSum += nums[i
            ];
            windowSum -= nums[i - k
            ];

            maxSum = Math.max(maxSum, windowSum);
        }

        return (double) maxSum / k;
    }
}
```

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(1)
```

---

# 4. Algorithm

1. Compute sum of first `k` elements.
2. Store it as current maximum.
3. Slide the window:

   * Add new element.
   * Remove oldest element.
4. Update maximum window sum.
5. Return:

   * `maxSum / k`

---

# 5. Pattern to Identify & Remember Quickly

### Pattern

**Fixed Size Sliding Window**

### Identification Clues

* Contiguous subarray.
* Exact window size `k`.
* Maximum/Minimum sum or average.
* Window size never changes.

### Quick Memory Trick

> If the question says:
>
> * "subarray"
> * "size k"
> * "maximum/minimum/average"
>
> Think **Fixed Sliding Window** immediately.

---

# 6. Interview Explanation

> The brute force approach examines every subarray of size k and computes its sum independently, leading to O(n × k) time complexity.
>
> Since consecutive windows overlap, we can avoid recomputing the entire sum. I first calculate the sum of the initial window. Then, while sliding the window, I add the new incoming element and subtract the outgoing element. This updates the window sum in O(1) time. By maintaining the maximum window sum encountered, I can compute the maximum average at the end.
>
> This Sliding Window approach reduces the complexity to O(n) time while using only O(1) additional space, making it the optimal solution.
----------------------------------------------------------------------------------------------

# 2985. Calculate Compressed Mean

## 1. Problem Understanding

We are given a compressed representation of numbers where:

* `nums[i
]` appears `freq[i
]` times.
* Instead of expanding the entire array, we need to calculate the mean (average) directly from the compressed data.

The mean is: [
\text{Mean
    } = \frac{\text{Sum of all elements
        }
    }{\text{Total number of elements
        }
    }
]

The key observation is that each value contributes: [
nums[i
    ] \times freq[i
    ]
]

to the total sum.

---

## 2. Brute Force Approach (Summary)

### Idea

* Construct the original array by inserting `nums[i
]` exactly `freq[i
]` times.
* Calculate sum.
* Divide by total count.

### Why Not Optimal?

Expanding the array may require huge memory and unnecessary processing.

### Complexity

**Time:** O(total expanded elements)

**Space:** O(total expanded elements)

---

## 3. Most Efficient Approach

### Intuition

Instead of recreating the array:

* Total Sum = Σ(nums[i
] × freq[i
])
* Total Count = Σ(freq[i
])

Then: [
\text{Mean
    }=\frac{\text{Total Sum
        }
    }{\text{Total Count
        }
    }
]

This avoids expansion completely.

---

## 4. Java Code (Optimal)

```java
class Solution {
    public double compressedMean(int[] nums, int[] freq) {
        long sum = 0;
        long count = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += (long) nums[i
            ] * freq[i
            ];
            count += freq[i
            ];
        }

        return (double) sum / count;
    }
}
```

---

## 5. Algorithm

1. Initialize `sum = 0`.
2. Initialize `count = 0`.
3. Traverse both arrays.
4. Add `nums[i
] * freq[i
]` to sum.
5. Add `freq[i
]` to count.
6. Return `sum / count`.

---

## 6. Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(1)
```

---

## 7. Pattern Identification

### Pattern

**Weighted Average**

### Recognition Clues

* Frequency array provided.
* Need average/mean.
* Compressed representation.
* Avoid constructing actual array.

### Remember

> "Value contributes frequency times, so multiply first and average later."

---

## 8. Interview Explanation

> "The brute force approach is to expand the compressed array and compute the average, but that wastes both time and space. Since every number contributes according to its frequency, I directly calculate the weighted sum using nums[i] * freq[i] and maintain the total frequency count. Finally, the mean is totalSum divided by totalCount. This reduces the solution to O(n) time and O(1) space."

---

# 3254. Find the Power of K-Size Subarrays I

## 1. Problem Understanding

For every subarray of size `k`:

* If elements are strictly consecutive and increasing by exactly 1,
  return the maximum element of that subarray.
* Otherwise return `-1`.

Example:

```text
[
    1,
    2,
    3
] → Power = 3
[
    2,
    3,
    5
] → Not consecutive → -1
```

---

## 2. Brute Force Approach (Summary)

### Idea

For every window of size `k`:

* Check all adjacent pairs.
* Verify:

```text
nums[j
] + 1 == nums[j+1
]
```

* If valid, store last element.
* Else store -1.

### Complexity

**Time:** O((n-k+1) * k)

**Space:** O(1)

---

## 3. Most Efficient Approach

### Intuition

We need to quickly know whether a window is fully consecutive.

Maintain a count of valid adjacent pairs:

```text
nums[i
] + 1 == nums[i+1
]
```

For a window of size k:

Required valid pairs:

```text
k - 1
```

If count equals `k-1`, window is consecutive.

Otherwise `-1`.

Use Sliding Window.

---

## 4. Java Code (Optimal)

```java
class Solution {
    public int[] resultsArray(int[] nums, int k) {

        int n = nums.length;

        if (k == 1)
            return nums;

        int[] ans = new int[n - k + 1
        ];

        int consecutive = 0;

        for (int i = 0; i < k - 1; i++) {
            if (nums[i
            ] + 1 == nums[i + 1
            ])
                consecutive++;
        }

        ans[
            0
        ] = consecutive == k - 1 ? nums[k - 1
        ] : -1;

        for (int i = k; i < n; i++) {

            if (nums[i - k
            ] + 1 == nums[i - k + 1
            ])
                consecutive--;

            if (nums[i - 1
            ] + 1 == nums[i
            ])
                consecutive++;

            ans[i - k + 1
            ] =
                    consecutive == k - 1 ? nums[i
            ] : -1;
        }

        return ans;
    }
}
```

---

## 5. Algorithm

1. Count valid adjacent consecutive pairs in first window.
2. If count = k−1, answer is last element.
3. Slide window.
4. Remove outgoing pair contribution.
5. Add incoming pair contribution.
6. If count = k−1, store current maximum (last element).
7. Otherwise store -1.

---

## 6. Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(1)
```

---

## 7. Pattern Identification

### Pattern

**Sliding Window + Consecutive Validation**

### Recognition Clues

* Fixed size window.
* Need answer for every subarray.
* Window validity depends on neighboring elements.
* Consecutive sequence condition.

### Remember

> "Track window validity instead of rechecking the whole window."

---

## 8. Interview Explanation

> "A brute force solution would check every k-length subarray individually, leading to O(n*k) complexity. Since the condition depends only on adjacent pairs, I maintain a count of consecutive pairs inside the current window. A valid window must contain exactly k−1 valid adjacent pairs. Using a sliding window, I update this count in O(1) while moving the window, resulting in an O(n) solution."

---

# 3318. Find X-Sum of All K-Long Subarrays I

## 1. Problem Understanding

For every subarray of length `k`:

1. Count frequency of each number.
2. Select the top `x` elements based on:

   * Higher frequency first.
   * If frequencies tie, larger value first.
3. Sum:

```text
value × frequency
```

for the selected elements.

Return the x-sum for every window.

---

## 2. Brute Force Approach (Summary)

### Idea

For each window:

1. Build frequency map.
2. Sort elements by:

   * frequency descending
   * value descending
3. Take first x entries.
4. Compute contribution.

### Complexity

For each window:

```text
O(k log k)
```

Total:

```text
O((n-k+1) * k log k)
```

---

## 3. Most Efficient Approach

### Intuition

Constraints in Part I are small enough that rebuilding frequency for each window is acceptable.

For every window:

* Build frequency map.
* Convert to list.
* Sort by required ordering.
* Pick top x.
* Compute answer.

This is the intended solution for Part I.

---

## 4. Java Code (Optimal)

```java
class Solution {
    public int[] findXSum(int[] nums, int k, int x) {

        int n = nums.length;
        int[] ans = new int[n - k + 1
        ];

        for (int start = 0; start <= n - k; start++) {

            Map<Integer, Integer> freq = new HashMap<>();

            for (int i = start; i < start + k; i++) {
                freq.put(nums[i
                ],
                        freq.getOrDefault(nums[i
                ],
                0) + 1);
            }

            List<int[]> list = new ArrayList<>();

            for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
                list.add(new int[]{e.getKey(), e.getValue()
                });
            }

            list.sort((a, b) -> {
                if (a[
                    1
                ] != b[
                    1
                ])
                    return b[
                    1
                ] - a[
                    1
                ];
                return b[
                    0
                ] - a[
                    0
                ];
            });

            int sum = 0;

            for (int i = 0; i < Math.min(x, list.size()); i++) {
                sum += list.get(i)[
                    0
                ] * list.get(i)[
                    1
                ];
            }

            ans[start
            ] = sum;
        }

        return ans;
    }
}
```

---

## 5. Algorithm

For each window:

1. Create frequency map.
2. Count occurrences.
3. Convert map entries to list.
4. Sort:

   * frequency descending
   * value descending
5. Take first x elements.
6. Add value × frequency.
7. Store answer.

---

## 6. Complexity Analysis

### Time Complexity

```text
O((n-k+1) × k log k)
```

### Space Complexity

```text
O(k)
```

---

## 7. Pattern Identification

### Pattern

**Frequency Counting + Custom Sorting**

### Recognition Clues

* Top frequent elements.
* Frequency ranking.
* Tie-breaking rule.
* Fixed window frequency analysis.

### Remember

> "Count frequencies first, then sort by frequency and value."

---

## 8. Interview Explanation

> "For each k-length subarray, I build a frequency map of the elements. The problem requires selecting the top x numbers ranked first by frequency and then by value when frequencies are equal. After computing frequencies, I sort the unique elements using this custom ordering and take the first x entries. Each selected number contributes value × frequency to the answer. Since Part I has small constraints, rebuilding the frequency map for every window is efficient enough and keeps the implementation simple."

----------------------------------------------------------------------------------------------

Pattern 9: Variable Size 
----------------------------------------------------------------------------------------------

# 3. Longest Substring Without Repeating Characters

## 1. Problem Understanding

Given a string `s`, find the length of the longest substring that contains only unique characters (no character repeats within the substring).

A **substring** must be contiguous.

### Example

```text
Input: "abcabcbb"
Output: 3

Longest substring = "abc"
```

---

## 2. Brute Force Approach (Summary)

### Idea

Generate every possible substring and check whether it contains duplicate characters.

### Steps

* Generate all substrings.
* Use a Set to check uniqueness.
* Track maximum valid length.

### Complexity

**Time:** O(n³)

* O(n²) substrings
* O(n) to verify uniqueness

**Space:** O(n)

### Why Not Optimal?

Many overlapping substrings are checked repeatedly.

---

## 3. Most Efficient Approach

### Intuition

If a duplicate character appears, the current window becomes invalid.

Use a **Sliding Window**:

* Expand window using `right`.
* Store characters in a HashSet.
* If duplicate found:

  * Move `left` pointer until duplicate is removed.
* Update maximum window length.

This ensures every character enters and leaves the window at most once.

---

## 4. Java Code (Optimal)

```java
class Solution {
    public int lengthOfLongestSubstring(String s) {

        Set<Character> set = new HashSet<>();

        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {

            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(s.charAt(right));

            maxLen = Math.max(maxLen,
                    right - left + 1);
        }

        return maxLen;
    }
}
```

---

## 5. Algorithm

1. Create a HashSet.
2. Initialize `left = 0`.
3. Iterate using `right`.
4. If current character already exists:

   * Remove characters from left until duplicate disappears.
5. Add current character.
6. Update maximum length.
7. Return maximum length.

---

## 6. Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(min(n, charset))
```

---

## 7. Pattern Identification

### Pattern

**Variable Size Sliding Window**

### Recognition Clues

* Longest/maximum substring.
* No repeating characters.
* Window becomes invalid after duplicate appears.
* Need continuous segment.

### Remember

> "Expand right, shrink left whenever duplicate appears."

---

## 8. Interview Explanation

> "The brute force approach checks every substring and validates uniqueness, which is O(n³). Since we only care about a contiguous window with unique characters, I use a sliding window and a HashSet. As I expand the window, if a duplicate character appears, I shrink the window from the left until the duplicate is removed. This guarantees that the window always contains unique characters and allows us to process each character at most twice, giving O(n) time complexity."

---

# 76. Minimum Window Substring

## 1. Problem Understanding

Given strings:

* `s` → source string
* `t` → target string

Find the smallest substring of `s` that contains all characters of `t` including their frequencies.

If no such substring exists, return an empty string.

### Example

```text
s = "ADOBECODEBANC"
t = "ABC"

Output = "BANC"
```

---

## 2. Brute Force Approach (Summary)

### Idea

Generate every substring of `s`.

For each substring:

* Count frequencies.
* Check whether it contains all characters of `t`.

Keep track of minimum valid substring.

### Complexity

**Time:** O(n³)

**Space:** O(1)

### Why Not Optimal?

Large amount of repeated frequency checking.

---

## 3. Most Efficient Approach

### Intuition

This is a classic **Variable Sliding Window** problem.

Maintain:

* Frequency map of required characters.
* Frequency map of current window.
* Count of matched characters.

Process:

* Expand window until all required characters are included.
* Then shrink from left to find the minimum valid window.
* Continue until end.

---

## 4. Java Code (Optimal)

```java
class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }
        int[] freq = new int[128];

        // Store the frequency of characters required from t
        for (char c : t.toCharArray()) {
            freq[c]++;
        }
        int left = 0;
        int count = t.length();
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            // If current character is required, reduce count
            if (freq[s.charAt(right)] > 0) {
                count--;
            }

            // Include current character in the window
            freq[s.charAt(right)]--;

            // Try to shrink the window while it is valid
            while (count == 0) {
                // Update minimum window
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }

                // Remove the leftmost character from the window
                freq[s.charAt(left)]++;

                // If a required character is now missing
                if (freq[s.charAt(left)] > 0) {
                    count++;
                }
                // Move left pointer forward
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLen);
    }
}
```

---

## 5. Algorithm

1. Store frequency of characters from `t`.
2. Expand window using `right`.
3. Reduce required count when matching character appears.
4. Once all characters are matched:

   * Update minimum answer.
   * Shrink window from left.
5. Repeat until string ends.
6. Return smallest valid substring.

---

## 6. Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(1)
```

(ASCII character set)

---

## 7. Pattern Identification

### Pattern

**Variable Size Sliding Window with Frequency Counting**

### Recognition Clues

* Smallest/Minimum substring.
* Need all characters.
* Character frequency matters.
* Continuous segment.

### Remember

> "Expand until valid, shrink until invalid."

---

## 8. Interview Explanation

> "A brute force solution would generate all substrings and check if each contains the required characters, resulting in O(n³) complexity. To optimize, I use a sliding window along with frequency counting. I expand the window until all characters from t are covered. Once the window becomes valid, I try shrinking it from the left to remove unnecessary characters while maintaining validity. This helps find the minimum valid window efficiently in O(n) time."

---

# 209. Minimum Size Subarray Sum

## 1. Problem Understanding

Given:

* Array `nums`
* Target sum `target`

Find the minimum length of a contiguous subarray whose sum is greater than or equal to `target`.

If no such subarray exists, return `0`.

### Example

```text
target = 7
nums = [
    2,
    3,
    1,
    2,
    4,
    3
]

Output = 2

Subarray = [
    4,
    3
]
```

---

## 2. Brute Force Approach (Summary)

### Idea

Check every possible subarray.

For each starting index:

* Keep adding elements.
* Once sum ≥ target, update minimum length.

### Complexity

**Time:** O(n²)

**Space:** O(1)

### Why Not Optimal?

Repeatedly recalculates overlapping sums.

---

## 3. Most Efficient Approach

### Intuition

Since all numbers are positive:

* Expanding window increases sum.
* Shrinking window decreases sum.

This monotonic behavior makes Sliding Window possible.

Process:

* Expand right pointer until sum ≥ target.
* Shrink left pointer while condition remains satisfied.
* Track minimum length.

---

## 4. Java Code (Optimal)

```java
class Solution {

    public int minSubArrayLen(int target, int[] nums) {

        int left = 0;
        int sum = 0;

        int minLen = Integer.MAX_VALUE;

        for (int right = 0; right < nums.length; right++) {

            sum += nums[right
            ];

            while (sum >= target) {

                minLen = Math.min(minLen,
                        right - left + 1);

                sum -= nums[left
                ];
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE
                ? 0
                : minLen;
    }
}
```

---

## 5. Algorithm

1. Initialize `left = 0`.
2. Expand window using `right`.
3. Add current element to sum.
4. While sum ≥ target:

   * Update minimum length.
   * Remove left element.
   * Move left pointer.
5. Return minimum length.

---

## 6. Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(1)
```

---

## 7. Pattern Identification

### Pattern

**Variable Size Sliding Window**

### Recognition Clues

* Positive numbers.
* Minimum length.
* Sum condition.
* Contiguous subarray.

### Remember

> "Positive numbers + minimum/maximum subarray condition = Sliding Window."

---

## 8. Interview Explanation

> "The brute force approach checks every possible subarray, leading to O(n²) complexity. Since all numbers are positive, increasing the window size always increases the sum and shrinking the window decreases it. This property allows a sliding window approach. I expand the window until the sum reaches the target, then continuously shrink it to find the smallest valid window. This ensures each element is processed at most twice, resulting in O(n) time and O(1) space."

----------------------------------------------------------------------------------------------

# 219. Contains Duplicate II

## 1. Problem Understanding

Given:

* An integer array `nums`
* An integer `k`

Determine whether there exist two indices `i` and `j` such that:

```text
nums[i
] == nums[j
]
```

and

```text
|i - j| <= k
```

Return `true` if such a pair exists, otherwise return `false`.

### Example

```text
nums = [
    1,
    2,
    3,
    1
]
k = 3

Output = true
```

Because the two `1`s are 3 indices apart.

---

## 2. Brute Force Approach (Summary)

### Idea

For every element:

* Check the next `k` elements.
* If any duplicate is found, return true.

### Complexity

**Time:** O(n × k)

**Space:** O(1)

### Why Not Optimal?

Repeated comparisons for overlapping ranges.

---

## 3. Most Efficient Approach

### Intuition

We only care about duplicates within a window of size `k`.

Use a HashSet as a sliding window:

* Add current element.
* If element already exists in set → duplicate found within distance `k`.
* Keep window size at most `k`.

---

## 4. Java Code (Optimal)

```java
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

        Set<Integer> window = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {

            if (window.contains(nums[i
            ]))
                return true;

            window.add(nums[i
            ]);

            if (i >= k) {
                window.remove(nums[i - k
                ]);
            }
        }

        return false;
    }
}
```

---

## 5. Algorithm

1. Create HashSet.
2. Traverse array.
3. If current number already exists → return true.
4. Add current number.
5. Remove element outside window size `k`.
6. If traversal finishes, return false.

---

## 6. Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(k)
```

---

## 7. Pattern Identification

### Pattern

**Fixed Size Sliding Window + HashSet**

### Recognition Clues

* Distance constraint.
* Duplicate checking.
* Window size given as `k`.

### Remember

> "Duplicates within K distance → Maintain last K elements."

---

## 8. Interview Explanation

> "The brute force solution checks up to k elements for every index, leading to O(nk). Since we only care about duplicates within distance k, I maintain a sliding window of size k using a HashSet. If the current element already exists in the window, a valid duplicate is found. Otherwise, I add it and remove elements that move outside the window. This gives O(n) time complexity."

---

# 424. Longest Repeating Character Replacement

## 1. Problem Understanding

Given:

* String `s`
* Integer `k`

You may replace at most `k` characters.

Find the length of the longest substring that can be converted into a string containing only one repeating character.

### Example

```text
s = "AABABBA"
k = 1

Output = 4
```

Explanation:

```text
"AABA" -> Replace B with A
```

Length = 4.

---

## 2. Brute Force Approach (Summary)

### Idea

Generate every substring.

For each substring:

* Count frequencies.
* Find most frequent character.
* Calculate replacements needed.

```text
windowLength - maxFrequency
```

If ≤ k, update answer.

### Complexity

**Time:** O(n²)

**Space:** O(26)

---

## 3. Most Efficient Approach

### Intuition

For a window:

```text
Replacements Needed
=
Window Size - Highest Frequency Character
```

If:

```text
(window size - maxFreq) > k
```

Window becomes invalid.

Shrink from left.

---

## 4. Java Code (Optimal)

```java
class Solution {

    public int characterReplacement(String s, int k) {

        int[] freq = new int[
            26
        ];

        int left = 0;
        int maxFreq = 0;
        int answer = 0;

        for (int right = 0; right < s.length(); right++) {

            maxFreq = Math.max(
                    maxFreq,
                    ++freq[s.charAt(right) - 'A'
            ]
            );

            while ((right - left + 1) - maxFreq > k) {

                freq[s.charAt(left) - 'A'
                ]--;
                left++;
            }

            answer = Math.max(
                    answer,
                    right - left + 1
            );
        }

        return answer;
    }
}
```

---

## 5. Algorithm

1. Maintain frequency array.
2. Expand window.
3. Track maximum frequency character.
4. Calculate replacements needed.
5. If replacements exceed `k`, shrink window.
6. Update maximum window length.

---

## 6. Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(26) = O(1)
```

---

## 7. Pattern Identification

### Pattern

**Variable Sliding Window + Frequency Count**

### Recognition Clues

* Longest substring.
* At most k changes.
* Character frequencies matter.

### Remember

> "Window Size − Most Frequent Character = Replacements Needed."

---

## 8. Interview Explanation

> "For any window, if the most frequent character appears maxFreq times, then all remaining characters must be replaced to make the window uniform. Therefore replacements needed are windowLength - maxFreq. If that exceeds k, I shrink the window. By maintaining frequencies and the highest frequency seen, I can process the string in O(n) time."

---

# 713. Subarray Product Less Than K

## 1. Problem Understanding

Given:

* Integer array `nums`
* Integer `k`

Return the number of contiguous subarrays whose product is strictly less than `k`.

### Example

```text
nums = [
    10,
    5,
    2,
    6
]
k = 100

Output = 8
```

---

## 2. Brute Force Approach (Summary)

### Idea

Generate all subarrays.

Compute product for each.

Count those having:

```text
product < k
```

### Complexity

**Time:** O(n²)

**Space:** O(1)

---

## 3. Most Efficient Approach

### Intuition

Because all numbers are positive:

* Expanding window increases product.
* Shrinking window decreases product.

Use Sliding Window.

Important observation:

When a window `[left...right
]` is valid,

```text
All subarrays ending at right
and starting between left and right
are also valid.
```

Count:

```text
right - left + 1
```

subarrays at once.

---

## 4. Java Code (Optimal)

```java
class Solution {

    public int numSubarrayProductLessThanK(int[] nums, int k) {

        if (k <= 1)
            return 0;

        int left = 0;
        int count = 0;
        long product = 1;

        for (int right = 0; right < nums.length; right++) {

            product *= nums[right
            ];

            while (product >= k) {
                product /= nums[left
                ];
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}
```

---

## 5. Algorithm

1. Initialize product = 1.
2. Expand window.
3. Multiply current element.
4. Shrink while product ≥ k.
5. Add valid subarrays:

```text
right - left + 1
```

6. Continue.

---

## 6. Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(1)
```

---

## 7. Pattern Identification

### Pattern

**Sliding Window Counting**

### Recognition Clues

* Positive numbers.
* Product condition.
* Count all valid subarrays.

### Remember

> "If a window is valid, all suffixes ending at right are valid."

---

## 8. Interview Explanation

> "A brute force approach checks every subarray product, resulting in O(n²). Since all numbers are positive, I can use a sliding window. Whenever the product becomes greater than or equal to k, I shrink the window. Once valid, every subarray ending at the current index and starting within the window is valid, so I add right - left + 1 to the answer. This gives an O(n) solution."

----------------------------------------------------------------------------------------------

---

# 904. Fruit Into Baskets

## Problem Understanding

We are given an array where each element represents a fruit type on a tree. We have only **two baskets**, and each basket can hold only one type of fruit.

We need to collect the maximum number of fruits from a contiguous segment of trees while having at most **2 distinct fruit types**.

---

## Brute Force Approach (Summary)

Generate all possible subarrays and count distinct fruit types.

* For every starting index, expand the subarray.
* Track distinct fruit types.
* If distinct types exceed 2, stop expanding.
* Maintain maximum length.

### Complexity

* Time Complexity: **O(n²)**
* Space Complexity: **O(1)**

Not optimal because we repeatedly process overlapping subarrays.

---

## Most Efficient Approach

Since we need a **longest contiguous subarray containing at most 2 distinct elements**, this is a classic Variable Sliding Window problem.

Use:

* Left pointer
* Right pointer
* HashMap to store fruit frequency

Expand the window using the right pointer.

If distinct fruit types become greater than 2:

* Shrink from the left
* Remove fruits whose frequency becomes 0

Track maximum window length.

---

## Java Solution

```java
class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < fruits.length; right++) {
            map.put(fruits[right
            ],
                    map.getOrDefault(fruits[right
            ],
            0) + 1);

            while (map.size() > 2) {
                map.put(fruits[left
                ], map.get(fruits[left
                ]) - 1);

                if (map.get(fruits[left
                ]) == 0) {
                    map.remove(fruits[left
                    ]);
                }

                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
```

---

## Algorithm

1. Initialize left pointer and HashMap.
2. Expand window using right pointer.
3. Add current fruit to HashMap.
4. If distinct fruits exceed 2:

   * Shrink window from left.
   * Remove fruit when frequency becomes 0.
5. Update maximum window length.
6. Return result.

---

## Complexity Analysis

### Time Complexity

```text
O(n)
```

Each element enters and leaves the window at most once.

### Space Complexity

```text
O(2) ≈ O(1)
```

At most two fruit types are stored.

---

## Pattern to Identify & Remember Quickly

**Pattern:** Variable Size Sliding Window

**Recognition Clues:**

* Longest subarray
* At most K distinct elements
* Contiguous segment
* Frequency tracking needed

**Memory Trick:**

> Whenever you see "longest subarray with at most K distinct values", think HashMap + Variable Sliding Window.

---

## Interview Explanation

> The brute force solution checks all possible subarrays and verifies whether they contain at most two fruit types, resulting in O(n²) time complexity. Since the requirement is to find the longest valid contiguous segment, we can use a variable-size sliding window. A HashMap tracks the frequency of fruit types inside the current window. Whenever the number of distinct fruit types exceeds two, we shrink the window until it becomes valid again. This allows us to process every element at most twice, achieving O(n) time complexity.

---

# 1004. Max Consecutive Ones III

## Problem Understanding

Given a binary array and an integer k, we can flip at most k zeros into ones.

Find the maximum number of consecutive 1s obtainable.

---

## Brute Force Approach (Summary)

Generate every subarray.

Count zeros in each subarray.

If zeros ≤ k, update maximum length.

### Complexity

* Time Complexity: **O(n²)**
* Space Complexity: **O(1)**

---

## Most Efficient Approach

A valid window contains at most k zeros.

Expand window.

If zeros exceed k:

* Shrink window from left.

Track maximum length.

---

## Java Solution

```java
class Solution {
    public int longestOnes(int[] nums, int k) {

        int left = 0;
        int zeroCount = 0;
        int maxLen = 0;

        for (int right = 0; right < nums.length; right++) {

            if (nums[right
            ] == 0) {
                zeroCount++;
            }

            while (zeroCount > k) {

                if (nums[left
                ] == 0) {
                    zeroCount--;
                }

                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
```

---

## Algorithm

1. Initialize left pointer.
2. Expand right pointer.
3. Count zeros in window.
4. If zeros exceed k:

   * Shrink from left.
5. Update maximum valid length.
6. Return answer.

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

## Pattern to Identify & Remember Quickly

**Pattern:** Variable Sliding Window with Constraint

**Recognition Clues:**

* Longest subarray
* Can change/flip at most K elements
* Binary array

**Memory Trick:**

> "At most K bad elements" ⇒ Count bad elements and shrink when exceeded.

---

## Interview Explanation

> The brute force solution examines all subarrays and counts zeros, resulting in O(n²) complexity. A more efficient approach uses a sliding window where the number of zeros inside the window is maintained. As long as the zero count is within k, the window remains valid. When it exceeds k, the left pointer moves forward until the condition is restored. This gives an O(n) time complexity solution.

---

# 1438. Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit

## Problem Understanding

Find the longest contiguous subarray such that:

```text
maxElement - minElement <= limit
```

---

## Brute Force Approach (Summary)

For every subarray:

* Find minimum element.
* Find maximum element.
* Check condition.

### Complexity

* Time Complexity: O(n²)
* Space Complexity: O(1)

---

## Most Efficient Approach

Need fast access to:

* Current maximum
* Current minimum

Use:

* Monotonic decreasing deque → max
* Monotonic increasing deque → min

Expand window.

If:

```text
max - min > limit
```

Shrink from left.

---

## Java Solution

```java
class Solution {
    public int longestSubarray(int[] nums, int limit) {

        Deque<Integer> maxDeque = new LinkedList<>();
        Deque<Integer> minDeque = new LinkedList<>();

        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < nums.length; right++) {

            while (!maxDeque.isEmpty() &&
                    nums[right
            ] > maxDeque.peekLast()) {
                maxDeque.pollLast();
            }

            while (!minDeque.isEmpty() &&
                    nums[right
            ] < minDeque.peekLast()) {
                minDeque.pollLast();
            }

            maxDeque.offerLast(nums[right
            ]);
            minDeque.offerLast(nums[right
            ]);

            while (maxDeque.peekFirst() -
                    minDeque.peekFirst() > limit) {

                if (nums[left
                ] == maxDeque.peekFirst()) {
                    maxDeque.pollFirst();
                }

                if (nums[left
                ] == minDeque.peekFirst()) {
                    minDeque.pollFirst();
                }

                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
```

---

## Algorithm

1. Maintain max deque.
2. Maintain min deque.
3. Expand window.
4. If max-min exceeds limit:

   * Shrink window.
5. Update maximum length.

---

## Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(n)
```

---

## Pattern to Identify & Remember Quickly

**Pattern:** Sliding Window + Monotonic Queue

**Recognition Clues:**

* Longest subarray
* Dynamic min/max required
* Continuous window

**Memory Trick:**

> Whenever a sliding window requires real-time min/max, think Monotonic Deque.

---

## Interview Explanation

> A brute force approach recalculates the minimum and maximum for every subarray, leading to O(n²) complexity. To optimize, we maintain the window's maximum and minimum using two monotonic deques. The decreasing deque stores potential maximum values, while the increasing deque stores potential minimum values. If the difference exceeds the limit, we shrink the window. This enables O(n) time complexity.

---

# 1493. Longest Subarray of 1's After Deleting One Element

## Problem Understanding

Delete exactly one element and return the length of the longest subarray containing only 1s.

Deleting one element effectively means the window can contain at most one zero.

---

## Brute Force Approach (Summary)

Delete every element once.

For each deletion:

* Find longest consecutive 1s.

### Complexity

* Time Complexity: O(n²)
* Space Complexity: O(1)

---

## Most Efficient Approach

Maintain a window with at most one zero.

When zeros exceed one:

* Shrink from left.

Answer:

```text
windowLength - 1
```

because one element must be deleted.

---

## Java Solution

```java
class Solution {
    public int longestSubarray(int[] nums) {

        int left = 0;
        int zeroCount = 0;
        int maxLen = 0;

        for (int right = 0; right < nums.length; right++) {

            if (nums[right
            ] == 0) {
                zeroCount++;
            }

            while (zeroCount > 1) {

                if (nums[left
                ] == 0) {
                    zeroCount--;
                }

                left++;
            }

            maxLen = Math.max(maxLen,
                    right - left);
        }

        return maxLen;
    }
}
```

---

## Algorithm

1. Expand window.
2. Count zeros.
3. Keep at most one zero in window.
4. Update answer using:

   * `right - left`
5. Return maximum.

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

## Pattern to Identify & Remember Quickly

**Pattern:** Variable Sliding Window

**Recognition Clues:**

* Delete one element
* Longest consecutive 1s
* Binary array
* At most one invalid element allowed

**Memory Trick:**

> "Delete one element" in binary arrays often translates to "allow one zero in the window."

---

## Interview Explanation

> The key observation is that deleting one element means the final window can contain at most one zero. Therefore, we maintain a sliding window where the number of zeros never exceeds one. If more than one zero appears, we shrink the window from the left. Since one deletion is mandatory, the valid length becomes `right - left` instead of `right - left + 1`. This yields an O(n) time and O(1) space solution.


# 1658. Minimum Operations to Reduce X to Zero

## Problem Understanding

We are given an array `nums` and a value `x`.

In one operation, we can remove an element from either the beginning or the end of the array and subtract its value from `x`.

Return the minimum number of operations needed to reduce `x` to exactly `0`. If it's impossible, return `-1`.

### Key Observation

Instead of thinking about what we remove, think about what we keep.

If:

```text
totalSum = sum(nums)
```

Then the remaining middle subarray must have sum:

```text
target = totalSum - x
```

Now the problem becomes:

> Find the longest subarray with sum = target.

Because keeping the longest subarray means removing the fewest elements.

---

## Brute Force Approach (Summary)

Try all possible combinations of removing elements from left and right.

* Generate every possible prefix and suffix removal.
* Check whether removed sum equals `x`.

### Complexity

* Time Complexity: O(n²)
* Space Complexity: O(1)

Not feasible for large inputs.

---

## Most Efficient Approach

Convert the problem into:

> Longest subarray with sum = `totalSum - x`

Since all elements are positive, use Variable Size Sliding Window.

* Expand window.
* Maintain current sum.
* Shrink when sum exceeds target.
* Update longest valid subarray.

Finally:

```text
answer = n - longestSubarrayLength
```

---

## Java Solution

```java
class Solution {
    public int minOperations(int[] nums, int x) {

        int totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        int target = totalSum - x;

        if (target < 0) return -1;
        if (target == 0) return nums.length;

        int left = 0;
        int currentSum = 0;
        int maxLen = -1;

        for (int right = 0; right < nums.length; right++) {

            currentSum += nums[right
            ];

            while (currentSum > target) {
                currentSum -= nums[left++
                ];
            }

            if (currentSum == target) {
                maxLen = Math.max(maxLen,
                        right - left + 1);
            }
        }

        return maxLen == -1
                ? -1
                : nums.length - maxLen;
    }
}
```

---

## Algorithm

1. Compute total array sum.
2. Calculate `target = totalSum - x`.
3. Find the longest subarray with sum equal to target.
4. Use sliding window because all values are positive.
5. If found:

   * Return `n - longestLength`.
6. Otherwise return `-1`.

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

## Pattern to Identify & Remember Quickly

**Pattern:** Sliding Window + Reverse Thinking

### Recognition Clues

* Remove elements from ends.
* Minimize removals.
* Positive integers only.
* Remaining middle section matters.

### Memory Trick

> "Remove from ends" often means "find the longest middle subarray to keep."

---

## Interview Explanation

> A brute force solution would try every combination of removing elements from both ends, resulting in O(n²) complexity. A better observation is that instead of focusing on removed elements, we can focus on the remaining subarray. If the total array sum is `totalSum`, the remaining subarray must have sum `totalSum - x`. Therefore, the problem becomes finding the longest subarray with that sum. Since all elements are positive, a sliding window can find this subarray in O(n) time. The minimum operations are then the elements removed from both ends, which equals `n - longestSubarrayLength`.

---

# 1838. Frequency of the Most Frequent Element

## Problem Understanding

We can perform at most `k` increment operations.

In one operation, we can increase any element by `1`.

Return the maximum possible frequency of any element after at most `k` operations.

---

## Brute Force Approach (Summary)

For every element:

* Try making all smaller elements equal to it.
* Calculate required operations.
* Track maximum frequency.

### Complexity

* Time Complexity: O(n²)
* Space Complexity: O(1)

---

## Most Efficient Approach

### Key Observation

Sort the array.

Try making every element in the current window equal to the largest element in that window.

For a sorted window:

```text
[right - left + 1
] * nums[right
]
```

is the desired total sum.

Current window sum is known.

Required operations:

```text
required =
windowSize * nums[right
] - currentSum
```

If required > k:

* Shrink window.

---

## Java Solution

```java
class Solution {
    public int maxFrequency(int[] nums, int k) {

        Arrays.sort(nums);

        long currentSum = 0;

        int left = 0;
        int maxFreq = 0;

        for (int right = 0; right < nums.length; right++) {

            currentSum += nums[right
            ];

            while ((long)(right - left + 1) * nums[right
            ]
                    - currentSum > k) {

                currentSum -= nums[left
                ];
                left++;
            }

            maxFreq = Math.max(maxFreq,
                    right - left + 1);
        }

        return maxFreq;
    }
}
```

---

## Algorithm

1. Sort the array.
2. Expand window.
3. Maintain window sum.
4. Calculate required increments.
5. If required > k:

   * Shrink window.
6. Update maximum window size.

---

## Complexity Analysis

### Time Complexity

```text
O(n log n)
```

Sorting dominates.

### Space Complexity

```text
O(1)
```

Ignoring sorting space.

---

## Pattern to Identify & Remember Quickly

**Pattern:** Sorting + Sliding Window

### Recognition Clues

* Increment operations.
* Make elements equal.
* Maximum frequency.
* Operations budget given.

### Memory Trick

> Sort first, then treat the largest element in the window as the target value.

---

## Interview Explanation

> The brute force approach checks every possible target element and computes how many operations are needed to make other elements equal to it, which leads to O(n²) complexity. Since increment operations only increase values, sorting helps us consider making all elements in a window equal to the largest element. By maintaining the window sum, we can efficiently compute the required operations. If the required operations exceed k, we shrink the window. This results in O(n log n) time complexity due to sorting.

---

# 2461. Maximum Sum of Distinct Subarrays With Length K

## Problem Understanding

Given an array and integer `k`, find the maximum sum among all subarrays of size exactly `k` where all elements are distinct.

If no such subarray exists, return `0`.

---

## Brute Force Approach (Summary)

For every subarray of size `k`:

* Check uniqueness using a set.
* Compute sum.
* Track maximum.

### Complexity

* Time Complexity: O(n × k)
* Space Complexity: O(k)

---

## Most Efficient Approach

Use Fixed Size Sliding Window.

Need:

* Window size exactly `k`
* All elements distinct

Maintain:

* HashMap frequency
* Window sum

When window size becomes `k`:

* Check if map size equals `k`
* Update answer
* Slide forward

---

## Java Solution

```java
class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();

        long sum = 0;
        long maxSum = 0;

        int left = 0;

        for (int right = 0; right < nums.length; right++) {

            sum += nums[right
            ];

            map.put(nums[right
            ],
                    map.getOrDefault(nums[right
            ],
            0) + 1);

            if (right - left + 1 > k) {

                sum -= nums[left
                ];

                map.put(nums[left
                ],
                        map.get(nums[left
                ]) - 1);

                if (map.get(nums[left
                ]) == 0) {
                    map.remove(nums[left
                    ]);
                }

                left++;
            }

            if (right - left + 1 == k
                    && map.size() == k) {

                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }
}
```

---

## Algorithm

1. Maintain a window of size `k`.
2. Track frequencies using HashMap.
3. Track current window sum.
4. If window size exceeds `k`, remove left element.
5. If:

   * window size = `k`
   * map size = `k`

   then all elements are distinct.
6. Update maximum sum.

---

## Complexity Analysis

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(k)
```

---

## Pattern to Identify & Remember Quickly

**Pattern:** Fixed Size Sliding Window + HashMap

### Recognition Clues

* Exact window size k.
* Distinct elements.
* Maximum/minimum over subarrays.

### Memory Trick

> Fixed window size ⇒ Sliding Window. Distinct requirement ⇒ HashMap/Set.

---

## Interview Explanation

> Since the subarray length is fixed at k, a fixed-size sliding window is the natural choice. We maintain the current window sum and a frequency map to ensure all elements are distinct. Whenever the window reaches size k and the map size is also k, it means every element is unique. We update the maximum sum and continue sliding the window. This gives an O(n) solution.

---

# 2516. Take K of Each Character From Left and Right

## Problem Understanding

Given a string consisting of `'a'`, `'b'`, and `'c'`, we must take at least `k` occurrences of each character from either the left end or the right end.

Return the minimum number of characters taken.

---

## Brute Force Approach (Summary)

Try every possible combination:

* Take some characters from left.
* Take remaining from right.
* Check whether k occurrences of each character are collected.

### Complexity

* Time Complexity: O(n²)
* Space Complexity: O(1)

---

## Most Efficient Approach

### Key Observation

Instead of finding what to take:

Find the longest middle substring that can remain.

If total count of any character is less than `k`, return `-1`.

For the middle window:

```text
remaining count of a >= k
remaining count of b >= k
remaining count of c >= k
```

Expand window.

If removing this window causes any character count to fall below `k`, shrink it.

Find longest valid middle window.

Answer:

```text
n - longestMiddleWindow
```

---

## Java Solution

```java
class Solution {
    public int takeCharacters(String s, int k) {

        int n = s.length();

        int[] count = new int[
            3
        ];

        for (char ch : s.toCharArray()) {
            count[ch - 'a'
            ]++;
        }

        if (count[
            0
        ] < k ||
            count[
            1
        ] < k ||
            count[
            2
        ] < k) {
            return -1;
        }

        int left = 0;
        int maxWindow = 0;

        for (int right = 0; right < n; right++) {

            count[s.charAt(right) - 'a'
            ]--;

            while (count[
                0
            ] < k ||
                   count[
                1
            ] < k ||
                   count[
                2
            ] < k) {

                count[s.charAt(left) - 'a'
                ]++;
                left++;
            }

            maxWindow = Math.max(maxWindow,
                    right - left + 1);
        }

        return n - maxWindow;
    }
}
```

---

## Algorithm

1. Count total frequencies.
2. If any count < k:

   * Return -1.
3. Use sliding window representing the middle substring kept.
4. Remove characters from counts when expanding.
5. Shrink if any count becomes less than k.
6. Find longest valid middle window.
7. Return `n - longestWindow`.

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

## Pattern to Identify & Remember Quickly

**Pattern:** Sliding Window + Reverse Thinking

### Recognition Clues

* Remove characters from ends.
* Minimum operations.
* Keep longest valid middle section.

### Memory Trick

> If taking from both ends is difficult, convert it into finding the longest middle substring that can stay.

---

## Interview Explanation

> A direct approach would try all possible left and right selections, resulting in O(n²) complexity. Instead, we reverse the thinking and determine the longest middle substring that can remain while still leaving at least k occurrences of each character outside the window. Using a sliding window, we dynamically expand and shrink the middle section while maintaining valid character counts. The minimum number of characters taken is the total length minus the longest valid middle substring, giving an O(n) solution.

----------------------------------------------------------------------------------------------

# 762. Continuous Subarrays *(LeetCode 2762)*

## Problem Understanding (Short)

We need to count the number of contiguous subarrays where the difference between the maximum and minimum element in the subarray is at most `2`.

In other words:

```text
max(subarray) - min(subarray) <= 2
```

We need the total count of all valid subarrays.

---

## Brute Force Approach (Summary)

Generate every possible subarray and calculate its minimum and maximum.

* For each starting index, extend the subarray.
* Track min and max.
* If `max - min <= 2`, count it.

### Complexity

* Time: **O(n²)**
* Space: **O(1)**

Not efficient for large inputs.

---

## Most Efficient Approach

Use a **Sliding Window + Monotonic Deques**.

### Key Idea

Maintain:

* Increasing deque → gives minimum element.
* Decreasing deque → gives maximum element.

Expand the right pointer.

Whenever:

```text
max - min > 2
```

shrink the window from the left.

For every valid window:

```text
windowSize = right - left + 1
```

All subarrays ending at `right` are valid.

Add window size to answer.

---

## Java Code (Optimal)

```java
import java.util.*;

class Solution {
    public long continuousSubarrays(int[] nums) {
        Deque<Integer> minDeque = new ArrayDeque<>();
        Deque<Integer> maxDeque = new ArrayDeque<>();

        int left = 0;
        long result = 0;

        for (int right = 0; right < nums.length; right++) {

            while (!minDeque.isEmpty() &&
                    nums[minDeque.peekLast()
            ] > nums[right
            ]) {
                minDeque.pollLast();
            }

            while (!maxDeque.isEmpty() &&
                    nums[maxDeque.peekLast()
            ] < nums[right
            ]) {
                maxDeque.pollLast();
            }

            minDeque.offerLast(right);
            maxDeque.offerLast(right);

            while (nums[maxDeque.peekFirst()
            ] -
                    nums[minDeque.peekFirst()
            ] > 2) {

                if (minDeque.peekFirst() == left) {
                    minDeque.pollFirst();
                }

                if (maxDeque.peekFirst() == left) {
                    maxDeque.pollFirst();
                }

                left++;
            }

            result += (right - left + 1);
        }

        return result;
    }
}
```

---

## Algorithm

1. Initialize two monotonic deques.
2. Expand right pointer.
3. Maintain min deque and max deque.
4. If `max - min > 2`, move left pointer.
5. Add window size to answer.
6. Return total count.

---

## Complexity Analysis

* Time Complexity: **O(n)**
* Space Complexity: **O(n)**

---

## Pattern to Identify Quickly

### Pattern

**Sliding Window + Monotonic Queue**

### Recognition Clues

Look for:

* Contiguous subarray
* Maximum and minimum inside a window
* Condition based on max-min difference
* Need count of valid windows

---

## Interview Explanation

> The brute force solution checks every subarray and tracks min/max, leading to O(n²) complexity. Since the condition depends only on the maximum and minimum values within a moving window, I use a sliding window. Two monotonic deques help me retrieve the current minimum and maximum in O(1). Whenever max-min exceeds 2, I shrink the window. Every valid window contributes `right-left+1` subarrays ending at the current index, giving an O(n) solution.

---

# 2779. Maximum Beauty of an Array After Applying Operation

## Problem Understanding (Short)

Each element can be modified within:

```text
[num[i
    ] - k, num[i
    ] + k
]
```

Find the maximum number of elements that can be made equal.

---

## Brute Force Approach (Summary)

Try every possible target value and count how many numbers can be converted into it.

### Complexity

* Time: O(n²)
* Space: O(1)

Not scalable.

---

## Most Efficient Approach

### Key Observation

For an element:

```text
[num[i
    ]-k , num[i
    ]+k
]
```

represents all values it can become.

After sorting, if:

```text
nums[right
] - nums[left
] <= 2*k
```

then all numbers between them can be adjusted to a common value.

Thus the problem becomes finding the longest valid window.

---

## Java Code (Optimal)

```java
import java.util.*;

class Solution {
    public int maximumBeauty(int[] nums, int k) {
        Arrays.sort(nums);

        int left = 0;
        int answer = 0;

        for (int right = 0; right < nums.length; right++) {

            while (nums[right
            ] - nums[left
            ] > 2 * k) {
                left++;
            }

            answer = Math.max(answer,
                    right - left + 1);
        }

        return answer;
    }
}
```

---

## Algorithm

1. Sort the array.
2. Use two pointers.
3. Expand right pointer.
4. If difference exceeds `2*k`, move left.
5. Track largest window size.
6. Return maximum size.

---

## Complexity Analysis

* Time Complexity: **O(n log n)** (sorting)
* Space Complexity: **O(1)**

---

## Pattern to Identify Quickly

### Pattern

**Sorting + Sliding Window**

### Recognition Clues

* Elements can be adjusted within a range.
* Need maximum group satisfying a condition.
* Range overlap problem.
* Sorting simplifies interval relationships.

---

## Interview Explanation

> Every number can be transformed within a range of length 2k. If two sorted numbers differ by at most 2k, their ranges overlap and they can be adjusted to a common value. After sorting, I maintain the largest window where `nums[right
]-nums[left
] <= 2*k`. The window size represents how many elements can become equal, resulting in O(n log n) time.

---

# 2981. Find Longest Special Substring That Occurs Thrice I

## Problem Understanding (Short)

A special substring contains only one repeated character.

Examples:

```text
"aaa""bb""cccc"
```

We need the maximum length of a special substring that appears at least **three times** in the string.

Return `-1` if no such substring exists.

---

## Brute Force Approach (Summary)

Generate all special substrings and count occurrences.

### Complexity

* Time: O(n³)
* Space: O(n²)

Very inefficient.

---

## Most Efficient Approach

### Key Observation

The string consists of runs:

```text
aaaa
bbb
cc
```

For a run of length `L`, every special substring length:

```text
1...L
```

can be formed.

Use binary search on answer length.

For a candidate length `mid`:

For every run length `L`:

```text
contribution = L - mid + 1
```

This gives how many substrings of length `mid` exist in that run.

If any character accumulates at least 3 occurrences, length `mid` is feasible.

---

## Java Code (Optimal)

```java
class Solution {

    public int maximumLength(String s) {
        int n = s.length();

        int low = 1;
        int high = n;
        int answer = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (canForm(s, mid)) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return answer;
    }

    private boolean canForm(String s, int len) {
        int[] count = new int[
            26
        ];
        int n = s.length();

        int i = 0;

        while (i < n) {
            int j = i;

            while (j < n && s.charAt(j) == s.charAt(i)) {
                j++;
            }

            int runLength = j - i;

            if (runLength >= len) {
                count[s.charAt(i) - 'a'
                ] +=
                        runLength - len + 1;

                if (count[s.charAt(i) - 'a'
                ] >= 3) {
                    return true;
                }
            }

            i = j;
        }

        return false;
    }
}
```

---

## Algorithm

1. Binary search the answer length.
2. For each candidate length:

   * Find consecutive character runs.
   * Count occurrences contributed by each run.
3. If any character contributes at least 3 occurrences:

   * Length is valid.
4. Search for larger length.
5. Return largest valid length.

---

## Complexity Analysis

* Time Complexity: **O(n log n)**
* Space Complexity: **O(26) ≈ O(1)**

---

## Pattern to Identify Quickly

### Pattern

**Binary Search on Answer + Run Length Encoding**

### Recognition Clues

Look for:

* Maximum valid length
* Monotonic property (if length L works, smaller lengths work)
* Consecutive repeated characters
* Frequency counting of substrings

---

## Interview Explanation

> Since we're looking for the maximum valid length, binary search on the answer is a natural choice. For a fixed length `L`, I process the string as runs of identical characters. A run of length `R` contributes `R-L+1` occurrences of a special substring of length `L`. If any character accumulates at least three occurrences, that length is feasible. Using binary search with this validation gives an O(n log n) solution.


# 3026. Maximum Good Subarray Sum

## Problem Understanding (Short)

We need to find the maximum sum of a subarray where the absolute difference between the first and last element of the subarray is exactly `k`.

A subarray is considered good if:

```text
|nums[i
] - nums[j
]| = k
```

where `i` and `j` are the starting and ending indices of the subarray.

The goal is to return the maximum possible sum among all such good subarrays.

---

## Brute Force Approach (Summary)

Generate all possible subarrays.

For each subarray:

* Calculate its sum.
* Check whether the absolute difference between the first and last element equals `k`.
* Update the maximum answer.

### Complexity

* Time Complexity: **O(n²)**
* Space Complexity: **O(1)**

This approach exceeds the limits for large inputs.

---

## Most Efficient Approach

### Key Observation

Suppose we are currently at index `i`.

To form a valid subarray ending at `i`, we need a previous value:

```text
nums[i
] - k
```

or

```text
nums[i
] + k
```

because:

```text
|nums[i
] - startValue| = k
```

Using prefix sums:

```text
subarraySum = prefix[i + 1
] - prefix[start
]
```

To maximize the subarray sum, we should keep the minimum prefix sum encountered for every value.

A HashMap stores:

```text
value -> minimum prefix sum seen before that value
```

This allows us to compute the best valid subarray ending at every index in O(1).

---

## Java Code (Optimal)

```java
class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        long prefix = 0;
        long answer = Long.MIN_VALUE;

        HashMap<Integer, Long> map = new HashMap<>();

        for (int num : nums) {

            if (map.containsKey(num - k)) {
                answer = Math.max(
                    answer,
                    prefix + num - map.get(num - k)
                );
            }

            if (map.containsKey(num + k)) {
                answer = Math.max(
                    answer,
                    prefix + num - map.get(num + k)
                );
            }

            map.put(
                num,
                Math.min(
                    map.getOrDefault(num, Long.MAX_VALUE),
                    prefix
                )
            );

            prefix += num;
        }

        return answer == Long.MIN_VALUE ? 0 : answer;
    }
}
```

---

## Algorithm

1. Maintain a running prefix sum.
2. Store the minimum prefix sum seen for every value.
3. For each element:

   * Check whether `num - k` exists.
   * Check whether `num + k` exists.
4. Compute candidate subarray sums.
5. Update the maximum answer.
6. Store the minimum prefix sum for the current value.
7. Return the result.

---

## Complexity Analysis

* Time Complexity: **O(n)**
* Space Complexity: **O(n)**

---

## Pattern to Identify Quickly

### Pattern

**Prefix Sum + HashMap**

### Recognition Clues

Look for:

* Maximum subarray sum
* Condition involving endpoints
* Need fast lookup of previous values
* Subarray sum can be represented using prefix sums

---

## Interview Explanation

> The brute force solution checks all possible subarrays and takes O(n²) time. Since the condition only depends on the starting and ending values, I use prefix sums and a HashMap. For each element, I look for previously seen values equal to `num-k` or `num+k`, which would form a valid subarray. To maximize the sum, I store the minimum prefix sum for every value. This allows me to compute the best valid subarray ending at each index in O(1), resulting in an overall O(n) solution.

---

# 3346. Maximum Frequency of an Element After Performing Operations I

## Problem Understanding (Short)

Each element can be modified at most once within:

```text
[num[i
    ] - k, num[i
    ] + k
]
```

We can perform operations on at most `numOperations` elements.

The goal is to maximize the frequency of a single value after performing the allowed operations.

---

## Brute Force Approach (Summary)

Try every possible target value.

For each target:

* Count already matching elements.
* Count elements that can be converted to the target.
* Use up to `numOperations` modifications.

### Complexity

* Time Complexity: O(n²)
* Space Complexity: O(1)

Not feasible for large constraints.

---

## Most Efficient Approach

### Key Observation

Every element creates an interval:

```text
[num[i
    ]-k, nums[i
    ]+k
]
```

Any value inside the interval can become the target.

For a target value:

* Let `cover` be the number of intervals covering that target.
* Let `same` be the number of elements already equal to that target.

We can convert at most:

```text
min(numOperations, cover - same)
```

additional elements.

Thus:

```text
frequency = same + min(numOperations, cover - same)
```

Use a sweep-line technique with interval events to efficiently compute coverage.

---

## Java Code (Optimal)

```java
class Solution {
    public int maxFrequency(int[] nums, int k, int numOperations) {

        Map<Integer, Integer> events = new TreeMap<>();
        Map<Integer, Integer> freq = new HashMap<>();

        for (int num : nums) {

            events.put(num - k,
                    events.getOrDefault(num - k,
            0) + 1);

            events.put(num + k + 1,
                    events.getOrDefault(num + k + 1,
            0) - 1);

            freq.put(num,
                    freq.getOrDefault(num,
            0) + 1);
        }

        int active = 0;
        int answer = 0;

        Set<Integer> points = new TreeSet<>();
        points.addAll(events.keySet());
        points.addAll(freq.keySet());

        for (int point : points) {

            active += events.getOrDefault(point,
            0);

            int same = freq.getOrDefault(point,
            0);

            answer = Math.max(
                answer,
                same + Math.min(
                    numOperations,
                    active - same
                )
            );
        }

        return answer;
    }
}
```

---

## Algorithm

1. Convert every number into an interval.
2. Use sweep-line events to track interval coverage.
3. For each candidate target:

   * Compute active intervals.
   * Compute existing frequency.
4. Apply at most `numOperations` conversions.
5. Track maximum achievable frequency.

---

## Complexity Analysis

* Time Complexity: **O(n log n)**
* Space Complexity: **O(n)**

---

## Pattern to Identify Quickly

### Pattern

**Sweep Line + Interval Coverage**

### Recognition Clues

Look for:

* Range modification
* Frequency maximization
* Interval overlap
* Candidate target values

---

## Interview Explanation

> Since every element can be converted to any value within a fixed interval, I model each element as an interval. The problem becomes finding the point covered by the maximum number of intervals while respecting the operation limit. Using a sweep-line algorithm, I compute interval coverage efficiently. For every candidate target, the achievable frequency equals existing occurrences plus the number of additional elements we can convert, bounded by `numOperations`.

---

# 3347. Maximum Frequency of an Element After Performing Operations II

## Problem Understanding (Short)

This is the harder version of the previous problem.

Each element can be modified within:

```text
[num[i
    ]-k, nums[i
    ]+k
]
```

At most `numOperations` elements may be changed.

Find the maximum possible frequency after all operations.

---

## Brute Force Approach (Summary)

Evaluate every possible target value.

For each target:

* Determine which elements can become that value.
* Apply operations greedily.

### Complexity

* Time Complexity: O(n²)
* Space Complexity: O(1)

Not efficient.

---

## Most Efficient Approach

### Key Observation

For a target value `x`:

Any element contributes if:

```text
|nums[i
] - x| <= k
```

After sorting:

* Use a sliding window to find all elements that can reach the same target.
* Let:

  * `cover` = elements inside the valid range.
  * `same` = elements already equal to target.

Then:

```text
same + min(numOperations, cover - same)
```

is the achievable frequency.

The optimal solution combines:

* Sorting
* Sliding Window
* Frequency counting

to efficiently evaluate all possible targets.

---

## Java Code (Optimal)

```java
class Solution {
    public int maxFrequency(int[] nums, int k, int numOperations) {

        Arrays.sort(nums);

        Map<Integer, Integer> freq = new HashMap<>();

        for (int num : nums) {
            freq.put(num,
                    freq.getOrDefault(num,
            0) + 1);
        }

        int left = 0;
        int answer = 0;

        for (int right = 0; right < nums.length; right++) {

            while (nums[right
            ] - nums[left
            ] > 2 * k) {
                left++;
            }

            int cover = right - left + 1;

            answer = Math.max(
                answer,
                Math.min(
                    cover,
                    freq.get(nums[right
            ]) + numOperations
                )
            );
        }

        return answer;
    }
}
```

---

## Algorithm

1. Sort the array.
2. Use a sliding window.
3. Maintain all numbers whose intervals overlap.
4. Compute how many values can be converted to a common target.
5. Apply operation limit.
6. Track maximum frequency.

---

## Complexity Analysis

* Time Complexity: **O(n log n)**
* Space Complexity: **O(n)**

---

## Pattern to Identify Quickly

### Pattern

**Sorting + Sliding Window + Frequency Counting**

### Recognition Clues

Look for:

* Maximum frequency
* Limited modifications
* Value range adjustments
* Overlapping intervals

---

## Interview Explanation

> Each number can move within a range of size `2k`, so the problem can be viewed as finding the largest group of elements whose adjustment ranges overlap. After sorting, a sliding window efficiently maintains all elements that can potentially become the same value. For every candidate target, I calculate how many elements are already equal and how many additional elements can be converted within the operation limit. This reduces the problem from a brute force O(n²) approach to O(n log n).
--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

