Took Reference from below sheet
DSA Sheets (Primary)
https: //docs.google.com/spreadsheets/d/1EEYzyD_483B-7CmWxsJB_zycdv4Y5dxnzcoEQtaIfuk/edit?gid=329533698#gid=329533698

(dont check EASY Problems from below sheet)
https: //learnyard.com/practice/dsa 
https: //takeuforward.org/dsa/strivers-sde-sheet-top-coding-interview-problems
https: //docs.google.com/spreadsheets/d/1hXserPuxVoWMG9Hs7y8wVdRCJTcj3xMBAEYUOXQ5Xag/htmlview?usp=sharing&pru=AAABgKNT8yo*F9eU_umNKXDH80EEU4vwfw




Your DSA prep is cooked if you say any of the following:
- "I've solved this one before, I'll just re-read it"
- "I don't need a timer, I'll just practice calmly"
- "I grind random problems from random lists"
- "I don't review what I got wrong, I just move on"

Revision creates familiarity.
Interviews test recall.
Familiarity is not recall.

You can solve 500 problems and still blank on a medium you've done twice before. That's not a knowledge gap. That's a retrieval gap.

Here's what actually fixes it: 1 - Spaced recall over passive review.

Close the tab. Open a blank page. Rebuild from memory.
- what pattern is this
- what's the brute force
- what's the optimizing idea
- where do edge cases break

That struggle is where memory gets built. Not the re-reading.

2 - Cluster by pattern, not by platform.

Stop solving random links. Group by sliding window, binary search on answer, union find, interval greedy, tree DFS with state.

Solve 4-6 variations back to back. Your brain stops filing problem numbers. It starts filing the shape underneath. That shape is what survives the actual round.

3 - Add mock pressure from day one.

If you only solve calmly at your desk at midnight with 12 tabs open, that memory is too fragile. Interviews will wipe it clean.

- 25-35 minute timer
- explain out loud
- dry run before coding
- no peeking at notes halfway

Pressure exposes what you actually know vs what you think you know.

4 - 3-line retrospective after every session.

- what pattern I missed
- what signal I ignored in the prompt
- where I froze

That turns effort into feedback. 
Feedback compounds fast.

Most people prep for comfort.
The ones who clear rounds prep for recall.

Fix how you practice. Not how much.



Revision
post learning recall everything in mind (dont read notes)
next day before assignment recall
weekly revision - sunday recall all lectures through notes
revise monthly also



Mind Revise all problems solved on weekdays
Iterate on your brains thought process - 
For which case that particular line is written Focus on quality

Understand patterns, 
deconstruct problem,
 apply logical thinking repeatedly over time

Refine thinking process to convert algorithm line to code

Imagination is the best way to learn

Explain yourself that why it works in simple words,


------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
Prompt - 
i will be providing you a leetcode DSA problem and you have to keep the grammar realistic and Professional as it will be used in coding interviews i will be sending you Problem and code and you have to provide the following in detailed manner. Explain what you understand from the question Brute Force Approach ,Most Efficient Approach , Algorithm, Pattern to Identify and Remember quickly

importanceCount - its the count of how many different sheets, websites, question document this problem has been asked


I. Two Pointer Patterns | importanceCount=1
----------------------------------------------------------------------------------------
Pattern 1: Converging 


1. Container With Most Water

## What I understood from the question
We are given an array where each element represents the height of a vertical line. We need to find two lines that together form a container capable of storing the maximum amount of water.
The amount of water depends on:

* Minimum of the two heights
* Distance between them

Formula:
Area=min(hi,hj)*(j-i)

## Brute Force Approach

Check every possible pair of lines.
For each pair:

* Calculate width = j - i
* Calculate height = min(height[i
], height[j
])
* Compute area
* Keep track of maximum area

### Time Complexity
O(n²)

### Space Complexity
O(1)

## Most Efficient Approach
```
class Solution {
    public int maxArea(int[] height) {
        
        int left = 0;
        int right = height.length - 1;
        int maxWater = 0;

        while (left < right) {
            // Calculate current container area
            int width = right - left;
            int currentHeight = Math.min(height[left], height[right]);
            int area = width * currentHeight;

            // Update maximum area
            maxWater = Math.max(maxWater, area);

            // Move pointer with smaller height
            // because taller height cannot help if smaller one limits area
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
    }
}
```

### Time Complexity
O(n)

### Space Complexity
O(1)

## Algorithm

1. Initialize two pointers:

   * left = 0
   * right = n - 1
2. Calculate current area using:

   * width × minimum height
3. Update maximum area.
4. Move the pointer having smaller height:

   * Smaller height limits water storage.
5. Continue until left < right.
6. Return maximum area.


## Shortcut Memory Trick
“Move the smaller wall because the smaller height is the bottleneck.”

## Core Logic

The container area depends on the smaller height.
If we move the taller line, width decreases but minimum height may still remain the same, so improvement is unlikely.
Moving the smaller line gives a chance to find a taller boundary and increase area.



## One-Line Summary

Use Two Pointers and always move the pointer with smaller height to maximize the water container area efficiently in O(n).




---
# Trapping Rain Water

## 1. Problem Understanding

You are given an array `height[]` where each element represents the height of a vertical bar.

After raining, water can be trapped between these bars.

**Goal:** Calculate the total amount of trapped rainwater.

Example:

```text
Input:  height = [0,1,0,2,1,0,1,3,2,1,2,1]

Output: 6
```

The key idea is that water above index `i` depends on the **highest bar on its left** and the **highest bar on its right**.

For each position:

```text
water[i] = min(maxLeft[i], maxRight[i]) - height[i]
```

if this value is positive.

---

# 2. Brute Force Approach

### Intuition

For every bar `i`:

1. Find the tallest bar to its left.
2. Find the tallest bar to its right.
3. The water level is the smaller of these two heights.
4. Subtract the current bar's height.

```text
water[i] = min(leftMax, rightMax) - height[i]
```

### Example

For:

```text
[3, 0, 2, 0, 4]
```

At index `1`:

```text
leftMax  = 3
rightMax = 4

water = min(3,4) - 0
      = 3
```

### Complexity

For every index, scanning left and right takes `O(n)`.

For `n` indices:

* **Time:** `O(n²)`
* **Space:** `O(1)`

This works, but we can do much better.

---

# 3. Most Efficient Approach — Two Pointers

The optimal solution uses the **Two Pointers** pattern.

Maintain:

```text
left  = 0
right = n - 1

leftMax  = 0
rightMax = 0
```

The important observation is:

> If `height[left] <= height[right]`, then the amount of water at `left` can be determined using `leftMax` without knowing the exact maximum on the right.

Why?

Because we already know there is a bar on the right at least as tall as `height[left]`.

Similarly, when:

```text
height[right] < height[left]
```

we can process the right side using `rightMax`.

This lets us calculate the answer in **one pass**.

---

# 4. Algorithm

1. Initialize two pointers:

   ```text
   left = 0
   right = n - 1
   ```

2. Initialize:

   ```text
   leftMax = 0
   rightMax = 0
   water = 0
   ```

3. While `left < right`:

   * If `height[left] <= height[right]`:

     * If `height[left] >= leftMax`, update `leftMax`.
     * Otherwise, add:

       ```text
       leftMax - height[left]
       ```
     * Move `left` forward.
   * Otherwise:

     * If `height[right] >= rightMax`, update `rightMax`.
     * Otherwise, add:

       ```text
       rightMax - height[right]
       ```
     * Move `right` backward.

4. Return `water`.

---

# 5. Java Solution

```java
class Solution {

    public int trap(int[] height) {
        if (height == null || height.length < 3) {
            return 0;
        }

        int left = 0;
        int right = height.length - 1;

        int leftMax = 0;
        int rightMax = 0;

        int water = 0;

        while (left < right) {

            if (height[left] <= height[right]) {

                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    water += leftMax - height[left];
                }

                left++;

            } else {

                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    water += rightMax - height[right];
                }

                right--;
            }
        }

        return water;
    }
}
```

---

# 7. Pattern to Identify and Remember

### DSA Pattern: **Two Pointers**

This problem is a classic **Two Pointers + Running Maximum** problem.

A useful recognition rule is:

> If you need information from both the left and right sides of an array, and you can determine which side is safe to process based on the boundary values, consider Two Pointers.

Other clues:

* Array problem
* Need left/right information
* Asking for maximum/minimum boundaries
* Can process elements from both ends
* Want `O(n)` instead of repeatedly scanning

### Another common solution

You can also solve this using **Prefix/Suffix Maximum Arrays**:

```text
leftMax[i]  = maximum height from 0 to i
rightMax[i] = maximum height from i to n-1
```

That solution is also `O(n)`, but uses `O(n)` extra space.

The two-pointer solution improves the space complexity to `O(1)`.

---

# 8. Complexity Analysis

| Approach             |       Time |      Space |
| -------------------- | ---------: | ---------: |
| Brute Force          |    `O(n²)` |     `O(1)` |
| Prefix/Suffix Arrays |     `O(n)` |     `O(n)` |
| **Two Pointers**     | **`O(n)`** | **`O(1)`** |

Therefore, the **two-pointer approach is optimal** in both time and auxiliary space.

---

# 9. Interview Explanation

A confident interview explanation could be:

> "For every index, the trapped water depends on the smaller of the maximum height to its left and the maximum height to its right. A brute-force solution finds these maximums for every index, giving `O(n²)` time.
>
> We can optimize this using two pointers. I maintain `leftMax` and `rightMax` while moving pointers inward. If `height[left] <= height[right]`, I process the left side because the right boundary is guaranteed to be at least as high as the current left boundary. Therefore, the left side's trapped water is determined entirely by `leftMax`. Otherwise, I process the right side symmetrically.
>
> Each pointer moves only forward or backward once, so the overall time is `O(n)` and the extra space is `O(1)`."

### The key sentence to remember

**"Process the side with the smaller boundary, because that side determines the water level."**

That's the core insight that makes the two-pointer solution work.
---

----------------------------------------------------------------------------------------
---

# 2. 3Sum (leecode no - 15)

# 1. What I Understand From the Question

We are given an integer array and need to find all unique triplets such that:
nums[i
] + nums[j
] + nums[k
] = 0

Conditions:

* Triplets must contain different indices
* Duplicate triplets are not allowed

# 2. Brute Force Approach

Try every possible triplet using 3 nested loops:

* Pick i
* Pick j
* Pick k
* Check if sum equals 0
* Store unique triplets

Time Complexity: O(n³)
Space Complexity: O(1) excluding result storage

# 3. Most Efficient Approach

Sort the array first:

* Fix one element
* Use Two Pointers for remaining part
* If sum is smaller → move left pointer
* If sum is larger → move right pointer
* If sum becomes 0 → store triplet and skip duplicates

Sorting helps:

* Efficient pointer movement
* Easy duplicate handling

Time Complexity: O(n²)
Space Complexity: O(1) excluding result storage

# 4. Most Efficient Java Code
```java
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        // Sort array for two pointer technique
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            // Skip duplicate fixed elements
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    // Skip duplicate left values
                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    // Skip duplicate right values
                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }
                    left++;
                    right--;
                } else if (sum < 0) {
                    // Need bigger sum
                    left++;
                } else {
                    // Need smaller sum
                    right--;
                }
            }
        }
        return result;
    }
}
```
# 5. Algorithm

1. Sort the array
2. Iterate through each element as fixed element
3. Skip duplicate fixed elements
4. Use two pointers:

   * left = i + 1
   * right = n - 1
5. Calculate sum
6. If:

   * sum == 0 → store triplet and skip duplicates
   * sum < 0 → move left++
   * sum > 0 → move right--
7. Return all unique triplets

# 6. Shortcut Memory Trick

“Sort + Fix One + Two Sum using Two Pointers.”

OR

“Convert 3Sum into multiple 2Sum problems.”

# 7. Core Logic

After fixing one element, the remaining problem becomes finding two numbers whose sum equals:
-target = nums[i
]

Sorting allows efficient pointer movement:

* Smaller sum → move left
* Larger sum → move right

Duplicate skipping ensures unique triplets only.

# 8. One-Line Summary

Sort the array, fix one element, and use Two Pointers to efficiently find unique triplets with sum equal to 0 in O(n²) time.


------------------------------------------------------------------------------
# 3. 3 Sum (leetcode 16)

# 1. What I Understand From the Question

We need to find 3 numbers whose sum is closest to the given target value.
Unlike 3Sum:

* We do NOT need exact target match necessarily
* We only need minimum difference from target
* Return the closest sum, not the triplet

# 2. Brute Force Approach

Generate all possible triplets:

* Calculate sum of every triplet
* Compare absolute difference:
  abs(target - currentSum)
