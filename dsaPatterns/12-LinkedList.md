Pattern 74:  In-place Reversal

Pattern 74: In-place Reversal (Linked List)

The In-place Reversal pattern is commonly used in linked list problems where nodes need to be reversed without using extra space. Instead of creating a new list, we modify the existing node connections by changing the next pointers.

This pattern is frequently tested because it evaluates pointer manipulation skills, which are fundamental in linked list problems.

How to Identify This Pattern Quickly

Look for these clues in the problem statement:

Reverse a linked list completely.
Reverse a portion of a linked list.
Reverse every K nodes.
Check palindrome in a linked list.
Modify node order without extra space.
Perform operations by changing links rather than values.
Common Keywords
"Reverse linked list""Reverse between positions""Reverse every k nodes""In-place""Constant extra space""Modify links"
Core Idea

For every node during traversal:

Store the next node.
Reverse the current node's pointer.
Move pointers forward.
Standard Reversal Logic
ListNode prev = null;
ListNode curr = head;

while (curr != null) {
    ListNode next = curr.next;
    curr.next = prev;
    prev = curr;
    curr = next;
}

After completion:

prev

becomes the new head.

Generic Algorithm
Initialize:
prev = null
curr = head
While current node exists:
Save next node.
Reverse current node's pointer.
Move prev forward.
Move curr forward.
Return prev as the new head.
Complexity
Operation	Complexity
Time	O(N)
Space	O(1)




# Pattern 74: In-place Reversal (Linked List)

The **In-place Reversal** pattern is used when we need to reverse an entire linked list or a specific portion of it **without using extra space**. Instead of creating a new list, we modify the existing node connections by changing the `next` pointers.

This pattern is commonly asked in interviews because it tests pointer manipulation and linked list fundamentals.

---

# 1. LeetCode 206 - Reverse Linked List

## Problem Understanding

Given the head of a singly linked list, reverse the list and return the new head.

### Example

```text
Input: 1 -> 2 -> 3 -> 4 -> 5

Output: 5 -> 4 -> 3 -> 2 -> 1
```

The goal is to reverse all node connections in-place.

---

## Brute Force Approach Summary

Store all node values in an array.

Traverse the array in reverse order and create a new linked list.

### Complexity

* Time Complexity: **O(N)**
* Space Complexity: **O(N)**

### Why Not Optimal?

Extra space is used to store nodes/values, while the problem can be solved by modifying pointers directly.

---

## Most Efficient Approach (Iterative Reversal)

### Intuition

For every node:

1. Store next node.
2. Reverse current node's pointer.
3. Move pointers forward.

Maintain:

```text
prev
curr
next
```

---

## Java Code

```java
class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode nextNode = curr.next;
            curr.next = prev;

            prev = curr;
            curr = nextNode;
        }

        return prev;
    }
}
```

---

## Algorithm

1. Initialize:

   * `prev = null`
   * `curr = head`

2. While current node exists:

   * Save next node.
   * Reverse link.
   * Move prev forward.
   * Move current forward.

3. Return `prev`.

---

## Pattern to Identify Quickly

Look for:

```text
Reverse entire linked list
Reverse node connections
In-place modification
```

Keywords:

```text
reverse list
reverse nodes
reverse pointers
```

Pattern:

```text
In-place Reversal
```

---

## Interview Explanation

> Since the list needs to be reversed in-place, I maintain three pointers: previous, current, and next. For every node, I reverse its next pointer toward the previous node and then move all pointers one step ahead. After processing all nodes, the previous pointer becomes the new head of the reversed list. This achieves O(N) time with O(1) extra space.

### Complexity Analysis

* Time Complexity: **O(N)**
* Space Complexity: **O(1)**

---

# 2. LeetCode 92 - Reverse Linked List II

## Problem Understanding

Reverse a linked list from position `left` to position `right`.

The remaining list should remain unchanged.

### Example

```text
Input: 1 -> 2 -> 3 -> 4 -> 5

left = 2
right = 4

Output: 1 -> 4 -> 3 -> 2 -> 5
```

Only nodes between positions 2 and 4 are reversed.

---

## Brute Force Approach Summary

Store all nodes in an array.

Reverse the portion between left and right.

Reconnect nodes.

### Complexity

* Time Complexity: **O(N)**
* Space Complexity: **O(N)**

---

## Most Efficient Approach

### Intuition

We need to:

1. Reach node before left position.
2. Reverse only the required section.
3. Reconnect reversed part with remaining list.

---

## Java Code

```java
class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {

        if (head == null || left == right)
            return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;

        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        ListNode curr = prev.next;

        for (int i = 0; i < right - left; i++) {
            ListNode nextNode = curr.next;

            curr.next = nextNode.next;
            nextNode.next = prev.next;
            prev.next = nextNode;
        }

        return dummy.next;
    }
}
```

---

## Algorithm

1. Create dummy node.
2. Move `prev` to node before `left`.
3. Start reversing nodes between `left` and `right`.
4. Insert reversed nodes immediately after `prev`.
5. Return dummy's next.

---

## Pattern to Identify Quickly

Look for:

```text
Reverse sublist
Reverse from position L to R
Reverse a portion of linked list
```

Pattern:

```text
In-place Reversal
```

---

## Interview Explanation

