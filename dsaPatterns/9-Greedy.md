
# how to understand when to use end time in interval type problems, what to cheeck to find the pattern in the problem statement

# Rule of thumb
# Sort by end time → When you need to select the maximum number of intervals or minimize removals (Activity Selection, Non-overlapping Intervals, Balloon Arrows).
# Sort by start time → When you need to merge intervals or detect gaps (Merge Intervals, Insert Interval, Employee Free Time).



These two problems are the foundation of the **Merge Intervals** pattern. Almost every interval problem (Employee Free Time, Meeting Rooms, Calendar problems, etc.) builds upon these concepts.

---

# 1. LeetCode 56 — Merge Intervals

## Problem Understanding

You are given a list of intervals:

```text
[start, end]
```

Merge all **overlapping intervals** and return the resulting list.

### Example

```text
Input:
[[1,3],[2,6],[8,10],[15,18]]

Output:
[[1,6],[8,10],[15,18]]
```

Explanation:

```text
[1,3] and [2,6] overlap

Merged → [1,6]
```

---

# Brute Force Approach

## Idea

For every interval:

* Compare it with every other interval.
* Merge overlapping intervals.
* Repeat until no more merges occur.

### Why it works

Eventually all overlapping intervals become merged.

### Complexity

**Time:** `O(N²)`

**Space:** `O(N)`

Not suitable for large inputs.

---

# Most Efficient Approach (Sorting + Merge)

## Intuition

If intervals are sorted by **start time**, then:

* Overlapping intervals become adjacent.
* Only compare the current interval with the last merged interval.

Instead of comparing every pair, merge while scanning once.

### Steps

1. Sort intervals by start time.
2. Add the first interval to the answer.
3. For every next interval:

   * If it overlaps with the last merged interval:

     * Extend the end.
   * Otherwise:

     * Add it as a new interval.

---

# Java Solution

```java
import java.util.*;

class Solution {

    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> result = new ArrayList<>();

        int[] current = intervals[0];

        result.add(current);

        for (int i = 1; i < intervals.length; i++) {

            if (intervals[i][0] <= current[1]) {

                current[1] = Math.max(current[1], intervals[i][1]);

            } else {

                current = intervals[i];
                result.add(current);
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
```

---

# Algorithm

1. Sort intervals by start time.
2. Initialize the merged list with the first interval.
3. Traverse remaining intervals.
4. If current interval overlaps with the last merged interval:

   * Update the end to the maximum of both ends.
5. Otherwise:

   * Add the current interval to the merged list.
6. Return the merged list.

---

# Pattern to Identify and Remember

### Pattern

✅ Merge Intervals

### Recognition

When the problem asks to:

* Merge overlapping intervals
* Combine ranges
* Simplify intervals
* Find the union of intervals

Think:

> **Sort by start time, then merge while scanning.**

Common interview variations:

* Merge Intervals (LC 56)
* Employee Free Time (LC 759)
* Insert Interval (LC 57)
* My Calendar problems

---

# Complexity Analysis

**Time:** `O(N log N)`

* Sorting: `O(N log N)`
* Merge scan: `O(N)`

**Space:** `O(N)`

(for the output list)

---

# Interview Explanation

> "After sorting by start time, any overlapping intervals become adjacent. I maintain the last merged interval and compare it with the current interval. If they overlap, I extend the end; otherwise, I start a new merged interval. This yields an optimal O(N log N) solution."

---

# 2. LeetCode 57 — Insert Interval

## Problem Understanding

You are given:

* A list of **non-overlapping, sorted intervals**
* A new interval

Insert the new interval into the correct position and merge if necessary.

### Example

```text
Intervals:

[[1,3],[6,9]]

New:

[2,5]

Answer:

[[1,5],[6,9]]
```

---

# Brute Force Approach

## Idea

1. Add the new interval.
2. Sort all intervals again.
3. Apply the Merge Intervals algorithm.

### Why it works

Sorting restores the correct order, and merging resolves overlaps.

### Complexity

**Time:** `O(N log N)`

**Space:** `O(N)`

---

# Most Efficient Approach (Linear Scan)

## Intuition

The intervals are **already sorted and non-overlapping**, so sorting again is unnecessary.

Process the intervals in three phases:

1. **Before overlap**: Add all intervals ending before the new interval starts.
2. **During overlap**: Merge overlapping intervals with the new interval.
3. **After overlap**: Add the remaining intervals.

---

# Java Solution

```java
import java.util.*;

class Solution {

    public int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> result = new ArrayList<>();

        int i = 0;
        int n = intervals.length;

        // Add intervals before the new interval
        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i]);
            i++;
        }

        // Merge overlapping intervals
        while (i < n && intervals[i][0] <= newInterval[1]) {

            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);

            i++;
        }

        result.add(newInterval);

        // Add remaining intervals
        while (i < n) {
            result.add(intervals[i]);
            i++;
        }

        return result.toArray(new int[result.size()][]);
    }
}
```

---

# Algorithm

1. Add all intervals completely before the new interval.
2. Merge all overlapping intervals into the new interval.
3. Add the merged interval.
4. Append the remaining intervals.
5. Return the result.

---

# Pattern to Identify and Remember

### Pattern

✅ Merge Intervals (Optimized)

### Recognition

The input intervals are:

* Already sorted
* Non-overlapping

The question asks to:

* Insert a new interval
* Preserve sorted order
* Merge overlaps

Think:

> **Three phases: Before → Merge → After**

---

# Complexity Analysis

**Time:** `O(N)`

Single pass through the intervals.

**Space:** `O(N)`

For the output list.

---

# Interview Explanation

> "Since the intervals are already sorted and non-overlapping, I don't need to sort again. I process them in three stages: first copy intervals before the new interval, then merge every overlapping interval into the new interval, and finally append the remaining intervals. This achieves an optimal O(N) solution."

---

# Pattern Summary

| Problem                 | Goal                          | Pattern         | Key Idea                                   | Time         |
| ----------------------- | ----------------------------- | --------------- | ------------------------------------------ | ------------ |
| **56. Merge Intervals** | Merge overlapping intervals   | Merge Intervals | Sort by start, merge adjacent overlaps     | `O(N log N)` |
| **57. Insert Interval** | Insert and merge one interval | Merge Intervals | Before → Merge → After (no sorting needed) | `O(N)`       |

## Quick Recognition Guide

* **"Merge all overlapping intervals"** → Sort by start time, then merge.
* **"Insert one interval into an already sorted interval list"** → Use the three-phase linear scan (Before → Merge → After).
* **If the intervals are not sorted** → Sort first.
* **If the intervals are already sorted and non-overlapping** → Avoid sorting and process in a single pass.




# 1. LeetCode 435 — Non-overlapping Intervals

## Problem Understanding

Given intervals,

Remove the **minimum number** of intervals so that the remaining intervals do not overlap.

Example

```
[[1,2],[2,3],[3,4],[1,3]]

Answer = 1
```

Remove:

```
[1,3]
```

---

# Brute Force Approach

Try removing every combination of intervals.

Check if remaining intervals overlap.

Return minimum removals.

### Complexity

Time:

```
O(2^N)
```

Space:

```
O(N)
```

