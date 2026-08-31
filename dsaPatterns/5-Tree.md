III. Tree Traversal Patterns (DFS & BFS)	


Pattern 12: Level Order Traversal

These three problems are all solved using the **Breadth-First Search (BFS) / Level Order Traversal** pattern with a **Queue**. The only difference is **what you do with the nodes after processing each level**.

---

# 102. Binary Tree Level Order Traversal

## 1. Problem Understanding (Short)

The problem asks us to traverse the binary tree **level by level**, starting from the root. All nodes belonging to the same level should be grouped together in a separate list, and the final result should contain these lists in top-to-bottom order.

The main challenge is to identify where one level ends and the next level begins.

---

## 2. Brute Force Approach (Summary)

A brute force solution would first calculate the height of the tree and then recursively print all nodes at every level from `1` to `height`.

### Time Complexity

* **O(N × H)**
* Worst Case (Skewed Tree): **O(N²)**

### Space Complexity

* **O(H)** (Recursion Stack)

### Why it is not Optimal?

Every level requires traversing the tree again, causing repeated work.

---

## 3. Most Efficient Approach

### Intuition

Use a **Queue** to perform **Breadth-First Search (BFS)**.

* Push the root into the queue.
* Before processing a level, record the queue size.
* Process exactly those many nodes.
* Their children automatically become the next level.

This naturally separates every level.

### Java Code

```java
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();

        if(root == null)
            return ans;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){

            int size = q.size();
            List<Integer> level = new ArrayList<>();

            while(size-- > 0){

                TreeNode node = q.poll();

                level.add(node.val);

                if(node.left != null)
                    q.offer(node.left);

                if(node.right != null)
                    q.offer(node.right);
            }

            ans.add(level);
        }

        return ans;
    }
}
```

### Time Complexity

**O(N)**

### Space Complexity

**O(N)**

---

## 4. Algorithm

1. If the root is null, return an empty list.
2. Initialize a queue and insert the root.
3. While the queue is not empty:

   * Store the current queue size.
   * Create a new list for the current level.
   * Process exactly `size` nodes.
   * Add their values to the current level.
   * Push their left and right children into the queue.
4. Add the current level to the answer.
5. Return the final list.

---

## 5. Pattern to Identify and Remember (Short)

**Pattern:** BFS (Level Order Traversal)

**Remember:** Whenever the question says:

* Level by level
* Same depth
* Distance from root

Think **Queue + BFS**.

---

## 6. Interview Explanation

"I first considered traversing the tree level by level using recursion after finding the tree height, but that would repeatedly visit the same nodes, resulting in O(N²) time in the worst case. A better approach is to use Breadth-First Search with a queue. The queue naturally processes nodes in level order. Before processing each level, I store the queue size, which represents the number of nodes in the current level. I process exactly those nodes, collect their values, and enqueue their children for the next iteration. This ensures every node is visited exactly once, giving O(N) time complexity and O(N) auxiliary space."

---

# 103. Binary Tree Zigzag Level Order Traversal

## 1. Problem Understanding (Short)

Traverse the tree level by level, but alternate the traversal direction:

* Level 1 → Left to Right
* Level 2 → Right to Left
* Level 3 → Left to Right

The output should reflect this zigzag ordering.

---

## 2. Brute Force Approach (Summary)

Perform normal level-order traversal.

After every alternate level, reverse the collected list before adding it to the answer.

### Time Complexity

**O(N)**

### Space Complexity

**O(N)**

### Why Improve?

Although reversing is acceptable, we can directly place elements in the correct positions while processing the level.

---

## 3. Most Efficient Approach

### Intuition

The BFS traversal remains the same.

The only difference is how values are stored.

* Maintain a boolean `leftToRight`.
* Create a list of size `levelSize`.
* Place each node at:

  * index = `i` (Left to Right)
  * index = `size - 1 - i` (Right to Left)

This avoids reversing.

### Java Code

```java
class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();

        if(root == null)
            return ans;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        boolean leftToRight = true;

        while(!q.isEmpty()){

            int size = q.size();
            List<Integer> level = new ArrayList<>(Collections.nCopies(size,
            0));

            for(int i = 0; i < size; i++){

                TreeNode node = q.poll();

                int index = leftToRight ? i : size - 1 - i;
                level.set(index, node.val);

                if(node.left != null)
                    q.offer(node.left);

                if(node.right != null)
                    q.offer(node.right);
            }

            leftToRight = !leftToRight;
            ans.add(level);
        }

        return ans;
    }
}
```

### Time Complexity

**O(N)**

### Space Complexity

**O(N)**

---

## 4. Algorithm

1. Initialize BFS queue.
2. Maintain a boolean flag `leftToRight`.
3. Process each level.
4. Insert each node at the appropriate index.
5. Toggle the direction after each level.
6. Return the result.

---

## 5. Pattern to Identify and Remember (Short)

**Pattern:** BFS + Direction Toggle

**Remember:**

Whenever the question says:

* Zigzag
* Spiral
* Alternate direction

Think:

**Queue + Boolean Direction Flag**

---

## 6. Interview Explanation

"The traversal remains identical to standard level-order traversal using BFS. The only difference is the order in which values are stored for each level. Instead of reversing every alternate level, I maintain a boolean flag to track the traversal direction. For left-to-right traversal, I place elements at increasing indices, and for right-to-left traversal, I place them at decreasing indices. This avoids the extra reversal step while maintaining O(N) time complexity."

---

# 199. Binary Tree Right Side View

## 1. Problem Understanding (Short)

Return the nodes visible when looking at the binary tree from the **right side**.

For every level, only the **rightmost node** should appear in the answer.

---

## 2. Brute Force Approach (Summary)

Traverse every level, store all nodes, and then select the last node from each level.

### Time Complexity

**O(N)**

### Space Complexity

**O(N)**

---

## 3. Most Efficient Approach

### Intuition

Perform normal BFS.

For each level:

* Process all nodes.
* The last node processed at that level is the rightmost visible node.

Simply add it to the answer.

### Java Code

```java
class Solution {
    public List<Integer> rightSideView(TreeNode root) {

        List<Integer> ans = new ArrayList<>();

        if(root == null)
            return ans;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){

            int size = q.size();

            for(int i = 0; i < size; i++){

                TreeNode node = q.poll();

                if(i == size - 1)
                    ans.add(node.val);

                if(node.left != null)
                    q.offer(node.left);

                if(node.right != null)
                    q.offer(node.right);
            }
        }

        return ans;
    }
}
```

### Time Complexity

**O(N)**

### Space Complexity

**O(N)**

---

## 4. Algorithm

1. Return an empty list if the root is null.
2. Perform BFS using a queue.
3. For each level:

   * Process all nodes.
   * If the current node is the last node of the level, add its value to the answer.
   * Enqueue its children.
4. Return the final list.

---

## 5. Pattern to Identify and Remember (Short)

**Pattern:** BFS + Last Node of Every Level

**Remember:**

Whenever the question asks:

* Right view
* Left view
* Top view (with modifications)
* Bottom view (with modifications)

Think about **processing the tree level by level** and selecting specific nodes based on their position within each level.

---

## 6. Interview Explanation

"I used Breadth-First Search because it naturally processes the tree one level at a time. For each level, I know the total number of nodes using the queue size. While processing the level, I identify the last node, which represents the rightmost visible node from that level, and add it to the result. Since every node is visited exactly once, the solution runs in O(N) time with O(N) auxiliary space due to the queue."


public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

Both of these problems are direct applications of **Breadth-First Search (BFS) / Level Order Traversal**. The traversal logic remains the same as LeetCode 102; only the computation performed at each level changes.

---

# 515. Find Largest Value in Each Tree Row

## 1. Problem Understanding (Short)

The problem asks us to find the **largest value at every level** of a binary tree. We need to traverse the tree level by level and determine the maximum value among all nodes in each level.

The final output is a list where each element represents the largest value of a corresponding tree level.

---

## 2. Brute Force Approach (Summary)

A brute-force approach is to first determine the height of the tree and then recursively visit each level separately to find its maximum value.

### Time Complexity

* **O(N × H)**
* Worst Case (Skewed Tree): **O(N²)**

### Space Complexity

* **O(H)** (Recursion Stack)

### Why it is not Optimal?

Each level requires traversing parts of the tree again, leading to unnecessary repeated work.

---

## 3. Most Efficient Approach

### Intuition