> Instead of reversing the entire list, I first locate the node before the left boundary. Then I repeatedly take the next node and move it to the front of the sublist being reversed. This reverses only the required section while preserving the rest of the list. Since every node is processed at most once, the solution runs in O(N) time and O(1) extra space.

### Complexity Analysis

* Time Complexity: **O(N)**
* Space Complexity: **O(1)**

---

# 3. LeetCode 83 - Remove Duplicates from Sorted List

## Problem Understanding

Given a sorted linked list, remove duplicate nodes such that each value appears only once.

### Example

```text
Input: 1 -> 1 -> 2 -> 3 -> 3

Output: 1 -> 2 -> 3
```

Because the list is sorted, duplicate values appear adjacent to each other.

---

## Brute Force Approach Summary

Use a HashSet to track visited values.

Only keep first occurrence.

### Complexity

* Time Complexity: **O(N)**
* Space Complexity: **O(N)**

---

## Most Efficient Approach

### Intuition

Since the list is already sorted:

```text
Duplicates will always be adjacent.
```

Compare current node with next node.

If equal:

```text
skip next node
```

Otherwise:

```text
move forward
```

---

## Java Code

```java
class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        ListNode curr = head;

        while (curr != null && curr.next != null) {

            if (curr.val == curr.next.val) {
                curr.next = curr.next.next;
            } else {
                curr = curr.next;
            }
        }

        return head;
    }
}
```

---

## Algorithm

1. Start from head.
2. Compare current value with next value.
3. If equal:

   * Skip duplicate node.
4. Else:

   * Move current forward.
5. Continue until list ends.
6. Return head.

---

## Pattern to Identify Quickly

Look for:

```text
Sorted Linked List
Remove duplicates
Adjacent duplicates
```

Pattern:

```text
Linked List Traversal
In-place Modification
```

Although often grouped with in-place linked list operations, the core idea here is **pointer adjustment on a sorted list**, not reversal.

---

## Interview Explanation

> Since the list is sorted, duplicate values are always adjacent. I traverse the list once and compare each node with its next node. If both values are equal, I skip the duplicate node by updating the next pointer. Otherwise, I move forward. This removes duplicates in-place with constant extra space.

### Complexity Analysis

* Time Complexity: **O(N)**
* Space Complexity: **O(1)**

---

# Quick Pattern Recognition Cheat Sheet

| Problem                                | Pattern                           | Key Observation                |
| -------------------------------------- | --------------------------------- | ------------------------------ |
| 206. Reverse Linked List               | In-place Reversal                 | Reverse entire list            |
| 92. Reverse Linked List II             | In-place Reversal                 | Reverse only a sublist         |
| 83. Remove Duplicates from Sorted List | In-place Linked List Modification | Sorted duplicates are adjacent |

### How to Recognize In-place Reversal Quickly

If the problem contains phrases like:

```text
Reverse linked list
Reverse nodes
Reverse sublist
Reverse between positions
Reverse every K nodes
```

Think immediately:

```text
prev → curr → next
Pointer Reversal
O(1) Extra Space
In-place Reversal Pattern
```



# Pattern 74: In-place Reversal (Advanced Linked List Problems)

These problems build upon the core idea of **modifying node connections directly without using extra space**. The key skill being tested is pointer manipulation, efficient traversal, and handling edge cases in linked lists.

---

# 1. LeetCode 25 - Reverse Nodes in k-Group

## Problem Understanding

Given the head of a linked list and an integer `k`, reverse the nodes of the list in groups of size `k`.

* If the number of remaining nodes is less than `k`, leave them as they are.
* Only node connections can be changed; node values cannot be modified.

### Example

```text
Input: 1 -> 2 -> 3 -> 4 -> 5

k = 2

Output: 2 -> 1 -> 4 -> 3 -> 5
```

```text
Input: 1 -> 2 -> 3 -> 4 -> 5

k = 3

Output: 3 -> 2 -> 1 -> 4 -> 5
```

---

## Brute Force Approach Summary

### Intuition

1. Store all nodes in an array.
2. Reverse every valid block of size `k`.
3. Reconstruct the linked list.

### Complexity

* Time Complexity: **O(N)**
* Space Complexity: **O(N)**

### Why Not Optimal?

Additional memory is used even though reversal can be performed directly on the linked list.

---

## Most Efficient Approach

### Intuition

Before reversing a group:

* Verify that `k` nodes exist.
* Reverse exactly those `k` nodes.
* Connect the reversed group to the previous and next sections.

This process repeats until fewer than `k` nodes remain.

---

## Java Code

```java
class Solution {

    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode groupPrev = dummy;

        while (true) {

            ListNode kth = getKthNode(groupPrev, k);

            if (kth == null)
                break;

            ListNode groupNext = kth.next;

            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;

            while (curr != groupNext) {
                ListNode next = curr.next;
                curr.next = prev;

                prev = curr;
                curr = next;
            }

            ListNode temp = groupPrev.next;

            groupPrev.next = kth;
            groupPrev = temp;
        }

        return dummy.next;
    }

    private ListNode getKthNode(ListNode curr, int k) {

        while (curr != null && k > 0) {
            curr = curr.next;
            k--;
        }

        return curr;
    }
}
```

---

## Algorithm

1. Create a dummy node.
2. Find the kth node from the current group.
3. If fewer than k nodes exist, stop.
4. Reverse the current group.
5. Connect the reversed group with surrounding nodes.
6. Move to the next group.
7. Repeat until completion.