---

# Most Efficient Approach

## Intuition

Instead of thinking:

> Which interval should I remove?

Think:

> Which intervals should I keep?

Keeping the maximum number of non-overlapping intervals automatically minimizes removals.

This is **exactly Activity Selection**.

---

# Java Solution

```java
import java.util.*;

class Solution {

    public int eraseOverlapIntervals(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int count = 1;
        int lastEnd = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {

            if (intervals[i][0] >= lastEnd) {

                count++;
                lastEnd = intervals[i][1];
            }
        }

        return intervals.length - count;
    }
}
```

---

# Algorithm

1. Sort by end time.
2. Keep first interval.
3. Traverse remaining intervals.
4. If current start ≥ previous end:

   * Keep it.
5. Return:

```
Total intervals − kept intervals
```

---

# Pattern to Identify

Greedy

Sort by:

```
Ending time
```

Useful for:

* Remove overlaps
* Schedule meetings
* Maximum compatible intervals

---

# Complexity

Time

```
O(N log N)
```

Space

```
O(1)
```

---

# Interview Explanation

> "Instead of minimizing removals directly, I maximize the number of intervals I can keep. Since selecting intervals with the earliest end time leaves the most room for future intervals, a greedy strategy is optimal. The answer is the total number of intervals minus the number kept."

---

# 2 LeetCode 452 — Minimum Number of Arrows to Burst Balloons

## Problem Understanding

Each balloon is represented by:

```
[start, end]
```

One arrow shot at position **x** bursts every balloon satisfying:

```
start ≤ x ≤ end
```

Find the **minimum number of arrows** required to burst all balloons.

Example

```
[[10,16],[2,8],[1,6],[7,12]]

Answer = 2
```

---

# Brute Force Approach

Try every possible arrow position.

Simulate bursting balloons.

Choose minimum arrows.

### Complexity

Exponential.

---

# Most Efficient Approach

## Intuition

Shoot the arrow at the **earliest ending balloon**.

Then every balloon overlapping that end point is burst.

This maximizes balloons burst by one arrow.

Exactly the same greedy idea as Activity Selection.

---

# Java Solution

```java
import java.util.*;

class Solution {

    public int findMinArrowShots(int[][] points) {

        if (points.length == 0)
            return 0;

        Arrays.sort(points, (a, b) -> Long.compare((long) a[1], (long) b[1]));

        int arrows = 1;
        long arrowPos = points[0][1];

        for (int i = 1; i < points.length; i++) {

            if (points[i][0] > arrowPos) {

                arrows++;
                arrowPos = points[i][1];
            }
        }

        return arrows;
    }
}
```

**Note:** `Long.compare` is used to avoid integer overflow when comparing interval endpoints.

---

# Algorithm

1. Sort balloons by end coordinate.
2. Shoot first arrow at first balloon's end.
3. Traverse balloons.
4. If current balloon starts after arrow position:

   * Shoot new arrow.
   * Update arrow position.
5. Return arrows.

---

# Pattern to Identify

Greedy Interval Scheduling

Recognition:

Whenever you see:

* Intervals
* One point can cover many intervals
* Minimum resources needed

Think:

> **Sort by ending coordinate.**

---

# Complexity

Time

```
O(N log N)
```

Space

```
O(1)
```

---

# Interview Explanation

> "The goal is to maximize the number of balloons burst with each arrow. By sorting balloons by their ending coordinate and placing each arrow at the earliest possible end, we guarantee that the arrow covers as many overlapping balloons as possible. We only fire a new arrow when the next balloon starts after the current arrow's position. This greedy strategy yields the optimal solution in O(N log N)."

---

# Pattern Summary (Remember This)

| Problem                        | Goal                        | Greedy Choice                     | Sort By    |
| ------------------------------ | --------------------------- | --------------------------------- | ---------- |
| Activity Selection             | Maximize selected intervals | Pick earliest finishing activity  | End time ↑ |
| 435. Non-overlapping Intervals | Minimize removals           | Keep maximum compatible intervals | End time ↑ |
| 452. Minimum Number of Arrows  | Minimize arrows             | Shoot at earliest ending balloon  | End time ↑ |

### Quick Recognition Rule

If a problem involves **intervals** and asks you to **maximize non-overlapping selections** or **minimize removals/resources**, first consider the greedy strategy of **sorting by interval end time**. This ordering leaves the most room for future choices and is the hallmark of the interval scheduling pattern.


These three problems belong to the **Greedy Interval Coverage** family. While **646** is almost identical to Activity Selection, **1024** and **1326** are interval covering problems where the objective is to **cover an entire range using the minimum number of intervals**.

---

# 1. LeetCode 646 — Maximum Length of Pair Chain

## Problem Understanding

You are given pairs:

```text
[a, b]
```

A pair `(c, d)` can follow `(a, b)` only if:

```text
b < c
```

Find the **longest possible chain**.

Example:

```text
[[1,2],[2,3],[3,4]]

Answer = 2
```

Chain:

```text
[1,2] → [3,4]
```

---

# Brute Force Approach

### Idea

Try every possible chain using recursion/backtracking.

For every pair:

* Include it.
* Skip it.

Return maximum chain length.

### Complexity

Time:

```text
O(2^N)
```

Space:

```text
O(N)
```

---

# Most Efficient Approach (Greedy)

## Intuition

Exactly the same idea as **Activity Selection**.

Always choose the pair that finishes earliest.

Earlier ending leaves maximum room for future pairs.

### Steps

1. Sort by second element.
2. Pick first pair.
3. Select every pair whose start > previous end.

---

# Java Solution

```java
import java.util.*;

class Solution {

    public int findLongestChain(int[][] pairs) {

        Arrays.sort(pairs, (a, b) -> Integer.compare(a[1], b[1]));

        int count = 1;
        int lastEnd = pairs[0][1];

        for (int i = 1; i < pairs.length; i++) {

            if (pairs[i][0] > lastEnd) {

                count++;
                lastEnd = pairs[i][1];
            }
        }

        return count;
    }
}
```

---

# Algorithm

1. Sort pairs by ending value.
2. Select first pair.
3. Traverse remaining pairs.
4. If current start > previous end:

   * Add pair.
   * Update end.
5. Return count.

---

# Pattern to Identify

✅ Greedy Interval Scheduling

Recognition:

* Maximum compatible intervals
* Longest chain
* Maximum meetings

Sort by:

```text
End time
```

---

# Complexity

Time:

```text
O(N log N)
```

Space:

```text
O(1)
```

---

# Interview Explanation

> "This problem is equivalent to Activity Selection. By always choosing the pair with the earliest ending value, we maximize the opportunities to extend the chain. Sorting by the second element enables an optimal greedy solution."

---

# 2. LeetCode 1024 — Video Stitching

## Problem Understanding

You have video clips:

```text
[start, end]
```

Need to cover:

```text
[0, time]
```

using the **minimum number of clips**.

Return **-1** if impossible.

---

# Brute Force Approach

Try every combination of clips.

Check if they cover the interval.

Return minimum count.

### Complexity

Exponential.

---

# Most Efficient Approach (Greedy)

## Intuition

This is **Jump Game II on intervals**.