Use **Breadth-First Search (BFS)** to process one level at a time.

For every level:

* Initialize the maximum value as `Integer.MIN_VALUE`.
* Visit every node in the current level.
* Update the maximum whenever a larger value is found.
* After processing the level, add the maximum to the answer.

Since every node is visited exactly once, this is the optimal solution.

### Java Code

```java
class Solution {
    public List<Integer> largestValues(TreeNode root) {

        List<Integer> ans = new ArrayList<>();

        if(root == null)
            return ans;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){

            int size = q.size();
            int max = Integer.MIN_VALUE;

            while(size-- > 0){

                TreeNode node = q.poll();

                max = Math.max(max, node.val);

                if(node.left != null)
                    q.offer(node.left);

                if(node.right != null)
                    q.offer(node.right);
            }

            ans.add(max);
        }

        return ans;
    }
}
```

### Time Complexity

**O(N)**

### Space Complexity

**O(N)**

---

## 4. Algorithm

1. Return an empty list if the root is null.
2. Initialize a queue and insert the root.
3. While the queue is not empty:

   * Store the current level size.
   * Initialize `max = Integer.MIN_VALUE`.
   * Process every node in the current level.
   * Update the maximum value.
   * Add the children to the queue.
4. Store the maximum value of the level.
5. Return the answer.

---

## 5. Pattern to Identify and Remember (Short)

**Pattern:** BFS + Level-wise Aggregation

**Remember:**

Whenever the question asks for:

* Largest value at each level
* Smallest value at each level
* Average of each level
* Sum of each level

Think:

**Level Order Traversal + Compute a statistic for every level.**

---

## 6. Interview Explanation

"I used Breadth-First Search because it naturally processes the tree level by level. For each level, I initialize a variable to store the maximum value and update it while visiting every node in that level. After all nodes of the current level are processed, I add the maximum to the result. Since each node is visited exactly once, the solution runs in O(N) time with O(N) auxiliary space."

---

# 1161. Maximum Level Sum of a Binary Tree

## 1. Problem Understanding (Short)

The problem asks us to find the **level whose node values have the maximum sum**.

Levels are **1-indexed**, so instead of returning the maximum sum itself, we return the **level number** with the highest sum. If multiple levels have the same maximum sum, return the smallest level number.

---

## 2. Brute Force Approach (Summary)

A brute-force solution would calculate the tree height and recursively compute the sum for every level separately.

### Time Complexity

* **O(N × H)**
* Worst Case: **O(N²)**

### Space Complexity

* **O(H)**

### Why it is not Optimal?

The tree is traversed multiple times, making the solution inefficient for large trees.

---

## 3. Most Efficient Approach

### Intuition

Perform a normal **Level Order Traversal (BFS)**.

For each level:

* Compute the sum of all node values.
* Compare it with the maximum sum found so far.
* If the current sum is larger, update both the maximum sum and the corresponding level number.

Since BFS already separates nodes by level, no additional traversal is required.

### Java Code

```java
class Solution {
    public int maxLevelSum(TreeNode root) {

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        int maxSum = Integer.MIN_VALUE;
        int answerLevel = 1;
        int currentLevel = 1;

        while(!q.isEmpty()){

            int size = q.size();
            int sum = 0;

            while(size-- > 0){

                TreeNode node = q.poll();

                sum += node.val;

                if(node.left != null)
                    q.offer(node.left);

                if(node.right != null)
                    q.offer(node.right);
            }

            if(sum > maxSum){
                maxSum = sum;
                answerLevel = currentLevel;
            }

            currentLevel++;
        }

        return answerLevel;
    }
}
```

### Time Complexity

**O(N)**

### Space Complexity

**O(N)**

---

## 4. Algorithm

1. Initialize a queue with the root node.
2. Set `currentLevel = 1`.
3. While the queue is not empty:

   * Store the current level size.
   * Initialize `sum = 0`.
   * Process every node in the current level.
   * Add each node's value to the sum.
   * Enqueue the children.
4. Compare the current level sum with the maximum sum.
5. If it is larger, update the maximum sum and answer level.
6. Increment the level counter.
7. Return the level having the maximum sum.

---

## 5. Pattern to Identify and Remember (Short)

**Pattern:** BFS + Level-wise Sum Tracking

**Remember:**

Whenever the question asks:

* Maximum level sum
* Minimum level sum
* Return a level based on a computed value

Think:

**Level Order Traversal + Maintain the best level while processing each level.**

---

## 6. Interview Explanation

"I used Breadth-First Search because it naturally groups nodes by their depth. While processing each level, I compute the sum of all node values and compare it with the maximum sum encountered so far. If the current sum is larger, I update both the maximum sum and the corresponding level number. Since every node is visited exactly once and each level is processed independently, the solution achieves O(N) time complexity with O(N) auxiliary space."

---

## **Quick Revision**

| Problem                            | BFS Operation Per Level                                                 |
| ---------------------------------- | ----------------------------------------------------------------------- |
| **102. Level Order Traversal**     | Store all node values                                                   |
| **103. Zigzag Level Order**        | Store values in alternating order                                       |
| **199. Right Side View**           | Store the last node of each level                                       |
| **515. Largest Value in Each Row** | Store the maximum value of each level                                   |
| **1161. Maximum Level Sum**        | Compute the sum of each level and return the level with the maximum sum |

### **Memory Trick**

All five problems follow the exact same BFS template:

```text
Queue
    ↓
Process one level
    ↓
Compute something for that level
    ↓
Store the result
    ↓
Move to the next level
```

The **only difference** is **what information you compute or store while processing each level**. This makes them excellent examples of the **BFS Level Order Traversal** pattern.



----------------------------------------------------------------------------------------------
Pattern 13: Recursive Preorder Traversal
----------------------------------------------------------------------------------------------

These three problems use **Depth-First Search (DFS)** with recursion, but each applies it differently:

* **100. Same Tree** → Compare two trees node by node.
* **101. Symmetric Tree** → Compare the left and right subtrees as mirror images.
* **105. Construct Binary Tree from Preorder and Inorder Traversal** → Recursively build the tree using traversal properties.

---

# 100. Same Tree

## 1. Problem Understanding (Short)

The problem asks us to determine whether two binary trees are **identical**. Two trees are considered the same if they have the **same structure** and the **same node values** at every corresponding position.

The challenge is to compare both trees simultaneously while traversing them.

---

## 2. Brute Force Approach (Summary)

Traverse both trees separately, store their traversals in lists (including null markers), and compare the lists.

### Time Complexity

**O(N)**

### Space Complexity

**O(N)**

### Why it is not Optimal?

Extra space is used to store traversals. Instead, both trees can be compared directly during traversal without additional storage.

---

## 3. Most Efficient Approach

### Intuition

Traverse both trees simultaneously using recursion.

For every pair of corresponding nodes:

* If both are `null`, they are identical.
* If only one is `null`, they differ.
* If their values differ, return `false`.
* Otherwise, recursively compare their left and right subtrees.

### Java Code

```java
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {

        if(p == null && q == null)
            return true;

        if(p == null || q == null)
            return false;

        if(p.val != q.val)
            return false;

        return isSameTree(p.left, q.left) &&
               isSameTree(p.right, q.right);
    }
}
```

### Time Complexity

**O(N)**

### Space Complexity

**O(H)**

(H = Height of the tree)

---

## 4. Algorithm

1. If both nodes are null, return true.
2. If only one node is null, return false.
3. Compare the node values.
4. Recursively compare the left children.
5. Recursively compare the right children.
6. Return true only if both comparisons are true.

---

## 5. Pattern to Identify and Remember (Short)

**Pattern:** DFS + Simultaneous Tree Traversal

**Remember:**

Whenever the problem asks:

* Same tree
* Compare two trees
* Check identical structure

Think:

**Recursively compare corresponding nodes.**

---

## 6. Interview Explanation

"I recursively traverse both trees at the same time. At every step, I first check whether both nodes are null, then whether only one is null, and finally whether their values match. If all these conditions are satisfied, I recursively compare their left and right subtrees. Since every corresponding node is visited only once, the solution runs in O(N) time with O(H) recursion stack space."

---

# 101. Symmetric Tree

## 1. Problem Understanding (Short)

The problem asks us to determine whether a binary tree is **symmetric around its center**. The left subtree should be a mirror image of the right subtree.

The comparison is not between nodes in the same position but between mirror positions.

---

## 2. Brute Force Approach (Summary)