* Store the sum having minimum difference

Time Complexity: O(n³)
Space Complexity: O(1)

# 3. Most Efficient Approach

Use Sorting + Two Pointers:

* Sort the array
* Fix one element
* Use two pointers to search remaining two elements
* Track closest sum continuously

Optimization:

* If current sum is smaller than target → move left++
* If current sum is larger than target → move right--
* If exact target found → return immediately

Time Complexity: O(n²)
Space Complexity: O(1)

# 4. Most Efficient Java Code
```java
class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);

        int closestSum = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < nums.length - 2; i++) {
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int currentSum = nums[i] + nums[left] + nums[right;
                // Update closest sum if current is better
                if (Math.abs(target - currentSum) < Math.abs(target - closestSum)) {
                    closestSum = currentSum;
                }
                // Exact target found
                if (currentSum == target) {
                    return currentSum;
                }
                // Need bigger sum
                else if (currentSum < target) {
                    left++;
                }
                // Need smaller sum
                else {
                    right--;
                }
            }
        }
        return closestSum;
    }
}
```

# 5. Algorithm

1. Sort the array
2. Initialize closestSum with first triplet sum
3. Traverse array using i
4. For every i:

   * left = i + 1
   * right = n - 1
5. Calculate currentSum
6. Update closestSum if:
   abs(target - currentSum) < abs(target - closestSum)
7. Move:

   * left++ if currentSum < target
   * right-- if currentSum > target
8. Return closestSum

# 6. Shortcut Memory Trick

“Sort + Fix One + Move Toward Target.”

OR

“Whenever sum is smaller go right, larger go left.”

# 7. Core Logic

Sorting enables directional movement:

* Smaller sum needs increment
* Larger sum needs decrement

By checking every possible pair around fixed element, we guarantee closest possible sum efficiently.

# 8. One-Line Summary

Sort the array, fix one number, and use Two Pointers to continuously move toward the target while tracking the closest sum in O(n²) time.


--------------------------------------------------------------------------------

# 4. 4sum

# 1. What I Understand From the Question

We need to find all unique quadruplets such that:
nums[a
] + nums[b
] + nums[c
] + nums[d
] = target

Conditions:

* All indices must be distinct
* Duplicate quadruplets are not allowed
* Return all unique combinations

# 2. Brute Force Approach

Use 4 nested loops:

* Generate every possible quadruplet
* Check if sum equals target
* Store unique quadruplets

Time Complexity: O(n⁴)
Space Complexity: O(1) excluding result storage

# 3. Most Efficient Approach

Use Sorting + Nested Loop + Two Pointers:

* Sort the array
* Fix first element
* Fix second element
* Use two pointers for remaining two elements
* Skip duplicates carefully

This reduces complexity significantly.

Time Complexity: O(n³)
Space Complexity: O(1) excluding result storage

# 4. Most Efficient Java Code
```java
class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;

        for (int i = 0; i < n - 3; i++) {
            // Skip duplicate first element
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            for (int j = i + 1; j < n - 2; j++) {
                // Skip duplicate second element
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                int left = j + 1;
                int right = n - 1;

                while (left < right) {
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];

                    if (sum == target) {
                        result.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));

                        // Skip duplicate left values
                        while (left < right && nums[left] == nums[left + 1]) {
                            left++;
                        }
                        // Skip duplicate right values
                        while (left < right && nums[right] == nums[right - 1]) {
                            right--;
                        }

                        left++;
                        right--;
                    } else if (sum < target) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }

        return result;
    }
}
```

# 5. Algorithm

1. Sort the array
2. Fix first element using i
3. Skip duplicate i values
4. Fix second element using j
5. Skip duplicate j values
6. Use two pointers:

   * left = j + 1
   * right = n - 1
7. Calculate sum
8. If:

   * sum == target → store quadruplet and skip duplicates
   * sum < target → left++
   * sum > target → right--
9. Return result

# 6. Shortcut Memory Trick

“4Sum = 2 fixed numbers + classic Two Pointer.”

OR

“Sort → Fix Two → Solve remaining 2Sum.”

# 7. Core Logic

After fixing two elements, remaining task becomes:
Find two numbers whose sum equals:
target - nums[i
] - nums[j
]

Sorting enables efficient pointer movement and duplicate handling.

Important:
Use long while calculating sum to avoid integer overflow.

# 8. One-Line Summary

Sort the array, fix two elements, and use Two Pointers to efficiently find all unique quadruplets equal to target in O(n³) time.


----------------------------------------------------------------------------

# 5. Two Sum 

# 1. What I Understand From the Question

We are given an unsorted array and a target value.
We need to find two indices such that:
nums[i
] + nums[j
] = target

Conditions:

* Each input has exactly one solution
* Same element cannot be used twice
* Return indices, not values

# 2. Brute Force Approach

Check every possible pair:

* Use two nested loops
* If sum equals target, return indices

Time Complexity: O(n²)
Space Complexity: O(1)

# 3. Most Efficient Approach

Use HashMap:

* Store number and its index
* For every element:

  * Find complement = target - nums[i
]
  * If complement already exists in map → answer found
  * Else store current element

This avoids checking all pairs.

Time Complexity: O(n)
Space Complexity: O(n)

# 4. Most Efficient Java Code

```java
class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Stores number -> index
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int complement = target - nums[i
            ];

            // If complement already exists
            if (map.containsKey(complement)) {

                return new int[]{
                    map.get(complement),
                    i
                };
            }
            // Store current number and index
            map.put(nums[i
            ], i);
        }

        return new int[]{-1,-1};
    }
}
```

# 5. Algorithm

1. Create HashMap
2. Traverse array
3. For each element:

   * Compute complement = target - nums[i
]
4. If complement exists in map:

   * Return stored index and current index
5. Else:

   * Store current number with index
6. Return answer

# 6. Shortcut Memory Trick

“Target - Current = Needed Complement.”

OR

“Store visited numbers and search complement instantly.”

# 7. Core Logic

Instead of searching entire array again for the second number:

* Store previously seen numbers in HashMap
* Check in O(1) whether required complement already exists

This converts nested loop solution into single traversal.

# 8. One-Line Summary

Use a HashMap to store visited numbers and instantly find the required complement in O(n) time.



----------------------------------------------------------------------------------------------

# 6. 3Sum Smaller ( leetcode 259)

# 1. What I Understand From the Question

We are given an integer array and a target value.
We need to count the number of triplets such that:
nums[i
] + nums[j
] + nums[k
] < target

Conditions:

* Indices must be distinct
* Return count of valid triplets
* We do not need to return actual triplets

# 2. Brute Force Approach

Generate all possible triplets:

* Use 3 nested loops
* Calculate sum
* If sum < target → increment count

Time Complexity: O(n³)
Space Complexity: O(1)

# 3. Most Efficient Approach

Use Sorting + Two Pointers:

* Sort the array
* Fix one element
* Use two pointers for remaining elements

Key Observation:
If:
nums[i
] + nums[left
] + nums[right
] < target

Then all elements between:
left and right

will also form valid triplets because array is sorted.

So instead of counting one by one:
count += (right - left)

Time Complexity: O(n²)
Space Complexity: O(1)

# 4. Most Efficient Java Code

```java

class Solution {
    public int threeSumSmaller(int[] nums, int target) {

        Arrays.sort(nums);

        int count = 0;

        for (int i = 0; i < nums.length - 2; i++) {

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                if (sum < target) {
                    // All pairs between left and right are valid
                    count += (right - left);

                    left++;
                } else {
                    // Need smaller sum
                    right--;
                }
            }
        }

        return count;
    }
}
```

# 5. Algorithm

1. Sort the array
2. Initialize count = 0
3. Fix one element using i
4. Set:

   * left = i + 1
   * right = n - 1
5. Calculate current sum
6. If sum < target:

   * Add (right - left) to count
   * Move left++
7. Else:

   * Move right--
8. Return count

# 6. Shortcut Memory Trick

“If one triplet works, everything inside sorted window also works.”

OR

“Sort + Two Pointers + Bulk Counting.”

# 7. Core Logic

After sorting:
If current triplet sum is already smaller than target,
then reducing right further will only decrease sum more.

So all combinations from:
left to right

become valid immediately.

This avoids checking each triplet individually.

# 8. One-Line Summary

Sort the array and use Two Pointers to count all valid triplets efficiently by leveraging the sorted property for bulk counting in O(n²) time.

----------------------------------------------------------------------------------------------

# 7. intersection of two arrays (leetcode 349)

# 1. What I Understand From the Question

We are given two integer arrays and need to return their intersection.
The result should contain:

* Only unique elements
* Elements present in both arrays
* Order does not matter

# 2. Brute Force Approach

Compare every element of first array with every element of second array:

* If elements match, store in a set to avoid duplicates

Time Complexity: O(n × m)
Space Complexity: O(k) for storing unique intersection elements

# 3. Most Efficient Approach

Use HashSet:

* Store all elements of first array in a set
* Traverse second array
* If element exists in first set → add to result set
* Convert result set to array

HashSet provides O(1) average lookup time.

Time Complexity: O(n + m)
Space Complexity: O(n + k)

# 4. Most Efficient Java Code

```java
import java.util.*;

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> resultSet = new HashSet<>();

        // Store elements of first array
        for (int num : nums1) {
            set1.add(num);
        }
        // Check common elements
        for (int num : nums2) {

            if (set1.contains(num)) {
                resultSet.add(num);
            }
        }
        // Convert set to array
        int[] result = new int[resultSet.size()
        ];
        int index = 0;

        for (int num : resultSet) {
            result[index++] = num;
        }

        return result;
    }
}
```

# 5. Algorithm

1. Create HashSet for first array
2. Insert all elements of nums1 into set
3. Traverse nums2
4. If current element exists in set:

   * Add into result set
5. Convert result set into array
6. Return result array

# 6. Shortcut Memory Trick

“Store first array, check second array.”

OR

“HashSet for fast common element lookup.”

# 7. Core Logic

HashSet allows constant-time lookup:

* Instead of comparing every pair
* We directly check whether an element exists in another array

Using another set for result automatically removes duplicates.

# 8. One-Line Summary

Use HashSets to efficiently find unique common elements between two arrays in O(n + m) time.



----------------------------------------------------------------------------------------------

# 8. Intersection of Two Arrays II (leetcode 350)

# 1. What I Understand From the Question

We are given two integer arrays and need to return their intersection.
Unlike Intersection of Two Arrays I:

* Duplicate elements must also be included
* Each element should appear as many times as it exists in both arrays

Example: [
    1,
    2,
    2,
    1
] and [
    2,
    2
] → [
    2,
    2
]

# 2. Brute Force Approach

Compare every element of first array with second array:

* Once matched, mark element as used
* Store matching elements

Time Complexity: O(n × m)
Space Complexity: O(m)

# 3. Most Efficient Approach

Use HashMap for frequency counting:

* Store frequency of elements from first array
* Traverse second array
* If element exists with frequency > 0:

  * Add to result
  * Decrease frequency

This efficiently handles duplicates.

Time Complexity: O(n + m)
Space Complexity: O(n)

# 4. Most Efficient Java Code

```java
import java.util.*;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store frequency of nums1 elements
        for (int num : nums1) {
            map.put(num, map.getOrDefault(num,
            0) + 1);
        }

        List<Integer> result = new ArrayList<>();

        // Find common elements considering frequency
        for (int num : nums2) {

            if (map.containsKey(num) && map.get(num) > 0) {

                result.add(num);

                // Decrease frequency after use
                map.put(num, map.get(num) - 1);
            }
        }
        // Convert list to array
        int[] answer = new int[result.size()
        ];

        for (int i = 0; i < result.size(); i++) {
            answer[i
            ] = result.get(i);
        }

        return answer;
    }
}
```

# 5. Algorithm

1. Create HashMap for frequencies
2. Store count of elements from nums1
3. Traverse nums2
4. If current element exists with frequency > 0:

   * Add to result
   * Decrease frequency
5. Convert result list into array
6. Return answer

# 6. Shortcut Memory Trick

“Store counts, consume counts.”

OR

“Frequency Map = Duplicate handling.”

# 7. Core Logic

HashMap tracks how many times each element appears.
While traversing second array:

* Match only if frequency is available
* Decrease frequency after matching

This ensures duplicates are added correctly.

# 8. One-Line Summary

Use a frequency HashMap to efficiently find common elements including duplicates in O(n + m) time.



----------------------------------------------------------------------------------------------

# 9 (1213) Intersection of Three Sorted Arrays

# 1. What I Understand From the Question

We are given 3 sorted arrays and need to find elements present in all three arrays.
The result should contain common elements only once.

Important:

* Arrays are already sorted
* Sorted property should be utilized for optimization

# 2. Brute Force Approach

For every element in first array:

* Search in second array
* Search in third array

Time Complexity: O(n × m × k)
Space Complexity: O(1)

# 3. Most Efficient Approach

Use Three Pointers:

* One pointer for each array
* If all elements equal → add to result
* Otherwise move pointer having smallest value

Since arrays are sorted, smaller values can never match future larger values.

Time Complexity: O(n + m + k)
Space Complexity: O(1) excluding result

# 4. Most Efficient Java Code

```java
import java.util.*;

class Solution {
    public List<Integer> arraysIntersection(
            int[] arr1,
            int[] arr2,
            int[] arr3) {

        List<Integer> result = new ArrayList<>();

        int i = 0, j = 0, k = 0;

        while (i < arr1.length &&
               j < arr2.length &&
               k < arr3.length) {
            // Common element found
            if (arr1[i
            ] == arr2[j
            ] &&
                arr2[j
            ] == arr3[k
            ]) {

                result.add(arr1[i
                ]);

                i++;
                j++;
                k++;
            }
            // Move smallest pointer
            else if (arr1[i
            ] < arr2[j
            ]) {
                i++;
            }

            else if (arr2[j
            ] < arr3[k
            ]) {
                j++;
            }

            else {
                k++;
            }
        }

        return result;
    }
}
```

# 5. Algorithm

1. Initialize 3 pointers:

   * i, j, k
2. Compare current elements
3. If all equal:

   * Add to result
   * Move all pointers
4. Else move pointer with smallest value
5. Repeat until any array ends
6. Return result

# 6. Shortcut Memory Trick

“Sorted arrays → Move the smallest pointer.”

# 7. Core Logic

Smaller values cannot match larger values later because arrays are sorted.
So always move the pointer with minimum value to catch up.

# 8. One-Line Summary

Use Three Pointers on sorted arrays and continuously move the smallest value pointer to efficiently find common elements in O(n + m + k) time.

----------------------------------------------------------------------------------------------

# 10. (2248) Intersection of Multiple Arrays

# 1. What I Understand From the Question

We are given multiple arrays and need to find elements present in every array.
The answer should contain:

* Common elements only
* Sorted in increasing order

# 2. Brute Force Approach

For every element:

* Check whether it exists in all arrays

Time Complexity: O(n × m × k...) depending on total arrays
Space Complexity: O(1)

# 3. Most Efficient Approach

Use Frequency Counting:

* Traverse every array
* Count occurrence of each number
* If frequency equals number of arrays → common element

Since constraints are small, frequency counting is optimal and simple.

Time Complexity: O(total elements)
Space Complexity: O(maxValue)

# 4. Most Efficient Java Code

```java
import java.util.*;

class Solution {
    public List<Integer> intersection(int[][] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int totalArrays = nums.length;

        // Count occurrences across arrays
        for (int[] arr : nums) {

            for (int num : arr) {

                map.put(num,
                    map.getOrDefault(num,
                0) + 1);
            }
        }

        List<Integer> result = new ArrayList<>();

        // Element present in all arrays
        for (int key : map.keySet()) {

            if (map.get(key) == totalArrays) {
                result.add(key);
            }
        }

        Collections.sort(result);

        return result;
    }
}
```

# 5. Algorithm

1. Create frequency map
2. Traverse every array
3. Count occurrence of each element
4. Traverse map
5. If frequency equals total arrays:

   * Add to result
6. Sort result
7. Return answer

# 6. Shortcut Memory Trick

“Count appearances across arrays.”

OR

“Frequency == Number of arrays → Common element.”

# 7. Core Logic

Any element appearing in every array will have frequency exactly equal to:
number of arrays

So frequency counting directly identifies intersection elements.

# 8. One-Line Summary

Use frequency counting across all arrays and select elements whose count equals the total number of arrays.


----------------------------------------------------------------------------------------------

# 11. (881). Boats to Save People

# 1. What I Understand From the Question

We are given:

* An array representing people's weights
* A boat weight limit

Each boat can carry:

* At most 2 people
* Total weight must not exceed limit

We need to find the minimum number of boats required.

# 2. Brute Force Approach

Try all possible pair combinations:

* Pair people optimally
* Mark visited people

This becomes complicated and inefficient.

Time Complexity: O(n²)
Space Complexity: O(n)

# 3. Most Efficient Approach

Use Greedy + Two Pointers:

* Sort the array
* Lightest person at left
* Heaviest person at right

Logic:

* If lightest + heaviest fits:

  * Send both together
* Otherwise:

  * Send heaviest alone

Always use one boat per iteration.

Time Complexity: O(n log n)
Space Complexity: O(1)

# 4. Most Efficient Java Code

```java
import java.util.*;

class Solution {
    public int numRescueBoats(int[] people, int limit) {

        Arrays.sort(people);

        int left = 0;
        int right = people.length - 1;

        int boats = 0;

        while (left <= right) {
            // If lightest and heaviest can go together
            if (people[left] + people[right] <= limit) {
                left++;
            }
            // Heaviest person always goes
            right--;

            boats++;
        }

        return boats;
    }
}
```

# 5. Algorithm

1. Sort the array
2. Initialize:

   * left = 0
   * right = n - 1
3. If:
   people[left
] + people[right
] <= limit

   * Move left++
4. Always move right--
5. Increment boats count
6. Repeat until pointers cross
7. Return boats

# 6. Shortcut Memory Trick

“Pair lightest with heaviest whenever possible.”

# 7. Core Logic

The heaviest person must go in some boat.
Best optimization:

* Try pairing with lightest person
* If not possible, heaviest goes alone

This minimizes total boats greedily.

# 8. One-Line Summary

Sort the array and greedily pair the lightest and heaviest people using Two Pointers to minimize boats.

----------------------------------------------------------------------------------------------

# 12. (977). Squares of a Sorted Array

# 1. What I Understand From the Question

We are given a sorted array that may contain:

* Negative numbers
* Positive numbers

We need to:

* Square every element
* Return array in sorted order

Important:
After squaring, negative values can become large positives.

# 2. Brute Force Approach

1. Square all elements
2. Sort the resulting array

Time Complexity: O(n log n)
Space Complexity: O(n)

# 3. Most Efficient Approach

Use Two Pointers:

* Largest square will come from:

  * Leftmost negative OR
  * Rightmost positive
* Compare absolute values
* Fill result array from end

Time Complexity: O(n)
Space Complexity: O(n)

# 4. Most Efficient Java Code

```java
class Solution {
    public int[] sortedSquares(int[] nums) {

        int n = nums.length;

        int[] result = new int[n
        ];

        int left = 0;
        int right = n - 1;

        int index = n - 1;

        while (left <= right) {

            int leftSquare = nums[left
            ] * nums[left
            ];
            int rightSquare = nums[right
            ] * nums[right
            ];

            // Place larger square at end
            if (leftSquare > rightSquare) {

                result[index
                ] = leftSquare;
                left++;
            } else {

                result[index
                ] = rightSquare;
                right--;
            }

            index--;
        }

        return result;
    }
}
```

# 5. Algorithm

1. Create result array
2. Initialize:

   * left = 0
   * right = n - 1
   * index = n - 1
3. Compare squares of left and right
4. Insert larger square at index
5. Move corresponding pointer
6. Decrement index
7. Return result array

# 6. Shortcut Memory Trick

“Largest square comes from extremes.”

OR

“Fill result from back.”

# 7. Core Logic

Negative numbers with larger magnitude produce larger squares.
Since largest values are at array extremes:

* Compare both ends
* Place larger square from back to front

# 8. One-Line Summary

Use Two Pointers to compare absolute values from both ends and fill the sorted squared array from right to left in O(n) time.

----------------------------------------------------------------------------------------------
# Pattern 2: Fast & Slow Pointers
----------------------------------------------------------------------------------------------

# 13. (141). Linked List Cycle


# 1. What I Understand From the Question

We are given the head of a singly linked list.

We need to determine whether the linked list contains a cycle.

A cycle exists if, while traversing the list, we encounter the same node again instead of eventually reaching `null`.

Important:

* Return `true` if a cycle exists.
* Return `false` otherwise.
* We should detect the cycle efficiently without modifying the linked list.

---

# 2. Brute Force Approach

### Idea

Traverse the linked list and keep track of every visited node using a HashSet.

If a node is visited again, it means a cycle exists.

### Steps

1. Create a HashSet to store visited nodes.
2. Start traversing from the head.
3. For each node:

   * Check if it already exists in the HashSet.
   * If yes, return `true`.
   * Otherwise, add it to the HashSet.
4. If traversal reaches `null`, return `false`.

### Complexity Analysis

**Time Complexity:** `O(n)`

**Space Complexity:** `O(n)`

### Drawback

Requires extra memory to store all visited nodes.

---

# 3. Most Efficient Approach

### Idea