At every point:

* Consider every clip starting before or at the current covered end.
* Pick the one extending coverage the farthest.

Never pick a shorter extension because it can only reduce future options.

---

# Java Solution

```java
import java.util.*;

class Solution {

    public int videoStitching(int[][] clips, int time) {

        Arrays.sort(clips, (a, b) -> {
            if (a[0] == b[0])
                return b[1] - a[1];
            return a[0] - b[0];
        });

        int clipsUsed = 0;
        int currentEnd = 0;
        int farthest = 0;
        int i = 0;

        while (currentEnd < time) {

            while (i < clips.length && clips[i][0] <= currentEnd) {

                farthest = Math.max(farthest, clips[i][1]);
                i++;
            }

            if (farthest == currentEnd)
                return -1;

            clipsUsed++;
            currentEnd = farthest;
        }

        return clipsUsed;
    }
}
```

---

# Algorithm

1. Sort clips by starting point.
2. Maintain:

   * current covered end
   * farthest reachable end
3. While current coverage < target:

   * Process all clips starting before current end.
   * Update farthest reach.
4. If no progress → return -1.
5. Extend coverage and increment answer.
6. Continue until target is covered.

---

# Pattern to Identify

✅ Greedy Interval Coverage

Recognition:

Questions asking:

* Cover entire range
* Minimum intervals
* Minimum segments

Think:

> Always extend coverage as far as possible.

---

# Complexity

Time

```text
O(N log N)
```

Space

```text
O(1)
```

---

# Interview Explanation

> "Instead of choosing clips one by one arbitrarily, I process all clips that begin before the current coverage limit and greedily select the one that extends coverage the farthest. This minimizes the number of clips while guaranteeing optimal coverage."

---

# 3. LeetCode 1326 — Minimum Number of Taps to Open to Water (hard)

## Problem Understanding

Garden length:

```text
0 ... n
```

Each tap:

```text
i
```

covers

```text
[i-range[i], i+range[i]]
```

Open minimum taps to water the entire garden.

Return **-1** if impossible.

---

# Brute Force Approach

Try every subset of taps.

Check coverage.

Return minimum taps.

### Complexity

Exponential.

---

# Most Efficient Approach

## Intuition

Convert every tap into an interval.

Example:

```text
Tap = 5
Range = 3

Interval = [2,8]
```

Now the problem becomes exactly **Video Stitching**.

---

# Java Solution

```java
class Solution {

    public int minTaps(int n, int[] ranges) {

        int[] maxReach = new int[n + 1];

        for (int i = 0; i <= n; i++) {

            int left = Math.max(0, i - ranges[i]);
            int right = Math.min(n, i + ranges[i]);

            maxReach[left] = Math.max(maxReach[left], right);
        }

        int taps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i <= n; i++) {

            if (i > farthest)
                return -1;

            farthest = Math.max(farthest, maxReach[i]);

            if (i == currentEnd) {

                if (currentEnd != n) {
                    taps++;
                    currentEnd = farthest;
                }
            }
        }

        return taps;
    }
}
```

---

# Algorithm

1. Convert taps into intervals.
2. For every left endpoint, record the farthest reachable right endpoint.
3. Traverse from `0` to `n`:

   * Update the farthest reachable position.
   * When reaching the end of the current coverage, open another tap and extend coverage.
4. If at any point you cannot advance further, return `-1`.
5. Return the number of taps opened.

---

# Pattern to Identify

✅ Greedy Interval Coverage (Jump Game II)

Recognition:

* Cover an entire range
* Minimum intervals/taps/clips
* Each interval extends coverage

Think:

> Keep extending the current coverage as far as possible before committing to the next interval.

---

# Complexity

Time

```text
O(N)
```

Space

```text
O(N)
```

---

# Interview Explanation

> "I first transform each tap into the interval it waters. Instead of explicitly sorting intervals, I precompute the farthest reachable endpoint for every possible left boundary. Then I use the same greedy strategy as Jump Game II: track the farthest position reachable within the current coverage, and only 'commit' to opening another tap when the current coverage ends. This yields an optimal O(N) solution."

---

# Pattern Summary

| Problem                               | Goal                               | Greedy Choice                      | Sort/Processing                        |
| ------------------------------------- | ---------------------------------- | ---------------------------------- | -------------------------------------- |
| **646. Maximum Length of Pair Chain** | Maximum chain length               | Keep earliest finishing pair       | Sort by end time                       |
| **1024. Video Stitching**             | Minimum clips to cover `[0, time]` | Extend coverage as far as possible | Sort by start time                     |
| **1326. Minimum Number of Taps**      | Minimum taps to cover `[0, n]`     | Extend coverage as far as possible | Convert to intervals, then greedy scan |

## Quick Recognition Guide

* **"Maximum non-overlapping intervals?"** → **Sort by end time** (Activity Selection pattern).
* **"Minimum intervals to cover a continuous range?"** → **Greedy interval coverage** (Video Stitching / Jump Game II pattern).
* **"Convert objects into intervals, then cover a range?"** → Model them as intervals first, then apply the interval coverage greedy algorithm.


These five problems are all based on **Interval Events (Sweep Line)** and **Priority Queue (Min Heap)**. The key is to recognize whether you're:

* **Checking overlaps** (252),
* **Counting maximum overlaps** (Minimum Platforms),
* **Finding gaps between overlaps** (759),
* **Tracking cumulative load** (1094),
* **Assigning the smallest available resource** (1942).

---

# 1. Minimum Platforms (GFG)

## Problem Understanding

Given arrival and departure times of trains, determine the **minimum number of platforms** needed so that no train has to wait.

Example:

```text
Arrival   = [900, 940, 950, 1100, 1500, 1800]
Departure = [910,1200,1120,1130,1900,2000]

Answer = 3
```

---

## Brute Force Approach

For every train:

* Compare it with every other train.
* Count how many overlap.

Maximum overlap = required platforms.

### Complexity

* **Time:** `O(N²)`
* **Space:** `O(1)`

---

## Most Efficient Approach (Two Pointers / Sweep Line)

### Intuition

Separate arrivals and departures.

Sort both arrays independently.

* If next event is an arrival → one more platform is occupied.
* If next event is a departure → one platform becomes free.

Maximum occupied platforms is the answer.

---

## Java Solution

```java
import java.util.*;

class Solution {

    static int findPlatform(int arr[], int dep[]) {

        Arrays.sort(arr);
        Arrays.sort(dep);

        int i = 0, j = 0;
        int platforms = 0;
        int maxPlatforms = 0;

        while (i < arr.length && j < dep.length) {

            if (arr[i] <= dep[j]) {

                platforms++;
                maxPlatforms = Math.max(maxPlatforms, platforms);
                i++;

            } else {

                platforms--;
                j++;
            }
        }

        return maxPlatforms;
    }
}
```

---

## Algorithm

1. Sort arrival times.
2. Sort departure times.
3. Compare next arrival and departure.
4. Arrival first → increment platforms.
5. Departure first → decrement platforms.
6. Track the maximum.

---

## Pattern to Identify

✅ Sweep Line + Two Pointers

Recognition:

* Maximum simultaneous events
* Platforms
* Rooms
* Concurrent intervals