Create the mirror image of one subtree and compare it with the other subtree.

### Time Complexity

**O(N)**

### Space Complexity

**O(N)**

### Why it is not Optimal?

Creating a mirrored tree requires extra memory. We can directly compare mirror positions using recursion.

---

## 3. Most Efficient Approach

### Intuition

Compare two nodes recursively.

Mirror condition:

* Left node value = Right node value
* Left's left subtree ↔ Right's right subtree
* Left's right subtree ↔ Right's left subtree

### Java Code

```java
class Solution {

    public boolean isMirror(TreeNode left, TreeNode right){

        if(left == null && right == null)
            return true;

        if(left == null || right == null)
            return false;

        if(left.val != right.val)
            return false;

        return isMirror(left.left, right.right) &&
               isMirror(left.right, right.left);
    }

    public boolean isSymmetric(TreeNode root) {

        if(root == null)
            return true;

        return isMirror(root.left, root.right);
    }
}
```

### Time Complexity

**O(N)**

### Space Complexity

**O(H)**

---

## 4. Algorithm

1. Compare the left and right subtrees.
2. If both nodes are null, return true.
3. If only one is null, return false.
4. Compare their values.
5. Compare:

   * Left.left with Right.right
   * Left.right with Right.left
6. Return true if both comparisons succeed.

---

## 5. Pattern to Identify and Remember (Short)

**Pattern:** DFS + Mirror Traversal

**Remember:**

Whenever the problem mentions:

* Symmetric
* Mirror
* Reflection

Think:

**Compare opposite children recursively.**

---

## 6. Interview Explanation

"Instead of comparing nodes in the same position, I compare nodes in mirror positions. For every recursive call, I verify that both node values are equal and recursively compare the left child of one subtree with the right child of the other, and vice versa. This directly checks mirror symmetry without creating an additional mirrored tree, resulting in O(N) time complexity."

---

# 105. Construct Binary Tree from Preorder and Inorder Traversal

## 1. Problem Understanding (Short)

The problem provides the **preorder** and **inorder** traversals of a binary tree. We need to reconstruct the original binary tree and return its root.

The challenge is identifying how the two traversals uniquely define the tree.

---

## 2. Brute Force Approach (Summary)

For each recursive call:

* Take the root from preorder.
* Search linearly for its position in inorder.
* Recursively build the left and right subtrees.

### Time Complexity

**O(N²)**

### Space Complexity

**O(H)**

### Why it is not Optimal?

Searching for the root in the inorder array during every recursive call results in repeated linear scans.

---

## 3. Most Efficient Approach

### Intuition

Key observations:

* **Preorder:** Root → Left → Right
* The first element in preorder is always the current root.
* In inorder:

  * Left of the root belongs to the left subtree.
  * Right of the root belongs to the right subtree.

To avoid repeated searches, store every inorder value and its index in a `HashMap`.

### Java Code

```java
class Solution {

    int preorderIndex = 0;
    HashMap<Integer, Integer> map = new HashMap<>();

    public TreeNode build(int[] preorder, int left, int right){

        if(left > right)
            return null;

        int rootValue = preorder[preorderIndex++
        ];
        TreeNode root = new TreeNode(rootValue);

        int inorderIndex = map.get(rootValue);

        root.left = build(preorder, left, inorderIndex - 1);
        root.right = build(preorder, inorderIndex + 1, right);

        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        for(int i = 0; i < inorder.length; i++)
            map.put(inorder[i
        ], i);

        return build(preorder,
        0, inorder.length - 1);
    }
}
```

### Time Complexity

**O(N)**

### Space Complexity

**O(N)**

---

## 4. Algorithm

1. Store each inorder value and its index in a HashMap.
2. Maintain a global preorder index.
3. Pick the current preorder element as the root.
4. Find its position in the inorder array using the HashMap.
5. Recursively construct the left subtree.
6. Recursively construct the right subtree.
7. Return the constructed root.

---

## 5. Pattern to Identify and Remember (Short)

**Pattern:** DFS + Divide and Conquer + HashMap

**Remember:**

Whenever the problem provides:

* Preorder + Inorder
* Tree construction
* Recursive partitioning

Think:

* **Preorder gives the root.**
* **Inorder splits the tree.**
* **HashMap avoids repeated searching.**

---

## 6. Interview Explanation

"The key observation is that preorder traversal always gives the current root first, while inorder traversal tells us how the tree is divided into left and right subtrees. I first preprocess the inorder array into a HashMap to enable O(1) index lookups. During recursion, I pick the current root from preorder, find its position in the inorder traversal, and recursively build the left and right subtrees using the corresponding inorder ranges. Since each node is processed exactly once and every lookup is constant time, the overall complexity is O(N) with O(N) additional space for the HashMap and recursion stack."

---

## **Quick Revision**

| Problem                        | DFS Operation                                         |
| ------------------------------ | ----------------------------------------------------- |
| **100. Same Tree**             | Compare corresponding nodes of two trees              |
| **101. Symmetric Tree**        | Compare mirror positions of left and right subtrees   |
| **105. Construct Binary Tree** | Build the tree recursively using preorder and inorder |

### **Memory Trick**

* **100:** Compare **same ↔ same** nodes.
* **101:** Compare **left ↔ right** mirror nodes.
* **105:** **Preorder picks the root**, **Inorder splits the tree**.


----------------------------------------------------------------------------------------------
114. Flatten Binary Tree to Linked List
----------------------------------------------------------------------------------------------
# 94. Binary Tree Inorder Traversal

## 1. Problem Understanding

Given the root of a binary tree, return the **inorder traversal** of its nodes' values.

**Inorder Traversal Order**

> **Left → Root → Right**

Example:

```
        1
         \
          2
         /
        3

Output: [
    1,
    3,
    2
]
```

---

# 2. Brute Force Approach (Recursive DFS)

### Intuition

The definition of inorder traversal itself is recursive.

1. Traverse left subtree.
2. Visit current node.
3. Traverse right subtree.

Since every node is visited exactly once, recursion naturally solves the problem.

### Why it works

Every subtree follows the same inorder rule.

### Time Complexity

**O(N)**

### Space Complexity

**O(H)**

(H = tree height)

Worst Case

```
O(N)
```

Skewed tree.

Balanced tree

```
O(log N)
```

---

# 3. Most Efficient Approach (Iterative using Stack)

### Intuition

Recursion internally uses a stack.

Instead of recursion, simulate it using an explicit stack.

Algorithm:

* Go as left as possible.
* Push every node.
* Pop node.
* Visit it.
* Move to right child.

Repeat until stack becomes empty.

This avoids recursive function calls.

---

# 4. Java Solution

```java
class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();

        TreeNode curr = root;

        while (curr != null || !stack.isEmpty()) {

            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }

            curr = stack.pop();
            ans.add(curr.val);

            curr = curr.right;
        }

        return ans;
    }
}
```

---

# 5. Algorithm

1. Create an empty stack.
2. Start from root.
3. Push all left nodes.
4. Pop node.
5. Add value.
6. Move to right child.
7. Repeat until stack becomes empty.

---

# 6. Pattern to Identify and Remember

### Pattern

✅ DFS + Stack

Recognition:

* Inorder
* Preorder
* Postorder
* Tree traversal

Whenever recursion can be replaced using stack.

---

# 7. Complexity Analysis

Time

```
O(N)
```

Space

```
O(H)
```

---

# 8. Interview Explanation

"I first considered recursive DFS since inorder traversal is naturally recursive. However, recursion uses the call stack. To avoid recursion, I simulated the same process using an explicit stack. I repeatedly pushed all left children, processed the node, then explored its right subtree. Every node is pushed and popped exactly once, giving O(N) time and O(H) auxiliary space."

---

# 98. Validate Binary Search Tree

## 1. Problem Understanding

Determine whether a binary tree is a valid BST.

BST Property:

* Left subtree < node
* Right subtree > node

This property must hold for **every node**, not just immediate children.

---

# 2. Brute Force Approach

### Intuition

For every node

* Find maximum in left subtree.
* Find minimum in right subtree.

Check

```
max(left) < node < min(right)
```

Repeat recursively.

### Why it works

Directly verifies BST definition.

### Complexity

Time

```
O(N²)
```

Worst case.

Space

```
O(H)
```

---

# 3. Most Efficient Approach (Range Validation)

### Intuition

Each node has a valid value range.

Example

```
        8
       / \
      4  12
```