---

## Pattern to Identify Quickly

Look for:

```text
Reverse every k nodes
Reverse in groups
Reverse linked list in chunks
```

Pattern:

```text
In-place Reversal + Linked List Partitioning
```

---

## Interview Explanation

> The key observation is that only groups containing exactly k nodes should be reversed. Before performing a reversal, I locate the kth node to ensure a complete group exists. Then I reverse that segment using the standard linked-list reversal technique and reconnect it with the remaining list. Since each node is visited a constant number of times, the solution runs in O(N) time and O(1) extra space.

---

## Complexity Analysis

* Time Complexity: **O(N)**
* Space Complexity: **O(1)**

---

# 2. LeetCode 234 - Palindrome Linked List

## Problem Understanding

Determine whether a singly linked list is a palindrome.

A palindrome reads the same forwards and backwards.

### Example

```text
Input: 1 -> 2 -> 2 -> 1

Output: true
```

```text
Input: 1 -> 2

Output: false
```

---

## Brute Force Approach Summary

### Intuition

1. Copy all values into an array.
2. Use two pointers to compare values from both ends.

### Complexity

* Time Complexity: **O(N)**
* Space Complexity: **O(N)**

### Why Not Optimal?

Extra memory is used for storing all node values.

---

## Most Efficient Approach

### Intuition

Use the linked list structure itself.

Steps:

1. Find the middle node using slow and fast pointers.
2. Reverse the second half.
3. Compare both halves node by node.
4. If all values match, it is a palindrome.

---

## Java Code

```java
class Solution {

    public boolean isPalindrome(ListNode head) {

        if (head == null || head.next == null)
            return true;

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode prev = null;
        ListNode curr = slow;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;

            prev = curr;
            curr = next;
        }

        ListNode first = head;
        ListNode second = prev;

        while (second != null) {

            if (first.val != second.val)
                return false;

            first = first.next;
            second = second.next;
        }

        return true;
    }
}
```

---

## Algorithm

1. Find the middle using slow and fast pointers.
2. Reverse the second half.
3. Compare nodes from both halves.
4. Return false if a mismatch occurs.
5. Otherwise return true.

---

## Pattern to Identify Quickly

Look for:

```text
Palindrome linked list
Compare first half and second half
Check symmetry
```

Pattern:

```text
Fast & Slow Pointer + In-place Reversal
```

---

## Interview Explanation

> Since a palindrome is symmetric, I first find the middle of the linked list using slow and fast pointers. Then I reverse the second half in-place and compare corresponding nodes from both halves. If all values match, the list is a palindrome. This avoids extra storage and achieves O(1) auxiliary space.

---

## Complexity Analysis

* Time Complexity: **O(N)**
* Space Complexity: **O(1)**

---

# 3. LeetCode 82 - Remove Duplicates from Sorted List II

## Problem Understanding

Given a sorted linked list, delete all nodes that have duplicate values.

Unlike LeetCode 83:

* If a value appears more than once, remove **all occurrences** of that value.

### Example

```text
Input: 1 -> 2 -> 3 -> 3 -> 4 -> 4 -> 5

Output: 1 -> 2 -> 5
```

---

### Example 2

```text
Input: 1 -> 1 -> 1 -> 2 -> 3

Output: 2 -> 3
```

---

## Brute Force Approach Summary

### Intuition

1. Count occurrences of each value using a HashMap.
2. Traverse again and keep only values with frequency 1.

### Complexity

* Time Complexity: **O(N)**
* Space Complexity: **O(N)**

---

## Most Efficient Approach

### Intuition

Since the list is sorted:

```text
Duplicates appear consecutively.
```

When a duplicate sequence is found:

```text
Skip the entire sequence.
```

A dummy node simplifies handling cases where duplicates start from the head.

---

## Java Code

```java
class Solution {

    public ListNode deleteDuplicates(ListNode head) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode curr = head;

        while (curr != null) {

            while (curr.next != null &&
                   curr.val == curr.next.val) {
                curr = curr.next;
            }

            if (prev.next == curr) {
                prev = prev.next;
            } else {
                prev.next = curr.next;
            }

            curr = curr.next;
        }

        return dummy.next;
    }
}
```

---

## Algorithm

1. Create a dummy node before head.
2. Maintain `prev` and `curr`.
3. Detect duplicate sequences.
4. If duplicates exist:

   * Skip the entire sequence.
5. Otherwise:

   * Move `prev` forward.
6. Continue until the list ends.
7. Return `dummy.next`.

---

## Pattern to Identify Quickly

Look for:

```text
Sorted linked list
Remove all duplicates
Keep only distinct elements
```

Pattern:

```text
Linked List Traversal + Dummy Node
```

---

## Interview Explanation

> Since the list is sorted, duplicate values always appear consecutively. I use a dummy node and two pointers to detect duplicate sequences. When duplicates are found, I skip the entire block instead of keeping one occurrence. The dummy node helps handle edge cases where duplicates begin at the head. This achieves O(N) time while using only constant extra space.

---

## Complexity Analysis

* Time Complexity: **O(N)**
* Space Complexity: **O(1)**

---

# Quick Pattern Recognition Cheat Sheet