Use the **Fast and Slow Pointer** technique (Floyd's Cycle Detection Algorithm).

* Slow pointer moves one step at a time.
* Fast pointer moves two steps at a time.

If a cycle exists, the fast pointer will eventually catch the slow pointer.

If no cycle exists, the fast pointer will reach `null`.

### Complexity Analysis

**Time Complexity:** `O(n)`

**Space Complexity:** `O(1)`

---

# 4. Most Efficient Java Code
```java
public class ListNode {
    int val;
    ListNode next;

    ListNode(int x) {
        val = x;
        next = null;
    }
}
public class Solution {
    public boolean hasCycle(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }
}
```

---

# 5. Algorithm

1. Initialize two pointers:

   * `slow = head`
   * `fast = head`
2. Traverse the linked list while:

   * `fast != null`
   * `fast.next != null`
3. Move:

   * `slow` by one step
   * `fast` by two steps
4. After each move, check:

   * If `slow == fast`, return `true`
5. If the loop ends, return `false`

---

# 6. Shortcut Memory Trick

> "Slow moves by 1, Fast moves by 2. If there's a cycle, Fast will eventually catch Slow."

OR

> "Fast catches Slow = Cycle Exists."

---

# 7. Core Logic

* In a cyclic linked list, both pointers eventually enter the cycle.
* Fast pointer moves faster than the slow pointer.
* The distance between them keeps decreasing inside the cycle.
* Eventually, both pointers meet at the same node.
* If no cycle exists, the fast pointer reaches `null`.
* This allows cycle detection without extra memory.

---

# 8. Pattern to Identify Quickly

### Pattern Name

**Fast & Slow Pointer (Floyd's Cycle Detection)**

### When to Think About This Pattern

Look for keywords such as:

* Linked List Cycle
* Detect Loop
* Circular Linked List
* Repeated Traversal
* Find Middle Node
* Cycle Detection Problems

---

# 9. Interview Explanation

> "To detect a cycle efficiently, I use Floyd's Cycle Detection Algorithm. I maintain two pointers: a slow pointer that moves one node at a time and a fast pointer that moves two nodes at a time. If the linked list contains a cycle, the fast pointer will eventually catch up to the slow pointer, indicating a loop. If no cycle exists, the fast pointer will reach null. This approach runs in O(n) time and uses O(1) extra space."

---

# 10. One-Line Summary

> Use the **Fast & Slow Pointer** technique to detect whether a linked list contains a cycle in **O(n)** time and **O(1)** space.


----------------------------------------------------------------------------------------------

# 15. 202. Happy number

# 1. What I Understand From the Question

We are given a positive integer `n`.

We repeatedly replace the number with the **sum of the squares of its digits**.

The process continues until:

* The number becomes `1` → Return `true`
* The process enters a cycle and never reaches `1` → Return `false`

A number is called a **Happy Number** if it eventually reaches `1`.

### Example

```text
n = 19

1² + 9² = 82
8² + 2² = 68
6² + 8² = 100
1² + 0² + 0² = 1
```

Output:

```text
true
```

---

# 2. Brute Force Approach

### Idea

Use a HashSet to track previously seen numbers.

If a number repeats, we have entered a cycle and will never reach `1`.

### Steps

1. Create a HashSet.
2. While `n != 1`:

   * Check if `n` already exists in the HashSet.
   * If yes, return `false`.
   * Add `n` to the HashSet.
   * Compute the sum of squares of digits.
3. If `n` becomes `1`, return `true`.

### Complexity Analysis

**Time Complexity:** `O(log n)` (practically very small due to limited digit transformations)

**Space Complexity:** `O(log n)`

### Drawback

Requires extra memory to store visited numbers.

---

# 3. Most Efficient Approach

### Idea

This problem can be viewed as a **cycle detection problem**.

Each number generates the next number using:

```text
sum of squares of digits
```

Eventually:

* We reach `1`
* Or we enter a repeating cycle

Instead of using a HashSet, we can apply **Floyd's Cycle Detection Algorithm (Fast & Slow Pointers)**.

* Slow pointer moves one transformation at a time.
* Fast pointer moves two transformations at a time.

If they meet at `1`, the number is happy.

If they meet somewhere else, a cycle exists.

### Complexity Analysis

**Time Complexity:** `O(log n)`

**Space Complexity:** `O(1)`

---

# 4. Most Efficient Java Code
```java

class Solution {

    public boolean isHappy(int n) {

        int slow = n;
        int fast = n;

        do {
            slow = getNext(slow);
            fast = getNext(getNext(fast));
        } while (slow != fast);

        return slow == 1;
    }

    private int getNext(int num) {

        int sum = 0;

        while (num > 0) {

            int digit = num % 10;
            sum += digit * digit;
            num /= 10;
        }

        return sum;
    }
}
```

---

# 5. Algorithm

1. Initialize:

   * `slow = n`
   * `fast = n`
2. Create a helper function to calculate:

   * Sum of squares of digits
3. Move:

   * `slow` one transformation
   * `fast` two transformations
4. Continue until:

   * `slow == fast`
5. If meeting point is `1`:

   * Return `true`
6. Otherwise:

   * Return `false`

---

# 6. Shortcut Memory Trick

> "Happy Number = Linked List Cycle Detection on Numbers."

OR

> "If numbers repeat, think Fast & Slow Pointer."

---

# 7. Core Logic

* Every number generates another number.
* This creates a sequence similar to traversing a linked list.
* The sequence either reaches `1` or enters a cycle.
* Detecting a cycle is exactly what Floyd's Algorithm is designed for.
* If the cycle contains `1`, the number is happy.
* Otherwise, it is not.

---

# 8. Pattern to Identify Quickly

### Pattern Name

**Fast & Slow Pointer (Cycle Detection)**

### When to Think About This Pattern

Look for situations where:

* A value repeatedly transforms into another value.
* The process may loop indefinitely.
* The problem asks whether a sequence eventually reaches a target.
* Cycle detection is needed without extra memory.

Common examples:

* Happy Number
* Linked List Cycle
* Find Duplicate Number
* Circular Array Loop

---

# 9. Interview Explanation

> "I noticed that repeatedly applying the sum-of-squares operation creates a sequence of numbers. Similar to a linked list, this sequence can either reach 1 or enter a cycle. Instead of storing all previously seen numbers in a HashSet, I use Floyd's Cycle Detection Algorithm. A slow pointer moves one transformation at a time, while a fast pointer moves two transformations at a time. If they meet at 1, the number is happy; otherwise, a cycle exists. This gives an O(1) spacef solution."

---

# 10. One-Line Summary

> Use **Floyd's Cycle Detection (Fast & Slow Pointers)** to detect whether the number sequence reaches `1` or falls into a cycle, achieving **O(log n)** time and **O(1)** space.

----------------------------------------------------------------------------------------------
# 16. # 287. Find the Duplicate Number

# 1. What I Understand From the Question

We are given an array `nums` containing `n + 1` integers.

* Each integer is in the range `[
    1, n
]`
* Only one number is duplicated
* The duplicate number may appear more than twice
* We must return the duplicate number
* We are not allowed to modify the array
* We should use constant extra space

### Example

nums = [
    1,
    3,
    4,
    2,
    2
]

Output = 2

---

# 2. Brute Force Approach

### Idea

Compare every element with every other element.

If two indices contain the same value, return that value.

### Steps

1. Traverse each element.
2. Compare it with all remaining elements.
3. If a duplicate is found, return it.

### Complexity Analysis

**Time Complexity:** `O(n²)`

**Space Complexity:** `O(1)`

### Drawback

Very slow for large inputs.

---

# 3. Most Efficient Approach

### Idea

Treat the array as a linked list.

Since values are in the range `[
    1, n
]`, every value can be treated as the next index.

Because one value is duplicated, two indices point to the same location, creating a cycle.

This becomes identical to **Linked List Cycle Detection**.

Use **Floyd's Cycle Detection Algorithm**.

### Complexity Analysis

**Time Complexity:** `O(n)`

**Space Complexity:** `O(1)`

---
```java

class Solution {
    public int findDuplicate(int[] nums) {
        int slow = nums[
            0
        ];
        int fast = nums[
            0
        ];

        do {
            slow = nums[slow
            ];
            fast = nums[nums[fast
                ]
            ];
        } while (slow != fast);

        slow = nums[
            0
        ];

        while (slow != fast) {
            slow = nums[slow
            ];
            fast = nums[fast
            ];
        }

        return slow;
    }
}
```

---

# 5. Algorithm

1. Initialize:

   * `slow = nums[
    0
]`
   * `fast = nums[
    0
]`
2. Move:

   * `slow` one step
   * `fast` two steps
3. Continue until they meet.
4. Reset `slow = nums[
    0
]`.
5. Move both pointers one step at a time.
6. When they meet again, return that value.

---

# 6. Shortcut Memory Trick

> "Duplicate Number = Linked List Cycle."

OR

> "Value becomes Index → Think Floyd's Algorithm."

---

# 7. Core Logic

* Values point to indices.
* Duplicate values create multiple paths to the same node.
* This forms a cycle.
* Floyd's Algorithm finds the cycle entrance.
* The cycle entrance is the duplicate number.
* No extra memory is required.

---

# 8. Pattern to Identify Quickly

### Pattern Name

**Fast & Slow Pointer (Cycle Detection)**

### When to Think About This Pattern

Look for:

* Numbers in range `[
    1, n
]`
* One duplicate guaranteed
* Cannot modify array
* Constant space requirement
* Need to find duplicate efficiently

---

# 9. Interview Explanation

> "Since every number lies between 1 and n, I can treat each value as a pointer to another index. The duplicate number creates a cycle in this virtual linked list. Using Floyd's Cycle Detection Algorithm, I first find the meeting point inside the cycle and then locate the cycle entrance, which corresponds to the duplicate number. This satisfies the O(n) time and O(1) space constraints."

---

# 10. One-Line Summary

> Convert the array into a virtual linked list and use **Floyd's Cycle Detection** to find the duplicate number in **O(n)** time and **O(1)** space.

---

-------------------------------------------------------------------------------------------------

# 17. 392. Is Subsequence

# 1. What I Understand From the Question

We are given two strings:

* `s`
* `t`

We need to determine whether `s` is a subsequence of `t`.

A subsequence means characters appear in the same relative order, but they do not need to be contiguous.

### Example

```text id="w0k5c8"
s = "abc"
t = "ahbgdc"

Output = true
```

Because:

```text id="u0b18r"
a → h → b → g → d → c
↑     ↑         ↑
```

The characters of `"abc"` appear in the same order.

---

# 2. Brute Force Approach

### Idea

Generate all subsequences of `t` and check whether `s` exists among them.

### Steps

1. Generate every subsequence of `t`.
2. Compare each with `s`.
3. Return true if found.

### Complexity Analysis

**Time Complexity:** `O(2^n)`

**Space Complexity:** `O(2^n)`

### Drawback

Not practical because the number of subsequences grows exponentially.

---

# 3. Most Efficient Approach

### Idea

Use Two Pointers.

* One pointer for `s`
* One pointer for `t`

Whenever characters match:

* Move both pointers

Otherwise:

* Move only the pointer of `t`

If we successfully match all characters of `s`, then `s` is a subsequence of `t`.

### Complexity Analysis

**Time Complexity:** `O(n)`

**Space Complexity:** `O(1)`

Where `n` is the length of `t`.P

---

# 4. Most Efficient Java Code

```java 
class Solution {

    public boolean isSubsequence(String s, String t) {f

        int i = 0;
        int j = 0;

        while (i < s.length() && j < t.length()) {

            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }

            j++;
        }

        return i == s.length();
    }
}
```

---

# 5. Algorithm

1. Initialize:

   * `i = 0` for string `s`
   * `j = 0` for string `t`
2. Traverse both strings.
3. If characters match:

   * Increment `i`
4. Always increment `j`
5. After traversal:

   * If `i == s.length()`, return `true`
   * Else return `false`

---

# 6. Shortcut Memory Trick

> "Need ordered matching? Use Two Pointers."

OR

> "Match and move both, mismatch and move target."

---

# 7. Core Logic

* Characters must appear in order.
* Consecutive positions are not required.
* Scan `t` once.
* Match characters of `s` sequentially.
* If all characters are matched, subsequence exists.
* No extra data structure is needed.

---

# 8. Pattern to Identify Quickly

### Pattern Name

**Two Pointers**

### When to Think About This Pattern

Look for:

* Two strings
* Ordered matching
* Subsequence validation
* Relative order matters
* Single pass solution

---

# 9. Interview Explanation

> "Since a subsequence only requires characters to appear in the same relative order, I use two pointers. One pointer tracks the current character in `s`, and the other scans through `t`. Whenever the characters match, I advance the pointer in `s`. If I successfully match all characters in `s` before reaching the end of `t`, then `s` is a subsequence. This gives an O(n) time and O(1) space solution."

---

# 10. One-Line Summary

> Use **Two Pointers** to sequentially match characters of `s` inside `t`, achieving **O(n)** time and **O(1)** space.


----------------------------------------------------------------------------------------------

## Pattern 3: Fixed Separation

# 19. Remove Nth Node From End of List

## 1. What I Understand From the Question

We are given the head of a singly linked list and an integer `n`.

We need to remove the `n`th node from the end of the linked list and return the modified list.

The challenge is to find the target node efficiently without calculating the length multiple times.

---

## 2. Brute Force Approach

### Idea

* Find the length of the linked list.
* Determine the position of the node from the beginning.
* Traverse again and remove that node.

### Steps

1. Calculate the length of the list.
2. Find position = `length - n`.
3. Traverse to the previous node.
4. Remove the target node.

### Time Complexity

`O(n)`

### Space Complexity

`O(1)`

---

## 3. Most Efficient Approach

Use Two Pointers with a Dummy Node.

### Idea

* Move the `fast` pointer `n + 1` steps ahead.
* Move both `slow` and `fast` together.
* When `fast` reaches `null`, `slow` will be just before the node to delete.
* Remove the node directly.

### Time Complexity

`O(n)`

### Space Complexity

`O(1)`

---

## 4. Most Efficient Java Code

```java
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode slow = dummy;
        ListNode fast = dummy;

        // Move fast n+1 steps ahead
        for (int i = 0; i < n + 1; i++) {
            fast = fast.next;
        }

        // Move both pointers until fast reaches the end
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // Remove the nth node from the end
        slow.next = slow.next.next;

        return dummy.next;
    }
}
```

---

## 5. Algorithm

1. Create a dummy node pointing to head.
2. Initialize `slow` and `fast` at dummy.
3. Move `fast` ahead by `n + 1` steps.
4. Move both pointers until `fast` becomes `null`.
5. `slow` reaches the node before the target.
6. Delete target node.
7. Return `dummy.next`.

---

## 6. Shortcut Memory Trick

**"Keep a gap of n nodes."**

OR

**"Fast reaches end, Slow reaches deletion point."**

---

## 7. Core Logic

Maintaining a gap of `n` nodes between fast and slow ensures that when fast reaches the end, slow is positioned exactly before the node that must be removed.

---

## 8. One-Line Summary

Use a Fast-Slow Pointer gap of `n` nodes to directly locate and remove the nth node from the end in one traversal.

----------------------------------------------------------------------------------------------

# 876. Middle of the Linked List

## 1. What I Understand From the Question

We are given the head of a singly linked list.

We need to return the middle node of the linked list.

If there are two middle nodes, return the second middle node.

---

## 2. Brute Force Approach

### Idea

* Count total nodes.
* Traverse again to the middle position.

### Steps

1. Calculate length.
2. Find `length / 2`.
3. Traverse to that position.
4. Return the node.

### Time Complexity

`O(n)`

### Space Complexity

`O(1)`

---

## 3. Most Efficient Approach

Use Slow and Fast Pointers.

### Idea

* Slow moves one step.
* Fast moves two steps.
* When fast reaches the end, slow reaches the middle.

### Time Complexity

`O(n)`

### Space Complexity

`O(1)`

---

## 4. Most Efficient Java Code

```java
class Solution {
    public ListNode middleNode(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }
}
```

---

## 5. Algorithm

1. Initialize slow and fast at head.
2. Move slow by one step.
3. Move fast by two steps.
4. Continue until fast reaches end.
5. Return slow.

---

## 6. Shortcut Memory Trick

**"Fast reaches end, Slow reaches middle."**

---

## 7. Core Logic

Since fast moves twice as quickly as slow, when fast completes the list traversal, slow will have covered only half the distance and will be positioned at the middle node.

---

## 8. One-Line Summary

Use Slow and Fast Pointers where fast moves twice as fast as slow to find the middle node in one traversal.

----------------------------------------------------------------------------------------------

# 2095. Delete the Middle Node of a Linked List

## 1. What I Understand From the Question

We are given the head of a singly linked list.

We need to delete the middle node and return the modified linked list.

For even-length lists, delete the second middle node.

---

## 2. Brute Force Approach

### Idea

* Find the length of the list.
* Locate the middle node.
* Delete it.

### Steps

1. Count total nodes.
2. Compute middle index.
3. Traverse to node before middle.
4. Remove middle node.

### Time Complexity

`O(n)`

### Space Complexity

`O(1)`

---

## 3. Most Efficient Approach

Use Slow and Fast Pointers.

### Idea

* Slow finds the middle node.
* Keep a `prev` pointer to track the node before slow.
* Once middle is found, delete it.

### Time Complexity

`O(n)`

### Space Complexity

`O(1)`

---

## 4. Most Efficient Java Code

```java
class Solution {
    public ListNode deleteMiddle(ListNode head) {

        if (head == null || head.next == null) {
            return null;
        }

        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        while (fast != null && fast.next != null) {

            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        prev.next = slow.next;

        return head;
    }
}
```

---

## 5. Algorithm

1. Handle single-node list.
2. Initialize slow, fast, and prev.
3. Move:

   * slow by one step
   * fast by two steps
4. Update prev before moving slow.
5. When loop ends, slow is at middle.
6. Remove middle using `prev.next = slow.next`.
7. Return head.

---

## 6. Shortcut Memory Trick

**"Find middle, keep previous, delete middle."**

---

## 7. Core Logic

The slow pointer identifies the middle node, while the prev pointer remembers the node before it. Once the middle is found, deletion becomes a simple pointer update.

---

## 8. One-Line Summary

Use Slow-Fast Pointers to locate the middle node and a Previous Pointer to remove it in a single traversal.

----------------------------------------------------------------------------------------------

# 26. Remove Duplicates from Sorted Array

## Problem Understanding (Short)

We are given a **sorted integer array** and need to remove duplicates **in-place** such that each unique element appears only once.

The relative order of the elements must remain the same, and we need to return the count of unique elements (`k`).

The first `k` positions of the array should contain all unique elements.

### Example

```text
Input:  nums = [
    1,
    1,
    2
]
Output: 2

Modified nums = [
    1,
    2,_
]
```

---

## Brute Force Approach (Summary)

### Idea

Use an additional data structure (such as a List or Set) to store unique elements and then copy them back to the original array.

### Steps

1. Traverse the array.
2. Store unique elements in another collection.
3. Copy them back to the original array.
4. Return the size of the collection.

### Complexity

* Time Complexity: **O(n)**
* Space Complexity: **O(n)**

### Why Not Optimal?

The problem explicitly asks for an **in-place** solution with **O(1)** extra space.

---

## Most Efficient Approach

### Intuition

Since the array is already **sorted**, duplicate elements will always appear next to each other.

We can use the **Two Pointers** technique:

* One pointer (`i`) keeps track of the position where the next unique element should be placed.
* Another pointer (`j`) scans the array.

Whenever a new unique element is found, place it at index `i` and increment `i`.

---

## Java Code

```java
class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        int i = 1;

        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[j - 1]) {
                nums[i] = nums[j];
                i++;
            }
        }

        return i;
    }
}
```

---

## Algorithm

1. If the array is empty, return `0`.
2. Initialize pointer `i = 1`.
3. Traverse the array from index `1`.
4. If the current element differs from the previous element:

   * Place it at index `i`.
   * Increment `i`.
5. After traversal, return `i`.

---

## Complexity Analysis

### Time Complexity

```text
O(n)
```

Each element is visited exactly once.

### Space Complexity

```text
O(1)
```

No extra data structure is used.

---

## Pattern to Identify & Remember Quickly

### Pattern

**Two Pointers (Read-Write Pointer)**

### Recognition Clues

* Array is sorted.
* Need to remove duplicates in-place.
* Need to compress or overwrite elements.
* Maintain relative order.

### Quick Memory Trick

> Sorted array + remove duplicates + in-place = Two Pointers.

---

## Interview Explanation

"I noticed the array is already sorted, which means duplicate values appear consecutively. Instead of using extra space, I can maintain a write pointer that indicates where the next unique element should be placed. As I scan the array with another pointer, whenever I encounter a new value, I write it at the current write position and move the write pointer forward. This allows me to remove duplicates in-place while preserving order. The solution runs in O(n) time and O(1) space."

---

# 27. Remove Element

## Problem Understanding (Short)

We are given an array `nums` and a value `val`.

We need to remove all occurrences of `val` **in-place** and return the number of remaining elements.

The order of the remaining elements does not matter.

### Example

```text
Input:
nums = [
    3,
    2,
    2,
    3
]
val = 3

Output: 2

Modified nums = [
    2,
    2,_ ,_
]
```

---

## Brute Force Approach (Summary)

### Idea

Create a new array/list and store only elements that are not equal to `val`.

### Steps

1. Traverse the array.
2. Add non-target elements into a new collection.
3. Copy them back.
4. Return the size.

### Complexity

* Time Complexity: **O(n)**
* Space Complexity: **O(n)**

### Why Not Optimal?

The problem requires an **in-place** solution with constant extra space.

---

## Most Efficient Approach

### Intuition

We only need to keep elements that are not equal to `val`.

Use a write pointer:

* Traverse the array.
* Whenever the current element is not `val`, place it at the write position.
* Move the write pointer forward.

At the end, the write pointer itself represents the count of valid elements.

---

## Java Code

```java
class Solution {
    public int removeElement(int[] nums, int val) {
        int i = 0;

        for (int j = 0; j < nums.length; j++) {
            if (nums[j
            ] != val) {
                nums[i
                ] = nums[j
                ];
                i++;
            }
        }

        return i;
    }
}
```

---

## Algorithm

1. Initialize write pointer `i = 0`.
2. Traverse the array using pointer `j`.
3. If `nums[j
]` is not equal to `val`:

   * Place it at index `i`.
   * Increment `i`.
4. Return `i`.

---

## Complexity Analysis

### Time Complexity

```text
O(n)
```

Every element is visited once.

### Space Complexity

```text
O(1)
```

Only a few variables are used.

---

## Pattern to Identify & Remember Quickly

### Pattern

**Two Pointers (Filtering / Read-Write Pointer)**

### Recognition Clues

* Remove a specific value.
* In-place modification.
* Need to keep valid elements together.
* Return count of remaining elements.

### Quick Memory Trick

> Remove elements in-place = Read every element, write only valid ones.

---

## Interview Explanation

"The requirement is to remove all occurrences of a given value while modifying the array in-place. A straightforward approach would use extra space, but that violates the constant space constraint. Instead, I use a write pointer to track where the next valid element should be placed. While traversing the array, whenever I find an element different from `val`, I copy it to the write position and advance the pointer. After the traversal, the write pointer represents the number of elements that remain. This achieves O(n) time and O(1) space."

----------------------------------------------------------------------------------------------
# 80. Remove Duplicates from Sorted Array II

## Problem Understanding (Short)

We are given a **sorted array** and need to remove duplicates **in-place** such that each distinct element appears **at most twice**.

The relative order of elements must remain unchanged, and we need to return the new length `k`.

### Example

```text
Input:  nums = [
    1,
    1,
    1,
    2,
    2,
    3
]
Output: 5

Modified nums = [
    1,
    1,
    2,
    2,
    3,_
]
```

The key difference from Problem 26 is that duplicates are allowed **up to two occurrences**, not just one.

---

## Brute Force Approach (Summary)

### Idea

Use an additional list to store elements while tracking the frequency of each number.

### Steps

1. Traverse the array.
2. Count occurrences of each number.
3. Add a number only if its frequency is ≤ 2.
4. Copy elements back to the original array.

### Complexity

* Time Complexity: **O(n)**
* Space Complexity: **O(n)**

### Why Not Optimal?

The problem requires modifying the array **in-place** with **O(1)** extra space.

---

## Most Efficient Approach

### Intuition

Since the array is already sorted, duplicates appear consecutively.

To allow each number at most twice:

* The first two elements can always stay.
* Starting from index `2`, compare the current element with the element located **two positions before the write pointer**.
* If they are different, it means we have not exceeded the allowed two occurrences.

### Key Observation

If:

```text
nums[i
] != nums[k - 2
]
```

then the current element can be safely placed.

---

## Java Code

```java
class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length <= 2) {
            return nums.length;
        }

        int k = 2;

        for (int i = 2; i < nums.length; i++) {
            if (nums[i
            ] != nums[k - 2
            ]) {
                nums[k
                ] = nums[i
                ];
                k++;
            }
        }

        return k;
    }
}
```

---

## Algorithm

1. If array length is ≤ 2, return its length.
2. Initialize write pointer `k = 2`.
3. Traverse from index `2`.
4. Compare current element with `nums[k - 2
]`.
5. If different:

   * Place current element at `nums[k
]`.
   * Increment `k`.
6. Return `k`.

---

## Complexity Analysis

### Time Complexity

```text
O(n)
```

Single traversal of the array.

### Space Complexity

```text
O(1)
```

No extra data structures used.

---

## Pattern to Identify & Remember Quickly

### Pattern

**Two Pointers (Read-Write Pointer)**

### Recognition Clues

* Sorted array.
* Remove duplicates in-place.
* Allow limited occurrences (1,
2, k times).

### Quick Memory Trick

> Sorted array + allow duplicates up to k times = Compare with `writePointer - k`.

For this problem:

```text
Allow 2 occurrences
→ Compare with k - 2
```

---

## Interview Explanation

"Because the array is sorted, duplicates are grouped together. Instead of tracking frequencies separately, I leverage the sorted property. Since each element can appear at most twice, I maintain a write pointer starting at index 2. For every new element, I compare it with the element two positions before the write pointer. If they are different, it means adding this element will not violate the two-occurrence rule, so I place it at the write position. This achieves O(n) time and O(1) space."

-------------------------------------------------------------------------------------------------

# 75. Sort Colors

## Problem Understanding (Short)

We are given an array containing only:

```text
0 → Red
1 → White
2 → Blue
```

We must sort the array **in-place** without using a library sort function.

### Example

```text
Input: [
    2,
    0,
    2,
    1,
    1,
    0
]
Output: [
    0,
    0,
    1,
    1,
    2,
    2
]
```

---

## Brute Force Approach (Summary)

### Idea

Use a sorting algorithm such as Merge Sort or Arrays.sort().

### Steps

1. Sort the array.
2. Return the sorted result.

### Complexity

* Time Complexity: **O(n log n)**
* Space Complexity: **O(log n)** or **O(n)** depending on sorting algorithm.

### Why Not Optimal?

The problem specifically hints at achieving a **one-pass O(n)** solution.

---

## Most Efficient Approach

### Dutch National Flag Algorithm

This is a classic three-pointer problem.

We maintain:

* `low` → position for next `0`
* `mid` → current element being processed
* `high` → position for next `2`

### Regions

```text
0 ... low-1      => 0s
low ... mid-1    => 1s
mid ... high     => Unknown
high+1 ... end   => 2s
```

### Processing Rules

#### Case 1: nums[mid
] == 0

Swap with `low`.

```text
0 belongs to left side
```

Move:

```text
low++
mid++
```

---

#### Case 2: nums[mid
] == 1