Node 4

```
(-∞,
8)
```

Node 12

```
(8,+∞)
```

As we go down,

Left child

```
(min,node.val)
```

Right child

```
(node.val,max)
```

If any node violates the range

Return false.

---

# 4. Java Solution

```java
class Solution {

    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long min, long max) {

        if (node == null)
            return true;

        if (node.val <= min || node.val >= max)
            return false;

        return validate(node.left, min, node.val) &&
               validate(node.right, node.val, max);
    }
}
```

---

# 5. Algorithm

1. Start with range (-∞,+∞).
2. Check current node.
3. If outside range return false.
4. Left child gets upper bound.
5. Right child gets lower bound.
6. Continue recursively.
7. Return true if all nodes satisfy ranges.

---

# 6. Pattern to Identify

Pattern

✅ DFS + Bounds

Recognition

Whenever

* Validate BST
* BST property
* Ancestor constraints

Use min-max boundaries.

---

# 7. Complexity

Time

```
O(N)
```

Space

```
O(H)
```

---

# 8. Interview Explanation

"A common mistake is comparing only a node with its immediate children, which can miss violations deeper in the tree. Instead, I propagate valid minimum and maximum bounds from ancestors. Every node must lie strictly within its allowed range. Each node is visited once, resulting in O(N) time and O(H) recursion stack space."

---

# 173. Binary Search Tree Iterator

## 1. Problem Understanding

Implement an iterator that returns BST elements in sorted order.

Functions

```
BSTIterator(root)

next()

hasNext()
```

Requirements

* next()

Average

```
O(1)
```

* Space

```
O(H)
```

---

# 2. Brute Force Approach

### Intuition

Perform inorder traversal.

Store every node in list.

Return list elements one by one.

### Complexity

Time

```
O(N)
```

Preprocessing.

Space

```
O(N)
```

Not acceptable.

---

# 3. Most Efficient Approach (Lazy Inorder Traversal)

### Intuition

Instead of storing all nodes,

Only store the path to the next smallest node.

Maintain a stack.

Initially

Push every left child.

Whenever next()

* Pop top.
* Push left chain of right subtree.

This keeps only necessary nodes.

---

# 4. Java Solution

```java
class BSTIterator {

    private Stack<TreeNode> stack = new Stack<>();

    public BSTIterator(TreeNode root) {
        pushLeft(root);
    }

    private void pushLeft(TreeNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }

    public int next() {
        TreeNode node = stack.pop();

        if (node.right != null)
            pushLeft(node.right);

        return node.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }
}
```

---

# 5. Algorithm

1. Push all left nodes from root.
2. `next()`

   * Pop top node.
   * Store value.
   * Push all left nodes from its right subtree.
3. `hasNext()`

   * Return whether the stack is non-empty.

---

# 6. Pattern to Identify

Pattern

✅ Controlled DFS / Lazy Inorder Traversal

Recognition

Whenever

* Iterator
* Streaming traversal
* Return one element at a time
* Average O(1)
* O(H) memory

Think of maintaining the traversal state with a stack instead of generating the full traversal upfront.

---

# 7. Complexity Analysis

* **Constructor:** O(H) time to push the initial left path.
* **next():** Amortized **O(1)** time. Although a single call may push several nodes, each node is pushed and popped exactly once across the entire traversal.
* **hasNext():** O(1) time.
* **Space:** O(H), where H is the height of the tree.

---

# 8. Interview Explanation

"I first considered performing a complete inorder traversal and storing the values, but that requires O(N) extra space. Since the problem asks for an iterator with O(H) space and average O(1) `next()`, I perform a lazy inorder traversal. I keep a stack containing the path to the next smallest element. During `next()`, I pop the current node and, if it has a right child, push the leftmost path of that right subtree. Each node is pushed and popped exactly once, so the amortized time for `next()` is O(1) while using only O(H) auxiliary space."

---

# Pattern Summary

| Problem                           | Pattern                        | Key Idea                                                                 |
| --------------------------------- | ------------------------------ | ------------------------------------------------------------------------ |
| 94. Binary Tree Inorder Traversal | DFS + Stack                    | Simulate recursive inorder traversal iteratively                         |
| 98. Validate Binary Search Tree   | DFS + Bounds                   | Carry valid `(min, max)` range down the tree                             |
| 173. Binary Search Tree Iterator  | Lazy Inorder Traversal + Stack | Maintain only the path to the next smallest node for efficient iteration |


# 230. Kth Smallest Element in a BST

## 1. Problem Understanding

Given the root of a **Binary Search Tree (BST)** and an integer **k**, return the **kth smallest** element in the BST.

**Key Observation:**
An **inorder traversal** of a BST visits nodes in **sorted (ascending) order**.

Example:

```text
        5
      /   \
     3     6
    / \
   2   4
  /
 1

Inorder: 1,
2,
3,
4,
5,
6

k = 3
Answer = 3
```

---

# 2. Brute Force Approach

### Intuition

Perform an inorder traversal and store all values in a list.

Since inorder traversal of a BST is sorted, simply return the `(k-1)`th element.

### Why it works

BST inorder traversal always produces sorted values.

### Time Complexity

**O(N)**

### Space Complexity

**O(N)**

(extra list)

---

# 3. Most Efficient Approach (Inorder + Counter)

### Intuition

We don't need to store every node.

Traverse inorder while maintaining a counter.

* Visit left
* Increment count
* If count == k → return node value
* Visit right

Since inorder is sorted, the kth visited node is the answer.

---

# 4. Java Solution

```java
class Solution {

    private int count = 0;
    private int answer = 0;

    public int kthSmallest(TreeNode root, int k) {
        inorder(root, k);
        return answer;
    }

    private void inorder(TreeNode node, int k) {

        if (node == null)
            return;

        inorder(node.left, k);

        count++;

        if (count == k) {
            answer = node.val;
            return;
        }

        inorder(node.right, k);
    }
}
```

---

# 5. Algorithm

1. Initialize count = 0.
2. Perform inorder traversal.
3. Increment count after visiting node.
4. When count == k, store answer.
5. Return answer.

---

# 6. Pattern to Identify and Remember

### Pattern

✅ BST + Inorder Traversal

Recognition keywords:

* kth smallest
* kth largest
* sorted order
* BST

Remember:

> BST + Inorder = Sorted Array

---

# 7. Complexity Analysis

Time:

**O(N)**

Space:

**O(H)**

(H = tree height)

---

# 8. Interview Explanation

"I used the property that an inorder traversal of a BST produces nodes in ascending order. Instead of storing all values, I maintain a counter during the traversal. When the counter reaches k, I record the current node's value. This avoids the extra O(N) list and uses only the recursion stack, giving O(N) time and O(H) space."

---

# 501. Find Mode in Binary Search Tree

## 1. Problem Understanding

Return the value(s) that occur **most frequently** in a BST.

There may be multiple modes.

Example:

```text
      2
     / \
    1   2

Mode = [
    2
]
```

---

# 2. Brute Force Approach

### Intuition

Use a HashMap.

* Traverse tree.
* Count frequencies.
* Find maximum frequency.
* Collect all values having maximum frequency.

### Complexity

Time

**O(N)**

Space

**O(N)**

---

# 3. Most Efficient Approach (Inorder Traversal)

### Intuition

BST inorder traversal produces values in sorted order.

Equal values appear consecutively.

Maintain:

* previous node value
* current frequency
* maximum frequency

Update frequencies while traversing.

No HashMap required.

---

# 4. Java Solution

```java
class Solution {

    private Integer prev = null;
    private int count = 0;
    private int maxCount = 0;
    private List<Integer> result = new ArrayList<>();

    public int[] findMode(TreeNode root) {
        inorder(root);

        int[] ans = new int[result.size()
        ];
        for (int i = 0; i < result.size(); i++)
            ans[i
        ] = result.get(i);

        return ans;
    }

    private void inorder(TreeNode node) {

        if (node == null)
            return;

        inorder(node.left);

        if (prev == null || prev != node.val)
            count = 1;
        else
            count++;

        if (count > maxCount) {
            maxCount = count;
            result.clear();
            result.add(node.val);
        } else if (count == maxCount) {
            result.add(node.val);
        }

        prev = node.val;

        inorder(node.right);
    }
}
```

---

# 5. Algorithm

1. Perform inorder traversal.
2. Compare current value with previous.
3. Update frequency.
4. Update maximum frequency.
5. Store all modes.
6. Return array.