| Problem                                   | Pattern                        | Key Observation                |
| ----------------------------------------- | ------------------------------ | ------------------------------ |
| 25. Reverse Nodes in k-Group              | In-place Reversal              | Reverse fixed-size groups      |
| 234. Palindrome Linked List               | Fast & Slow Pointer + Reversal | Compare two halves             |
| 82. Remove Duplicates from Sorted List II | Dummy Node + Traversal         | Remove entire duplicate blocks |

### How to Recognize This Pattern Quickly

If the problem contains phrases like:

```text
Reverse every k nodes
Reverse a portion of the list
Check palindrome without extra space
Modify node connections directly
```

Think:

```text
Fast/Slow Pointer
Prev-Curr-Next Reversal
Dummy Node for Edge Cases
In-place Linked List Manipulation
```

These are classic pointer-manipulation problems where interviewers expect an **O(N) time, O(1) space** solution.

----------------------------------------------------------------------------------------------
Pattern 75: Merging Two Sorted Lists
----------------------------------------------------------------------------------------------
# Pattern 75: Merging Two Sorted Lists

This pattern is used when two or more **sorted data structures** need to be combined while maintaining sorted order. The key idea is to compare the current elements from each list and always choose the smaller one.

Common applications:

* Merge Two Sorted Lists
* Merge K Sorted Lists
* Merge Sorted Arrays
* External Sorting
* Merge Sort Algorithm

---

# What I Understand from this Pattern

The problem provides multiple sorted lists and asks us to create a single sorted result.

Since the lists are already sorted:

* We do not need to sort again.
* We can efficiently build the answer by comparing the smallest available elements.
* The pattern is similar to the merge step of Merge Sort.

The main observation is:

> Whenever two sorted sequences are involved, compare the current elements and pick the smaller one.

---

# Pattern Recognition (Quick Interview Trigger)

Look for phrases such as:

* Merge two sorted lists
* Combine sorted arrays/lists
* Merge intervals from sorted input
* Merge K sorted lists
* Sorted streams

Think:

**"Can I use two pointers to merge them in sorted order?"**

If there are only two lists → Two Pointer Merge.

If there are K lists → Min Heap (Priority Queue).

---

# Generic Two Sorted Lists Template

### Java Code

```java
ListNode dummy = new ListNode(-1);
ListNode tail = dummy;

while (l1 != null && l2 != null) {

    if (l1.val <= l2.val) {
        tail.next = l1;
        l1 = l1.next;
    } else {
        tail.next = l2;
        l2 = l2.next;
    }

    tail = tail.next;
}

tail.next = (l1 != null) ? l1 : l2;

return dummy.next;
```

### Complexity

```text
Time: O(N + M)
Space: O(1)
```

---

# Problem 1: 21. Merge Two Sorted Lists

## Problem Understanding

We are given the heads of two sorted linked lists.

We need to merge them into a single sorted linked list and return the head of the merged list.

Example:

```text
List1: 1 → 2 → 4

List2: 1 → 3 → 4

Output: 1 → 1 → 2 → 3 → 4 → 4
```

---

# Brute Force Approach

## Idea

1. Store all values from both lists into an array.
2. Sort the array.
3. Create a new linked list from sorted values.

### Complexity

```text
Time: O((N + M) log(N + M))
Space: O(N + M)
```

### Why Not Optimal?

We are unnecessarily sorting data that is already sorted.

---

# Most Efficient Approach

## Intuition

Since both lists are sorted:

* Compare current nodes.
* Append the smaller node.
* Move that pointer forward.
* Continue until one list finishes.
* Attach the remaining nodes.

This avoids extra sorting and uses existing nodes.

---

## Java Code

```java
class Solution {

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        while (list1 != null && list2 != null) {

            if (list1.val <= list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }

            tail = tail.next;
        }

        if (list1 != null) {
            tail.next = list1;
        } else {
            tail.next = list2;
        }

        return dummy.next;
    }
}
```

---

## Algorithm

1. Create a dummy node.
2. Maintain a tail pointer.
3. Compare nodes from both lists.
4. Attach the smaller node.
5. Move the selected pointer.
6. Move tail forward.
7. Attach remaining nodes.
8. Return `dummy.next`.

---

## Time Complexity

```text
O(N + M)
```

where:

```text
N = length of first list
M = length of second list
```

---

## Space Complexity

```text
O(1)
```

---

## Pattern to Identify and Remember Quickly

### Recognition Clues

* Two sorted linked lists.
* Merge while maintaining order.
* Compare current elements.

### Pattern

```text
Two Pointers + Dummy Node
```

### Memory Trick

```text
Sorted + Merge

=> Compare
=> Pick Smaller
=> Move Pointer
```

---

## Interview Explanation

> Since both linked lists are already sorted, sorting again would be unnecessary. I use two pointers, one for each list, and compare their current nodes. The smaller node is attached to the result list, and its pointer moves forward. Once one list is exhausted, I append the remaining nodes from the other list. This gives an optimal O(N + M) time complexity with O(1) extra space.

---

# Problem 2: 23. Merge k Sorted Lists

## Problem Understanding

We are given K sorted linked lists.

We need to merge all of them into a single sorted linked list.

Example:

```text
[
    1→4→5,
    1→3→4,
    2→6
]

Output: 1→1→2→3→4→4→5→6
```

---

# Brute Force Approach

## Idea

1. Collect all values.
2. Store in an array.
3. Sort the array.
4. Rebuild the linked list.

### Complexity

```text
Time: O(N log N)
Space: O(N)
```