---

## Complexity Analysis

* **Time:** `O(N log N)`
* **Space:** `O(1)`

---

## Interview Explanation

> "I sort arrivals and departures separately and simulate events in chronological order. The number of active trains at any time equals the number of platforms required."

---

# 2. LeetCode 252 — Meeting Rooms

## Problem Understanding

Given meeting intervals, determine whether a person can attend all meetings.

Return:

* `true` → no overlap
* `false` → overlap exists

---

## Brute Force Approach

Compare every pair of meetings.

If any overlap exists, return false.

### Complexity

* **Time:** `O(N²)`
* **Space:** `O(1)`

---

## Most Efficient Approach

### Intuition

Sort meetings by start time.

After sorting, only adjacent meetings can overlap.

---

## Java Solution

```java
import java.util.*;

class Solution {

    public boolean canAttendMeetings(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 1; i < intervals.length; i++) {

            if (intervals[i][0] < intervals[i - 1][1])
                return false;
        }

        return true;
    }
}
```

---

## Algorithm

1. Sort by start time.
2. Compare adjacent intervals.
3. If current start < previous end → overlap.
4. Otherwise continue.

---

## Pattern

✅ Interval Sorting

Recognition:

* Can attend all meetings?
* Detect overlap

---

## Complexity

* **Time:** `O(N log N)`
* **Space:** `O(1)`

---

## Interview Explanation

> "Sorting ensures any overlap appears between adjacent meetings, so one linear scan is sufficient."

---

# 3. LeetCode 759 — Employee Free Time

## Problem Understanding

Each employee has a list of **non-overlapping** working intervals.

Find all intervals during which **every employee is free**.

Example:

```text
Employee 1 : [1,2] [5,6]
Employee 2 : [1,3]
Employee 3 : [4,10]

Answer:
[3,4]
```

---

## Brute Force Approach

Merge all schedules manually and search for gaps.

### Complexity

* **Time:** `O(N²)`

---

## Most Efficient Approach

### Intuition

Flatten all intervals into one list.

Sort by start time.

Merge overlapping intervals.

Whenever a gap appears between merged intervals, that gap is common free time.

---

## Java Solution

```java
import java.util.*;

class Interval {
    public int start, end;

    public Interval() {}

    public Interval(int s, int e) {
        start = s;
        end = e;
    }
}

class Solution {

    public List<Interval> employeeFreeTime(List<List<Interval>> schedule) {

        List<Interval> intervals = new ArrayList<>();

        for (List<Interval> employee : schedule)
            intervals.addAll(employee);

        intervals.sort((a, b) -> Integer.compare(a.start, b.start));

        List<Interval> result = new ArrayList<>();

        Interval current = intervals.get(0);

        for (int i = 1; i < intervals.size(); i++) {

            if (intervals.get(i).start <= current.end) {

                current.end = Math.max(current.end, intervals.get(i).end);

            } else {

                result.add(new Interval(current.end, intervals.get(i).start));
                current = intervals.get(i);
            }
        }

        return result;
    }
}
```

---

## Algorithm

1. Flatten all employee schedules.
2. Sort intervals.
3. Merge overlapping intervals.
4. Gap between merged intervals = free time.

---

## Pattern

✅ Merge Intervals

Recognition:

* Find common free time
* Union of intervals
* Gap detection

---

## Complexity

* **Time:** `O(N log N)`
* **Space:** `O(N)`

---

## Interview Explanation

> "Since each employee's schedule is already sorted and non-overlapping, I combine all intervals, merge them, and report the gaps between merged intervals."

---

# 4. LeetCode 1094 — Car Pooling

## Problem Understanding

Each trip:

```text
[numPassengers, from, to]
```

Determine if the vehicle capacity is ever exceeded.

---

## Brute Force Approach

Simulate every location for every trip.

### Complexity

* **Time:** `O(N × MaxLocation)`

---

## Most Efficient Approach (Difference Array)

### Intuition

Treat each pickup/drop as an event.

* Pickup → add passengers.
* Drop-off → remove passengers.

Compute prefix sums.

If passengers ever exceed capacity → return false.

---

## Java Solution

```java
class Solution {

    public boolean carPooling(int[][] trips, int capacity) {

        int[] diff = new int[1001];

        for (int[] trip : trips) {

            diff[trip[1]] += trip[0];
            diff[trip[2]] -= trip[0];
        }

        int passengers = 0;

        for (int x : diff) {

            passengers += x;

            if (passengers > capacity)
                return false;
        }

        return true;
    }
}
```

---

## Algorithm

1. Create difference array.
2. Pickup → add passengers.
3. Drop-off → subtract passengers.
4. Compute prefix sum.
5. If capacity exceeded → false.

---

## Pattern

✅ Sweep Line / Difference Array

Recognition:

* Range updates
* Pickups and drop-offs
* Capacity tracking

---

## Complexity

* **Time:** `O(N + M)` (`M` = maximum location, 1000 in this problem)
* **Space:** `O(M)`

---

## Interview Explanation

> "Instead of simulating each trip independently, I record passenger changes at pickup and drop-off locations. A prefix sum gives the passenger count at every point, allowing me to detect capacity violations efficiently."

---

# 5. LeetCode 1942 — The Number of the Smallest Unoccupied Chair

## Problem Understanding

Friends arrive and leave.

Each arriving friend sits in the **smallest numbered available chair**.

Find the chair assigned to the target friend.

---

## Brute Force Approach

Maintain all chairs in an array and search for the smallest free chair.

### Complexity

* **Time:** `O(N²)`

---

## Most Efficient Approach

### Intuition

Use two priority queues:

* **Available Chairs Heap** → smallest available chair number.
* **Occupied Chairs Heap** → `(leaveTime, chairNumber)`.

Before processing each arrival:

* Free every chair whose occupant has already left.
* Assign the smallest available chair.

---

## Java Solution

```java
import java.util.*;

class Solution {

    public int smallestChair(int[][] times, int targetFriend) {

        int targetArrival = times[targetFriend][0];

        int n = times.length;
        int[][] friends = new int[n][3];

        for (int i = 0; i < n; i++) {
            friends[i][0] = times[i][0];
            friends[i][1] = times[i][1];
            friends[i][2] = i;
        }

        Arrays.sort(friends, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> available = new PriorityQueue<>();
        for (int i = 0; i < n; i++)
            available.offer(i);

        PriorityQueue<int[]> occupied = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        for (int[] friend : friends) {

            int arrive = friend[0];
            int leave = friend[1];
            int index = friend[2];

            while (!occupied.isEmpty() && occupied.peek()[0] <= arrive)
                available.offer(occupied.poll()[1]);

            int chair = available.poll();

            if (index == targetFriend)
                return chair;

            occupied.offer(new int[]{leave, chair});
        }

        return -1;
    }
}
```

---

## Algorithm

1. Sort friends by arrival time.
2. Maintain:

   * available chairs (min-heap)
   * occupied chairs (min-heap by leaving time)
3. Release chairs for departed friends.
4. Assign the smallest available chair.
5. Return the chair assigned to the target friend.

---

## Pattern

✅ Simulation + Two Heaps

Recognition:

* Smallest available resource
* Resource reuse
* Arrival and departure events

---

## Complexity

* **Time:** `O(N log N)`
* **Space:** `O(N)`

---

## Interview Explanation

> "I use one min-heap to track the smallest available chair and another to track occupied chairs ordered by departure time. Before each arrival, I release every chair whose occupant has already left, ensuring the arriving friend always receives the smallest available chair."

---

# Pattern Summary

| Problem                             | Goal                              | Pattern                       | Data Structure   |
| ----------------------------------- | --------------------------------- | ----------------------------- | ---------------- |
| **Minimum Platforms**               | Maximum concurrent trains         | Sweep Line                    | Two Pointers     |
| **252. Meeting Rooms**              | Check for overlap                 | Interval Sorting              | Sort             |
| **759. Employee Free Time**         | Find common gaps                  | Merge Intervals               | Sort + Merge     |
| **1094. Car Pooling**               | Capacity validation               | Sweep Line / Difference Array | Difference Array |
| **1942. Smallest Unoccupied Chair** | Assign smallest reusable resource | Simulation                    | Two Min-Heaps    |

## Quick Recognition Guide

* **Need to detect interval overlap?** → Sort intervals by start time.
* **Need maximum concurrent intervals?** → Sweep line with sorted starts/ends.
* **Need free gaps between intervals?** → Merge intervals, then inspect gaps.
* **Need to process pickups/drop-offs or range events?** → Difference array or event sweep.
* **Need to repeatedly assign the smallest available resource?** → Two priority queues (available resources + occupied resources).


----------------------------------------------------------------------------------------------
**Pattern 54: Jump Game Reachability/Minimization**
----------------------------------------------------------------------------------------------

# Pattern 54: Jump Game (Reachability / Minimization)

This pattern appears whenever you have an array where each element represents **the maximum distance you can move forward**.

There are two common variants:

1. **Can I reach the end?** → Greedy Reachability (LC 55)
2. **Minimum jumps to reach the end?** → Greedy Level Traversal (LC 45)

> **Recognition Rule**
>
> If every index tells you **how far you can jump**, think:
>
> **Maintain the farthest reachable position greedily.**
>
> Never decide the exact jump immediately—always maximize your future reach.

---

# 1. LeetCode 55 — Jump Game

## Problem Understanding

You are given an array:

```text
nums[i]
```

Each element represents the **maximum jump length** from index `i`.

Determine whether you can reach the last index.

Example

```text
nums = [2,3,1,1,4]

Answer = true
```

Example

```text
nums = [3,2,1,0,4]

Answer = false
```

---

# Brute Force Approach

## Idea

From every index:

* Try every possible jump.
* Use DFS/Backtracking.

### Why it works

Explores every possible path.

### Complexity

Time:

```text
O(2^N)
```

Space:

```text
O(N)
```

Too slow.

---

# Better Approach (DP)

Store whether each index can reach the end.

### Complexity

Time:

```text
O(N²)
```

Space:

```text
O(N)
```

Still not optimal.

---

# Most Efficient Approach (Greedy)

## Intuition

Instead of deciding which jump to take,

keep track of the **farthest position** you can currently reach.

For every index:

* If index is beyond farthest reachable
  → impossible.

Otherwise

Update

```text
farthest = max(farthest, i + nums[i])
```

If the farthest position reaches the last index,

answer is true.

---

# Java Solution

```java
class Solution {

    public boolean canJump(int[] nums) {

        int farthest = 0;

        for (int i = 0; i < nums.length; i++) {

            if (i > farthest)
                return false;

            farthest = Math.max(farthest, i + nums[i]);

            if (farthest >= nums.length - 1)
                return true;
        }

        return true;
    }
}
```

---

# Algorithm

1. Initialize `farthest = 0`.
2. Traverse the array.
3. If current index > farthest:

   * return false.
4. Update farthest reachable index.
5. If farthest reaches last index:

   * return true.
6. Finish traversal.

---

# Pattern to Identify and Remember

### Pattern

✅ Greedy Reachability

Recognition:

* Maximum jump length
* Reach last index
* Can reach destination?

Key observation:

> Track the farthest reachable position.

---

# Complexity Analysis

Time:

```text
O(N)
```

Space:

```text
O(1)
```

---

# Interview Explanation

> "Rather than exploring every jump, I maintain the farthest index reachable so far. If I ever encounter an index beyond that range, the destination is unreachable. Otherwise, I greedily extend the reachable range. This yields an optimal O(N) solution."

---

# 2. LeetCode 45 — Jump Game II

## Problem Understanding

Given the same jump array,

find the **minimum number of jumps** needed to reach the last index.

Example

```text
nums = [2,3,1,1,4]

Answer = 2
```

Explanation

```text
0 → 1 → 4
```

---

# Brute Force Approach

## Idea

Try every possible jump recursively.

Take minimum.

### Complexity

Time

```text
O(2^N)
```

---

# Most Efficient Approach (Greedy)

## Intuition

Think of the array as **levels in BFS**.

Current jump allows movement inside one range.

Example

```text
nums

0 1 2 3 4
2 3 1 1 4
```

From index 0

reachable

```text
[1,2]
```

Among these,

find the farthest next reach.

Only after finishing the current range

do we increase jump count.

Variables:

```text
currentEnd
```

Current jump boundary.

```text
farthest
```

Best next boundary.

Whenever

```text
i == currentEnd
```

Take another jump.

---

# Java Solution

```java
class Solution {

    public int jump(int[] nums) {

        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < nums.length - 1; i++) {

            farthest = Math.max(farthest, i + nums[i]);

            if (i == currentEnd) {

                jumps++;
                currentEnd = farthest;
            }
        }

        return jumps;
    }
}
```

---

# Algorithm

1. Initialize:

   * jumps = 0
   * currentEnd = 0
   * farthest = 0
2. Traverse until second-last index.
3. Update farthest reachable position.
4. When current index reaches currentEnd:

   * Increment jumps.
   * Extend currentEnd to farthest.
5. Return jumps.

---

# Pattern to Identify and Remember

### Pattern

✅ Greedy + BFS Level Traversal

Recognition:

* Minimum jumps
* Fewest moves
* Jump lengths
* Reach destination

Key observation:

> Every jump explores one "level" of reachable indices. Expand the entire current range before committing to the next jump.

---

# Complexity Analysis

Time

```text
O(N)
```

Space

```text
O(1)
```

---

# Interview Explanation

> "I treat each jump as a BFS level. The variable `currentEnd` marks the furthest index reachable using the current number of jumps, while `farthest` records the best reach from indices within that level. Once I finish scanning the current level, I must take another jump, extending the boundary to `farthest`. This greedy strategy guarantees the minimum number of jumps."

---

# Difference Between Jump Game I & II

| Feature      | Jump Game (55)        | Jump Game II (45)                 |
| ------------ | --------------------- | --------------------------------- |
| Question     | Can we reach the end? | Minimum jumps to reach the end    |
| Goal         | Reachability          | Minimization                      |
| Greedy State | `farthest`            | `farthest` + `currentEnd`         |
| Return       | `true` / `false`      | Minimum jumps                     |
| Pattern      | Greedy Reachability   | Greedy Level Traversal (BFS-like) |
| Time         | `O(N)`                | `O(N)`                            |
| Space        | `O(1)`                | `O(1)`                            |