---

# 6. Pattern to Identify

Pattern

✅ Inorder Traversal + Frequency Counting

Recognition:

* BST
* Frequency
* Consecutive duplicates
* Mode

Whenever inorder naturally groups equal values together.

---

# 7. Complexity

Time

**O(N)**

Space

**O(H)**

(No HashMap required; excluding the output array.)

---

# 8. Interview Explanation

"Instead of using a HashMap, I leveraged the BST property that inorder traversal visits equal values consecutively. I tracked the previous value, current frequency, and maximum frequency. Whenever the frequency exceeded the maximum, I updated the result list. This achieves O(N) time while using only O(H) auxiliary space."

---

# 530. Minimum Absolute Difference in BST

## 1. Problem Understanding

Given a BST, return the minimum absolute difference between the values of any two nodes.

Example:

```text
        4
      /   \
     2     6
    / \
   1   3

Minimum Difference = 1
```

---

# 2. Brute Force Approach

### Intuition

Store all node values.

Compare every pair.

Keep minimum difference.

### Complexity

Time

**O(N²)**

Space

**O(N)**

Very inefficient.

---

# 3. Most Efficient Approach (Inorder Traversal)

### Intuition

BST inorder traversal gives sorted values.

In a sorted sequence, the minimum difference is always between **adjacent elements**.

Example:

```text
1 3 5 10

Need only compare

1-3
3-5
5-10
```

No need to compare every pair.

Maintain:

* previous value
* minimum difference

---

# 4. Java Solution

```java
class Solution {

    private Integer prev = null;
    private int minDiff = Integer.MAX_VALUE;

    public int getMinimumDifference(TreeNode root) {
        inorder(root);
        return minDiff;
    }

    private void inorder(TreeNode node) {

        if (node == null)
            return;

        inorder(node.left);

        if (prev != null)
            minDiff = Math.min(minDiff, node.val - prev);

        prev = node.val;

        inorder(node.right);
    }
}
```

---

# 5. Algorithm

1. Initialize previous as null.
2. Perform inorder traversal.
3. Compare current value with previous.
4. Update minimum difference.
5. Update previous value.
6. Return minimum difference.

---

# 6. Pattern to Identify

Pattern

✅ BST + Inorder Traversal + Previous Node

Recognition:

* BST
* Minimum difference
* Closest values
* Sorted order

Whenever the problem asks for relationships between nearby values in a BST, think of inorder traversal.

---

# 7. Complexity Analysis

Time:

**O(N)**

Space:

**O(H)**

---

# 8. Interview Explanation

"The key observation is that an inorder traversal of a BST produces a sorted sequence. In a sorted sequence, the minimum absolute difference must occur between adjacent elements. Therefore, I traverse the tree inorder, keep track of the previous visited value, and update the minimum difference at each step. This visits each node once, resulting in O(N) time and O(H) recursion stack space."

---

# Pattern Summary

| Problem                                 | Pattern                      | Key Idea                                                                        |
| --------------------------------------- | ---------------------------- | ------------------------------------------------------------------------------- |
| 230. Kth Smallest Element in a BST      | BST + Inorder Traversal      | Inorder visits nodes in ascending order; stop at the kth node.                  |
| 501. Find Mode in Binary Search Tree    | Inorder + Frequency Counting | Consecutive equal values in inorder allow frequency counting without a HashMap. |
| 530. Minimum Absolute Difference in BST | Inorder + Previous Node      | Compare each node only with the previously visited node in sorted order.        |



----------------------------------------------------------------------------------------------
Pattern 15: Recursive Postorder Traversal
----------------------------------------------------------------------------------------------
# Pattern 15: Recursive Postorder Traversal

**Core Idea:**

Postorder traversal processes a node **after** processing both of its children.

**Traversal Order**

```text
Left → Right → Root
```

This pattern is useful when the result for a node depends on information computed from both its left and right subtrees.

Typical problems:

* Height of a tree
* Balance checking
* Diameter
* Maximum path sum
* Tree DP
* Subtree aggregation

---

# 104. Maximum Depth of Binary Tree

## 1. Problem Understanding

Given the root of a binary tree, return its maximum depth.

**Depth** = Number of nodes on the longest path from root to a leaf.

Example:

```text
        3
      /   \
     9    20
         /  \
       15    7

Depth = 3
```

---

# 2. Brute Force Approach

### Intuition

Traverse every path from root to leaf.

Track the current depth.

Update the maximum depth whenever a leaf is reached.

### Why it works

Every root-to-leaf path is explored.

### Complexity

Time:

**O(N)**

Space:

**O(H)**

---

# 3. Most Efficient Approach (Recursive Postorder)

### Intuition

The depth of a node depends on the depths of its children.

```
Depth(node)
=
1 + max(leftDepth, rightDepth)
```

Since we need children's depths before computing the parent's depth, postorder traversal is the natural choice.

---

# 4. Java Solution

```java
class Solution {

    public int maxDepth(TreeNode root) {

        if (root == null)
            return 0;

        int left = maxDepth(root.left);
        int right = maxDepth(root.right);

        return 1 + Math.max(left, right);
    }
}
```

---

# 5. Algorithm

1. If node is null, return 0.
2. Recursively compute left depth.
3. Recursively compute right depth.
4. Return `1 + max(left, right)`.

---

# 6. Pattern to Identify

✅ Recursive Postorder

Recognition:

* Height
* Depth
* Longest path from node
* Information from children

---

# 7. Complexity

Time:

**O(N)**

Space:

**O(H)**

---

# 8. Interview Explanation

"Since the depth of a node depends on the depths of its left and right subtrees, I solve the problem using postorder recursion. For each node, I compute both subtree depths and return one plus their maximum. Every node is processed once, resulting in O(N) time and O(H) recursion stack space."

---

# 110. Balanced Binary Tree

## 1. Problem Understanding

Determine whether a binary tree is height-balanced.

Balanced means:

```
|leftHeight − rightHeight| ≤ 1
```

for every node.

---

# 2. Brute Force Approach

### Intuition

For every node:

* Compute left height.
* Compute right height.
* Check the difference.
* Recursively repeat for children.

### Complexity

Time:

**O(N²)**

Height is recomputed multiple times.

Space:

**O(H)**

---

# 3. Most Efficient Approach (Postorder + Sentinel)

### Intuition

Compute height while checking balance.

If any subtree is unbalanced, immediately return **-1**.

Otherwise return its height.

```
Balanced → height

Unbalanced → -1
```

This avoids recomputing heights.

---

# 4. Java Solution

```java
class Solution {

    public boolean isBalanced(TreeNode root) {
        return height(root) != -1;
    }

    private int height(TreeNode node) {

        if (node == null)
            return 0;

        int left = height(node.left);
        if (left == -1)
            return -1;

        int right = height(node.right);
        if (right == -1)
            return -1;

        if (Math.abs(left - right) > 1)
            return -1;

        return 1 + Math.max(left, right);
    }
}
```

---

# 5. Algorithm

1. Return 0 for null.
2. Compute left height.
3. Compute right height.
4. If either is -1, return -1.
5. If height difference exceeds 1, return -1.
6. Otherwise return current height.
7. Tree is balanced if root doesn't return -1.

---

# 6. Pattern

✅ Postorder + Bottom-Up Validation

Recognition:

* Balanced tree
* Height checking
* Validate subtree
* Return computed information upward

---

# 7. Complexity

Time:

**O(N)**

Space:

**O(H)**

---

# 8. Interview Explanation

"Instead of repeatedly computing subtree heights, I combine height calculation with balance checking in one postorder traversal. Each recursive call returns either the subtree height or -1 if it's already unbalanced. This allows early termination and ensures every node is visited only once."

---

# 124. Binary Tree Maximum Path Sum

## 1. Problem Understanding

Find the maximum path sum in a binary tree.

A path:

* can start anywhere
* can end anywhere
* must be connected
* cannot revisit a node

Example:

```text
       -10
      /    \
     9      20
           /  \
         15    7

Maximum Path = 15 + 20 + 7 = 42
```

---

# 2. Brute Force Approach

### Intuition

Try every possible path.

Compute its sum.

Keep the maximum.

### Complexity

Exponential.

Not feasible.

---

# 3. Most Efficient Approach (Postorder DFS)

### Intuition

At every node, there are **two different values** to consider:

**1. Return to parent**

A parent can only extend **one** child path.