where N is the total number of nodes.

---

# Better Approach: Repeated Merging

Merge lists one by one.

```text
Merge L1 and L2
Merge result with L3
Merge result with L4
...
```

### Complexity

```text
O(NK)
```

Not optimal when K is large.

---

# Most Efficient Approach (Min Heap)

## Intuition

At any moment:

* Each list contributes only one candidate node.
* The smallest among these candidates should appear next in the final answer.

A Min Heap efficiently gives the smallest node among K candidates.

---

## Java Code

```java
import java.util.PriorityQueue;

class Solution {

    public ListNode mergeKLists(ListNode[] lists) {

        PriorityQueue<ListNode> pq =
                new PriorityQueue<>((a, b) -> a.val - b.val);

        for (ListNode node : lists) {
            if (node != null) {
                pq.offer(node);
            }
        }

        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        while (!pq.isEmpty()) {

            ListNode node = pq.poll();

            tail.next = node;
            tail = tail.next;

            if (node.next != null) {
                pq.offer(node.next);
            }
        }

        return dummy.next;
    }
}
```

---

## Algorithm

1. Insert the first node of every list into a Min Heap.
2. Extract the smallest node.
3. Attach it to the answer.
4. Insert its next node into the heap.
5. Repeat until heap becomes empty.
6. Return merged list.

---

## Time Complexity

```text
O(N log K)
```

where:

```text
N = total nodes
K = number of lists
```

Each node enters and leaves the heap once.

---

## Space Complexity

```text
O(K)
```

Heap stores at most one node from each list.

---

# Alternative Optimal Approach: Divide and Conquer

Similar to Merge Sort.

```text
Merge pairs of lists

L1 L2 L3 L4

↓

(L1+L2) (L3+L4)

↓

Final Merge
```

### Complexity

```text
Time: O(N log K)
Space: O(log K) recursion
```

This is another interview-favorite solution.

---

# Pattern to Identify and Remember Quickly

### Recognition Clues

* K sorted lists
* Multiple sorted streams
* Need smallest element repeatedly

### Pattern

```text
Priority Queue (Min Heap)
```

### Memory Trick

```text
2 Sorted Lists
    ↓
Two Pointers

K Sorted Lists
    ↓
Min Heap
```

---

# Interview Explanation

> A brute force solution would collect all values, sort them, and rebuild the list, resulting in O(N log N) complexity. Since each list is already sorted, we can do better. I use a Min Heap to keep track of the smallest current node from each list. Initially, I insert the head of every non-empty list into the heap. Then I repeatedly extract the smallest node, append it to the result, and insert its next node if available. Since each heap operation costs O(log K) and every node is processed once, the overall complexity becomes O(N log K) with O(K) extra space.

---

# Pattern Summary

| Problem                            | Optimal Pattern           | Time       | Space    |
| ---------------------------------- | ------------------------- | ---------- | -------- |
| 21. Merge Two Sorted Lists         | Two Pointers + Dummy Node | O(N + M)   | O(1)     |
| 23. Merge K Sorted Lists           | Min Heap (Priority Queue) | O(N log K) | O(K)     |
| Merge K Sorted Lists (Alternative) | Divide & Conquer          | O(N log K) | O(log K) |

### Quick Rule

```text
2 Sorted Lists
    → Two Pointers

K Sorted Lists
    → Min Heap

Repeated Pairwise Merging
    → Divide & Conquer
```

This pattern is one of the most frequently asked Linked List patterns in coding interviews because it tests pointer manipulation, heap usage, and understanding of sorted data structures.


----------------------------------------------------------------------------------------------
Pattern 76:  Addition of Numbers	2. Add Two Numbers, 369. Plus One Linked List
----------------------------------------------------------------------------------------------


# Pattern 77: Intersection Detection

This pattern is used when we need to determine whether two data structures share a common element, node, or value and identify that intersection efficiently.

The most common interview applications are:

* **160. Intersection of Two Linked Lists**
* **599. Minimum Index Sum of Two Lists**

Although the implementation differs, the underlying idea is:

> Find a common element between two collections while minimizing unnecessary comparisons.

---

# What I Understand from this Pattern

The goal is to identify overlapping data between two inputs.

The intersection may represent:

* A shared node (Linked List)
* A shared string/value (Arrays)
* A common path or common state

The optimization usually comes from:

* Aligning traversal lengths
* Using HashMap/HashSet
* Using Two Pointers

---

# Pattern Recognition (Quick Interview Trigger)

Look for phrases such as:

* Find intersection
* Common node
* Common element
* Shared object/reference
* Common restaurants
* First common point

Think:

```text
Can I avoid comparing every element with every other element?
```

Common solutions:

```text
Linked List Intersection
    → Two Pointers

Common Values Between Lists
    → HashMap / HashSet
```

---

# Problem 1: 160. Intersection of Two Linked Lists

## Problem Understanding

Given the heads of two singly linked lists, determine the node where they intersect.

Example:

```text
A: 4 → 1
          \
           8 → 4 → 5
          /
B: 5 → 6 → 1
```

Output:

```text
Node with value 8
```

Important:

```text
Intersection means same node reference,
not same node value.
```

---

# Brute Force Approach

## Idea

For every node in List A:

* Traverse entire List B.
* Check whether references are equal.

### Complexity

```text
Time: O(N × M)
Space: O(1)
```