Already in correct position.

Move:

```text
mid++
```

---

#### Case 3: nums[mid
] == 2

Swap with `high`.

```text
2 belongs to right side
```

Move:

```text
high--
```

Do **not** increment `mid` because the swapped value needs processing.

---

## Java Code

```java
class Solution {
    public void sortColors(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        while (mid <= high) {

            if (nums[mid
            ] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            }
            else if (nums[mid
            ] == 1) {
                mid++;
            }
            else {
                swap(nums, mid, high);
                high--;
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i
        ];
        nums[i
        ] = nums[j
        ];
        nums[j
        ] = temp;
    }
}
```

---

## Algorithm

1. Initialize:

   * `low = 0`
   * `mid = 0`
   * `high = n - 1`
2. While `mid <= high`:

   * If element is `0`:

     * Swap with `low`
     * Increment `low` and `mid`
   * If element is `1`:

     * Increment `mid`
   * If element is `2`:

     * Swap with `high`
     * Decrement `high`
3. Continue until all elements are processed.

---

## Complexity Analysis

### Time Complexity

```text
O(n)
```

Each element is processed at most once.

### Space Complexity

```text
O(1)
```

Only three pointers are used.

---

## Pattern to Identify & Remember Quickly

### Pattern

**Dutch National Flag Algorithm (Three Pointers)**

