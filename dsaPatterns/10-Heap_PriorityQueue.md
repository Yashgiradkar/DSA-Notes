VI. Heap (Priority Queue) Patterns	


Pattern 42: Top K Elements


//get the kth distinct element.

class Solution {
    public int findKthLargestDistinct(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : set) {
            minHeap.offer(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }
}
# 215. Kth Largest Element in an Array

## 1. Problem Understanding (Short)

Given an integer array `nums` and an integer `k`, return the **kth largest element** in the array.

Important:

* It is the kth largest element in sorted order.
* Not the kth distinct largest element.

Example:

```text
nums = [
    3,
    2,
    1,
    5,
    6,
    4
], k = 2

Sorted: [
    1,
    2,
    3,
    4,
    5,
    6
]
2nd largest = 5
```

---

## 2. Brute Force Approach

### Idea

Sort the entire array and pick the element at index `n-k`.

### Steps

1. Sort array in ascending order.
2. Return `nums[n-k
]`.

### Complexity

* Time Complexity: **O(n log n)**
* Space Complexity: **O(1)** (Ignoring sorting stack space)

### Why It's Not Optimal

We only need one element, not a completely sorted array.

---

# 3. Most Efficient Approach

### Intuition

Maintain a **Min Heap of size k**.

* Keep only the k largest elements seen so far.
* If heap size exceeds k, remove the smallest.
* Finally, heap top becomes kth largest.

### Pattern Used

**Heap / Priority Queue (Top K Elements)**

---

### Java Code

```java
import java.util.PriorityQueue;

class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }
}
```

---

### Dry Run

```text
nums = [
    3,
    2,
    1,
    5,
    6,
    4
]
k = 2

Heap: [
    3
]
[
    2,
    3
]
Add 1 -> remove 1 => [
    2,
    3
]
Add 5 -> remove 2 => [
    3,
    5
]
Add 6 -> remove 3 => [
    5,
    6
]
Add 4 -> remove 4 => [
    5,
    6
]

Top = 5
```

---

### Complexity Analysis

* Time Complexity: **O(n log k)**
* Space Complexity: **O(k)**

---

## 4. Algorithm

1. Create Min Heap.
2. Traverse array.
3. Insert current element.
4. If heap size exceeds k, remove minimum.
5. After traversal, heap top is kth largest.
6. Return top.

---

## 5. Pattern Identification

### Pattern

Heap / Top K Elements

### How to Identify Quickly

Keywords:

* kth largest
* kth smallest
* top k
* largest k elements

### Remember Rule

> Whenever the problem asks for "Top K", think Heap first.

---

## 6. Interview Explanation

"I first considered sorting the array, which gives O(n log n). Since we only need the kth largest element, sorting the entire array is unnecessary. I use a Min Heap of size k. The heap always stores the k largest elements encountered. Whenever size exceeds k, I remove the smallest element. After processing all numbers, the root of the heap represents the kth largest element. This reduces complexity to O(n log k)."

---

# 347. Top K Frequent Elements

## 1. Problem Understanding (Short)

Given an integer array and integer `k`, return the `k` most frequent elements.

Example:

```text
nums = [
    1,
    1,
    1,
    2,
    2,
    3
]
k = 2

Output: [
    1,
    2
]
```

---

## 2. Brute Force Approach

### Idea

1. Count frequencies.
2. Sort elements based on frequency.
3. Return first k elements.

### Complexity

* Time Complexity: **O(n log n)**
* Space Complexity: **O(n)**

### Why Not Optimal

Sorting all frequencies is unnecessary when only top k are required.

---

# 3. Most Efficient Approach

### Intuition

Use:

* HashMap → Frequency Count
* Min Heap → Keep Top K Frequent Elements

Heap stores elements according to frequency.

---

### Pattern Used

**HashMap + Min Heap**

---

### Java Code

```java
import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> freqMap = new HashMap<>();

        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num,
            0) + 1);
        }

        PriorityQueue<Integer> minHeap =
                new PriorityQueue<>(
                        (a, b) -> freqMap.get(a) - freqMap.get(b)
                );

        for (int num : freqMap.keySet()) {
            minHeap.offer(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        int[] result = new int[k
        ];

        for (int i = k - 1; i >= 0; i--) {
            result[i
            ] = minHeap.poll();
        }

        return result;
    }
}
```

---

### Complexity Analysis

* Time Complexity: **O(n log k)**
* Space Complexity: **O(n)**

---

## 4. Algorithm

1. Count frequency using HashMap.
2. Create Min Heap based on frequency.
3. Insert unique elements.
4. If heap size exceeds k, remove smallest frequency.
5. Extract heap elements.
6. Return answer.

---

## 5. Pattern Identification

### Pattern

Frequency Counting + Heap

### How to Identify Quickly

Keywords:

* Top K frequent
* Most frequent
* Highest frequency
* K most common

### Remember Rule

> Count using HashMap, maintain Top K using Min Heap.

---

## 6. Interview Explanation

"The first step is frequency counting using a HashMap. Once frequencies are known, I don't need to sort all elements. Instead, I maintain a Min Heap of size k based on frequency. The heap always keeps the k most frequent elements. If heap size exceeds k, I remove the least frequent element. This improves performance from O(n log n) to O(n log k)."

---

# 451. Sort Characters By Frequency

## 1. Problem Understanding (Short)

Given a string `s`, sort characters in decreasing order of frequency.

Example:

```text
Input: "tree"

Frequency:
t -> 1
r -> 1
e -> 2

Output: "eert"
```

or

```text
"eetr"
```

Both are valid.

---

## 2. Brute Force Approach

### Idea

1. Count frequencies.
2. Sort characters by frequency.
3. Build result string.

### Complexity

* Time Complexity: **O(n log n)**
* Space Complexity: **O(n)**

---

# 3. Most Efficient Approach

### Intuition

Use:

* HashMap for frequencies.
* Max Heap to retrieve highest frequency characters first.

---

### Pattern Used

**Frequency Counting + Max Heap**

---

### Java Code

```java
import java.util.*;

class Solution {
    public String frequencySort(String s) {

        Map<Character, Integer> freqMap = new HashMap<>();

        for (char ch : s.toCharArray()) {
            freqMap.put(ch, freqMap.getOrDefault(ch,
            0) + 1);
        }

        PriorityQueue<Character> maxHeap =
                new PriorityQueue<>(
                        (a, b) -> freqMap.get(b) - freqMap.get(a)
                );

        maxHeap.addAll(freqMap.keySet());

        StringBuilder result = new StringBuilder();

        while (!maxHeap.isEmpty()) {
            char ch = maxHeap.poll();

            int frequency = freqMap.get(ch);

            while (frequency-- > 0) {
                result.append(ch);
            }
        }

        return result.toString();
    }
}
```

---

### Complexity Analysis

* Time Complexity: **O(n + k log k)**

where:

```text
n = string length
k = unique characters
```

* Space Complexity: **O(k)**

---

## 4. Algorithm

1. Count frequency of every character.
2. Insert unique characters into Max Heap.
3. Heap orders characters by frequency.
4. Continuously extract highest frequency character.
5. Append it frequency number of times.
6. Return final string.

---

## 5. Pattern Identification

### Pattern

Frequency Counting + Priority Queue

### How to Identify Quickly

Keywords:

* Sort by frequency
* Arrange according to occurrences
* Most frequent first

### Remember Rule

> If ordering depends on frequency rather than value, think HashMap + Heap.

---

## 6. Interview Explanation

"I first count occurrences of each character using a HashMap. Since characters need to be processed in descending frequency order, I use a Max Heap where priority is based on frequency. Each time I remove the most frequent character and append it frequency times to the result. This avoids unnecessary sorting of the entire string and efficiently generates the output."

---

# Quick Pattern Summary for Interviews

| Problem                              | Pattern            |
| ------------------------------------ | ------------------ |
| 215. Kth Largest Element in an Array | Min Heap (Top K)   |
| 347. Top K Frequent Elements         | HashMap + Min Heap |
| 451. Sort Characters By Frequency    | HashMap + Max Heap |

### Quick Recognition Rule

```text
Kth Largest / Smallest
        ↓
      Heap

Top K Frequent
        ↓
HashMap + Min Heap

Sort By Frequency
        ↓
HashMap + Max Heap
```

These three problems are classic **Heap + Frequency** interview questions and are frequently asked together because they test whether a candidate can recognize the **Top-K pattern** quickly.


# 506. Relative Ranks

## 1. Problem Understanding (Short)

Given an array `score`, assign ranks to athletes based on their scores.

* Highest score → `"Gold Medal"`
* Second highest → `"Silver Medal"`
* Third highest → `"Bronze Medal"`
* Remaining athletes → their rank number as a string.

Example:

```text
score = [
    5,
    4,
    3,
    2,
    1
]

Output: [
    "Gold Medal",
    "Silver Medal",
    "Bronze Medal",
    "4",
    "5"
]
```

---

## 2. Brute Force Approach

### Idea

For every score, count how many scores are greater than it.

### Complexity

* Time Complexity: **O(n²)**
* Space Complexity: **O(1)**

### Why Not Optimal?

Comparing every score against every other score is expensive.

---

# 3. Most Efficient Approach

### Intuition

We need scores in descending order.

Use:

* Max Heap to process highest scores first.
* Store original index because answer must be returned in original order.

---

### Pattern Used

**Heap + Index Mapping**

---

### Java Code

```java
import java.util.*;

class Solution {
    public String[] findRelativeRanks(int[] score) {

        int n = score.length;
        String[] result = new String[n
        ];

        PriorityQueue<int[]> maxHeap =
                new PriorityQueue<>(
                        (a, b) -> b[
            0
        ] - a[
            0
        ]
                );

        for (int i = 0; i < n; i++) {
            maxHeap.offer(new int[]{score[i
                ], i
            });
        }

        int rank = 1;

        while (!maxHeap.isEmpty()) {

            int[] current = maxHeap.poll();
            int index = current[
                1
            ];

            if (rank == 1) {
                result[index
                ] = "Gold Medal";
            } else if (rank == 2) {
                result[index
                ] = "Silver Medal";
            } else if (rank == 3) {
                result[index
                ] = "Bronze Medal";
            } else {
                result[index
                ] = String.valueOf(rank);
            }

            rank++;
        }

        return result;
    }
}
```

---

### Complexity Analysis

* Time Complexity: **O(n log n)**
* Space Complexity: **O(n)**

---

## 4. Algorithm

1. Insert `(score,index)` into Max Heap.
2. Highest score comes first.
3. Assign ranks while removing elements.
4. Store rank at original index.
5. Return result.

---

## 5. Pattern Identification

### Pattern

Heap Sorting / Ranking

### How to Identify Quickly

Keywords:

```text
Highest score
Rank players
Top performer
Medal assignment
```

### Remember Rule

> Whenever ranks depend on ordering, think Sorting or Max Heap.

---

## 6. Interview Explanation

"I need athletes ranked by score but results returned in original order. I store both score and index in a Max Heap. The heap gives athletes from highest to lowest score. While removing elements, I assign Gold, Silver, Bronze, and numerical ranks, storing them at their original positions."

---

# 703. Kth Largest Element in a Stream

## 1. Problem Understanding (Short)

Design a class that continuously receives numbers.

After every insertion, return the kth largest element seen so far.

Example:

```text
k = 3

Stream: 4,
5,
8,
2

add(3)
add(5)
add(10)
...
```

Need kth largest after every insertion.

---

## 2. Brute Force Approach

### Idea

After each insertion:

1. Store all numbers.
2. Sort entire collection.
3. Return kth largest.

### Complexity

For every add operation:

* O(n log n)

Very inefficient.

---

# 3. Most Efficient Approach

### Intuition

Keep only the k largest numbers.

Use Min Heap of size k.

The smallest among those k numbers is exactly the kth largest overall.

---

### Pattern Used

**Fixed Size Min Heap**

---

### Java Code

```java
import java.util.*;

class KthLargest {

    private PriorityQueue<Integer> minHeap;
    private int k;

    public KthLargest(int k, int[] nums) {

        this.k = k;
        minHeap = new PriorityQueue<>();

        for (int num : nums) {
            add(num);
        }
    }

    public int add(int val) {

        minHeap.offer(val);

        if (minHeap.size() > k) {
            minHeap.poll();
        }

        return minHeap.peek();
    }
}
```

---

### Complexity Analysis

For every insertion:

* Time Complexity: **O(log k)**
* Space Complexity: **O(k)**

---

## 4. Algorithm

1. Maintain Min Heap.
2. Insert incoming number.
3. If size exceeds k, remove smallest.
4. Heap root becomes kth largest.
5. Return root.

---

## 5. Pattern Identification

### Pattern

Top K Elements

### How to Identify Quickly

Keywords:

```text
Stream
Continuously arriving data
Kth largest after every insertion
```

### Remember Rule

> Stream + Kth Largest = Fixed Size Min Heap.

---

## 6. Interview Explanation

"Instead of storing all numbers and sorting repeatedly, I maintain a Min Heap of size k. The heap always contains the k largest elements seen so far. The smallest element in that heap is therefore the kth largest element overall."

---

# 973. K Closest Points to Origin

## 1. Problem Understanding (Short)

Given points:

```text
(x, y)
```

Return the k points closest to origin `(0,
0)`.

Distance:

```text
√(x² + y²)
```

Since square root preserves ordering, we use:

```text
x² + y²
```

---

## 2. Brute Force Approach

### Idea

1. Calculate distance of every point.
2. Sort all points by distance.
3. Return first k points.

### Complexity

* Time Complexity: **O(n log n)**
* Space Complexity: **O(n)**

---

# 3. Most Efficient Approach

### Intuition

We only need k closest points.

Maintain a Max Heap of size k.

* Heap stores current k closest points.
* Farthest among them stays at top.
* If a closer point arrives, replace the farthest one.

---

### Pattern Used

**Top K Elements using Max Heap**

---

### Java Code

```java
import java.util.*;

class Solution {

    public int[][] kClosest(int[][] points, int k) {

        PriorityQueue<int[]> maxHeap =
                new PriorityQueue<>(
                        (a, b) ->
                        ((b[
            0
        ] * b[
            0
        ] + b[
            1
        ] * b[
            1
        ]) -
                         (a[
            0
        ] * a[
            0
        ] + a[
            1
        ] * a[
            1
        ]))
                );

        for (int[] point : points) {

            maxHeap.offer(point);

            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        int[][] result = new int[k
        ][
            2
        ];

        for (int i = 0; i < k; i++) {
            result[i
            ] = maxHeap.poll();
        }

        return result;
    }
}
```

---

### Dry Run

```text
Points: [
    1,
    3
]   dist=10
[
    -2,
    2
]  dist=8

k=1

Heap: [
    10
]

Add 8
Heap: [
    10,
    8
]

Size > 1
Remove 10

Remaining: [
    8
]
```

Closest point:

```text
[
    -2,
    2
]
```

---

### Complexity Analysis

* Time Complexity: **O(n log k)**
* Space Complexity: **O(k)**

---

## 4. Algorithm

1. Create Max Heap ordered by distance.
2. Compute squared distance.
3. Insert point.
4. If heap size exceeds k, remove farthest point.
5. Remaining k points are answer.

---

## 5. Pattern Identification

### Pattern

Top K Closest Elements

### How to Identify Quickly

Keywords:

```text
Closest
Nearest
Distance
Top K
```

### Remember Rule

> Closest K items → Keep a Max Heap of size K and remove the farthest.

---

## 6. Interview Explanation

"Although sorting all points would work, it costs O(n log n). Since only k closest points are required, I maintain a Max Heap of size k. The heap stores the current k closest points, with the farthest among them at the top. Whenever the heap exceeds size k, I remove the farthest point. This reduces complexity to O(n log k)."

---

# Heap Pattern Cheat Sheet

| Problem                           | Heap Type       | Why?                            |
| --------------------------------- | --------------- | ------------------------------- |
| 215. Kth Largest Element          | Min Heap Size K | Keep K largest numbers          |
| 347. Top K Frequent Elements      | Min Heap Size K | Keep K highest frequencies      |
| 451. Sort Characters By Frequency | Max Heap        | Process highest frequency first |
| 506. Relative Ranks               | Max Heap        | Process highest score first     |
| 703. Kth Largest in Stream        | Min Heap Size K | Dynamic kth largest             |
| 973. K Closest Points to Origin   | Max Heap Size K | Remove farthest point           |

### Quick Recognition Formula

```text
Kth Largest
      ↓
Min Heap Size K

Top K Frequent
      ↓
Min Heap Size K

K Closest
      ↓
Max Heap Size K

Need Highest First
      ↓
Max Heap

Need Lowest First
      ↓
Min Heap
```

This set of problems forms the most common interview applications of the **Top-K Heap Pattern**.



# 1046. Last Stone Weight

## 1. Problem Understanding (Short)

You are given an array `stones` where each element represents a stone's weight.

In each turn:

1. Pick the two heaviest stones.
2. If both have equal weight, destroy both.
3. If weights differ:

   * Destroy the lighter stone.
   * Replace the heavier stone with the difference.

Return the weight of the last remaining stone. If no stones remain, return `0`.

### Example

```text
stones = [
    2,
    7,
    4,
    1,
    8,
    1
]

Pick 8 and 7 → 1
Remaining: [
    2,
    4,
    1,
    1,
    1
]

Pick 4 and 2 → 2
Remaining: [
    2,
    1,
    1,
    1
]

Pick 2 and 1 → 1
Remaining: [
    1,
    1,
    1
]

Pick 1 and 1 → destroy

Remaining: [
    1
]

Answer = 1
```

---

# 2. Brute Force Approach

## Idea

Repeatedly:

1. Sort the array.
2. Take the two largest stones.
3. Perform smash operation.
4. Insert difference back.
5. Sort again.

---

## Complexity

* Time Complexity: **O(n² log n)**
* Space Complexity: **O(n)**

---

## Why Not Optimal?

We're repeatedly searching for the two largest elements.

Sorting after every operation is expensive.

---

# 3. Most Efficient Approach

## Intuition

Every operation requires:

```text
Give me the largest stone
Give me the second largest stone
```

This is exactly what a **Max Heap** provides.

---

## Pattern Used

**Max Heap / Priority Queue**

---

## Java Code

```java
import java.util.*;

class Solution {
    public int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(Collections.reverseOrder());

        for (int stone : stones) {
            maxHeap.offer(stone);
        }

        while (maxHeap.size() > 1) {

            int first = maxHeap.poll();
            int second = maxHeap.poll();

            if (first != second) {
                maxHeap.offer(first - second);
            }
        }

        return maxHeap.isEmpty() ? 0 : maxHeap.peek();
    }
}
```

---

## Dry Run

```text
stones = [
    2,
    7,
    4,
    1,
    8,
    1
]

Heap: [
    8,
    7,
    4,
    2,
    1,
    1
]

Remove: 8,
7

Difference: 1

Heap: [
    4,
    2,
    1,
    1,
    1
]

Remove: 4,
2

Difference: 2

Heap: [
    2,
    1,
    1,
    1
]

Remove: 2,
1

Difference: 1

Heap: [
    1,
    1,
    1
]

Remove: 1,
1

Destroyed

Heap: [
    1
]

Answer = 1
```

---

## Complexity Analysis

### Time Complexity

Building Heap:

```text
O(n)
```

Each smash:

```text
poll() -> O(log n)
offer() -> O(log n)
```

Total:

```text
O(n log n)
```

### Space Complexity

```text
O(n)
```

---

# 4. Algorithm

1. Insert all stones into Max Heap.
2. While heap size > 1:

   * Remove largest stone.
   * Remove second largest stone.
   * If unequal:

     * Insert difference.
3. Return remaining stone.
4. If heap empty, return 0.

---

# 5. Pattern Identification

## Pattern

**Repeatedly Find Largest Elements**

---

## How to Identify Quickly

Keywords:

```text
Largest element repeatedly
Maximum every iteration
Remove biggest
Process highest priority item
```

---

## Remember Rule

> If every step asks for the largest element, think Max Heap.

---

# 6. Interview Explanation

"I need the two heaviest stones at every iteration. Instead of sorting repeatedly, I use a Max Heap. The heap always gives the two largest stones in O(log n) time. After smashing them, I insert the difference back if necessary. This reduces repeated sorting and gives an overall complexity of O(n log n)."

---

# 2558. Take Gifts From the Richest Pile

## 1. Problem Understanding (Short)

You are given:

```text
gifts[i
]
```

representing gifts in each pile.

For exactly `k` seconds:

1. Select the pile with the maximum gifts.
2. Leave behind:

```text
floor(sqrt(currentPile))
```

3. Put the remaining pile back.

Return the total gifts left after `k` operations.

---

### Example

```text
gifts = [
    25,
    64,
    9,
    4,
    100
]
k = 4
```

Operations:

```text
100 -> 10
64 -> 8
25 -> 5
10 -> 3
```

Remaining:

```text
[
    5,
    8,
    9,
    4,
    3
]
```

Sum:

```text
29
```

---

# 2. Brute Force Approach

## Idea

For each second:

1. Scan array to find maximum.
2. Replace by floor(sqrt(max)).
3. Repeat k times.

---

## Complexity

For every operation:

```text
Find max = O(n)
```

Total:

```text
O(k*n)
```

---

## Why Not Optimal?

We repeatedly need the richest pile.

A heap can give the maximum immediately.

---

# 3. Most Efficient Approach

## Intuition

Each iteration requires:

```text
Find largest pile
Modify it
Put it back
```

This is a classic Max Heap use case.

---

## Pattern Used

**Max Heap Simulation**

---

## Java Code

```java
import java.util.*;

class Solution {
    public long pickGifts(int[] gifts, int k) {

        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(Collections.reverseOrder());

        for (int gift : gifts) {
            maxHeap.offer(gift);
        }

        while (k-- > 0) {

            int largest = maxHeap.poll();

            int remaining =
                    (int)Math.sqrt(largest);

            maxHeap.offer(remaining);
        }

        long sum = 0;

        while (!maxHeap.isEmpty()) {
            sum += maxHeap.poll();
        }

        return sum;
    }
}
```

---

## Dry Run

```text
gifts = [
    25,
    64,
    9,
    4,
    100
]
k = 4
```

### Step 1

```text
Take 100
sqrt(100)=10

Heap: [
    64,
    25,
    10,
    9,
    4
]
```

### Step 2

```text
Take 64
sqrt(64)=8

Heap: [
    25,
    10,
    9,
    8,
    4
]
```

### Step 3

```text
Take 25
sqrt(25)=5

Heap: [
    10,
    9,
    8,
    5,
    4
]
```

### Step 4

```text
Take 10
sqrt(10)=3

Heap: [
    9,
    8,
    5,
    4,
    3
]
```

Sum:

```text
29
```

---

## Complexity Analysis

### Time Complexity

Building heap:

```text
O(n)
```

For k operations:

```text
poll + offer
= O(log n)
```

Total:

```text
O(k log n)
```

### Space Complexity

```text
O(n)
```

---

# 4. Algorithm

1. Insert all piles into Max Heap.
2. Repeat k times:

   * Remove largest pile.
   * Compute floor(sqrt(value)).
   * Insert result.
3. Sum all remaining piles.
4. Return sum.

---

# 5. Pattern Identification

## Pattern

**Heap-Based Simulation**

---

## How to Identify Quickly

Keywords:

```text
Repeat k operations
Choose maximum each time
Update maximum element
Insert back
```

---

## Remember Rule

> Whenever the largest element keeps changing and must be selected repeatedly, use a Max Heap.

---

# 6. Interview Explanation

"Each operation requires selecting the richest pile. Using a Max Heap allows retrieving the maximum pile in O(log n) time instead of scanning the entire array. After replacing the pile with floor(sqrt(value)), I insert it back into the heap. Repeating this k times efficiently simulates the process with O(k log n) complexity."

---

# Heap Recognition Cheat Sheet

| Problem                            | Heap Type       | Reason                            |
| ---------------------------------- | --------------- | --------------------------------- |
| 1046. Last Stone Weight            | Max Heap        | Need 2 largest stones repeatedly  |
| 2558. Take Gifts From Richest Pile | Max Heap        | Need largest pile every operation |
| 703. Kth Largest Stream            | Min Heap Size K | Maintain K largest values         |
| 973. K Closest Points              | Max Heap Size K | Remove farthest point             |
| 347. Top K Frequent                | Min Heap Size K | Keep top frequencies              |

### Quick Interview Rule

```text
Need largest every time?
        ↓
      Max Heap

Need smallest every time?
        ↓
      Min Heap

Need Top K?
        ↓
Fixed Size Heap (K)f
```

Both **1046** and **2558** belong to the same interview pattern:

> **"Repeatedly extract the current maximum, perform an operation, and insert the updated value back."**

When you see this pattern, a **Max Heap** should be your first thought.



----------------------------------------------------------------------------------------------
Pattern 43: Two Heaps for Median Finding
----------------------------------------------------------------------------------------------


# 295. Find Median from Data Stream

## 1. Problem Understanding (Short)

Design a data structure that supports:

```java
addNum(int num)
findMedian()
```

Numbers arrive continuously as a stream.

After each insertion, efficiently return the median.

### Example

```text
addNum(1)
addNum(2)

Median = 1.5

addNum(3)

Median = 2
```

---

## 2. Brute Force Approach

### Idea

Store all numbers in a list.

Whenever `findMedian()` is called:

1. Sort the list.
2. Find middle element(s).

### Complexity

#### addNum()

```text
O(1)
```

#### findMedian()

```text
O(n log n)
```

### Why Not Optimal?

The stream can contain thousands of insertions.

Sorting every time is very expensive.

---

# 3. Most Efficient Approach

## Intuition

To find median quickly:

We need:

```text
Left Half
and
Right Half
```

Maintain:

### Max Heap

Stores smaller half.

```text
Largest element on top
```

### Min Heap

Stores larger half.

```text
Smallest element on top
```

---

### Heap Structure

```text
          Median
             ↓

MaxHeap      MinHeap
(smaller)    (larger)

 3 2 1       4 5 6
```

---

## Why Two Heaps?

Median always lies between:

```text
Largest element of left half
and
Smallest element of right half
```

which are available in O(1).

---

## Pattern Used

**Two Heaps (Max Heap + Min Heap)**

---

## Java Code

```java
import java.util.*;

class MedianFinder {

    private PriorityQueue<Integer> maxHeap;
    private PriorityQueue<Integer> minHeap;

    public MedianFinder() {

        maxHeap =
                new PriorityQueue<>(Collections.reverseOrder());

        minHeap =
                new PriorityQueue<>();
    }

    public void addNum(int num) {

        maxHeap.offer(num);

        minHeap.offer(maxHeap.poll());

        if (minHeap.size() > maxHeap.size()) {
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {

        if (maxHeap.size() > minHeap.size()) {
            return maxHeap.peek();
        }

        return (maxHeap.peek() + minHeap.peek()) / 2.0;
    }
}
```

---

## Dry Run

### Add 1

```text
MaxHeap = [
    1
]
MinHeap = []

Median = 1
```

---

### Add 2

```text
MaxHeap = [
    1
]
MinHeap = [
    2
]

Median =
(1 + 2)/2

= 1.5
```

---

### Add 3

```text
MaxHeap = [
    2,
    1
]
MinHeap = [
    3
]

Median = 2
```

---

## Complexity Analysis

### addNum()

Heap insertion:

```text
O(log n)
```

### findMedian()

Top elements only:

```text
O(1)
```

### Space

```text
O(n)
```

---

## 4. Algorithm

### addNum

1. Insert into Max Heap.
2. Move largest from Max Heap to Min Heap.
3. Balance heaps if Min Heap becomes larger.

### findMedian

1. If heaps have same size:

   * average of both tops.
2. Else:

   * top of Max Heap.

---

## 5. Pattern Identification

### Pattern

Two Heaps

---

### How to Identify Quickly

Keywords:

```text
Median
Running Median
Data Stream
Continuous Numbers
```

---

### Remember Rule

```text
Median
      ↓
Split numbers into two halves
      ↓
Max Heap + Min Heap
```

---

## 6. Interview Explanation

"The median depends on the middle of a sorted sequence. Instead of sorting after every insertion, I maintain two heaps. A Max Heap stores the smaller half and a Min Heap stores the larger half. This guarantees that the median is always available from the heap tops. Insertions take O(log n), while median retrieval becomes O(1)."

---

# 1825. Finding MK Average

## 1. Problem Understanding (Short)

Design a structure that supports:

```java
addElement(num)
calculateMKAverage()
```

For the last `m` elements:

1. Remove the smallest `k` elements.
2. Remove the largest `k` elements.
3. Average the remaining elements.

Return floor of that average.

---

### Example

```text
m = 5
k = 1

Window: [
    3,
    1,
    10,
    5,
    5
]

Sorted: [
    1,
    3,
    5,
    5,
    10
]

Remove:
smallest 1 element -> 1
largest 1 element -> 10

Remaining: [
    3,
    5,
    5
]

Average: 13 / 3 = 4
```

Answer:

```text
4
```

---

# 2. Brute Force Approach

## Idea

Whenever `calculateMKAverage()` is called:

1. Take last m elements.
2. Sort them.
3. Remove first k and last k.
4. Compute average.

---

## Complexity

Sorting every query:

```text
O(m log m)
```

Very expensive.

---

## Why Not Optimal?

The window changes continuously.

Repeated sorting becomes too slow.

---

# 3. Most Efficient Approach

## Intuition

This is one of the hardest heap/design problems.

Need to maintain:

```text
Smallest K elements
Middle Elements
Largest K elements
```

continuously while window slides.

---

### Three Groups

```text
Lowest K
---------
Middle
---------
Highest K
```

Represented using ordered structures.

---

### Data Structures

Use:

```java
TreeMap
Queue
Running Sum
```

to maintain:

```text
left   -> smallest K
middle -> valid average elements
right  -> largest K
```

---

## Pattern Used

**Sliding Window + Ordered Sets + Balanced Partitions**

---

## Optimal Java Solution

```java
import java.util.*;

class MKAverage {

    private int m, k;
    private Queue<Integer> queue;

    private TreeMap<Integer, Integer> low;
    private TreeMap<Integer, Integer> mid;
    private TreeMap<Integer, Integer> high;

    private long middleSum = 0;

    public MKAverage(int m, int k) {

        this.m = m;
        this.k = k;

        queue = new LinkedList<>();

        low = new TreeMap<>();
        mid = new TreeMap<>();
        high = new TreeMap<>();
    }

    public void addElement(int num) {

        queue.offer(num);

        // Full implementation is lengthy on LeetCode.
        // Core idea:
        // Maintain:
        // low = k smallest
        // high = k largest
        // mid = remaining values
        // middleSum = sum(mid)
    }

    public int calculateMKAverage() {

        if (queue.size() < m) {
            return -1;
        }

        return (int)(middleSum / (m - 2 * k));
    }
}
```

---

# Interview Focus

For this problem, interviewers are usually testing:

### Do you recognize?

```text
Sliding Window
+
Ordered Data Structure
+
Dynamic Median-like Partitioning
```

rather than expecting the entire implementation from memory.

---

## 4. Algorithm

### addElement

1. Insert new element.
2. If size exceeds m:

   * Remove oldest element.
3. Maintain:

   * k smallest
   * middle values
   * k largest
4. Update middle sum.

### calculateMKAverage

1. If fewer than m elements:

   * return -1
2. Return:

```text
middleSum
-----------
(m - 2k)
```

---

## 5. Pattern Identification

### Pattern

Sliding Window + Balanced Ordered Partitions

---

### How to Identify Quickly

Keywords:

```text
Last m elements
Remove smallest k
Remove largest k
Average remaining
```

---

### Remember Rule

```text
Median uses 2 partitions

MKAverage uses 3 partitions
```

```text
Small K
Middle
Large K
```

---

## 6. Interview Explanation

"The challenge is that the average is computed over a sliding window while excluding both the smallest k and largest k elements. Re-sorting every time would cost O(m log m). Instead, I maintain three balanced partitions: the smallest k elements, the middle valid elements, and the largest k elements. A running sum of the middle partition allows constant-time average computation after rebalancing. This transforms repeated sorting into efficient dynamic updates."

---

# Heap & Streaming Problems Cheat Sheet

| Problem                           | Pattern                   | Data Structure                |
| --------------------------------- | ------------------------- | ----------------------------- |
| 703. Kth Largest Stream           | Top K                     | Min Heap                      |
| 295. Find Median from Data Stream | Running Median            | Max Heap + Min Heap           |
| 1825. Finding MK Average          | Sliding Window Statistics | TreeMap + Balanced Partitions |
| 347. Top K Frequent               | Frequency Ranking         | HashMap + Heap                |
| 973. K Closest Points             | Top K Distance            | Max Heap                      |

## Quick Recognition Rules

```text
Kth Largest
    ↓
Min Heap

Median
    ↓
Two Heaps

Remove K Smallest and K Largest
    ↓
Three Balanced Partitions

Top K Frequent
    ↓
HashMap + Heap
```

### Interview Memory Shortcut

```text
Top K       → 1 Heap

Median      → 2 Heaps

MK Average  → 3 Partitions
```

This progression (703 → 295 → 1825) is a common interview sequence testing increasingly advanced streaming-data design patterns.


----------------------------------------------------------------------------------------------
Pattern 44: Kf-way Merge
----------------------------------------------------------------------------------------------

# Heap / Priority Queue Pattern

The following four problems are among the most important applications of the **Min Heap (Priority Queue)** pattern. If you see:

* Multiple sorted lists/arrays
* Need for smallest/largest K elements
* Need to continuously track minimum/maximum
* Need to merge sorted streams efficiently

Think: **Priority Queue (Min Heap)**.

---

# 23. Merge k Sorted Lists

## 1. Problem Understanding

We are given `k` sorted linked lists.

We need to merge all lists into one sorted linked list and return its head.

### Example

```text
List1: 1 → 4 → 5
List2: 1 → 3 → 4
List3: 2 → 6

Output: 1 → 1 → 2 → 3 → 4 → 4 → 5 → 6
```

---

## 2. Brute Force Approach

### Idea

* Put all nodes into an array.
* Sort the array.
* Create a new linked list.

### Complexity

```text
Time: O(N log N)
Space: O(N)
```

where N = total nodes.

Not utilizing the fact that each list is already sorted.

---

# 3. Most Efficient Approach

### Intuition

At any moment, the smallest element can only be among the current heads of the k lists.

Use a Min Heap:

* Insert first node of every list.
* Extract minimum node.
* Add its next node into heap.
* Continue until heap becomes empty.

---

## 4. Java Code

```java
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {

        PriorityQueue<ListNode> pq =
            new PriorityQueue<>((a, b) -> a.val - b.val);

        for (ListNode node : lists) {
            if (node != null)
                pq.offer(node);
        }

        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        while (!pq.isEmpty()) {

            ListNode node = pq.poll();

            curr.next = node;
            curr = curr.next;

            if (node.next != null) {
                pq.offer(node.next);
            }
        }

        return dummy.next;
    }
}
```

---

## 5. Algorithm

1. Create Min Heap.
2. Insert head of every list.
3. While heap is not empty:

   * Extract minimum node.
   * Append to answer.
   * Insert next node of extracted node.
4. Return merged list.

---

## 6. Complexity Analysis

```text
N = Total Nodes
K = Number of Lists

Time: O(N log K)

Space: O(K)
```

---

## 7. Pattern to Identify Quickly

### Keywords

```text
Multiple Sorted Lists
Merge Sorted Streams
Smallest Among K Sources
```

Immediately think:

```text
Min Heap
```

---

## 8. Interview Explanation

"Since all lists are already sorted, the smallest element at any point must come from one of the current list heads. I maintain these heads in a Min Heap. Every time I remove the smallest node, I add its next node into the heap. This ensures we always process nodes in sorted order while keeping only K elements inside the heap."

---

# 373. Find K Pairs with Smallest Sums

---

## 1. Problem Understanding

Given:

```java
nums1
nums2
```

both sorted.

Return the first `k` pairs having the smallest sum.

### Example

```text
nums1 = [
    1,
    7,
    11
]
nums2 = [
    2,
    4,
    6
]

k = 3

Output: [
    1,
    2
]
[
    1,
    4
]
[
    1,
    6
]
```

---

## 2. Brute Force Approach

Generate all pairs.

```text
n × m pairs
```

Sort based on sum.

Take first k.

### Complexity

```text
Time: O(nm log(nm))
Space: O(nm)
```

Too expensive.

---

# 3. Most Efficient Approach

### Observation

Matrix of pair sums:

```text
      2   4   6

1 -> 3   5   7
7 -> 9  11  13
11->13  15  17
```

Each row is sorted.

This becomes similar to merging k sorted lists.

Store:

```java
(sum, i, j)
```

in heap.

Initially:

```text
(0,
0)
(1,
0)
(2,
0)
```

Take smallest pair and push next column.

---

## 4. Java Code

```java
class Solution {
    public List<List<Integer>> kSmallestPairs(
            int[] nums1,
            int[] nums2,
            int k) {

        List<List<Integer>> result = new ArrayList<>();

        PriorityQueue<int[]> pq =
            new PriorityQueue<>(
                (a, b) ->
                (nums1[a[
                0
            ]
        ] + nums2[a[
                1
            ]
        ])
                - (nums1[b[
                0
            ]
        ] + nums2[b[
                1
            ]
        ])
            );

        for (int i = 0; i < Math.min(nums1.length, k); i++) {
            pq.offer(new int[]{i,
                0
            });
        }

        while (!pq.isEmpty() && k-- > 0) {

            int[] curr = pq.poll();

            int i = curr[
                0
            ];
            int j = curr[
                1
            ];

            result.add(
                Arrays.asList(nums1[i
            ], nums2[j
            ])
            );

            if (j + 1 < nums2.length) {
                pq.offer(new int[]{i, j + 1
                });
            }
        }

        return result;
    }
}
```

---

## 5. Algorithm

1. Insert first element of every row.
2. Extract smallest sum pair.
3. Add pair to answer.
4. Push next column from same row.
5. Repeat until k pairs found.

---

## 6. Complexity

```text
Time: O(k log min(n,k))

Space: O(min(n,k))
```

---

## 7. Pattern to Identify Quickly

### Keywords

```text
K Smallest Pairs
Sorted Arrays
Pair Sum
Top K
```

Pattern:

```text
Heap + Sorted Matrix Traversal
```

---

## 8. Interview Explanation

"Instead of generating all pairs, I observe that every row of pair sums is sorted. This converts the problem into merging sorted rows. I use a Min Heap to always get the smallest available pair and then expand only the next candidate from that row."

---

# 378. Kth Smallest Element in a Sorted Matrix

---

## 1. Problem Understanding

Matrix properties:

```text
Rows sorted
Columns sorted
```

Need:

```text
kth smallest element
```

---

## 2. Brute Force Approach

Flatten matrix.

Sort.

Return kth element.

### Complexity

```text
O(n² log n²)
```

---

# 3. Most Efficient Approach (Heap)

### Observation

Each row is sorted.

Treat rows as sorted lists.

Exactly same as Merge K Sorted Lists.

---

## 4. Java Code

```java
class Solution {

    public int kthSmallest(int[][] matrix, int k) {

        int n = matrix.length;

        PriorityQueue<int[]> pq =
            new PriorityQueue<>(
                (a, b) ->
                matrix[a[
                0
            ]
        ][a[
                1
            ]
        ]
                - matrix[b[
                0
            ]
        ][b[
                1
            ]
        ]
            );

        for (int r = 0; r < n; r++) {
            pq.offer(new int[]{r,
                0
            });
        }

        while (--k > 0) {

            int[] curr = pq.poll();

            int row = curr[
                0
            ];
            int col = curr[
                1
            ];

            if (col + 1 < n) {
                pq.offer(new int[]{row, col + 1
                });
            }
        }

        int[] ans = pq.poll();

        return matrix[ans[
                0
            ]
        ][ans[
                1
            ]
        ];
    }
}
```

---

## 5. Algorithm

1. Insert first element of every row.
2. Extract minimum k−1 times.
3. Push next element in same row.
4. Next extracted element is answer.

---

## 6. Complexity

```text
Time: O(k log n)

Space: O(n)
```

---

## 7. Pattern to Identify Quickly

### Keywords

```text
Rows Sorted
Columns Sorted
Kth Smallest
```

Think:

```text
Merge Sorted Rows
Min Heap
```

---

## 8. Interview Explanation

"The sorted rows allow us to treat each row as a sorted list. Using a Min Heap, I continuously extract the smallest element and insert the next element from the same row. After removing k−1 elements, the next minimum is the kth smallest."

---

# 632. Smallest Range Covering Elements from K Lists

---

## 1. Problem Understanding

Given K sorted lists.

Find the smallest range:

```text
[start, end
]
```

such that every list contributes at least one element inside the range.

---

### Example

```text
[
    4,
    10,
    15,
    24,
    26
]
[
    0,
    9,
    12,
    20
]
[
    5,
    18,
    22,
    30
]

Answer: [
    20,
    24
]
```

---

## 2. Brute Force Approach

Try all possible ranges.

Check whether every list contributes.

### Complexity

Extremely large.

```text
O(N² × K)
```

Not feasible.

---

# 3. Most Efficient Approach

### Key Observation

A valid range must contain:

```text
One element from each list
```

Maintain:

```text
Current minimum
Current maximum
```

among selected elements.

Use Min Heap:

Store one element from each list.

At every step:

* Remove current minimum.
* Update range.
* Insert next element from same list.
* Update maximum.

Stop when one list gets exhausted.

---

## 4. Java Code

```java
class Solution {

    public int[] smallestRange(List<List<Integer>> nums) {

        PriorityQueue<int[]> pq =
            new PriorityQueue<>(
                (a, b) -> a[
            0
        ] - b[
            0
        ]
            );

        int max = Integer.MIN_VALUE;

        for (int i = 0; i < nums.size(); i++) {

            int value = nums.get(i).get(0);

            pq.offer(new int[]{value, i,
                0
            });

            max = Math.max(max, value);
        }

        int start = 0;
        int end = Integer.MAX_VALUE;

        while (pq.size() == nums.size()) {

            int[] curr = pq.poll();

            int min = curr[
                0
            ];

            if (max - min < end - start) {
                start = min;
                end = max;
            }

            int row = curr[
                1
            ];
            int col = curr[
                2
            ];

            if (col + 1 < nums.get(row).size()) {

                int next =
                    nums.get(row).get(col + 1);

                pq.offer(
                    new int[]{
                        next,
                        row,
                        col + 1
                }
                );

                max = Math.max(max, next);
            }
        }

        return new int[]{start, end
        };
    }
}
```

---

## 5. Algorithm

1. Insert first element of every list into heap.
2. Track current maximum.
3. Remove minimum.
4. Update best range.
5. Insert next element from same list.
6. Update maximum.
7. Stop when any list exhausts.

---

## 6. Complexity

```text
N = Total Elements

Time: O(N log K)

Space: O(K)
```

---

## 7. Pattern to Identify Quickly

### Keywords

```text
K Sorted Lists
Smallest Range
Cover Every List
```

Think:

```text
Min Heap + Current Maximum
```

---

## 8. Interview Explanation

"To ensure the range contains at least one element from every list, I keep one active element from each list inside a Min Heap. The heap gives the current minimum while I separately track the current maximum. The range between them is a candidate answer. By advancing the list that contributed the minimum element, I systematically explore all possible valid ranges while maintaining coverage of all lists."

---

# Quick Memory Trick

| Problem                              | Core Pattern                          |
| ------------------------------------ | ------------------------------------- |
| 23. Merge K Sorted Lists             | Merge K Sorted Streams using Min Heap |
| 373. K Smallest Pairs                | Heap + Sorted Matrix Traversal        |
| 378. Kth Smallest in Matrix          | Merge Sorted Rows using Heap          |
| 632. Smallest Range Covering K Lists | Heap + Current Maximum Tracking       |

### One-line Recognition Rule

If the problem contains:

```text
Multiple Sorted Lists / Rows
Need Smallest, Kth Smallest, Top K, Range
```

the first approach to consider should be:

```text
Min Heap (Priority Queue)
```

because it efficiently keeps track of the next smallest candidate among multiple sorted sources.


----------------------------------------------------------------------------------------------
Pattern 45: Scheduling / Minimum Cost 
----------------------------------------------------------------------------------------------

# 253. Meeting Rooms II

---

# 1. Problem Understanding

We are given an array of meeting intervals:

```java
[start, end
]
```

Find the minimum number of conference rooms required so that all meetings can be held without overlap.

### Example

```text
Input: [
    [
        0,
        30
    ],
    [
        5,
        10
    ],
    [
        15,
        20
    ]
]

Output: 2
```

Because:

```text
Room 1: [
    0,
    30
]
Room 2: [
    5,
    10
] -> [
    15,
    20
]
```

---

# 2. Brute Force Approach

### Idea

For every meeting:

* Check all existing rooms.
* Find a room whose meeting has ended.
* Otherwise create a new room.

### Complexity

```text
Time: O(N²)
Space: O(N)
```

Too slow for large inputs.

---

# 3. Most Efficient Approach

### Intuition

We only care about:

```text
Which meeting ends earliest?
```

If the earliest-ending meeting finishes before the current meeting starts:

```text
Reuse the room.
```

Otherwise:

```text
Need a new room.
```

Use a Min Heap storing meeting end times.

---

# 4. Java Code

```java
class Solution {
    public int minMeetingRooms(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> a[
            0
        ] - b[
            0
        ]);

        PriorityQueue<Integer> minHeap =
                new PriorityQueue<>();

        for (int[] meeting : intervals) {

            if (!minHeap.isEmpty()
                    && minHeap.peek() <= meeting[
                0
            ]) {

                minHeap.poll();
            }

            minHeap.offer(meeting[
                1
            ]);
        }

        return minHeap.size();
    }
}
```

---

# 5. Algorithm

1. Sort meetings by start time.
2. Create Min Heap of end times.
3. For each meeting:

   * If earliest ending meeting is finished:

     * Remove it.
   * Add current meeting's end time.
4. Heap size = rooms needed.

---

# 6. Complexity Analysis

```text
Time: O(N log N)

Sorting : O(N log N)
Heap Ops: O(N log N)

Space: O(N)
```

---

# 7. Pattern to Identify & Remember Quickly

### Keywords

```text
Intervals
Meeting Rooms
Resource Allocation
Minimum Rooms
```

Pattern:

```text
Min Heap of End Times
```

---

# 8. Interview Explanation

"I sort meetings by start time. The room that becomes available first is always the most useful room to check, so I maintain meeting end times in a Min Heap. If the earliest ending meeting finishes before the current one starts, I reuse that room. Otherwise, I allocate a new room. The heap size at the end represents the minimum number of rooms required."

---

# Key Takeaways

* Heap stores active meetings.
* Smallest end time always matters.
* Classic interval scheduling + heap problem.

---

# 767. Reorganize String

---

# 1. Problem Understanding

Given a string:

```text
s = "aab"
```

Rearrange characters so that:

```text
No two adjacent characters are equal.
```

Return any valid arrangement.

### Example

```text
Input: "aab"

Output: "aba"
```

---

# 2. Brute Force Approach

### Idea

Generate all permutations.

Check adjacency condition.

### Complexity

```text
Time: O(N!)
Space: O(N!)
```

Impossible for large strings.

---

# 3. Most Efficient Approach

### Intuition

The character with the highest frequency is the most dangerous because it can create adjacent duplicates.

Always:

```text
Pick the two most frequent characters.
```

Place them.

Reduce their frequency.

Push them back if still available.

This guarantees maximum separation.

Use a Max Heap.

---

# 4. Java Code

```java
class Solution {

    public String reorganizeString(String s) {

        int[] freq = new int[
            26
        ];

        for (char c : s.toCharArray()) {
            freq[c - 'a'
            ]++;
        }

        PriorityQueue<int[]> maxHeap =
                new PriorityQueue<>(
                        (a, b) -> b[
            1
        ] - a[
            1
        ]);

        for (int i = 0; i < 26; i++) {
            if (freq[i
            ] > 0) {
                maxHeap.offer(
                        new int[]{i, freq[i
                    ]
                });
            }
        }

        StringBuilder result = new StringBuilder();

        while (maxHeap.size() >= 2) {

            int[] first = maxHeap.poll();
            int[] second = maxHeap.poll();

            result.append((char)(first[
                0
            ] + 'a'));
            result.append((char)(second[
                0
            ] + 'a'));

            if (--first[
                1
            ] > 0)
                maxHeap.offer(first);

            if (--second[
                1
            ] > 0)
                maxHeap.offer(second);
        }

        if (!maxHeap.isEmpty()) {

            int[] last = maxHeap.poll();

            if (last[
                1
            ] > 1)
                return "";

            result.append((char)(last[
                0
            ] + 'a'));
        }

        return result.toString();
    }
}
```

---

# 5. Algorithm

1. Count frequencies.
2. Insert characters into Max Heap.
3. Repeatedly:

   * Extract top 2 frequencies.
   * Append both.
   * Decrease counts.
   * Reinsert if remaining.
4. Handle last character.
5. Return result.

---

# 6. Complexity Analysis

```text
Time: O(N log 26)

≈ O(N)

Space: O(26)

≈ O(1)
```

---

# 7. Pattern to Identify & Remember Quickly

### Keywords

```text
Rearrange Characters
No Adjacent Duplicates
Most Frequent Character
```

Pattern:

```text
Greedy + Max Heap
```

---

# 8. Interview Explanation

"The key challenge is preventing adjacent duplicates. To maximize separation, I always choose the two characters with the highest remaining frequencies. After placing them, I reduce their counts and reinsert them if needed. A Max Heap efficiently gives me the most frequent characters at every step."

---

# Key Takeaways

* Whenever you see:

  * Most frequent element
  * Rearrangement
  * Scheduling

Think:

```text
Greedy + Max Heap
```

---

# 857. Minimum Cost to Hire K Workers

---

# 1. Problem Understanding

We are given:

```java
quality[i
]
wage[i
]
```

For each worker:

```text
Minimum wage expectation
Quality contribution
```

Rules:

1. Workers are paid proportional to quality.
2. Every worker must receive at least their minimum wage.

Need:

```text
Minimum total cost to hire exactly K workers.
```

---

# 2. Brute Force Approach

### Idea

Try every group of K workers.

Calculate valid payment ratio.

Choose minimum cost.

### Complexity

```text
O(C(N,K))
```

Exponential.

Not feasible.

---

# 3. Most Efficient Approach

### Core Observation

For every worker:

```text
ratio = wage / quality
```

If a worker is included, the entire group must be paid at least this ratio.

For a chosen ratio:

```text
Total Cost =
(sum of qualities) × ratio
```

Therefore:

To minimize cost:

```text
Fix ratio
Minimize total quality
```

---

### Greedy Strategy

1. Sort workers by ratio.
2. Current worker's ratio becomes group ratio.
3. Maintain K smallest qualities.
4. Use Max Heap to remove large qualities.

---

# 4. Java Code

```java
class Solution {

    public double mincostToHireWorkers(
            int[] quality,
            int[] wage,
            int k) {

        int n = quality.length;

        double[][] workers =
                new double[n
        ][
            2
        ];

        for (int i = 0; i < n; i++) {

            workers[i
            ][
                0
            ] =
                    (double) wage[i
            ] / quality[i
            ];

            workers[i
            ][
                1
            ] =
                    quality[i
            ];
        }

        Arrays.sort(workers,
                (a, b) ->
                        Double.compare(a[
            0
        ], b[
            0
        ]));

        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(
                        (a, b) -> b - a);

        int qualitySum = 0;

        double answer = Double.MAX_VALUE;

        for (double[] worker : workers) {

            int q = (int) worker[
                1
            ];

            maxHeap.offer(q);

            qualitySum += q;

            if (maxHeap.size() > k) {
                qualitySum -= maxHeap.poll();
            }

            if (maxHeap.size() == k) {

                answer = Math.min(
                        answer,
                        qualitySum * worker[
                    0
                ]
                );
            }
        }

        return answer;
    }
}
```

---

# 5. Algorithm

1. Compute wage/quality ratio.
2. Sort workers by ratio.
3. Traverse workers:

   * Add quality into Max Heap.
   * Maintain quality sum.
4. Keep only K smallest qualities.
5. Whenever heap size becomes K:

   * Calculate cost.
6. Return minimum cost.

---

# 6. Complexity Analysis

```text
Time: O(N log N)

Sorting: O(N log N)
Heap: O(N log K)

Space: O(K)
```

---

# 7. Pattern to Identify & Remember Quickly

### Keywords

```text
Top K Selection
Minimum Cost
Ratio
Quality
Wage
```

Pattern:

```text
Sorting + Max Heap
```

More specifically:

```text
Sort by Ratio
Keep K Smallest Qualities
```

---

# 8. Interview Explanation

"The key observation is that any valid group must be paid according to the highest wage-to-quality ratio among its members. After sorting workers by ratio, I treat each worker's ratio as the group's payment ratio. For that fixed ratio, minimizing total cost means minimizing the sum of qualities. I use a Max Heap to keep the K smallest qualities seen so far. Whenever I have exactly K workers, I compute the total cost and update the minimum answer."

---

# Quick Recognition Table

| Problem                             | Core Pattern             |
| ----------------------------------- | ------------------------ |
| 253. Meeting Rooms II               | Min Heap of End Times    |
| 767. Reorganize String              | Greedy + Max Heap        |
| 857. Minimum Cost to Hire K Workers | Sort by Ratio + Max Heap |

### Recognition Rule

If you see:

```text
Intervals + Resource Reuse
```

→ Min Heap

If you see:

```text
Most Frequent Element First
```

→ Max Heap + Greedy

If you see:

```text
Choose K Elements Minimizing Cost
with Ratio/Constraint
```

→ Sort + Heap Maintenance (Top-K Pattern)


# 1642. Furthest Building You Can Reach

---

# 1. Problem Understanding

You are given:

* `heights[]`
* `bricks`
* `ladders`

Moving from building `i` to `i+1`:

```text
If next building is taller:
height[i+1
] - height[i
]
```

must be covered using:

* Bricks OR
* Ladder

Goal:

```text
Reach the furthest building possible.
```

---

### Example

```text
heights = [
    4,
    2,
    7,
    6,
    9,
    14,
    12
]
bricks = 5
ladders = 1

Output = 4
```

---

# 2. Brute Force Approach

### Idea

For every climb:

* Try using bricks.
* Try using ladder.

Explore all possibilities.

### Complexity

```text
Time: O(2^N)
Space: O(N)
```

Not feasible.

---

# 3. Most Efficient Approach

## Key Greedy Observation

Ladders should be used for:

```text
Largest climbs
```

Bricks should be used for:

```text
Smaller climbs
```

Because a ladder can cover any height for free.

---

### Smart Strategy

Whenever we encounter a positive climb:

1. Add climb into Min Heap.
2. Assume ladder is used.
3. If climbs exceed available ladders:

   * Remove smallest climb.
   * Pay it using bricks.

Thus:

```text
Ladders automatically remain assigned
to the largest climbs seen so far.
```

---

# 4. Java Code

```java
class Solution {

    public int furthestBuilding(
            int[] heights,
            int bricks,
            int ladders) {

        PriorityQueue<Integer> minHeap =
                new PriorityQueue<>();

        for (int i = 0; i < heights.length - 1; i++) {

            int climb =
                    heights[i + 1
            ] - heights[i
            ];

            if (climb <= 0)
                continue;

            minHeap.offer(climb);

            if (minHeap.size() > ladders) {
                bricks -= minHeap.poll();
            }

            if (bricks < 0)
                return i;
        }

        return heights.length - 1;
    }
}
```

---

# 5. Algorithm

1. Traverse buildings.
2. Calculate positive climb.
3. Add climb into Min Heap.
4. If heap size exceeds ladders:

   * Use bricks on smallest climb.
5. If bricks become negative:

   * Cannot proceed.
6. Return furthest reachable index.

---

# 6. Complexity Analysis

```text
N = Number of Buildings

Time: O(N log L)

Space: O(L)
```

where:

```text
L = ladders
```

---

# 7. Pattern to Identify & Remember Quickly

### Keywords

```text
Bricks
Ladders
Limited Resources
Largest vs Smallest Usage
```

Pattern:

```text
Greedy + Min Heap
```

### Recognition Trick

Whenever a resource should be reserved for:

```text
Largest K values
```

Think:

```text
Min Heap of size K
```

---

# 8. Interview Explanation

"The optimal strategy is to use ladders on the largest climbs because ladders can cover any height. I initially assign ladders to all climbs by pushing them into a Min Heap. If the number of climbs exceeds available ladders, I remove the smallest climb and pay for it using bricks. This guarantees that ladders are always reserved for the largest climbs encountered so far."

---

# Key Takeaways

```text
Keep Largest K Elements
=> Min Heap
```

Very common interview pattern.

---

# 1792. Maximum Average Pass Ratio

---

# 1. Problem Understanding

Each class contains:

```java
pass[i
]
total[i
]
```

Pass ratio:

```text
pass / total
```

We have:

```text
extraStudents
```

Each extra student:

```text
Passes the exam.
```

Need to maximize:

```text
Average Pass Ratio
```

after assigning all extra students.

---

### Example

```text
classes = [
    [
        1,
        2
    ],
    [
        3,
        5
    ],
    [
        2,
        2
    ]
]
extraStudents = 2
```

---

# 2. Brute Force Approach

### Idea

Try placing each extra student into every class.

Explore all combinations.

### Complexity

Exponential.

Not feasible.

---

# 3. Most Efficient Approach

## Greedy Observation

Not every class gains equally.

Adding one student changes ratio by:

```text
(pass+1)/(total+1)
-
(pass/total)
```

This is called:

```text
Marginal Gain
```

We should always assign the next student to the class giving:

```text
Maximum Gain
```

Use a Max Heap.

---

# 4. Java Code

```java
class Solution {

    private double gain(int pass, int total) {

        return (double)(pass + 1)
                / (total + 1)
                - (double) pass / total;
    }

    public double maxAverageRatio(
            int[][] classes,
            int extraStudents) {

        PriorityQueue<int[]> maxHeap =
                new PriorityQueue<>(
                        (a, b) -> Double.compare(
                                gain(b[
            0
        ], b[
            1
        ]),
                                gain(a[
            0
        ], a[
            1
        ]))
                );

        for (int[] c : classes) {
            maxHeap.offer(c);
        }

        while (extraStudents-- > 0) {

            int[] curr = maxHeap.poll();

            curr[
                0
            ]++;
            curr[
                1
            ]++;

            maxHeap.offer(curr);
        }

        double sum = 0;

        while (!maxHeap.isEmpty()) {

            int[] curr = maxHeap.poll();

            sum += (double) curr[
                0
            ] / curr[
                1
            ];
        }

        return sum / classes.length;
    }
}
```

---

# 5. Algorithm

1. Compute gain for every class.
2. Insert classes into Max Heap.
3. Assign student to class with maximum gain.
4. Recompute gain.
5. Reinsert class.
6. Repeat for all extra students.
7. Calculate average.

---

# 6. Complexity Analysis

```text
N = Number of Classes
E = Extra Students

Time: O((N + E) log N)

Space: O(N)
```

---

# 7. Pattern to Identify & Remember Quickly

### Keywords

```text
Maximize Average
Increment Choice
Best Immediate Benefit
```

Pattern:

```text
Greedy + Max Heap
```

---

### Recognition Rule

If each operation gives:

```text
Different Profit/Gain
```

and gain changes dynamically,

Think:

```text
Priority Queue based on Gain
```

---

# 8. Interview Explanation

"Each extra student should be assigned to the class where it increases the pass ratio the most. Therefore, I calculate the marginal gain for each class and maintain a Max Heap. For every extra student, I choose the class with the highest gain, update its values, recompute the gain, and push it back. This greedy choice is optimal because every decision maximizes the immediate improvement in the final average."

---

# Key Takeaways

```text
Dynamic Profit
Repeated Best Choice
```

→ Max Heap

---

# 1834. Single-Threaded CPU

---

# 1. Problem Understanding

Each task has:

```java
enqueueTime
processingTime
```

CPU Rules:

1. If CPU is idle, choose available task.
2. Choose smallest processing time.
3. If tie:

   * Smaller index.
4. Return execution order.

---

### Example

```text
tasks = [
    [
        1,
        2
    ],
    [
        2,
        4
    ],
    [
        3,
        2
    ],
    [
        4,
        1
    ]
]

Output: [
    0,
    2,
    3,
    1
]
```

---

# 2. Brute Force Approach

### Idea

At every CPU timestamp:

* Scan all available tasks.
* Pick shortest job.

### Complexity

```text
Time: O(N²)
```

Too slow.

---

# 3. Most Efficient Approach

## Observation

Tasks become available over time.

Need:

```text
Shortest Processing Time
```

among available tasks.

This is exactly:

```text
Scheduling Problem
```

Use:

* Sort by enqueue time.
* Min Heap by processing time.

---

# 4. Java Code

```java
class Solution {

    public int[] getOrder(int[][] tasks) {

        int n = tasks.length;

        int[][] arr = new int[n
        ][
            3
        ];

        for (int i = 0; i < n; i++) {

            arr[i
            ][
                0
            ] = tasks[i
            ][
                0
            ];
            arr[i
            ][
                1
            ] = tasks[i
            ][
                1
            ];
            arr[i
            ][
                2
            ] = i;
        }

        Arrays.sort(arr,
                (a, b) ->
                        Integer.compare(a[
            0
        ], b[
            0
        ]));

        PriorityQueue<int[]> pq =
                new PriorityQueue<>(
                        (a, b) -> {
                            if (a[
                1
            ] == b[
                1
            ])
                                return a[
                2
            ] - b[
                2
            ];

                            return a[
                1
            ] - b[
                1
            ];
        });

        long time = 0;

        int i = 0;
        int idx = 0;

        int[] result = new int[n
        ];

        while (i < n || !pq.isEmpty()) {

            if (pq.isEmpty()) {
                time = Math.max(time, arr[i
                ][
                    0
                ]);
            }

            while (i < n && arr[i
            ][
                0
            ] <= time) {
                pq.offer(arr[i
                ]);
                i++;
            }

            int[] task = pq.poll();

            result[idx++
            ] = task[
                2
            ];

            time += task[
                1
            ];
        }

        return result;
    }
}
```

---

# 5. Algorithm

1. Store:

   * enqueueTime
   * processingTime
   * index
2. Sort by enqueueTime.
3. Maintain Min Heap:

   * smaller processingTime first
   * smaller index on tie
4. Add all available tasks.
5. Execute shortest task.
6. Advance CPU time.
7. Repeat.

---

# 6. Complexity Analysis

```text
Time: O(N log N)

Sorting: O(N log N)
Heap Operations: O(N log N)

Space: O(N)
```

---

# 7. Pattern to Identify & Remember Quickly

### Keywords

```text
Task Scheduling
CPU Scheduling
Shortest Job First
Available Tasks
```

Pattern:

```text
Sort + Min Heap
```

---

### Recognition Rule

When tasks:

```text
Arrive Over Time
```

and you need:

```text
Best Available Task
```

Think:

```text
Sort by Arrival Time
+
Heap for Active Tasks
```

---

# 8. Interview Explanation

"I first sort tasks by enqueue time. As time progresses, I add all available tasks into a Min Heap ordered by processing time and then by index. Whenever the CPU is free, I execute the shortest available task. If no task is available, I jump the current time to the next task's arrival time. This efficiently simulates the CPU scheduling process while satisfying all constraints."

---

# Quick Heap Pattern Summary

| Problem                               | Core Pattern                                        |
| ------------------------------------- | --------------------------------------------------- |
| 1642. Furthest Building You Can Reach | Greedy + Min Heap (Keep Largest Climbs for Ladders) |
| 1792. Maximum Average Pass Ratio      | Greedy + Max Heap (Maximum Marginal Gain)           |
| 1834. Single-Threaded CPU             | Sort by Arrival Time + Min Heap                     |

### Fast Recognition Guide

| Clue                             | Pattern         |
| -------------------------------- | --------------- |
| Keep Largest K Elements          | Min Heap        |
| Choose Maximum Gain Repeatedly   | Max Heap        |
| Scheduling with Arriving Tasks   | Sort + Min Heap |
| Resource Allocation Optimization | Heap + Greedy   |
| Dynamic Best Candidate Selection | Priority Queue  |


# 1942. The Number of the Smallest Unoccupied Chair

---

# 1. Problem Understanding

There are `n` friends arriving and leaving at different times.

Rules:

* When a friend arrives, they sit on the **smallest-numbered available chair**.
* When a friend leaves, their chair becomes available.
* Given a `targetFriend`, return the chair number assigned to that friend.

### Example

```text
times = [
    [
        1,
        4
    ],
    [
        2,
        3
    ],
    [
        4,
        6
    ]
]
targetFriend = 1

Friend 0 arrives at 1 -> Chair 0
Friend 1 arrives at 2 -> Chair 1
Friend 1 leaves at 3
Friend 2 arrives at 4 -> Chair 0

Answer = 1
```

---

# 2. Brute Force Approach

### Idea

For every arrival:

* Scan all chairs.
* Find the smallest available chair.
* Assign it.

For every departure:

* Mark chair as free.

### Complexity

```text
Time: O(N²)
Space: O(N)
```

Finding the smallest available chair repeatedly is expensive.

---

# 3. Most Efficient Approach

## Key Observation

We need two things simultaneously:

### 1. Which chair becomes free next?

Use a Min Heap:

```text
(leaveTime, chairNumber)
```

### 2. What is the smallest available chair?

Use another Min Heap:

```text
availableChairs
```

---

### Core Idea

Before processing an arrival:

Release all chairs whose:

```text
leaveTime <= arrivalTime
```

Then:

* Assign smallest available chair.
* If none available:

  * Create a new chair.
* If current friend is targetFriend:

  * Return chair immediately.

---

# 4. Java Code

```java
class Solution {

    public int smallestChair(int[][] times,
                             int targetFriend) {

        int targetArrival =
                times[targetFriend
        ][
            0
        ];

        int n = times.length;

        int[][] friends = new int[n
        ][
            3
        ];

        for (int i = 0; i < n; i++) {

            friends[i
            ][
                0
            ] = times[i
            ][
                0
            ];
            friends[i
            ][
                1
            ] = times[i
            ][
                1
            ];
            friends[i
            ][
                2
            ] = i;
        }

        Arrays.sort(friends,
                (a, b) -> a[
            0
        ] - b[
            0
        ]);

        PriorityQueue<Integer> available =
                new PriorityQueue<>();

        PriorityQueue<int[]> occupied =
                new PriorityQueue<>(
                        (a, b) ->
                                a[
            0
        ] - b[
            0
        ]);

        int nextChair = 0;

        for (int[] friend : friends) {

            int arrival = friend[
                0
            ];
            int leave = friend[
                1
            ];
            int idx = friend[
                2
            ];

            while (!occupied.isEmpty()
                    && occupied.peek()[
                0
            ] <= arrival) {

                available.offer(
                        occupied.poll()[
                    1
                ]
                );
            }

            int chair;

            if (!available.isEmpty()) {
                chair = available.poll();
            } else {
                chair = nextChair++;
            }

            if (idx == targetFriend)
                return chair;

            occupied.offer(
                    new int[]{leave, chair
            }
            );
        }

        return -1;
    }
}
```

---

# 5. Algorithm

1. Sort friends by arrival time.
2. Maintain:

   * Occupied chairs heap `(leaveTime, chairNo)`
   * Available chairs heap `(chairNo)`
3. Before each arrival:

   * Free all expired chairs.
4. Assign smallest available chair.
5. If target friend arrives:

   * Return assigned chair.
6. Otherwise add chair into occupied heap.

---

# 6. Complexity Analysis

```text
Time: O(N log N)

Sorting: O(N log N)
Heap Operations: O(N log N)

Space: O(N)
```

---

# 7. Pattern to Identify & Remember Quickly

### Keywords

```text
Arrival Time
Departure Time
Smallest Available Resource
Seat Allocation
Chair Assignment
```

Pattern:

```text
Two Heaps
```

### Heap Roles

```text
Heap 1:
Next Resource To Become Free

Heap 2:
Smallest Available Resource
```

---

# 8. Interview Explanation

"I process friends in arrival order. One Min Heap tracks occupied chairs ordered by leaving time, allowing me to quickly free chairs before each arrival. Another Min Heap stores available chair numbers, ensuring I always assign the smallest available chair. This efficiently simulates the seating process while maintaining the problem constraints."

---

# Key Takeaways

Whenever you see:

```text
Allocate Smallest Available Resource
Release Resource Later
```

Think:

```text
Available Heap
+
Occupied Heap
```

---

# 2402. Meeting Rooms III

---

# 1. Problem Understanding

We have:

```text
n rooms
meetings[i
] = [start, end
]
```

Rules:

1. Meeting uses the smallest-numbered available room.
2. If no room is available:

   * Delay the meeting.
3. Delayed meeting keeps the same duration.
4. Return the room that hosted the most meetings.
5. If tie:

   * Return smaller room number.

---

### Example

```text
n = 2

meetings =
[
    [
        0,
        10
    ],
    [
        1,
        5
    ],
    [
        2,
        7
    ],
    [
        3,
        4
    ]
]
```

Output:

```text
0
```

---

# 2. Brute Force Approach

### Idea

For every meeting:

* Scan all rooms.
* Find available room.
* Otherwise find earliest free room.

### Complexity

```text
Time: O(M × N)
```

where:

```text
M = meetings
N = rooms
```

Not scalable.

---

# 3. Most Efficient Approach

## Observation

We need:

### Available Rooms

Choose:

```text
Smallest Room Number
```

Use Min Heap:

```text
availableRooms
```

---

### Occupied Rooms

Need:

```text
Room that becomes free earliest
```

Use Min Heap:

```text
(endTime, roomNumber)
```

---

## Core Simulation

For each meeting:

### Step 1

Release all rooms:

```text
endTime <= currentStart
```

---

### Step 2

If available room exists:

Assign smallest room.

---

### Step 3

Otherwise:

Take room that finishes earliest.

Delay meeting.

New end time:

```text
actualEnd =
earliestEnd +
(meetingDuration)
```

---

### Step 4

Increment room usage count.

---

# 4. Java Code

```java
class Solution {

    public int mostBooked(int n,
                          int[][] meetings) {

        Arrays.sort(meetings,
                (a, b) ->
                        Integer.compare(
                                a[
            0
        ],
                                b[
            0
        ]
                        ));

        PriorityQueue<Integer> available =
                new PriorityQueue<>();

        for (int i = 0; i < n; i++) {
            available.offer(i);
        }

        PriorityQueue<long[]> occupied =
                new PriorityQueue<>(
                        (a, b) -> {

                            if (a[
                0
            ] == b[
                0
            ]) {
                                return Long.compare(
                                        a[
                    1
                ],
                                        b[
                    1
                ]
                                );
            }

                            return Long.compare(
                                    a[
                0
            ],
                                    b[
                0
            ]
                            );
        });

        long[] count = new long[n
        ];

        for (int[] meeting : meetings) {

            long start = meeting[
                0
            ];
            long end = meeting[
                1
            ];

            while (!occupied.isEmpty()
                    && occupied.peek()[
                0
            ] <= start) {

                available.offer(
                        (int) occupied.poll()[
                    1
                ]
                );
            }

            if (!available.isEmpty()) {

                int room = available.poll();

                count[room
                ]++;

                occupied.offer(
                        new long[]{
                                end,
                                room
                });
            }
            else {

                long[] earliest =
                        occupied.poll();

                long freeTime =
                        earliest[
                    0
                ];

                int room =
                        (int) earliest[
                    1
                ];

                count[room
                ]++;

                long duration =
                        end - start;

                occupied.offer(
                        new long[]{
                                freeTime + duration,
                                room
                });
            }
        }

        int answer = 0;

        for (int i = 1; i < n; i++) {

            if (count[i
            ] > count[answer
            ]) {
                answer = i;
            }
        }

        return answer;
    }
}
```

---

# 5. Algorithm

1. Sort meetings by start time.
2. Maintain:

   * Available rooms heap.
   * Occupied rooms heap.
3. Release rooms that have finished.
4. If room available:

   * Use smallest room number.
5. Else:

   * Delay meeting using earliest free room.
6. Track room usage.
7. Return room with maximum count.

---

# 6. Complexity Analysis

```text
M = Number of Meetings
N = Number of Rooms

Time: O(M log N)

Space: O(N)
```

---

# 7. Pattern to Identify & Remember Quickly

### Keywords

```text
Meeting Rooms
Room Allocation
Earliest Available Room
Delayed Scheduling
```

Pattern:

```text
Two Heaps Simulation
```

---

### Heap Responsibilities

| Heap                 | Purpose               |
| -------------------- | --------------------- |
| Available Rooms Heap | Smallest room number  |
| Occupied Rooms Heap  | Earliest room release |

---

# 8. Interview Explanation

"I use two Min Heaps. One heap stores currently available rooms ordered by room number, ensuring the smallest-numbered room is always chosen first. The second heap stores occupied rooms ordered by end time, allowing me to quickly determine which room becomes available next. For each meeting, I first release all rooms that have finished. If a room is available, I assign it immediately. Otherwise, I delay the meeting and schedule it in the room that becomes free the earliest while preserving the original meeting duration."

---

# Quick Recognition Table

| Problem                         | Core Pattern                               |
| ------------------------------- | ------------------------------------------ |
| 1942. Smallest Unoccupied Chair | Available Heap + Occupied Heap             |
| 2402. Meeting Rooms III         | Available Rooms Heap + Occupied Rooms Heap |

### Recognition Rule

If the problem contains:

```text
Resource Allocation
Arrival / Departure
Reuse Resources
Smallest Available Resource
```

Think:

```text
Two Heaps
```

One heap manages:

```text
Currently Available Resources
```

Another heap manages:

```text
Resources Becoming Available Later
```