### Why Not Optimal?

Lots of repeated comparisons.

---

# Better Approach

Store all nodes of one list in a HashSet.

Traverse second list and check membership.

### Complexity

```text
Time: O(N + M)
Space: O(N)
```

---

# Most Efficient Approach (Two Pointers)

## Intuition

Suppose:

```text
Length A = a + c
Length B = b + c
```

where:

```text
c = common intersection length
```

If:

```text
Pointer A traverses:
A + B

Pointer B traverses:
B + A
```

Both pointers travel exactly:

```text
a + b + c
```

Therefore they either:

* Meet at intersection
* Reach null together

No length calculation required.

---

## Java Code

```java
public class Solution {

    public ListNode getIntersectionNode(
            ListNode headA,
            ListNode headB) {

        if (headA == null || headB == null)
            return null;

        ListNode p1 = headA;
        ListNode p2 = headB;

        while (p1 != p2) {

            p1 = (p1 == null) ? headB : p1.next;

            p2 = (p2 == null) ? headA : p2.next;
        }

        return p1;
    }
}
```

---

## Algorithm

1. Initialize two pointers.
2. First pointer starts from List A.
3. Second pointer starts from List B.
4. When a pointer reaches null, move it to the other list.
5. Continue until both pointers become equal.
6. Return the intersection node.

---

## Time Complexity

```text
O(N + M)
```

---

## Space Complexity

```text
O(1)
```

---

# Pattern to Identify and Remember Quickly

### Recognition Clues

* Two linked lists
* Find common node
* Shared tail portion
* O(1) space requirement

### Pattern

```text
Two Pointers + Length Equalization
```

### Memory Trick

```text
A → B
B → A

Both travel same distance
and meet at intersection.
```

---

## Interview Explanation

> A brute force solution would compare every node from the first list with every node from the second list, resulting in O(N × M) complexity. A better solution uses a HashSet, but it requires extra space. Since the lists may have different lengths, I use two pointers. When a pointer reaches the end of one list, it starts traversing the other list. This equalizes the total distance traveled by both pointers. If an intersection exists, they will meet at that node; otherwise, both will reach null together. This gives O(N + M) time and O(1) space.

---

# Problem 2: 599. Minimum Index Sum of Two Lists

## Problem Understanding

Given two arrays of strings representing favorite restaurants, find the common restaurant(s) whose index sum is minimum.

Example:

```text
list1 = [
    "Shogun",
    "Tapioca Express",
    "Burger King",
    "KFC"
]

list2 = [
    "Piatti",
    "The Grill at Torrey Pines",
    "Hungry Hunter Steakhouse",
    "Shogun"
]
```

Output:

```text
[
    "Shogun"
]
```

Because:

```text
Index Sum = 0 + 3 = 3
```

which is the minimum among common restaurants.

---

# Brute Force Approach

## Idea

For every restaurant in list1:

* Search entire list2.
* If found, compute index sum.

### Complexity

```text
Time: O(N × M)
Space: O(1)
```

---

# Most Efficient Approach (HashMap)

## Intuition

We need fast lookup of indices.

Store:

```text
Restaurant → Index
```

for the first list.

Then scan the second list and compute index sums instantly.

---

## Java Code

```java
class Solution {

    public String[] findRestaurant(
            String[] list1,
            String[] list2) {

        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < list1.length; i++) {
            map.put(list1[i
            ], i);
        }

        List<String> result = new ArrayList<>();

        int minSum = Integer.MAX_VALUE;

        for (int j = 0; j < list2.length; j++) {

            if (map.containsKey(list2[j
            ])) {

                int sum = j + map.get(list2[j
                ]);

                if (sum < minSum) {

                    result.clear();
                    result.add(list2[j
                    ]);
                    minSum = sum;
                } else if (sum == minSum) {

                    result.add(list2[j
                    ]);
                }
            }
        }

        return result.toArray(new String[
            0
        ]);
    }
}
```

---

## Algorithm

1. Store all restaurants from list1 in a HashMap.
2. Traverse list2.
3. If restaurant exists in map:

   * Compute index sum.
4. Update minimum sum.
5. Store all restaurants having the same minimum sum.
6. Return the result.

---

## Time Complexity

```text
O(N + M)
```

---

## Space Complexity

```text
O(N)
```

---

# Pattern to Identify and Remember Quickly

### Recognition Clues

* Common values between two arrays
* Need fast lookup
* Need minimum/maximum property among matches

### Pattern

```text
HashMap Lookup
```

### Memory Trick

```text
Need Common Elements?

Array + Array
      ↓
HashMap

Need Common Node?

Linked List + Linked List
      ↓
Two Pointers
```

---

## Interview Explanation

> A brute force approach would compare every restaurant from the first list with every restaurant from the second list, leading to O(N × M) time complexity. To optimize, I store each restaurant and its index from the first list in a HashMap. Then I traverse the second list and quickly determine whether a restaurant exists in the first list. For every match, I compute the index sum and maintain the minimum. This reduces the complexity to O(N + M) with O(N) extra space.

---

# Pattern Summary

| Problem                               | Optimal Pattern | Time     | Space |
| ------------------------------------- | --------------- | -------- | ----- |
| 160. Intersection of Two Linked Lists | Two Pointers    | O(N + M) | O(1)  |
| 599. Minimum Index Sum of Two Lists   | HashMap         | O(N + M) | O(N)  |