### Recognition Clues

* Array contains only 3 distinct values.
* Need in-place partitioning.
* One-pass solution required.
* Sorting without using built-in sort.

### Quick Memory Trick

```text
0 → Left
1 → Middle
2 → Right
```

Maintain:

```text
low  -> next 0 position
mid  -> current element
high -> next 2 position
```

---

# Interview Explanation

The array contains only three possible values: 0, 1, and 2. Instead of using a general sorting algorithm, I can partition the array into three regions using the Dutch National Flag algorithm. I maintain three pointers: `low`, `mid`, and `high`. Elements before `low` are 0s, elements after `high` are 2s, and `mid` scans the unknown region. Depending on the value at `mid`, I either move it left, keep it in the middle, or move it right. This allows sorting the array in a single pass with O(n) time and O(1) space, which is the optimal solution.


----------------------------------------------------------------------------------------------

# 283. Move Zeroes

## Problem Understanding (Short)

We are given an integer array and need to move all `0`s to the end while maintaining the relative order of the non-zero elements.

The operation must be performed **in-place**.

### Example

```text
Input: [
    0,
    1,
    0,
    3,
    12
]
Output: [
    1,
    3,
    12,
    0,
    0
]
```

---

## Brute Force Approach (Summary)

### Idea

Create a new array:

1. Store all non-zero elements first.
2. Fill the remaining positions with zeros.
3. Copy back to the original array.

### Complexity

* Time Complexity: **O(n)**
* Space Complexity: **O(n)**

### Why Not Optimal?

The problem requires an **in-place** solution with constant extra space.

---

## Most Efficient Approach

### Intuition

Use a **read-write pointer** approach.

* Read pointer scans every element.
* Write pointer keeps track of where the next non-zero element should be placed.

First place all non-zero elements at the front.

After that, fill the remaining positions with zeros.

### Key Observation

We only care about preserving the order of non-zero elements.

---

## Java Code

```java
class Solution {
    public void moveZeroes(int[] nums) {
        int write = 0;

        for (int num : nums) {
            if (num != 0) {
                nums[write++
                ] = num;
            }
        }

        while (write < nums.length) {
            nums[write++
            ] = 0;
        }
    }
}
```

---

## Algorithm

1. Initialize `write = 0`.
2. Traverse the array.
3. If current element is non-zero:

   * Place it at `write`.
   * Increment `write`.
4. After traversal, fill remaining positions with `0`.
5. Return the modified array.

---

## Complexity Analysis

### Time Complexity

```text
O(n)
```

Single traversal plus filling zeros.

### Space Complexity

```text
O(1)
```

No extra data structure used.

---

## Pattern to Identify & Remember Quickly

### Pattern

**Two Pointers (Read-Write Pointer)**

### Recognition Clues

* Move specific elements to the end.
* Preserve relative order.
* In-place modification.

### Quick Memory Trick

> Keep all valid elements at the front, fill the rest later.

---

## Interview Explanation

"Since the order of non-zero elements must remain unchanged, I use a write pointer to track where the next non-zero element should go. I first compact all non-zero values toward the front of the array. Once all non-zero elements are placed, the remaining positions are filled with zeros. This gives an O(n) time and O(1) space solution."

---

# 443. String Compression

## Problem Understanding (Short)

Given an array of characters, compress it in-place using the following rules:

* Consecutive repeated characters are replaced by:

  * The character itself.
  * Followed by the count if the frequency is greater than 1.

Return the length of the compressed array.

### Example

```text
Input: [
    "a",
    "a",
    "b",
    "b",
    "c",
    "c",
    "c"
]

Output: 6

Compressed: [
    "a",
    "2",
    "b",
    "2",
    "c",
    "3"
]
```

---

## Brute Force Approach (Summary)

### Idea

Build a new string/list while counting consecutive characters, then copy it back.

### Complexity

* Time Complexity: **O(n)**
* Space Complexity: **O(n)**

### Why Not Optimal?

The problem specifically asks for **in-place compression**.

---

## Most Efficient Approach

### Intuition

Use Two Pointers:

* `read` pointer traverses character groups.
* `write` pointer writes compressed results.

For each group:

1. Count consecutive occurrences.
2. Write the character.
3. If count > 1, write each digit of the count.

### Example

```text
aaa

Write:
a3
```

```text
aaaaaaaaaaaa

Count = 12

Write:
a12
```

---

## Java Code

```java
class Solution {
    public int compress(char[] chars) {
        int write = 0;
        int read = 0;

        while (read < chars.length) {

            char current = chars[read
            ];
            int count = 0;

            while (read < chars.length &&
                   chars[read
            ] == current) {
                read++;
                count++;
            }

            chars[write++
            ] = current;

            if (count > 1) {
                String freq = String.valueOf(count);

                for (char ch : freq.toCharArray()) {
                    chars[write++
                    ] = ch;
                }
            }
        }

        return write;
    }
}
```

---

## Algorithm

1. Initialize `read = 0`, `write = 0`.
2. For each group of identical characters:

   * Count occurrences.
   * Write the character.
   * If count > 1, write count digits.
3. Continue until array ends.
4. Return `write`.

---

## Complexity Analysis

### Time Complexity

```text
O(n)
```

Every character is processed once.

### Space Complexity

```text
O(1)
```

Ignoring output modifications.

---

## Pattern to Identify & Remember Quickly

### Pattern

**Two Pointers + Group Processing**

### Recognition Clues

* Consecutive character grouping.
* Run-length encoding.
* In-place string modification.

### Quick Memory Trick

> Process one character group at a time.

---

## Interview Explanation

"The key observation is that compression depends on consecutive groups of identical characters. I use a read pointer to identify each group and count its frequency. A write pointer stores the compressed result directly in the same array. After writing the character, I write the count only when it is greater than one. This achieves O(n) time and O(1) extra space."

-------------------------------------------------------------------------------------------------

# 905. Sort Array By Parity

## Problem Understanding (Short)

Given an integer array, move all even numbers before all odd numbers.

The relative order is not required to be maintained.

Return the modified array.

### Example

```text
Input: [
    3,
    1,
    2,
    4
]
Output: [
    2,
    4,
    3,
    1
]
```

Any valid arrangement with evens first is accepted.

---

## Brute Force Approach (Summary)

### Idea

Create two separate lists:

* One for even numbers.
* One for odd numbers.

Combine them at the end.

### Complexity

* Time Complexity: **O(n)**
* Space Complexity: **O(n)**

### Why Not Optimal?

Extra space is used unnecessarily.

---

## Most Efficient Approach

### Intuition

Since order does not matter, use **Two Pointers from both ends**.

* Left pointer searches for odd numbers.
* Right pointer searches for even numbers.
* Swap misplaced elements.

### Key Observation

Even numbers belong on the left side and odd numbers belong on the right side.

---

## Java Code

```java
class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {

            if (nums[left
            ] % 2 > nums[right
            ] % 2) {
                int temp = nums[left
                ];
                nums[left
                ] = nums[right
                ];
                nums[right
                ] = temp;
            }
           if (nums[left
            ] % 2 == 0) {
                left++;
            }

            if (nums[right
            ] % 2 == 1) {
                right--;
            }
        }

        return nums;
    }
}
```

---

## Algorithm

1. Initialize:

   * `left = 0`
   * `right = n - 1`
2. While `left < right`:

   * If left is odd and right is even:

     * Swap them.
   * Move left forward if it is even.
   * Move right backward if it is odd.
3. Return array.

---

## Complexity Analysis

### Time Complexity

```text
O(n)
```

Each pointer moves at most `n` times.

### Space Complexity

```text
O(1)
```

Only pointers are used.

---

## Pattern to Identify & Remember Quickly

### Pattern

**Two Pointers (Partitioning)**

### Recognition Clues

* Split array into two categories.
* Order inside categories doesn't matter.
* In-place rearrangement.

### Quick Memory Trick

> Two groups? Use left-right partitioning.

Examples:

* Even/Odd
* Positive/Negative
* Vowels/Consonants
* Valid/Invalid elements

---

## Interview Explanation

"Since the relative ordering of even and odd numbers is not important, I can use a partitioning approach similar to Quick Sort. I maintain two pointers from both ends of the array. The left pointer looks for odd numbers that should move right, and the right pointer looks for even numbers that should move left. Whenever both pointers find misplaced elements, I swap them. This gives an optimal O(n) time and O(1) space solution."

----------------------------------------------------------------------------------------------

# 2337. Move Pieces to Obtain a String

## Problem Understanding (Short)

We are given two strings:

* `start`
* `target`

containing:

* `'L'` → can move only to the **left**
* `'R'` → can move only to the **right**
* `'_'` → empty space

We need to determine whether `start` can be transformed into `target` using valid moves.

### Example

```text
start  = "_L__R__R_"
target = "L______RR"

Output: true
```

### Key Observations

1. The relative order of `L` and `R` can never change.
2. After removing `'_'`, both strings must contain the same sequence of pieces.
3. `L` cannot move right.
4. `R` cannot move left.

---

# Brute Force Approach (Summary)

### Idea

Use BFS/Simulation to generate all possible valid states and check whether we can reach the target.

### Complexity

* Time Complexity: Exponential
* Space Complexity: Exponential

### Why Not Optimal?

The number of possible states grows rapidly, making simulation infeasible.

---

# Most Efficient Approach

## Intuition

Instead of simulating moves, focus on the positions of actual pieces.

### Observation 1

After removing `_`, both strings must be identical.

Example:

```text
start  = "_L_R"
target = "LR__"

Remove '_'

start  = "LR"
target = "LR"
```

Valid sequence.

If sequences differ:

```text
start  = "LR"
target = "RL"
```

Impossible immediately.

---

### Observation 2

For every `L`:

```text
targetIndex <= startIndex
```

Because `L` can only move left.

---

### Observation 3

For every `R`:

```text
targetIndex >= startIndex
```

Because `R` can only move right.

---

### Two Pointer Strategy

Traverse both strings while skipping `_`.

Compare actual pieces and verify movement constraints.

---

# Java Code

```java
class Solution {
    public boolean canChange(String start, String target) {

        int i = 0;
        int j = 0;
        int n = start.length();

        while (i < n || j < n) {

            while (i < n && start.charAt(i) == '_') {
                i++;
            }

            while (j < n && target.charAt(j) == '_') {
                j++;
            }

            if (i == n || j == n) {
                return i == n && j == n;
            }

            char s = start.charAt(i);
            char t = target.charAt(j);

            if (s != t) {
                return false;
            }

            if (s == 'L' && i < j) {
                return false;
            }

            if (s == 'R' && i > j) {
                return false;
            }

            i++;
            j++;
        }

        return true;
    }
}
```

---

# Algorithm

1. Initialize pointers `i` and `j`.
2. Skip `_` in both strings.
3. Compare actual pieces.
4. If pieces differ, return false.
5. For `L`:

   * Ensure target position is not to the right.
6. For `R`:

   * Ensure target position is not to the left.
7. Continue until both strings are processed.
8. Return true.

---

# Complexity Analysis

### Time Complexity

```text
O(n)
```

Each pointer visits every index at most once.

### Space Complexity

```text
O(1)
```

Only pointers are used.

---

# Pattern to Identify & Remember Quickly

### Pattern

**Two Pointers + Position Validation**

### Recognition Clues

* Compare two strings/arrays.
* Ignore filler characters (`_`, spaces, etc.).
* Movement restrictions exist.
* Need to validate feasibility instead of performing moves.

### Quick Memory Trick

```text
Skip blanks
Match pieces
Check movement direction
```

For this problem:

```text
L -> cannot move right
R -> cannot move left
```

---

# Interview Explanation

"I don't need to simulate every move. The important observation is that the order of `L` and `R` can never change, so after removing all underscores both strings must contain the same sequence of pieces. Then I use two pointers to compare corresponding pieces while skipping underscores. For each matched piece, I verify its movement constraint: `L` can only move left, so its target position cannot be greater than its starting position, and `R` can only move right, so its target position cannot be smaller. This allows an O(n) validation without simulation."

-------------------------------------------------------------------------------------------------

# 2938. Separate Black and White Balls

## Problem Understanding (Short)

We are given a binary string:

```text
'0' = White Ball
'1' = Black Ball
```

We need to calculate the minimum number of adjacent swaps required so that:

```text
All white balls (0)
appear before
all black balls (1)
```

### Example

```text
Input: "101"

Output: 1
```

Explanation:

```text
101
↓
011
```

One adjacent swap.

---

# Brute Force Approach (Summary)

### Idea

Repeatedly perform bubble-sort-like swaps until all `0`s are on the left.