```
node + max(left, right)
```

**2. Global answer**

The path may pass through the current node.

```
left + node + right
```

Update the global maximum with the second value.

Ignore negative subtree contributions using `Math.max(0, ...)`.

---

# 4. Java Solution

```java
class Solution {

    private int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        dfs(root);
        return maxSum;
    }

    private int dfs(TreeNode node) {

        if (node == null)
            return 0;

        int left = Math.max(0, dfs(node.left));
        int right = Math.max(0, dfs(node.right));

        maxSum = Math.max(maxSum, left + right + node.val);

        return node.val + Math.max(left, right);
    }
}
```

---

# 5. Algorithm

1. Traverse left subtree.
2. Traverse right subtree.
3. Ignore negative gains.
4. Compute path through current node.
5. Update global maximum.
6. Return the best single-branch gain.

---

# 6. Pattern

✅ Tree Dynamic Programming (Postorder)

Recognition:

* Maximum path
* Gain from children
* Global optimum
* Return one value, update another

---

# 7. Complexity

Time:

**O(N)**

Space:

**O(H)**

---

# 8. Interview Explanation

"The key insight is that a node serves two purposes. It returns the best single-branch gain to its parent, but it can also be the highest point of a complete path that includes both children. During a postorder traversal, I compute both subtree gains, discard negative contributions, update the global maximum with the path through the current node, and return the best gain upward."

---

# 145. Binary Tree Postorder Traversal

## 1. Problem Understanding

Return the postorder traversal of a binary tree.

Traversal order:

```
Left → Right → Root
```

---

# 2. Brute Force Approach

### Intuition

Use recursion.

Visit:

* Left
* Right
* Root

### Complexity

Time:

**O(N)**

Space:

**O(H)**

---

# 3. Most Efficient Approach (Iterative Stack)

### Intuition

Instead of recursion, simulate postorder traversal with a stack.

One common approach:

* Root → Right → Left
* Reverse the result

The reversed order becomes:

```
Left → Right → Root
```

---

# 4. Java Solution

```java
class Solution {

    public List<Integer> postorderTraversal(TreeNode root) {

        LinkedList<Integer> result = new LinkedList<>();

        if (root == null)
            return result;

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {

            TreeNode node = stack.pop();
            result.addFirst(node.val);

            if (node.left != null)
                stack.push(node.left);

            if (node.right != null)
                stack.push(node.right);
        }

        return result;
    }
}
```

---

# 5. Algorithm

1. Push root.
2. Pop node.
3. Insert value at the beginning of the result.
4. Push left child.
5. Push right child.
6. Continue until the stack is empty.
7. Return the result.

---

# 6. Pattern

✅ DFS + Stack + Reverse

Recognition:

* Postorder traversal
* Iterative traversal
* Replace recursion with an explicit stack

---

# 7. Complexity

Time:

**O(N)**

Space:

**O(H)** (up to O(N) in the worst case of a skewed tree)

---

# 8. Interview Explanation

"Postorder requires visiting both children before the current node. Instead of recursion, I perform a modified preorder traversal in the order Root → Right → Left and prepend each visited value to the result. Reversing this visitation order naturally produces the desired Left → Right → Root sequence. Each node is processed once, resulting in O(N) time."

---

# Pattern Summary

| Problem                              | Pattern                          | Key Idea                                                                        |
| ------------------------------------ | -------------------------------- | ------------------------------------------------------------------------------- |
| 104. Maximum Depth of Binary Tree    | Recursive Postorder              | Height = `1 + max(left, right)`                                                 |
| 110. Balanced Binary Tree            | Postorder + Bottom-Up Validation | Compute height while checking balance in one traversal                          |
| 124. Binary Tree Maximum Path Sum    | Tree DP + Postorder              | Return best gain upward; update global maximum through each node                |
| 145. Binary Tree Postorder Traversal | DFS + Stack + Reverse            | Modified preorder (`Root → Right → Left`) followed by reversal yields postorder |


# 337. House Robber III

## 1. Problem Understanding

You are given a binary tree where each node represents a house with some money.

If you rob a house, you **cannot rob its immediate children**.

Return the **maximum amount of money** you can rob.

Example:

```text
        3
      /   \
     2     3
      \      \
       3      1

Answer = 7
```

(Rob 3 + 3 + 1)

---

# 2. Brute Force Approach

### Intuition

For every node, consider two choices:

* Rob this node → Skip its children
* Don't rob this node → Children may be robbed

Explore both recursively.

### Why it works

It tries every valid combination.

### Complexity

Time:

**O(2ᴺ)**

Space:

**O(H)**

Many overlapping subproblems make it inefficient.

---

# 3. Most Efficient Approach (Tree DP)

### Intuition

Each node returns **two values**:

* **rob** → Maximum money if this node is robbed.
* **notRob** → Maximum money if this node is not robbed.

If we rob the current node:

```text
rob = node.val + left.notRob + right.notRob
```

If we don't rob it:

```text
notRob = max(left.rob, left.notRob)
       + max(right.rob, right.notRob)
```

This is classic **Tree Dynamic Programming**.

---

# 4. Java Solution

```java
class Solution {

    public int rob(TreeNode root) {
        int[] ans = dfs(root);
        return Math.max(ans[
            0
        ], ans[
            1
        ]);
    }

    private int[] dfs(TreeNode node) {

        if (node == null)
            return new int[]{
            0,
            0
        };

        int[] left = dfs(node.left);
        int[] right = dfs(node.right);

        int rob = node.val + left[
            1
        ] + right[
            1
        ];

        int notRob = Math.max(left[
            0
        ], left[
            1
        ]) +
                     Math.max(right[
            0
        ], right[
            1
        ]);

        return new int[]{rob, notRob
        };
    }
}
```

---

# 5. Algorithm

1. Traverse postorder.
2. Compute left and right states.
3. Calculate rob value.
4. Calculate notRob value.
5. Return both values.
6. Answer is the maximum of the two values at the root.

---

# 6. Pattern to Identify

### Pattern

✅ Tree Dynamic Programming (Postorder)

Recognition:

* Tree + choices
* Parent-child dependency
* Include/Exclude
* Maximum value

---

# 7. Complexity Analysis

Time:

**O(N)**

Space:

**O(H)**

---

# 8. Interview Explanation

"Each node has two states: robbing it or skipping it. I compute both states in one postorder traversal. If I rob the current node, I cannot rob its children. If I skip it, I choose the best option from each child. Returning both states from every recursive call avoids recomputation and gives an O(N) solution."

---

# 366. Find Leaves of Binary Tree

## 1. Problem Understanding

Repeatedly remove all leaves from the tree and return the removed leaves level by level.

Example:

```text
        1
      /   \
     2     3
    / \
   4   5

Output: [
    [
        4,
        5,
        3
    ],
    [
        2
    ],
    [
        1
    ]
]
```

---

# 2. Brute Force Approach

### Intuition

Repeatedly:

* Traverse the tree.
* Collect all leaves.
* Remove them.
* Repeat until the tree becomes empty.

### Complexity

Time:

**O(N²)**

Since the tree is traversed multiple times.

---

# 3. Most Efficient Approach (Postorder Height)

### Intuition

Instead of physically removing leaves, compute each node's **height from the bottom**.

* Leaf → height = 0
* Parent of leaves → height = 1
* Next level → height = 2

Nodes with the same height are removed together.

```text
height = 1 + max(leftHeight, rightHeight)
```

---

# 4. Java Solution

```java
class Solution {

    public List<List<Integer>> findLeaves(TreeNode root) {

        List<List<Integer>> result = new ArrayList<>();
        dfs(root, result);

        return result;
    }

    private int dfs(TreeNode node, List<List<Integer>> result) {

        if (node == null)
            return -1;

        int left = dfs(node.left, result);
        int right = dfs(node.right, result);

        int height = 1 + Math.max(left, right);

        if (result.size() == height)
            result.add(new ArrayList<>());

        result.get(height).add(node.val);

        return height;
    }
}
```

---

# 5. Algorithm

1. Traverse postorder.
2. Compute left height.
3. Compute right height.
4. Compute current height.
5. Add node to the list corresponding to its height.
6. Return the height.

---

# 6. Pattern to Identify

Pattern

✅ Postorder + Height Grouping

Recognition:

* Remove leaves
* Bottom-up grouping
* Layer-by-layer removal

---

# 7. Complexity

Time:

**O(N)**

Space:

**O(H)**

(Output list excluded.)

---

# 8. Interview Explanation

"Instead of repeatedly deleting leaves, I assign every node a height from the bottom using postorder traversal. All nodes with the same height would be removed in the same iteration, so I group them together. This converts an O(N²) simulation into a single O(N) traversal."

---

# 543. Diameter of Binary Tree

## 1. Problem Understanding

Find the diameter of a binary tree.

The **diameter** is the length (number of edges) of the longest path between any two nodes.

The path may or may not pass through the root.

Example:

```text
        1
      /   \
     2     3
    / \
   4   5

Diameter = 3
```

(Path: 4 → 2 → 1 → 3)

---

# 2. Brute Force Approach

### Intuition

For every node:

* Compute the height of the left subtree.
* Compute the height of the right subtree.
* Diameter through the node = leftHeight + rightHeight.
* Take the maximum.

### Complexity

Time:

**O(N²)**

Heights are recomputed repeatedly.

---

# 3. Most Efficient Approach (Postorder)

### Intuition

While computing the height of each subtree, compute the diameter passing through the current node.

For every node:

```text
height = 1 + max(leftHeight, rightHeight)
```

Diameter through the node:

```text
leftHeight + rightHeight
```

Maintain a global maximum.

---

# 4. Java Solution

```java
class Solution {

    private int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diameter;
    }

    private int height(TreeNode node) {

        if (node == null)
            return 0;

        int left = height(node.left);
        int right = height(node.right);

        diameter = Math.max(diameter, left + right);

        return 1 + Math.max(left, right);
    }
}
```

---

# 5. Algorithm

1. Traverse the tree in postorder.
2. Compute the left subtree height.
3. Compute the right subtree height.
4. Update the diameter using `left + right`.
5. Return the current node's height.
6. Return the global diameter after traversal.

---

# 6. Pattern to Identify

Pattern

✅ Postorder + Height Computation

Recognition:

* Diameter
* Longest path
* Height-based tree problems
* Global answer + recursive return value

---

# 7. Complexity Analysis

Time:

**O(N)**

Space:

**O(H)**

---

# 8. Interview Explanation

"I combine height computation with diameter calculation in a single postorder traversal. Each recursive call returns the subtree height, and at every node I compute the diameter passing through it as the sum of the left and right heights. I update a global maximum with this value. Since each node is visited once, the solution runs in O(N) time with O(H) recursion stack space."

---

# Pattern Summary

| Problem                         | Pattern                     | Key Idea                                                                   |
| ------------------------------- | --------------------------- | -------------------------------------------------------------------------- |
| 337. House Robber III           | Tree DP + Postorder         | Return two states (`rob`, `notRob`) for each node.                         |
| 366. Find Leaves of Binary Tree | Postorder + Height Grouping | Bottom-up height determines the round in which a node becomes a leaf.      |
| 543. Diameter of Binary Tree    | Postorder + Height          | Compute subtree heights while updating the longest path through each node. |


----------------------------------------------------------------------------------------------
Pattern 16: Lowest Common Ancestor
----------------------------------------------------------------------------------------------

# 235. Lowest Common Ancestor of a Binary Search Tree

## 1. Problem Understanding

Given a **Binary Search Tree (BST)** and two nodes `p` and `q`, find their **Lowest Common Ancestor (LCA)**.

The **Lowest Common Ancestor** is the deepest node that has both `p` and `q` as descendants (a node can be a descendant of itself).

Example:

```text
         6
       /   \
      2     8
     / \   / \
    0   4 7   9
       / \
      3   5

p = 2
q = 8

LCA = 6
```

---

# 2. Brute Force Approach

### Intuition

Find the path from the root to `p` and the path from the root to `q`.

Compare both paths until they diverge.

The last common node is the LCA.

### Why it works

The root-to-node paths uniquely identify the ancestors of each node.

### Time Complexity

**O(N)**

### Space Complexity

**O(N)**

(Path storage)

---

# 3. Most Efficient Approach (BST Property)

### Intuition

Use the BST property:

* Left subtree values < Root
* Right subtree values > Root

There are three cases:

1. Both nodes are smaller than the current node.

   * Move left.
2. Both nodes are greater than the current node.

   * Move right.
3. One node is on each side (or one equals the current node).

   * Current node is the LCA.

No need to search the entire tree.

---

# 4. Java Solution

```java
class Solution {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        while (root != null) {

            if (p.val < root.val && q.val < root.val) {
                root = root.left;
            } else if (p.val > root.val && q.val > root.val) {
                root = root.right;
            } else {
                return root;
            }
        }

        return null;
    }
}
```

---

# 5. Algorithm

1. Start from the root.
2. If both `p` and `q` are smaller, move left.
3. If both are larger, move right.
4. Otherwise, return the current node as the LCA.

---

# 6. Pattern to Identify and Remember

### Pattern

✅ BST Traversal

Recognition keywords:

* BST
* Lowest Common Ancestor
* Ancestor
* Search path

**Remember:**

> In a BST, the first node where the search paths for `p` and `q` diverge is the LCA.

---

# 7. Complexity Analysis

**Time:** O(H)

* Balanced BST → **O(log N)**
* Skewed BST → **O(N)**

**Space:** O(1)

---

# 8. Interview Explanation

"Since this is a BST, I can leverage its ordering property instead of exploring both subtrees. If both target nodes are smaller than the current node, I move left; if both are larger, I move right. The first node where the paths diverge, or where one of the nodes equals the current node, is the Lowest Common Ancestor. This results in O(H) time and O(1) extra space."

---

# 236. Lowest Common Ancestor of a Binary Tree

## 1. Problem Understanding

Given a **binary tree** (not necessarily a BST) and two nodes `p` and `q`, find their Lowest Common Ancestor.

Unlike a BST, there is **no ordering property**, so we must search both subtrees.

Example:

```text
         3
       /   \
      5     1
     / \   / \
    6   2 0   8
       / \
      7   4

p = 5
q = 1

LCA = 3
```

---

# 2. Brute Force Approach

### Intuition

Store the path from the root to `p` and the path from the root to `q`.

Compare both paths until they differ.

The last common node is the answer.

### Complexity

**Time:** O(N)

**Space:** O(N)

---

# 3. Most Efficient Approach (Recursive DFS)

### Intuition

Process the tree using **postorder traversal**.

For each node:

* If the node is `null`, return `null`.
* If the node is `p` or `q`, return the node.
* Search the left subtree.
* Search the right subtree.

Three cases:

**Case 1**

Both left and right return non-null.

```text
left != null
right != null
```

Current node is the LCA.

---

**Case 2**

Only the left returns non-null.

Return the left result.

---

**Case 3**

Only the right returns non-null.

Return the right result.

---

This naturally finds the first common ancestor from the bottom.

---

# 4. Java Solution

```java
class Solution {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        if (root == null || root == p || root == q)
            return root;

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null)
            return root;

        return left != null ? left : right;
    }
}
```

---

# 5. Algorithm

1. If the node is `null`, return `null`.
2. If the node is `p` or `q`, return it.
3. Recursively search the left subtree.
4. Recursively search the right subtree.
5. If both sides return non-null, return the current node.
6. Otherwise, return the non-null result.

---

# 6. Pattern to Identify and Remember

### Pattern

✅ Recursive Postorder DFS

Recognition keywords:

* Binary Tree
* Lowest Common Ancestor
* Ancestor
* Search both subtrees

**Remember:**

> If one target is found in the left subtree and the other in the right subtree, the current node is their Lowest Common Ancestor.

---

# 7. Complexity Analysis

**Time:** O(N)

Every node is visited at most once.

**Space:** O(H)

(H is the tree height due to the recursion stack.)

---

# 8. Interview Explanation

"I can't use BST ordering because this is a general binary tree. Instead, I perform a postorder DFS. Each recursive call returns either `p`, `q`, or `null`. If both the left and right recursive calls return non-null values, it means one target was found in each subtree, making the current node the Lowest Common Ancestor. Otherwise, I propagate the non-null result upward. This visits each node once, giving O(N) time and O(H) recursion stack space."

---

# Pattern Summary

| Problem                                             | Pattern                 | Key Idea                                                                            |
| --------------------------------------------------- | ----------------------- | ----------------------------------------------------------------------------------- |
| 235. Lowest Common Ancestor of a Binary Search Tree | BST Traversal           | Use the BST ordering property to move left, right, or stop at the split point.      |
| 236. Lowest Common Ancestor of a Binary Tree        | Recursive Postorder DFS | Search both subtrees; the first node receiving one match from each side is the LCA. |