# Quick Identification Rule

```text
Intersection of Nodes
        ↓
Two Pointers

Intersection of Values
        ↓
HashMap

Need Common Element Fast
        ↓
Store First Collection
Lookup While Traversing Second
```

### Core Interview Takeaway

```text
Linked List Intersection
    → Equalize traversal distance using two pointers.

Array/String Intersection
    → Use HashMap for O(1) lookups.
```

This pattern appears frequently because it tests whether you can recognize when a brute-force comparison can be replaced by pointer synchronization or hashing to achieve linear-time performance.


----------------------------------------------------------------------------------------------
Pattern 78: Reordering / Partitioning
----------------------------------------------------------------------------------------------

# Pattern 78: Linked List Rearrangement & Re-linking

This pattern focuses on **rearranging existing nodes by modifying pointers** rather than creating new nodes.

Common interview problems:

* 24. Swap Nodes in Pairs
* 61. Rotate List
* 86. Partition List
* 143. Reorder List
* 328. Odd Even Linked List

---

# What I Understand from this Pattern

The objective is not to reverse the list or find a node.

Instead, we need to:

* Reorganize nodes into a different order.
* Preserve existing nodes.
* Manipulate links carefully.
* Avoid unnecessary extra space.

The most important skill here is:

> Breaking the list into parts and reconnecting them in the required order.

---

# Pattern Recognition (Quick Interview Trigger)

Look for phrases like:

* Swap adjacent nodes
* Rotate linked list
* Partition around value
* Reorder list
* Group odd/even positions
* Rearrange nodes

Think:

```text
Can I solve this by changing next pointers instead of node values?
```

Common techniques:

```text
Dummy Node
Two Pointers
Fast & Slow Pointer
List Splitting
Merge Two Lists
```

---

# Problem 1: 24. Swap Nodes in Pairs

## Problem Understanding

Swap every two adjacent nodes.

Example:

```text
1 → 2 → 3 → 4

Output: 2 → 1 → 4 → 3
```

Node values cannot be modified.

---

# Brute Force Approach

Store nodes in an array and swap.

### Complexity

```text
Time: O(N)
Space: O(N)
```

---

# Most Efficient Approach

Use a dummy node.

For every pair:

```text
prev → first → second

becomes

prev → second → first
```

---

## Java Code

```java
class Solution {

    public ListNode swapPairs(ListNode head) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;

        while (prev.next != null &&
               prev.next.next != null) {

            ListNode first = prev.next;
            ListNode second = first.next;

            first.next = second.next;
            second.next = first;
            prev.next = second;

            prev = first;
        }

        return dummy.next;
    }
}
```

---

## Algorithm

1. Create dummy node.
2. Identify pair.
3. Swap links.
4. Move to next pair.
5. Return new head.

---

## Time Complexity

```text
O(N)
```

## Space Complexity

```text
O(1)
```

---

## Pattern to Identify

```text
Adjacent Node Manipulation
Dummy Node
```

---

## Interview Explanation

> Since node values cannot be modified, I directly swap node links. A dummy node simplifies handling the head. For every pair, I reconnect pointers so that the second node comes before the first. This processes the list in O(N) time and O(1) space.

---

# Problem 2: 61. Rotate List

## Problem Understanding

Rotate the list to the right by k positions.

Example:

```text
1 → 2 → 3 → 4 → 5

k = 2

Output: 4 → 5 → 1 → 2 → 3
```

---

# Brute Force Approach

Rotate one step at a time.

### Complexity

```text
Time: O(N × K)
Space: O(1)
```

---

# Most Efficient Approach

## Key Observation

If length = n:

```text
k = k % n
```

Find new tail:

```text
n - k - 1
```

Convert list into a circular list and break at the correct position.

---

## Java Code

```java
class Solution {

    public ListNode rotateRight(ListNode head, int k) {

        if (head == null || head.next == null || k == 0)
            return head;

        int length = 1;
        ListNode tail = head;

        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        k %= length;

        if (k == 0)
            return head;

        tail.next = head;

        int steps = length - k;

        ListNode newTail = tail;

        while (steps-- > 0) {
            newTail = newTail.next;
        }

        ListNode newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }
}
```

---

## Algorithm

1. Find length.
2. Compute effective rotation.
3. Form circular list.
4. Locate new tail.
5. Break cycle.
6. Return new head.

---

## Time Complexity

```text
O(N)
```

## Space Complexity

```text
O(1)
```

---

## Pattern to Identify

```text
Circular Linked List Trick
```

---

## Interview Explanation

> Rotating one position repeatedly would be inefficient. I first compute the length and reduce k using modulo. Then I connect the tail to the head to form a circular list. After locating the new tail, I break the circle and return the new head. This achieves O(N) time and O(1) space.

---

# Problem 3: 86. Partition List

## Problem Understanding

Move all nodes smaller than x before nodes greater than or equal to x.

Example:

```text
1 → 4 → 3 → 2 → 5 → 2

x = 3

Output: 1 → 2 → 2 → 4 → 3 → 5
```

---

# Brute Force Approach

Store nodes in separate arrays.

### Complexity

```text
Time: O(N)
Space: O(N)
```

---

# Most Efficient Approach

Maintain two lists:

```text
small list
large list
```

Merge them at the end.

---

## Java Code