### Complexity

* Time Complexity: O(n²)
* Space Complexity: O(1)

### Why Not Optimal?

Actually simulating every swap is unnecessary.

---

# Most Efficient Approach

## Intuition

Instead of performing swaps, count how many swaps each `0` needs.

### Key Observation

Every white ball (`0`) wants to move as far left as possible.

Maintain:

```text
nextWhitePos
```

which represents the next position where a `0` should ideally be placed.

For every `0`:

```text
swaps += currentIndex - nextWhitePos
```

because that is exactly the number of adjacent swaps needed to move that `0` to its correct position.

---

### Example

```text
s = "10100"
```

Indexes:

```text
0 1 2 3 4
1 0 1 0 0
```

Process zeros:

```text
Index 1 -> target 0 -> swaps = 1
Index 3 -> target 1 -> swaps = 2
Index 4 -> target 2 -> swaps = 2
```

Total:

```text
1 + 2 + 2 = 5
```

---

# Java Code

```java
class Solution {
    public long minimumSteps(String s) {

        long swaps = 0;
        int nextWhitePos = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '0') {
                swaps += (i - nextWhitePos);
                nextWhitePos++;
            }
        }

        return swaps;
    }
}
```

---

# Algorithm

1. Initialize:

   * `swaps = 0`
   * `nextWhitePos = 0`
2. Traverse the string.
3. Whenever a `0` is found:

   * Add `(currentIndex - nextWhitePos)` to swaps.
   * Increment `nextWhitePos`.
4. Return total swaps.

---

# Complexity Analysis

### Time Complexity

```text
O(n)
```

Single traversal.

### Space Complexity

```text
O(1)
```

Only a few variables are used.

---

# Pattern to Identify & Remember Quickly

### Pattern

**Greedy + Counting Inversions / Position Tracking**

### Recognition Clues

* Minimum adjacent swaps.
* Need grouping/partitioning.
* Only count operations, not perform them.
* Binary string or array.

### Quick Memory Trick

```text
Adjacent swaps
=
Distance element must travel
```

For every `0`:

```text
Current Position - Desired Position
```

---

# Interview Explanation

"Instead of actually swapping balls, I calculate how far each white ball needs to move. I maintain the next position where a white ball should be placed. When I encounter a `0`, the difference between its current index and its target position gives the exact number of adjacent swaps required for that ball. Summing these distances for all white balls yields the minimum number of swaps. This avoids simulation and achieves O(n) time with O(1) space."

----------------------------------------------------------------------------------------------

Pattern 5: String Comparison with special characters
----------------------------------------------------------------------------------------------
# 844. Backspace String Compare

## Problem Understanding (Short)

We are given two strings `s` and `t` containing lowercase letters and the character `'#'`.

Rules:

* A normal character is typed into the text editor.
* `'#'` represents a backspace operation that removes the previous character if one exists.

We need to determine whether both strings become identical after processing all backspaces.

### Example

```text id="3gj0f9"
Input:
s = "ab#c"
t = "ad#c"

Output: true
```

Explanation:

```text id="sj5j31"
ab#c -> ac
ad#c -> ac
```

---

# Brute Force Approach (Summary)

### Idea

Simulate the editor using a stack.

### Steps

1. Traverse the string.
2. Push characters into the stack.
3. On '#', pop if stack is not empty.
4. Build the final string.
5. Compare processed strings.

### Complexity

* Time Complexity: **O(n + m)**
* Space Complexity: **O(n + m)**

### Why Not Optimal?

We can avoid extra space by traversing from the end.

---

# Most Efficient Approach

## Intuition

Instead of constructing the final strings, process them backwards.

When moving from right to left:

* Count pending backspaces.
* Skip characters that would be deleted.
* Compare the next valid characters.

### Key Observation

A backspace only affects characters before it, making reverse traversal natural.

---

## Java Code

```java id="fexvhn"
class Solution {
    public boolean backspaceCompare(String s, String t) {

        int i = s.length() - 1;
        int j = t.length() - 1;

        while (i >= 0 || j >= 0) {

            i = getNextValidIndex(s, i);
            j = getNextValidIndex(t, j);

            if (i < 0 && j < 0) {
                return true;
            }

            if (i < 0 || j < 0) {
                return false;
            }

            if (s.charAt(i) != t.charAt(j)) {
                return false;
            }

            i--;
            j--;
        }

        return true;
    }

    private int getNextValidIndex(String str, int index) {

        int backspaces = 0;

        while (index >= 0) {

            if (str.charAt(index) == '#') {
                backspaces++;
            }
            else if (backspaces > 0) {
                backspaces--;
            }
            else {
                break;
            }

            index--;
        }

        return index;
    }
}
```

---

# Algorithm

1. Start from the end of both strings.
2. Find the next valid character in each string.
3. Skip deleted characters using a backspace counter.
4. Compare valid characters.
5. If mismatch occurs, return false.
6. Continue until both strings are exhausted.

---

# Complexity Analysis

### Time Complexity

```text id="ftk8zt"
O(n + m)
```

Each character is visited at most once.

### Space Complexity

```text id="0ag3wz"
O(1)
```

No stack or extra string is used.

---

# Pattern to Identify & Remember Quickly

### Pattern

**Two Pointers (Reverse Traversal)**

### Recognition Clues

* Backspace operations.
* Deletions affect previous characters.
* Compare final results.
* Space optimization required.

### Quick Memory Trick

> If deletion affects previous elements, process from the end.

---

# Interview Explanation

"Although a stack naturally simulates backspaces, it requires extra space. Since a backspace only impacts characters to its left, I traverse both strings from right to left. I maintain a counter representing pending deletions and skip characters accordingly. Then I compare the next valid characters from both strings. This allows comparison in O(n + m) time and O(1) space."

---

# 1598. Crawler Log Folder

## Problem Understanding (Short)

We are given folder navigation logs.

Operations:

```text id="7e2g0w""../" -> Move to parent folder
"./"  -> Stay in current folder
"x/"  -> Move into child folder x
```

We need to return the minimum number of operations required to return to the main folder.

### Example

```text id="a40d5u"
Input: [
    "d1/",
    "d2/",
    "../",
    "d21/",
    "./"
]

Output: 2
```

---

# Brute Force Approach (Summary)

### Idea

Use a stack representing folder navigation.

### Steps

1. Push child folders.
2. Pop on "../".
3. Ignore "./".
4. Return stack size.

### Complexity

* Time Complexity: **O(n)**
* Space Complexity: **O(n)**

---

# Most Efficient Approach

## Intuition

We don't need folder names.

We only need the current depth.

Maintain:

```text id="nqlifc"
depth
```

### Rules

```text id="9pl96d""../" -> depth--
"./"  -> no change
"x/"  -> depth++
```

When depth is zero:

```text id="j59opz""../"
```

cannot go above root.

---

## Java Code

```java id="fcocjt"
class Solution {
    public int minOperations(String[] logs) {

        int depth = 0;

        for (String log : logs) {

            if (log.equals("../")) {
                if (depth > 0) {
                    depth--;
                }
            }
            else if (!log.equals("./")) {
                depth++;
            }
        }

        return depth;
    }
}
```

---

# Algorithm

1. Initialize `depth = 0`.
2. Traverse logs.
3. If `"../"`:

   * Decrease depth if possible.
4. If `"./"`:

   * Ignore.
5. Otherwise:

   * Increase depth.
6. Return depth.

---

# Complexity Analysis

### Time Complexity

```text id="7s0nly"
O(n)
```

Single traversal.

### Space Complexity

```text id="f6mm63"
O(1)
```

Only one variable is maintained.

---

# Pattern to Identify & Remember Quickly

### Pattern

**Simulation / Counter Tracking**

### Recognition Clues

* Navigation operations.
* Stack-like behavior.
* Only final depth matters.

### Quick Memory Trick

> If only depth matters, replace the stack with a counter.

---

# Interview Explanation

"Although folder navigation resembles a stack problem, the actual folder names are irrelevant. The only information needed is the current depth from the root. Therefore, I maintain a depth counter. Entering a folder increases depth, moving up decreases depth if possible, and staying in the current folder has no effect. This simplifies the solution to O(n) time and O(1) space."

---

# 2390. Removing Stars From a String

## Problem Understanding (Short)

We are given a string containing lowercase letters and `'*'`.

For every `'*'`:

* Remove the closest non-star character to its left.
* Remove the star itself.

Return the resulting string.

### Example

```text id="9zl9hu"
Input: "leet**cod*e"

Output: "lecoe"
```

---

# Brute Force Approach (Summary)

### Idea

For each star:

1. Search left for the nearest character.
2. Remove both character and star.

### Complexity

* Time Complexity: **O(n²)**
* Space Complexity: **O(n)**

### Why Not Optimal?

Repeated left searches become expensive.

---

# Most Efficient Approach

## Intuition

Each star removes the most recently added character.

This is exactly **stack behavior**:

```text id="wtrd0w"
Last Added
First Removed
```

### Observation

When:

```text id="ysn7w0"
Character -> push
'*'       -> pop
```

The remaining stack forms the answer.

---

## Java Code

```java id="1rnwaz"
class Solution {
    public String removeStars(String s) {

        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {

            if (ch == '*') {
                stack.deleteCharAt(stack.length() - 1);
            } else {
                stack.append(ch);
            }
        }

        return stack.toString();
    }
}
```

---

## Algorithm

1. Create a StringBuilder.
2. Traverse characters.
3. If character is not `'*'`:

   * Append it.
4. Otherwise:

   * Remove the last appended character.
5. Return the resulting string.

---

# Complexity Analysis

### Time Complexity

```text id="1qjlwm"
O(n)
```

Every character is processed once.

### Space Complexity

```text id="g7lwwh"
O(n)
```

In the worst case, all characters remain.

---

# Pattern to Identify & Remember Quickly

### Pattern

**Stack / StringBuilder as Stack**

### Recognition Clues

* Remove nearest previous element.
* Undo operation.
* Last inserted element removed first.

### Quick Memory Trick

```text id="wzx8e4"
Nearest left removal
=
Stack
```

Examples:

* Backspace processing
* Undo operations
* Matching brackets
* Removing stars

---

# Interview Explanation

"The key observation is that every star removes the closest valid character to its left. This is exactly the behavior of a stack, where the most recently added character is removed first. I traverse the string once, pushing normal characters into a StringBuilder and removing the last character whenever I encounter a star. This gives an O(n) time solution with O(n) auxiliary space."

----------------------------------------------------------------------------------------------


Pattern 6: Expanding From Center 
----------------------------------------------------------------------------------------------
# 5. Longest Palindromic Substring (LeetCode 5)

## 1. Problem Understanding (Short)

We are given a string `s` and need to find the **longest substring that is a palindrome**.

A palindrome reads the same forward and backward.

### Example

```text
Input: s = "babad"
Output: "bab"
```

Explanation:

* "bab" and "aba" are both valid palindromes.
* Either can be returned.

---

## 2. Brute Force Approach (Summary)

### Idea

Generate all possible substrings and check whether each substring is a palindrome.

### Steps

1. Generate every substring using two loops.
2. Check if each substring is a palindrome.
3. Keep track of the longest palindrome found.

### Complexity

* Number of substrings = O(n²)
* Palindrome check = O(n)

**Time Complexity:** O(n³)

**Space Complexity:** O(1)

### Why Not Optimal?

We repeatedly check many overlapping substrings, leading to unnecessary computations.

---

## 3. Most Efficient Approach (Expand Around Center)

### Intuition

Every palindrome expands from its center.

For each character:

* Consider it as the center of an odd-length palindrome.
* Consider the gap between it and the next character as the center of an even-length palindrome.

Expand outward while characters match.

This ensures every palindrome is explored efficiently.

---

## Java Code

```java
class Solution {
    
    private int start = 0;
    private int maxLen = 0;

    public String longestPalindrome(String s) {
        
        for (int i = 0; i < s.length(); i++) {
            expand(s, i, i); // Odd length palindrome
            expand(s, i, i + 1); // Even length palindrome
        }

        return s.substring(start, start + maxLen);
    }

    private void expand(String s, int left, int right) {

        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {

            if (right - left + 1 > maxLen) {
                maxLen = right - left + 1;
                start = left;
            }

            left--;
            right++;
        }
    }
}
```

### Time Complexity

```text
O(n²)
```

### Space Complexity

```text
O(1)
```

---

## 4. Algorithm

1. Initialize variables to store:

   * Starting index of longest palindrome.
   * Maximum palindrome length.

2. Traverse each character in the string.

3. For every index:

   * Expand around `(i, i)` for odd-length palindromes.
   * Expand around `(i, i + 1)` for even-length palindromes.