---

# Pattern Summary (Remember This)

| Problem              | Goal           | Greedy Idea                                     | Key Variables                     |
| -------------------- | -------------- | ----------------------------------------------- | --------------------------------- |
| **55. Jump Game**    | Can reach end? | Keep extending the farthest reachable index     | `farthest`                        |
| **45. Jump Game II** | Minimum jumps  | Expand one reachable range at a time, then jump | `farthest`, `currentEnd`, `jumps` |

## Quick Recognition Guide

If you see:

* An array where each value represents **maximum forward movement**
* A question about **reaching the last index** or **minimizing jumps**

Ask yourself:

* **"Can I reach it?"** → Track the **farthest reachable index**.
* **"What's the fewest jumps?"** → Think of reachable indices as **BFS levels**, and only increment the jump count after processing the entire current range.

----------------------------------------------------------------------------------------------
**Pattern 55: Buy/Sell Stock**
----------------------------------------------------------------------------------------------

# Pattern 55: Buy/Sell Stock

This pattern is about **maximizing profit** by deciding **when to buy and when to sell** under different constraints (single transaction, unlimited transactions, cooldown, transaction fee, at most K transactions, etc.).

---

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

## Key Difference Between 121 and 122

| Feature              | 121                            | 122                                 |
| -------------------- | ------------------------------ | ----------------------------------- |
| Transactions Allowed | Only 1                         | Unlimited                           |
| Core Idea            | Track the minimum price so far | Sum every positive price difference |
| Pattern              | Running Minimum                | Greedy                              |
| Time Complexity      | O(n)                           | O(n)                                |
| Space Complexity     | O(1)                           | O(1)                                |

----------------------------------------------------------------------------------------------
**Pattern 56: Gas Station Circuit**
----------------------------------------------------------------------------------------------
## Pattern 56: Gas Station Circuit

This pattern is about determining whether a complete traversal is possible when resources are gained and spent along the way. The key insight is that if the total resources are sufficient, there is exactly one valid starting region that can be found greedily.

---

# 134. Gas Station (LeetCode 134)

**Difficulty:** ★★★

---

# 1. Problem Understanding

You are given two integer arrays:

* `gas[i]` = amount of gas available at station `i`
* `cost[i]` = gas required to travel from station `i` to `(i + 1) % n`

Return the starting gas station index from which you can complete one full circular tour.

If no such station exists, return `-1`.

### Example

```
gas  = [1,2,3,4,5]
cost = [3,4,5,1,2]

Output:
3
```

Starting from index 3:

```
4→5→1→2→3→4
```

The journey completes successfully.

---

# 2. Brute Force Approach

## Idea

Try every station as the starting point.

For each station:

* Start with 0 gas.
* Travel around the circle.
* If gas ever becomes negative, this starting point fails.
* Otherwise return that index.

### Why it works

It explicitly simulates every possible journey.

### Complexity

Time: **O(n²)**

Space: **O(1)**

---

# 3. Most Efficient Approach (Greedy)

## Intuition

At every station compute

```
gain = gas[i] - cost[i]
```

Suppose while starting from station `start`, your gas becomes negative at station `i`.

Then:

**None of the stations between `start` and `i` can be a valid starting point.**

Why?

Because they would begin with even less accumulated gas.

So we immediately move

```
start = i + 1
```

instead of checking every intermediate station.

---

## Another Important Observation

If

```
total gas < total cost
```

then completing the circuit is impossible.

So first check

```
sum(gas) >= sum(cost)
```

---

## Algorithm

Maintain

```
totalGain
currentGain
start
```

For every station:

```
gain = gas[i]-cost[i]

totalGain += gain
currentGain += gain

if currentGain < 0
    start=i+1
    currentGain=0
```

Finally

```
if totalGain<0
    return -1
else
    return start
```

---

# 4. Java Solution

```java
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGain = 0;
        int currentGain = 0;
        int start = 0;

        for (int i = 0; i < gas.length; i++) {
            int gain = gas[i] - cost[i];

            totalGain += gain;
            currentGain += gain;

            if (currentGain < 0) {
                start = i + 1;
                currentGain = 0;
            }
        }

        return totalGain >= 0 ? start : -1;
    }
}
```

---

# 5. Algorithm

1. Initialize `totalGain`, `currentGain`, and `start`.
2. Traverse every gas station.
3. Compute `gain = gas[i] - cost[i]`.
4. Update total and current gain.
5. If current gain becomes negative:

   * Set `start = i + 1`
   * Reset current gain to 0.
6. After traversal:

   * If total gain is negative, return -1.
   * Otherwise return `start`.

---

# 6. Pattern to Identify and Remember

## Pattern

**Greedy + Prefix Sum**

### Recognition Clues

Look for problems where:

* You traverse a circular array.
* Resources are gained and consumed.
* Need to find a valid starting position.
* Failure at one point eliminates multiple candidates.
* The total sum determines feasibility.

---

# 7. Complexity Analysis

* **Time Complexity:** O(n)
* **Space Complexity:** O(1)

---

# 8. Interview Explanation

> "The brute-force approach tests every station, leading to O(n²) time. A greedy observation simplifies the problem: if starting from station `start` causes failure at station `i`, then none of the stations between `start` and `i` can be valid starting points because they would have even less fuel accumulated. Therefore, we jump directly to `i + 1`. Before that, we ensure the total gas is at least the total cost; otherwise, completing the circuit is impossible. This results in a single-pass O(n) solution."

---

# 2202. Maximize the Topmost Element After K Moves

**Difficulty:** ★★★

---

# 1. Problem Understanding

You have a stack represented by an array where `nums[0]` is the top.

In one move you may:

* Remove the top element.
* Put back any previously removed element.

Exactly `k` moves must be performed.

Return the **maximum possible top element** after exactly `k` moves, or `-1` if the stack becomes empty.

---

# 2. Brute Force Approach

## Idea

Explore every possible sequence of remove/add operations using recursion or BFS.

### Why it works

It checks every valid sequence of moves.

### Why it is bad

The number of possibilities grows exponentially with `k`.

### Complexity

* **Time:** Exponential
* **Space:** Exponential

---

# 3. Most Efficient Approach

## Intuition

To maximize the top after exactly `k` moves:

* You may remove up to `k - 1` elements and place the largest removed element back as the final top.
* Or, if `k < n`, remove exactly `k` elements so the new top becomes `nums[k]`.

Take the maximum of these possibilities.

### Edge Cases

* `k == 0`: answer is `nums[0]`.
* `n == 1`:

  * odd `k` → `-1`
  * even `k` → `nums[0]`
* `k == 1`: answer is `nums[1]` if it exists.

---

# 4. Java Solution

```java
class Solution {
    public int maximumTop(int[] nums, int k) {
        int n = nums.length;

        if (k == 0) return nums[0];

        if (n == 1) {
            return (k % 2 == 0) ? nums[0] : -1;
        }

        int max = -1;

        for (int i = 0; i < Math.min(n, k - 1); i++) {
            max = Math.max(max, nums[i]);
        }

        if (k < n) {
            max = Math.max(max, nums[k]);
        }

        return max;
    }
}
```