----------------------------------------------------------------------------------------------
Pattern 17: Serialization and Deserialization	
----------------------------------------------------------------------------------------------

# 297. Serialize and Deserialize Binary Tree

## 1. Problem Understanding

Design two functions:

* **serialize(root)** → Convert a binary tree into a string.
* **deserialize(data)** → Reconstruct the original binary tree from the string.

The reconstructed tree must be identical to the original.

Example:

```text
        1
      /   \
     2     3
          / \
         4   5

Serialized: 1,
2,#,#,
3,
4,#,#,
5,#,#
```

(`#` represents a null node.)

---

# 2. Brute Force Approach

### Intuition

Store only the node values.

### Why it doesn't work

Different trees can produce the same sequence of values.

Example:

```text
    1          1
   /            \
  2              2
```

Both become:

```text
1,
2
```

The tree structure is lost.

---

# 3. Most Efficient Approach (Preorder DFS)

### Intuition

Store both:

* Node values
* Null nodes

Use preorder traversal.

```
Root → Left → Right
```

Whenever a null child is encountered, store `#`.

During deserialization:

* Read one token.
* If it is `#`, return null.
* Otherwise create a node.
* Recursively build its left subtree.
* Recursively build its right subtree.

Since serialization and deserialization use the same traversal order, the tree is reconstructed exactly.

---

# 4. Java Solution

```java
public class Codec {

    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        dfs(root, sb);
        return sb.toString();
    }

    private void dfs(TreeNode node, StringBuilder sb) {

        if (node == null) {
            sb.append("#,");
            return;
        }

        sb.append(node.val).append(",");

        dfs(node.left, sb);
        dfs(node.right, sb);
    }

    public TreeNode deserialize(String data) {

        Queue<String> queue =
                new LinkedList<>(Arrays.asList(data.split(",")));

        return build(queue);
    }

    private TreeNode build(Queue<String> queue) {

        String val = queue.poll();

        if (val.equals("#"))
            return null;

        TreeNode node = new TreeNode(Integer.parseInt(val));

        node.left = build(queue);
        node.right = build(queue);

        return node;
    }
}
```

---

# 5. Algorithm

### Serialize

1. Perform preorder traversal.
2. Store node value.
3. Store `#` for null nodes.
4. Return the generated string.

### Deserialize

1. Split the string into tokens.
2. Read tokens one by one.
3. If token is `#`, return null.
4. Otherwise create a node.
5. Recursively build the left subtree.
6. Recursively build the right subtree.

---

# 6. Pattern to Identify and Remember

### Pattern

✅ Tree Encoding + Recursive DFS

Recognition:

* Serialize tree
* Deserialize tree
* Save tree
* Restore tree

Remember:

> Store **null markers** to preserve the tree structure.

---

# 7. Complexity Analysis

Time:

**O(N)**

Space:

**O(N)**

---

# 8. Interview Explanation

"I serialize the tree using preorder traversal while explicitly recording null children with a special marker. This preserves both node values and tree structure. During deserialization, I consume the serialized sequence in the same preorder order, recursively rebuilding each subtree. Every node and null marker is processed once, giving O(N) time and space."

---

# 572. Subtree of Another Tree

## 1. Problem Understanding

Given two binary trees:

* root
* subRoot

Determine whether `subRoot` is a subtree of `root`.

Example:

```text
      3
     / \
    4   5
   / \
  1   2

subRoot

    4
   / \
  1   2

Answer = true
```

---

# 2. Brute Force Approach

### Intuition

For every node in the main tree:

* Compare the subtree rooted at that node with `subRoot`.

If any comparison succeeds, return true.

### Complexity

Worst case:

**O(N × M)**

where:

* N = nodes in root
* M = nodes in subRoot

---

# 3. Most Efficient Approach (Recursive Comparison)

### Intuition

At every node:

1. Check whether the two trees are identical.
2. If not, search the left subtree.
3. Search the right subtree.

Two helper functions:

* `isSubtree()`
* `isSameTree()`

---

# 4. Java Solution

```java
class Solution {

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        if (root == null)
            return false;

        if (isSame(root, subRoot))
            return true;

        return isSubtree(root.left, subRoot) ||
               isSubtree(root.right, subRoot);
    }

    private boolean isSame(TreeNode a, TreeNode b) {

        if (a == null && b == null)
            return true;

        if (a == null || b == null)
            return false;

        if (a.val != b.val)
            return false;

        return isSame(a.left, b.left) &&
               isSame(a.right, b.right);
    }
}
```

---

# 5. Algorithm

1. Traverse every node in the main tree.
2. At each node, compare the two trees.
3. If identical, return true.
4. Otherwise search both subtrees.
5. Return false if no match is found.

---

# 6. Pattern to Identify

Pattern

✅ Recursive Tree Matching

Recognition:

* Same tree
* Subtree
* Compare trees
* Structural equality

---

# 7. Complexity

Time:

**O(N × M)**

Space:

**O(H)**

---

# 8. Interview Explanation

"I traverse the main tree and treat every node as a potential root of the subtree. At each node, I invoke a helper that checks whether the two trees are structurally identical with matching values. If no match is found, I continue searching the left and right subtrees. This straightforward recursive solution runs in O(N × M) in the worst case."

---

# 652. Find Duplicate Subtrees

## 1. Problem Understanding

Return the root node of every duplicate subtree.

Two subtrees are duplicates if they have:

* Same structure
* Same node values

Return only one representative for each duplicate subtree.

Example:

```text
        1
      /   \
     2     3
    /     / \
   4     2   4
        /
       4

Duplicate subtrees: 4

    2
   /
  4
```

---

# 2. Brute Force Approach

### Intuition

Compare every subtree with every other subtree.

### Complexity

Time:

**O(N²)**

or worse.

Too slow.

---

# 3. Most Efficient Approach (Serialization + HashMap)

### Intuition

Serialize every subtree using postorder traversal.

Serialization:

```text
value,left,right
```

Example:

```text
4,#,#
```

Use a HashMap:

```text
serialization → frequency
```

Whenever a serialization appears for the **second** time, add the subtree root to the answer.

---

# 4. Java Solution

```java
class Solution {

    private Map<String, Integer> map = new HashMap<>();
    private List<TreeNode> result = new ArrayList<>();

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {

        serialize(root);

        return result;
    }

    private String serialize(TreeNode node) {

        if (node == null)
            return "#";

        String serial =
                node.val + "," +
                serialize(node.left) + "," +
                serialize(node.right);

        int count = map.getOrDefault(serial,
        0);

        if (count == 1)
            result.add(node);

        map.put(serial, count + 1);

        return serial;
    }
}
```

---

# 5. Algorithm

1. Traverse the tree recursively.
2. Serialize each subtree.
3. Store serialization frequency in a HashMap.
4. If frequency becomes 2, add the subtree root.
5. Return the result.

---

# 6. Pattern to Identify

Pattern

✅ Tree Serialization + HashMap

Recognition:

* Duplicate subtree
* Compare structures
* Tree hashing
* Canonical representation

Whenever a problem asks whether two subtrees are identical many times, serialize (or hash) them instead of repeatedly comparing node by node.

---

# 7. Complexity Analysis

Time:

**O(N²)** in the worst case because string serialization grows with subtree size. (An optimized ID-based hashing approach can achieve **O(N)**.)

Space:

**O(N)**

---

# 8. Interview Explanation

"I uniquely represent each subtree using a serialization that includes its value and the serializations of its left and right children. This canonical representation allows identical subtrees to produce identical strings. I count the occurrences of each serialization in a HashMap, and when a serialization appears for the second time, I add its root to the result. This avoids repeatedly comparing entire subtrees."

---

# Pattern Summary

| Problem                                    | Pattern                      | Key Idea                                                                   |
| ------------------------------------------ | ---------------------------- | -------------------------------------------------------------------------- |
| 297. Serialize and Deserialize Binary Tree | Tree Encoding + DFS          | Use preorder traversal with null markers to preserve structure.            |
| 572. Subtree of Another Tree               | Recursive Tree Matching      | Compare trees for equality at every possible root.                         |
| 652. Find Duplicate Subtrees               | Tree Serialization + HashMap | Serialize each subtree and use a HashMap to detect duplicates efficiently. |