```java
class Solution {

    public ListNode partition(ListNode head, int x) {

        ListNode smallDummy = new ListNode(0);
        ListNode largeDummy = new ListNode(0);

        ListNode small = smallDummy;
        ListNode large = largeDummy;

        while (head != null) {

            if (head.val < x) {
                small.next = head;
                small = small.next;
            } else {
                large.next = head;
                large = large.next;
            }

            head = head.next;
        }

        large.next = null;

        small.next = largeDummy.next;

        return smallDummy.next;
    }
}
```

---

## Algorithm

1. Create small and large lists.
2. Traverse original list.
3. Append nodes accordingly.
4. Join both lists.
5. Return result.

---

## Time Complexity

```text
O(N)
```

## Space Complexity

```text
O(1)
```

---

## Pattern to Identify

```text
Multiple Dummy Lists
```

---

## Interview Explanation

> Instead of rearranging nodes repeatedly, I maintain two linked lists. One stores nodes smaller than x and the other stores nodes greater than or equal to x. After traversal, I connect both lists. This preserves relative order while achieving O(N) time and O(1) extra space.

---

# Problem 4: 143. Reorder List

## Problem Understanding

Reorder:

```text
L0 → L1 → L2 → ... → Ln
```

into:

```text
L0 → Ln → L1 → Ln-1 → ...
```

Example:

```text
1 → 2 → 3 → 4

Output: 1 → 4 → 2 → 3
```

---

# Brute Force Approach

Store nodes in an array and reorder.

### Complexity

```text
Time: O(N)
Space: O(N)
```

---

# Most Efficient Approach

Three steps:

### Step 1

Find middle.

### Step 2

Reverse second half.

### Step 3

Merge alternately.

---

## Java Code

```java
class Solution {

    public void reorderList(ListNode head) {

        if (head == null || head.next == null)
            return;

        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null &&
               fast.next.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode second = reverse(slow.next);
        slow.next = null;

        ListNode first = head;

        while (second != null) {

            ListNode temp1 = first.next;
            ListNode temp2 = second.next;

            first.next = second;
            second.next = temp1;

            first = temp1;
            second = temp2;
        }
    }

    private ListNode reverse(ListNode head) {

        ListNode prev = null;

        while (head != null) {

            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }

        return prev;
    }
}
```

---

## Algorithm

1. Find middle.
2. Reverse second half.
3. Merge both halves alternately.

---

## Time Complexity

```text
O(N)
```

## Space Complexity

```text
O(1)
```

---

## Pattern to Identify

```text
Find Middle
+
Reverse
+
Merge
```

---

## Interview Explanation

> The required ordering suggests that nodes must be taken alternately from the front and back. I first locate the middle of the list, reverse the second half, and then merge the two halves alternately. This produces the required arrangement in O(N) time and O(1) extra space.

---

# Problem 5: 328. Odd Even Linked List

## Problem Understanding

Group nodes by position:

```text
Odd indices first
Then even indices
```

Example:

```text
1 → 2 → 3 → 4 → 5

Output: 1 → 3 → 5 → 2 → 4
```

---

# Brute Force Approach

Store odd and even nodes separately.

### Complexity

```text
Time: O(N)
Space: O(N)
```

---

# Most Efficient Approach

Maintain:

```text
odd chain
even chain
```

Reconnect at the end.

---

## Java Code

```java
class Solution {

    public ListNode oddEvenList(ListNode head) {

        if (head == null)
            return null;

        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;

        while (even != null &&
               even.next != null) {

            odd.next = even.next;
            odd = odd.next;

            even.next = odd.next;
            even = even.next;
        }

        odd.next = evenHead;

        return head;
    }
}
```

---

## Algorithm

1. Maintain odd pointer.
2. Maintain even pointer.
3. Separate odd/even chains.
4. Connect odd chain to even chain.
5. Return head.

---

## Time Complexity

```text
O(N)
```

## Space Complexity

```text
O(1)
```

---

## Pattern to Identify

```text
Split Into Multiple Chains
Then Reconnect
```

---

## Interview Explanation

> The nodes do not need sorting; they only need regrouping based on position. I maintain separate odd and even chains while traversing the list. After processing all nodes, I connect the odd chain to the head of the even chain. This rearranges the list in O(N) time using O(1) extra space.

---

# Pattern Summary

| Problem                   | Core Idea                | Time | Space |
| ------------------------- | ------------------------ | ---- | ----- |
| 24. Swap Nodes in Pairs   | Pair-wise Re-linking     | O(N) | O(1)  |
| 61. Rotate List           | Circular List Trick      | O(N) | O(1)  |
| 86. Partition List        | Two Dummy Lists          | O(N) | O(1)  |
| 143. Reorder List         | Middle + Reverse + Merge | O(N) | O(1)  |
| 328. Odd Even Linked List | Split & Reconnect        | O(N) | O(1)  |

# Quick Identification Rule

```text
Swap Adjacent Nodes
    → Pointer Re-linking

Rotate List
    → Circular List

Partition Around Value
    → Two Dummy Lists

Front + Back Alternation
    → Middle + Reverse + Merge

Group Nodes by Category/Position
    → Split Chains + Reconnect
```

### Core Interview Takeaway

```text
Most linked-list rearrangement problems are solved by:

1. Splitting the list
2. Modifying links
3. Reconnecting parts carefully

Always think in terms of pointers, not values.
```