---

# 5. Algorithm

1. Handle edge cases (`k == 0`, single-element array).
2. Compute the maximum among the first `k - 1` elements.
3. If `k < n`, compare it with `nums[k]`.
4. Return the larger value.

---

# 6. Pattern to Identify and Remember

## Pattern

**Greedy + Case Analysis**

### Recognition Clues

Look for problems involving:

* Fixed number of operations.
* Maximizing or minimizing a value after operations.
* Small set of valid end states.
* Careful handling of edge cases.

---

# 7. Complexity Analysis

* **Time Complexity:** O(min(n, k))
* **Space Complexity:** O(1)

---

# 8. Interview Explanation

> "Instead of simulating all possible move sequences, we analyze which elements can legally become the top after exactly `k` moves. The answer is either the largest among the first `k - 1` removed elements that can be placed back, or the element naturally exposed after removing `k` elements. Checking these candidates directly gives an O(min(n, k)) solution with constant extra space."

---

## Pattern 57: Task Scheduling

# 621. Task Scheduler (LeetCode 621)

**Difficulty:** ★★★

**Pattern:** Greedy + Frequency Counting

---

# 1. Problem Understanding

You are given:

* A list of CPU tasks represented by uppercase letters.
* A cooldown period `n`.

Rules:

* Each task takes **1 unit of time**.
* Two identical tasks must be separated by at least `n` time units.
* During the cooldown, the CPU may execute other tasks or remain idle.

Return the **minimum number of time intervals** required to finish all tasks.

### Example 1

```text
tasks = [A,A,A,B,B,B]
n = 2

Output = 8
```

One valid schedule:

```text
A B idle A B idle A B
```

or

```text
A B C A B D A B
```

(if other tasks exist, idle slots can be filled).

---

# 2. Brute Force Approach

## Idea

Simulate the scheduling process one unit of time at a time.

At each interval:

* Find a task that is not in its cooldown.
* Execute it.
* If none is available, insert an idle interval.

Maintain:

* Remaining frequency of each task.
* Cooldown status for each task.

### Why it works

It accurately models the scheduling constraints and eventually completes all tasks.

### Why it is inefficient

Repeatedly searching for available tasks at every interval results in unnecessary work.

### Complexity

* **Time Complexity:** O(T × 26), where `T` is the total schedule length.
* **Space Complexity:** O(26)

---

# 3. Most Efficient Approach (Greedy + Mathematical Formula)

## Intuition

The task with the **highest frequency** determines the minimum schedule length because its occurrences must be spaced apart by the cooldown.

Suppose:

```text
A A A
```

with `n = 2`.

The minimum framework is:

```text
A _ _ A _ _ A
```

There are:

* `maxFreq - 1` gaps.
* Each gap has size `n`.

Other tasks can fill these gaps.

---

## Key Observation

Let

* `maxFreq` = maximum frequency of any task.
* `countMax` = number of tasks having this maximum frequency.

The minimum intervals required are:

```text
(maxFreq - 1) × (n + 1) + countMax
```

However, if enough other tasks fill all idle slots, the answer is simply:

```text
tasks.length
```

Therefore,

```text
answer = max(tasks.length,
             (maxFreq - 1) × (n + 1) + countMax)
```

---

## Example

```text
tasks =

A A A
B B B

n = 2
```

Frequency:

```text
A = 3
B = 3
```

```
maxFreq = 3
countMax = 2
```

Formula:

```text
(3−1)(2+1)+2

=2×3+2

=8
```

Schedule:

```text
A B idle
A B idle
A B
```

Total = **8**

---

# 4. Java Solution

```java
class Solution {
    public int leastInterval(char[] tasks, int n) {

        int[] freq = new int[26];

        for (char task : tasks) {
            freq[task - 'A']++;
        }

        int maxFreq = 0;

        for (int f : freq) {
            maxFreq = Math.max(maxFreq, f);
        }

        int countMax = 0;

        for (int f : freq) {
            if (f == maxFreq) {
                countMax++;
            }
        }

        int intervals = (maxFreq - 1) * (n + 1) + countMax;

        return Math.max(tasks.length, intervals);
    }
}
```

---

# 5. Algorithm

1. Count the frequency of each task.

2. Find the maximum task frequency (`maxFreq`).

3. Count how many tasks have this maximum frequency (`countMax`).

4. Compute:

   ```text
   intervals = (maxFreq - 1) × (n + 1) + countMax
   ```

5. Return:

   ```text
   max(tasks.length, intervals)
   ```

---

# 6. Pattern to Identify and Remember

## Pattern

**Greedy + Frequency Counting (Scheduling)**

### How to Recognize It

This pattern is common when:

* Tasks have cooldown or spacing constraints.
* The objective is to minimize total execution time.
* The most frequent element dictates the schedule.
* Only task frequencies matter; the exact order is flexible.
* A mathematical arrangement avoids explicit simulation.

### Similar Problems

* 767. Reorganize String
* 358. Rearrange String k Distance Apart
* 1405. Longest Happy String
* 1054. Distant Barcodes

These problems all revolve around arranging frequent elements while respecting distance constraints.

---

# 7. Complexity Analysis

* **Time Complexity:** **O(n)**

  * Counting task frequencies takes O(n), and scanning the fixed-size frequency array (26 letters) is O(1).

* **Space Complexity:** **O(1)**

  * Uses a fixed array of size 26 regardless of input size.

---

# 8. Interview Explanation

> "A brute-force simulation would repeatedly choose an available task while respecting cooldowns, which is more work than necessary. The key observation is that the task with the highest frequency determines the minimum possible schedule because its occurrences must be spaced apart. I count the frequency of each task, identify the maximum frequency and how many tasks share it, then use the formula `(maxFreq - 1) × (n + 1) + countMax` to compute the minimum schedule length imposed by cooldowns. If there are enough other tasks to fill the idle slots, the schedule length is simply the total number of tasks. This yields an O(n) time solution with O(1) extra space."




# Pattern 58: Sorting-Based Greedy

This pattern involves **sorting one or more arrays** (or using information derived from sorting) so that making the locally optimal choice at each step leads to the globally optimal solution.

### Common Recognition Clues

* The problem asks to **maximize or minimize** something.
* Pairing or matching two sets of values.
* Assigning limited resources efficiently.
* Partitioning or grouping elements.
* Sorting reveals the optimal processing order.

---

# 135. Candy

**Difficulty:** ★★

**Pattern:** Greedy (Two Passes)

> **Note:** Although often grouped with sorting/greedy problems, the optimal solution does **not** require sorting.

---

## 1. Problem Understanding

There are `n` children standing in a line.

Each child has a rating.

Rules:

* Every child must receive at least one candy.
* A child with a higher rating than an adjacent child must receive more candies.

Return the **minimum total candies** needed.

### Example

```text
ratings = [1,0,2]

Output = 5

Candies:
2 1 2
```

---

## 2. Brute Force Approach

### Idea

Keep adjusting candies until all constraints are satisfied.

Repeatedly:

* Compare adjacent children.
* Increase candies when a rule is violated.
* Continue until no changes occur.

### Why it works

Eventually all constraints become satisfied.

### Complexity

* **Time:** O(n²)
* **Space:** O(n)

---

## 3. Most Efficient Approach

### Intuition

There are two independent constraints:

* Left neighbor
* Right neighbor

A single pass cannot satisfy both.

So perform:

* Left → Right
* Right → Left

Take the maximum candies required from both directions.

---

## Java Solution

```java
class Solution {
    public int candy(int[] ratings) {

        int n = ratings.length;
        int[] candies = new int[n];

        Arrays.fill(candies, 1);

        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1])
                candies[i] = candies[i - 1] + 1;
        }

        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1])
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
        }

        int total = 0;

        for (int c : candies)
            total += c;

        return total;
    }
}
```

---

## Algorithm

1. Give every child one candy.
2. Traverse left to right.
3. Increase candies for increasing ratings.
4. Traverse right to left.
5. Fix decreasing ratings using `max()`.
6. Sum all candies.

---

## Pattern

**Greedy + Two Passes**

### Recognition

* Neighbor dependency.
* Local constraints from both directions.
* Need minimum assignment.

---

## Complexity

* **Time:** O(n)
* **Space:** O(n)

---

## Interview Explanation

> "Each child depends on both neighbors, so one pass isn't sufficient. I first satisfy the left-neighbor condition, then traverse from right to left to satisfy the right-neighbor condition while preserving previous assignments using `max()`. This produces the minimum valid candy distribution in linear time."

---

# 330. Patching Array

**Difficulty:** ★

**Pattern:** Greedy

---

## 1. Problem Understanding

Given a sorted array `nums` and an integer `n`.

Add the minimum number of integers so every number in `[1, n]` can be formed as a sum of array elements.

Return the minimum patches.

---

## 2. Brute Force Approach

Try every possible missing number.

Very inefficient.

### Complexity

* **Time:** Exponential
* **Space:** O(1)

---

## 3. Most Efficient Approach

### Intuition

Maintain the smallest value `miss` that **cannot** currently be formed.

Initially:

```text
miss = 1
```

If

```text
nums[i] <= miss
```

then extend coverage.

Otherwise,

patch with

```text
miss
```

because it doubles the reachable range.

---

## Java Solution

```java
class Solution {

    public int minPatches(int[] nums, int n) {

        long miss = 1;
        int patches = 0;
        int i = 0;

        while (miss <= n) {

            if (i < nums.length && nums[i] <= miss) {
                miss += nums[i];
                i++;
            } else {
                miss += miss;
                patches++;
            }
        }

        return patches;
    }
}
```

---

## Algorithm

1. Initialize `miss = 1`.
2. If next array element ≤ `miss`, include it.
3. Otherwise patch with `miss`.
4. Repeat until `miss > n`.

---

## Pattern

**Greedy Coverage Expansion**

### Recognition

* Cover a range.
* Expand reachable interval.
* Minimize insertions.

---

## Complexity

* **Time:** O(m), where `m = nums.length`
* **Space:** O(1)

---

## Interview Explanation

> "The invariant is that all values below `miss` are representable. If the next number is within this range, it extends coverage. Otherwise, adding `miss` is the optimal patch because it maximizes the new reachable interval. This greedy strategy minimizes the number of patches."

---

# 455. Assign Cookies

**Difficulty:** ★★

**Pattern:** Greedy + Sorting

---

## 1. Problem Understanding

Given:

* `g[i]` = greed factor of each child.
* `s[i]` = cookie size.

A child is satisfied if:

```text
cookie >= greed
```

Each cookie can be assigned to only one child.

Return the maximum number of satisfied children.

---

## 2. Brute Force Approach

Try every assignment.

### Complexity

* **Time:** O(n²)
* **Space:** O(1)

---

## 3. Most Efficient Approach

### Intuition

Sort both arrays.

Always give the **smallest cookie** that satisfies the **least greedy child**.

This preserves larger cookies for greedier children.

---

## Java Solution

```java
import java.util.Arrays;

class Solution {

    public int findContentChildren(int[] g, int[] s) {

        Arrays.sort(g);
        Arrays.sort(s);

        int child = 0;
        int cookie = 0;

        while (child < g.length && cookie < s.length) {

            if (s[cookie] >= g[child]) {
                child++;
            }

            cookie++;
        }

        return child;
    }
}
```

---

## Algorithm

1. Sort greed array.
2. Sort cookies.
3. Compare smallest greed with smallest available cookie.
4. If the cookie satisfies the child, assign it.
5. Move to the next cookie until all are processed.

---

## Pattern

**Greedy + Two Pointers + Sorting**

### Recognition

* Pair two arrays.
* Maximize successful matches.
* One resource per assignment.

---

## Complexity

* **Time:** O(n log n + m log m)
* **Space:** O(1) extra (excluding sorting implementation).

---

## Interview Explanation

> "Sorting both arrays lets us greedily assign the smallest sufficient cookie to the least greedy child. This avoids wasting larger cookies on easier cases and maximizes the total number of satisfied children."

---

# 763. Partition Labels

**Difficulty:** ★

**Pattern:** Greedy

> **Note:** Despite being listed under sorting-based patterns, the optimal solution does **not** require sorting.

---

## 1. Problem Understanding

Partition a string into as many parts as possible such that **each letter appears in at most one partition**.

Return the size of each partition.

### Example

```text
s = "ababcbacadefegdehijhklij"

Output:
[9,7,8]
```

---

## 2. Brute Force Approach

Try every partition point and verify whether characters cross partition boundaries.

### Complexity

* **Time:** O(n²)
* **Space:** O(1)

---

## 3. Most Efficient Approach

### Intuition

First record the **last occurrence** of every character.

Then scan the string:

* Maintain the farthest last occurrence (`end`) of characters seen so far.
* When the current index reaches `end`, all characters in that segment end within it, so a partition can be made.

---

## Java Solution

```java
class Solution {

    public List<Integer> partitionLabels(String s) {

        int[] last = new int[26];

        for (int i = 0; i < s.length(); i++)
            last[s.charAt(i) - 'a'] = i;

        List<Integer> result = new ArrayList<>();

        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {

            end = Math.max(end, last[s.charAt(i) - 'a']);

            if (i == end) {
                result.add(end - start + 1);
                start = i + 1;
            }
        }

        return result;
    }
}
```

---

## Algorithm

1. Store the last occurrence index of each character.
2. Traverse the string.
3. Update the current partition's end to the farthest last occurrence seen.
4. When the current index equals the partition end, record the partition size and start a new partition.

---

## Pattern

**Greedy + Interval Expansion**

### Recognition

* Need to partition while preserving a constraint.
* Each element has a last occurrence or boundary.
* Extend the current interval until all contained elements finish.

---

## Complexity

* **Time:** O(n)
* **Space:** O(1)

---

## Interview Explanation

> "I first compute the last occurrence of every character. While scanning the string, I keep extending the current partition to include the farthest last occurrence of any character encountered. When my current index reaches that boundary, I know every character in the partition is fully contained, so I close the partition. This greedy approach finds the maximum number of valid partitions in linear time."