4. While expanding:

   * Check if characters are equal.
   * Update longest palindrome if a larger one is found.

5. Return substring using stored start index and length.

---

## 5. Pattern to Identify & Remember Quickly

### Pattern

**Expand Around Center**

### Identification Clues

* String contains palindrome-related questions.
* Need longest palindrome substring.
* Need palindrome count.
* Need palindrome expansion.

### Quick Memory Trick

> Every palindrome has a center. Start from the center and expand outward while characters match.

For a string of length `n`:

* `n` odd centers.
* `n-1` even centers.

Try expanding from all possible centers.

---

## 6. Interview Explanation

> A brute force approach would generate all possible substrings and check whether each one is a palindrome. Since there are O(n²) substrings and each palindrome check takes O(n), the overall complexity becomes O(n³).
>
> To optimize this, we use the Expand Around Center technique. The key observation is that every palindrome originates from a center. A palindrome can have either a single center character (odd length) or a center gap between two characters (even length).
>
> For every index, I expand outward for both cases while the characters match. During expansion, I continuously track the longest palindrome encountered. Since each expansion can take O(n) time and we perform it for O(n) centers, the overall complexity becomes O(n²) with O(1) extra space.
>
> This approach is preferred in interviews because it is simple, efficient, and avoids the additional space required by Dynamic Programming.

---

# 647. Palindromic Substrings (LeetCode 647)

## 1. Problem Understanding (Short)

Given a string `s`, return the total number of palindromic substrings present in the string.

A substring is counted separately even if its content is identical.

### Example

```text
Input: s = "aaa"

Output: 6
```

Explanation:

```text
"a",
"a",
"a",
"aa",
"aa",
"aaa"
```

Total = 6 palindromic substrings.

---

## 2. Brute Force Approach (Summary)

### Idea

Generate every possible substring and check whether it is a palindrome.

### Steps

1. Generate all substrings.
2. Check each substring.
3. Increment count if palindrome.

### Complexity

* Substrings = O(n²)
* Palindrome check = O(n)

**Time Complexity:** O(n³)

**Space Complexity:** O(1)

### Why Not Optimal?

Repeated palindrome verification causes significant redundant work.

---

## 3. Most Efficient Approach (Expand Around Center)

### Intuition

Every palindrome can be expanded from a center.

For each index:

* Expand for odd-length palindrome.
* Expand for even-length palindrome.

Whenever expansion succeeds, a new palindrome is found.

Unlike Problem 5, here we count every palindrome instead of tracking the longest one.

---

## Java Code

```java
class Solution {

    public int countSubstrings(String s) {

        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            count += expand(s, i, i); // Odd length
            count += expand(s, i, i + 1); // Even length
        }

        return count;
    }

    private int expand(String s, int left, int right) {

        int count = 0;

        while (left >= 0 &&
               right < s.length() &&
               s.charAt(left) == s.charAt(right)) {

            count++;

            left--;
            right++;
        }

        return count;
    }
}
```

### Time Complexity

```text
O(n²)
```

### Space Complexity

```text
O(1)
```

---

## 4. Algorithm

1. Initialize count as 0.
2. Traverse every character.
3. Treat each index as:

   * Odd palindrome center.
   * Even palindrome center.
4. Expand while characters match.
5. Every successful expansion contributes one palindrome.
6. Add all counts and return the final answer.

---

## 5. Pattern to Identify & Remember Quickly

### Pattern

**Expand Around Center**

### Identification Clues

* Counting palindromic substrings.
* Finding palindrome-related substrings.
* Need all possible palindromes.

### Quick Memory Trick

> Every successful expansion equals one valid palindrome.

For each center:

* Expand outward.
* Count every match.

---

## 6. Interview Explanation

> A brute force solution would generate all substrings and verify whether each substring is a palindrome. Since there are O(n²) substrings and each validation requires O(n) time, the complexity becomes O(n³).
>
> A more efficient approach is Expand Around Center. The key observation is that every palindrome originates from a center. For each index, I expand around both an odd-length center and an even-length center.
>
> Whenever the characters at both ends match, a valid palindrome is discovered, so I increment the count and continue expanding outward.
>
> Since every expansion processes characters directly without generating substrings, the overall complexity is reduced to O(n²) with O(1) additional space.
>
> This is the most commonly expected interview solution because it is concise, intuitive, and highly efficient.


----------------------------------------------------------------------------------------------

Pattern 7: String Reversal
----------------------------------------------------------------------------------------------
# 151. Reverse Words in a String

## 1. Problem Understanding (Short)

Given a string `s`, reverse the order of words.

Requirements:

* Remove leading and trailing spaces.
* Reduce multiple spaces between words to a single space.
* Return the words in reverse order.

### Example

```text
Input: "  hello   world  "
Output: "world hello"
```

---

## 2. Brute Force Approach (Summary)

### Idea

1. Trim the string.
2. Split using spaces.
3. Traverse from the end.
4. Skip empty strings generated by multiple spaces.

### Complexity

**Time Complexity:** O(n)

**Space Complexity:** O(n)

### Why Not Optimal?

Extra space is used for storing words after splitting.

---

## 3. Most Efficient Approach (Two Pointers + StringBuilder)

### Intuition

Instead of using regex-heavy operations repeatedly, scan from the end of the string and directly build the answer.

This naturally:

* Ignores extra spaces.
* Collects words in reverse order.
* Avoids unnecessary processing.

---

## Java Code

```java
class Solution {
    public String reverseWords(String s) {

        StringBuilder result = new StringBuilder();
        int i = s.length() - 1;

        while (i >= 0) {

            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }

            int j = i;

            while (j >= 0 && s.charAt(j) != ' ') {
                j--;
            }

            if (i >= 0) {
                result.append(s.substring(j + 1, i + 1));
                result.append(" ");
            }

            i = j;
        }

        return result.toString().trim();
    }
}
```

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(n)
```

---

## 4. Algorithm

1. Start from the last character.
2. Skip trailing spaces.
3. Identify a complete word.
4. Append the word to the result.
5. Continue moving left.
6. Return the final string after trimming extra space.

---

## 5. Pattern to Identify & Remember Quickly

### Pattern

**Two Pointers + Reverse Traversal**

### Identification Clues

* Reverse words instead of characters.
* Ignore multiple spaces.
* Maintain word boundaries.

### Quick Memory Trick

> When words need reversing, scan from the end and collect complete words.

---

## 6. Interview Explanation

> The brute force solution uses split(), stores all words, and then reconstructs the string in reverse order. Although it works in O(n) time, it creates extra arrays and may generate empty tokens due to multiple spaces.
>
> A cleaner approach is to traverse from the end of the string using two pointers. I first skip spaces, identify a word boundary, append the word to the result, and continue scanning left. This automatically handles multiple spaces and produces the words in reverse order. The solution runs in O(n) time with O(n) auxiliary space for the output string.

---

# 344. Reverse String

## 1. Problem Understanding (Short)

Given a character array `char[] s`, reverse it in-place.

### Example

```text
Input: ['h','e','l','l','o'
]
Output: ['o','l','l','e','h'
]
```

---

## 2. Brute Force Approach (Summary)

### Idea

Create another array and copy characters from end to start.

### Complexity

**Time Complexity:** O(n)

**Space Complexity:** O(n)

### Why Not Optimal?

Problem explicitly asks for in-place modification.

---

## 3. Most Efficient Approach (Two Pointers)

### Intuition

Swap the first and last characters, then move inward until pointers meet.

---

## Java Code

```java
class Solution {
    public void reverseString(char[] s) {

        int left = 0;
        int right = s.length - 1;

        while (left < right) {

            char temp = s[left
            ];
            s[left
            ] = s[right
            ];
            s[right
            ] = temp;

            left++;
            right--;
        }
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

## 4. Algorithm

1. Initialize left pointer at start.
2. Initialize right pointer at end.
3. Swap characters.
4. Move pointers inward.
5. Continue until they cross.

---

## 5. Pattern to Identify & Remember Quickly

### Pattern

**Two Pointers (Opposite Direction)**

### Identification Clues

* Reverse array/string.
* In-place requirement.
* Symmetric swapping.

### Quick Memory Trick

> Reverse = Start pointer + End pointer + Swap.

---

## 6. Interview Explanation

> Since the problem requires in-place reversal, creating an additional array would violate the optimal space constraint. Using two pointers, one at the beginning and one at the end, I swap characters and move inward. Each character is processed only once, giving O(n) time complexity and O(1) extra space.

---

# 345. Reverse Vowels of a String

## 1. Problem Understanding (Short)

Reverse only the vowels in a string while keeping all non-vowel characters in their original positions.

### Example

```text
Input: "hello"
Output: "holle"
```

---

## 2. Brute Force Approach (Summary)

### Idea

1. Extract all vowels.
2. Reverse the vowel list.
3. Traverse string again and replace vowels.

### Complexity

**Time Complexity:** O(n)

**Space Complexity:** O(n)

---

## 3. Most Efficient Approach (Two Pointers)

### Intuition

Use two pointers:

* Left pointer searches for the next vowel.
* Right pointer searches for the previous vowel.

Swap vowels when both pointers stop.

---

## Java Code

```java
class Solution {

    public String reverseVowels(String s) {

        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            while (left < right && !isVowel(arr[left
            ])) {
                left++;
            }

            while (left < right && !isVowel(arr[right
            ])) {
                right--;
            }

            char temp = arr[left
            ];
            arr[left
            ] = arr[right
            ];
            arr[right
            ] = temp;

            left++;
            right--;
        }

        return new String(arr);
    }

    private boolean isVowel(char ch) {
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
}
```

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(n)
```

(Char array conversion)

---

## 4. Algorithm

1. Convert string to char array.
2. Place pointers at both ends.
3. Move left until vowel found.
4. Move right until vowel found.
5. Swap vowels.
6. Continue until pointers meet.

---

## 5. Pattern to Identify & Remember Quickly

### Pattern

**Two Pointers + Filtering**

### Identification Clues

* Reverse only selected characters.
* Keep remaining characters fixed.
* Search from both ends.

### Quick Memory Trick

> Reverse a subset? Use two pointers and stop only on valid candidates.

---

## 6. Interview Explanation

> Instead of collecting vowels separately, I use two pointers from opposite ends. Each pointer skips non-vowel characters and stops only at vowels. Once both pointers locate vowels, I swap them and continue inward. This approach processes each character at most once, resulting in O(n) time complexity.

---

# 541. Reverse String II

## 1. Problem Understanding (Short)

Given a string `s` and integer `k`:

* Reverse the first `k` characters for every `2k` block.
* If fewer than `k` characters remain, reverse all remaining characters.
* If between `k` and `2k` remain, reverse only the first `k`.

### Example

```text
Input: s = "abcdefg", k = 2

Output: "bacdfeg"
```

---

## 2. Brute Force Approach (Summary)

### Idea

Create substrings for every block, reverse required portions, and concatenate.

### Complexity

**Time Complexity:** O(n)

**Space Complexity:** O(n)

---

## 3. Most Efficient Approach (Two Pointers + Block Processing)

### Intuition

Process the string in chunks of size `2k`.

For every block:

* Reverse the first `k` characters in-place.
* Leave the next `k` unchanged.

---

## Java Code

```java
class Solution {

    public String reverseStr(String s, int k) {

        char[] arr = s.toCharArray();

        for (int start = 0; start < arr.length; start += 2 * k) {

            int left = start;
            int right = Math.min(start + k - 1, arr.length - 1);

            while (left < right) {

                char temp = arr[left
                ];
                arr[left
                ] = arr[right
                ];
                arr[right
                ] = temp;

                left++;
                right--;
            }
        }

        return new String(arr);
    }
}
```

### Time Complexity

```text
O(n)
```

### Space Complexity

```text
O(n)
```

(Char array representation)

---

## 4. Algorithm

1. Convert string to character array.
2. Traverse in jumps of `2k`.
3. Reverse first `k` characters of every block.
4. Use two pointers for reversal.
5. Continue until end of string.
6. Return reconstructed string.

---

## 5. Pattern to Identify & Remember Quickly

### Pattern

**Two Pointers + Fixed Size Block Processing**

### Identification Clues

* Reverse every k characters.
* Process string in chunks.
* Repeated segment operations.

### Quick Memory Trick

> Whenever a problem mentions "every k characters" or "every 2k block", think chunk processing with two-pointer reversal.

---

## 6. Interview Explanation

> The key observation is that the reversal pattern repeats every 2k characters. Therefore, I iterate through the string in steps of 2k and reverse only the first k characters of each block. Reversal itself is performed using the standard two-pointer technique. Since every character is visited at most once, the solution runs in O(n) time and efficiently follows the problem's constraints.
