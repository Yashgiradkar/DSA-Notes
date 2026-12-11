Pattern 79: In-place Rotation

# 48. Rotate Image

## 1. Problem Understanding (Short)

Given an `n x n` matrix representing an image, rotate the image **90 degrees clockwise** in-place.

**Key Constraint:**

* Rotation must be done **without using another matrix**.
* Matrix is always square (`n x n`).

Example:

```text
Input: 1 2 3
4 5 6
7 8 9

Output: 7 4 1
8 5 2
9 6 3
```

---

## 2. Brute Force Approach (Summary)

Create a new matrix and place every element in its rotated position.

```java
rotated[j
][n - 1 - i
] = matrix[i
][j
];
```

### Complexity

* Time: O(N²)
* Space: O(N²)

### Why Not Optimal?

Uses extra matrix space, whereas the problem explicitly asks for in-place modification.

---

## 3. Most Efficient Approach

### Intuition

A 90° clockwise rotation can be achieved in two steps:

1. Transpose the matrix
2. Reverse every row

Example:

```text
Original: 1 2 3
4 5 6
7 8 9

After Transpose: 1 4 7
2 5 8
3 6 9

After Reversing Rows: 7 4 1
8 5 2
9 6 3
```

---

## 4. Java Solution

```java
class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        // Transpose the matrix
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Reverse every row
        for (int[] row : matrix) {
            int left = 0;
            int right = n - 1;

            while (left < right) {
                int temp = row[left];
                row[left] = row[right];
                row[right] = temp;

                left++;
                right--;
            }
        }
    }
}
```

---

## 5. Algorithm

1. Traverse upper triangular part of matrix.
2. Swap `matrix[i
][j
]` with `matrix[j
][i
]`.
3. Matrix becomes transposed.
4. Reverse each row using two pointers.
5. Return rotated matrix.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Matrix Transformation**

### Recognition Clue

Whenever you see:

```text
Rotate Matrix 90 Degrees Clockwise
In-place Rotation
Square Matrix
```

Think:

```text
Transpose + Reverse Rows
```

For anti-clockwise rotation:

```text
Transpose + Reverse Columns
```

---

## 7. Complexity Analysis

### Time Complexity

Transpose → O(N²)

Reverse Rows → O(N²)

Overall:

```text
O(N²)
```

### Space Complexity

```text
O(1)
```

---

## 8. Interview Explanation

> Since the matrix is square and must be modified in-place, creating another matrix is not optimal. A useful observation is that a 90-degree clockwise rotation can be decomposed into two operations: transpose the matrix and then reverse every row. Transposition swaps rows and columns, and reversing each row completes the clockwise rotation. This approach performs all operations in-place with O(1) extra space and O(N²) time complexity.

---

# 189. Rotate Array

## 1. Problem Understanding (Short)

Given an integer array and an integer `k`, rotate the array to the right by `k` steps.

Example:

```text
Input:
nums = [
    1,
    2,
    3,
    4,
    5,
    6,
    7
]
k = 3

Output: [
    5,
    6,
    7,
    1,
    2,
    3,
    4
]
```

---

## 2. Brute Force Approach (Summary)

Rotate array one step at a time.

Repeat `k` times:

* Store last element
* Shift all elements right
* Put stored element at index 0

### Complexity

```text
Time: O(N × K)
Space: O(1)
```

Not efficient for large k.

---

## 3. Most Efficient Approach

### Intuition

Use the **Reversal Algorithm**.

For:

```text
1 2 3 4 5 6 7
```

Rotate by:

```text
k = 3
```

### Step 1

Reverse whole array

```text
7 6 5 4 3 2 1
```

### Step 2

Reverse first k elements

```text
5 6 7 4 3 2 1
```

### Step 3

Reverse remaining elements

```text
5 6 7 1 2 3 4
```

---

## 4. Java Solution

```java
class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        // rotating an array by its length returns the original array.
        k %= n;

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}
```

---

## 5. Algorithm

1. Compute `k = k % n`.
2. Reverse entire array.
3. Reverse first `k` elements.
4. Reverse remaining elements.
5. Array becomes rotated.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Array Reversal Pattern**

### Recognition Clue

Whenever:

```text
Rotate Array
In-place
O(1) Space
```

Think:

```text
Reverse Entire Array
Reverse First Part
Reverse Second Part
```

---

## 7. Complexity Analysis

### Time

```text
O(N)
```

### Space

```text
O(1)
```

---

## 8. Interview Explanation

> Rotating the array directly involves many shifts. Instead, I use the reversal technique. First, I reverse the entire array, bringing the last k elements to the front in reverse order. Then I reverse the first k elements and finally reverse the remaining elements. This restores the correct order while achieving rotation in O(N) time and O(1) extra space.

---

# 867. Transpose Matrix

## 1. Problem Understanding (Short)

Given an `m x n` matrix, return its transpose.

Transpose means:

```text
matrix[i
][j
]
becomes
matrix[j
][i
]
```

Example:

```text
Input: 1 2 3
4 5 6

Output: 1 4
2 5
3 6
```

---

## 2. Brute Force Approach (Summary)

Since dimensions change from:

```text
m × n
```

to

```text
n × m
```

we create a new matrix and place elements accordingly.

This is actually the optimal solution because dimensions may differ.

---

## 3. Most Efficient Approach

### Intuition

For every element:

```java
matrix[i
][j
]
```

place it at

```java
transpose[j
][i
]
```

Simply swap row and column indices.

---

## 4. Java Solution

```java
class Solution {
    public int[][] transpose(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        int[][] result = new int[n][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                result[j][i] = matrix[i][j];
            }
        }

        return result;
    }
}
```

---

## 5. Algorithm

1. Create matrix of size `n x m`.
2. Traverse original matrix.
3. Place every element at swapped index.
4. Return result matrix.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Matrix Transformation / Coordinate Mapping**

### Recognition Clue

Whenever you see:

```text
Transpose Matrix
Swap Rows and Columns
```

Think:

```java
result[j
][i
] = matrix[i
][j
];
```

This single statement solves the entire problem.

---

## 7. Complexity Analysis

### Time

```text
O(M × N)
```

Every cell visited once.

### Space

```text
O(M × N)
```

For the new matrix.

---

## 8. Interview Explanation

> A transpose operation swaps rows and columns. For every element at position `(i, j)` in the original matrix, I place it at `(j, i)` in the result matrix. Since the matrix dimensions may change from `m × n` to `n × m`, creating a new matrix is necessary. The solution visits each element once, giving O(M × N) time complexity and O(M × N) auxiliary space.

----------------------------------------------------------------------------------------------
----------------------------------------------------------------------------------------------

Pattern 80: Spiral Traversal 

These four problems belong to the same **Spiral Traversal / Boundary Simulation** family, but each adds a different variation. Knowing how they differ helps tremendously in interviews.

---

# Spiral Matrix Family Pattern

### Common Pattern

The core idea is to move in the following order:

```text
Right → Down → Left → Up
```

and keep shrinking boundaries or simulating movement until all cells are visited.

Direction arrays commonly used:

```java
int[] dr = {0, 1, 0, -1};
int[] dc = {1, 0, -1, 0};
```

---

# 54. Spiral Matrix

## Problem Understanding (Short)

Given an `m x n` matrix, return all elements in spiral order starting from the top-left corner.

Example:

```text
1 2 3
4 5 6
7 8 9

Output:
[1,2,3,6,9,8,7,4,5]
```

---

## Brute Force Approach

### Idea

Maintain a visited matrix.

* Start at `(0,0)`
* Move in current direction.
* If next cell is invalid or already visited, change direction.
* Continue until all cells are processed.

### Complexity

**Time:** O(m × n)

**Space:** O(m × n)

### Why Not Optimal?

Extra visited matrix is unnecessary.

---

# Most Efficient Approach

## Intuition

Instead of tracking visited cells, maintain four boundaries:

```text
top
bottom
left
right
```

After traversing one side, shrink the corresponding boundary.

---

## Java Code

```java
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> ans = new ArrayList<>();

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {

            for (int j = left; j <= right; j++)
                ans.add(matrix[top][j]);
            top++;

            for (int i = top; i <= bottom; i++)
                ans.add(matrix[i][right]);
            right--;

            if (top <= bottom) {
                for (int j = right; j >= left; j--)
                    ans.add(matrix[bottom][j]);
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--)
                    ans.add(matrix[i][left]);
                left++;
            }
        }

        return ans;
    }
}
```

---

## Algorithm

1. Initialize four boundaries.
2. Traverse top row.
3. Traverse right column.
4. Traverse bottom row.
5. Traverse left column.
6. Shrink boundaries.
7. Repeat until boundaries cross.

---

## Pattern to Identify Quickly

### Pattern

**Boundary Traversal**

### Recognition Clues

* Return elements in spiral order.
* Matrix traversal.
* No shortest path or graph traversal involved.

### Memory Trick

```text
Top Row
Right Column
Bottom Row
Left Column

Shrink and Repeat
```

---

## Interview Explanation

"I maintain four boundaries representing the current layer of the matrix. For every iteration, I traverse the top row, right column, bottom row, and left column, then shrink the boundaries inward. This avoids using extra visited space and processes every element exactly once."

**Time:** O(m × n)

**Space:** O(1)

---

# 59. Spiral Matrix II

## Problem Understanding (Short)

Generate an `n x n` matrix filled with numbers from:

```text
1 → n²
```

in spiral order.

Example:

```text
n = 3

1 2 3
8 9 4
7 6 5
```

---

## Brute Force Approach

### Idea

Use visited matrix and simulate movement.

### Complexity

**Time:** O(n²)

**Space:** O(n²)

---

# Most Efficient Approach

## Intuition

Exactly the same boundary logic as Problem 54.

Only difference:

Instead of reading values, we write values.

---

## Java Code

```java
class Solution {
    public int[][] generateMatrix(int n) {

        int[][] ans = new int[n][n];

        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = n - 1;

        int num = 1;

        while (top <= bottom && left <= right) {

            for (int j = left; j <= right; j++)
                ans[top][j] = num++;
            top++;

            for (int i = top; i <= bottom; i++)
                ans[i][right] = num++;
            right--;

            for (int j = right; j >= left; j--)
                ans[bottom][j] = num++;
            bottom--;

            for (int i = bottom; i >= top; i--)
                ans[i][left] = num++;
            left++;
        }

        return ans;
    }
}
```

---

## Pattern to Identify Quickly

### Pattern

**Spiral Fill**

### Recognition Clues

* Generate matrix.
* Fill in spiral order.

### Memory Trick

```text
54 = Read Spiral
59 = Write Spiral
```

---

## Interview Explanation

"This problem is identical to Spiral Matrix, except instead of collecting elements, I place numbers from 1 to n² while traversing layer by layer."

**Time:** O(n²)

**Space:** O(1) excluding output matrix

---

# 885. Spiral Matrix III

## Problem Understanding (Short)

Given:

```text
rows
cols
rStart
cStart
```

Start from a position and return coordinates visited in spiral order until every cell of the grid has been covered.

Important:

```text
Spiral can move outside grid boundaries.
```

---

## Brute Force Approach

No meaningful brute force exists beyond simulation because movement itself defines the answer.

---

# Most Efficient Approach

## Intuition

Spiral expands as:

```text
1 step right
1 step down

2 steps left
2 steps up

3 steps right
3 steps down

4 steps left
4 steps up
...
```

Step length increases after every two directions.

---

## Java Code

```java
class Solution {

    public int[][] spiralMatrixIII(
            int rows,
            int cols,
            int rStart,
            int cStart) {

        int[][] ans = new int[rows * cols][2];

        int[][] dirs = {
            {0, 1},
            {1, 0},
            {0, -1},
            {-1, 0}
        };

        int idx = 0;

        ans[idx++] = new int[]{rStart, cStart};

        int len = 1;
        int dir = 0;

        while (idx < rows * cols) {

            for (int k = 0; k < 2; k++) {

                for (int step = 0; step < len; step++) {

                    rStart += dirs[dir][0];
                    cStart += dirs[dir][1];

                    if (rStart >= 0 &&
                        rStart < rows &&
                        cStart >= 0 &&
                        cStart < cols) {

                        ans[idx++] =
                            new int[]{rStart, cStart};

                        if (idx == rows * cols)
                            return ans;
                    }
                }

                dir = (dir + 1) % 4;
            }

            len++;
        }

        return ans;
    }
}
```

---

## Pattern to Identify Quickly

### Pattern

**Spiral Simulation**

### Recognition Clues

* Start from arbitrary cell.
* Expand outward.
* Coordinates required.

### Memory Trick

```text
1,1
2,2
3,3
4,4

Increase after every two turns
```

---

## Interview Explanation

"I simulate the expanding spiral. The movement length increases after every two directions because each layer of the spiral becomes larger. Whenever a coordinate lies inside the grid, I record it."

**Time:** O(rows × cols)

**Space:** O(1) excluding answer

---

# 2326. Spiral Matrix IV

## Problem Understanding (Short)

Given:

* `m x n` matrix
* Linked list

Fill matrix in spiral order using linked-list values.

Unused cells become:

```text
-1
```

---

## Brute Force Approach

Use visited matrix and simulate movement.

### Complexity

**Time:** O(m × n)

**Space:** O(m × n)

---

# Most Efficient Approach

## Intuition

Again, use four boundaries.

The only difference is:

```text
Stop filling when linked list ends.
```

Remaining cells stay `-1`.

---

## Java Code

```java
class Solution {

    public int[][] spiralMatrix(
            int m,
            int n,
            ListNode head) {

        int[][] ans = new int[m][n];

        for (int[] row : ans)
            Arrays.fill(row, -1);

        int top = 0;
        int bottom = m - 1;
        int left = 0;
        int right = n - 1;

        while (head != null &&
               top <= bottom &&
               left <= right) {

            for (int j = left;
                 j <= right && head != null;
                 j++) {

                ans[top][j] = head.val;
                head = head.next;
            }
            top++;

            for (int i = top;
                 i <= bottom && head != null;
                 i++) {

                ans[i][right] = head.val;
                head = head.next;
            }
            right--;

            for (int j = right;
                 j >= left && head != null;
                 j--) {

                ans[bottom][j] = head.val;
                head = head.next;
            }
            bottom--;

            for (int i = bottom;
                 i >= top && head != null;
                 i--) {

                ans[i][left] = head.val;
                head = head.next;
            }
            left++;
        }

        return ans;
    }
}
```

---

## Pattern to Identify Quickly

### Pattern

**Boundary Traversal + External Data Source**

### Recognition Clues

* Linked list input.
* Spiral filling.
* Matrix generation.

### Memory Trick

```text
54 -> Read Matrix
59 -> Write Numbers
885 -> Generate Coordinates
2326 -> Fill from Linked List
```

---

# One-Line Interview Summary for All Spiral Problems

| Problem               | Core Idea                             |
| --------------------- | ------------------------------------- |
| 54 Spiral Matrix      | Read matrix layer by layer            |
| 59 Spiral Matrix II   | Fill matrix layer by layer            |
| 885 Spiral Matrix III | Simulate expanding spiral coordinates |
| 2326 Spiral Matrix IV | Fill spiral using linked-list values  |

### Quick Recognition Rule

If the question says:

* **"Return elements in spiral order"** → Boundary Traversal (54)
* **"Generate spiral matrix"** → Boundary Fill (59)
* **"Start from a coordinate and move outward"** → Spiral Simulation (885)
* **"Fill spiral using linked list"** → Boundary Fill + External Input (2326)

This classification is usually enough to identify the correct solution pattern within a few seconds during an interview.

----------------------------------------------------------------------------------------------

Pattern 81: In-place Marking 


# 73. Set Matrix Zeroes

## 1. Problem Understanding (Short)

We are given an `m x n` matrix. If any cell contains `0`, we must set its entire row and column to `0`. The modification must be done **in-place**.

The challenge is to avoid using extra space proportional to the matrix size.

---

## 2. Brute Force Approach (Summary)

### Idea

Whenever a `0` is found, mark all cells in its row and column for later conversion to `0`.

### Approach

* Traverse the matrix.
* Store rows and columns containing zeros in separate arrays.
* Traverse again and set cells to zero if their row or column is marked.

### Complexity

* Time: **O(m × n)**
* Space: **O(m + n)**

### Limitation

Uses additional space, whereas the problem asks for an in-place solution.

---

# 3. Most Efficient Approach

## Intuition

Instead of using separate row and column arrays, use the **first row and first column as markers**.

* If `matrix[i][j] == 0`

  * Mark row using `matrix[i][0] = 0`
  * Mark column using `matrix[0][j] = 0`
* Since `matrix[0][0]` cannot represent both first row and first column, maintain an extra variable for the first column.

This allows us to use the matrix itself as storage.

### Java Code

```java
class Solution {
    public void setZeroes(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int col0 = 1;

        for (int i = 0; i < rows; i++) {
            if (matrix[i][0] == 0) {
                col0 = 0;
            }

            for (int j = 1; j < cols; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        for (int i = rows - 1; i >= 0; i--) {
            for (int j = cols - 1; j >= 1; j--) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }

            if (col0 == 0) {
                matrix[i][0] = 0;
            }
        }
    }
}
```

### Time Complexity

```text
O(m × n)
```

### Space Complexity

```text
O(1)
```

---

## 4. Algorithm

1. Use the first row and first column as markers.
2. Traverse the matrix.
3. If a zero is found:

   * Mark its row using first column.
   * Mark its column using first row.
4. Store whether the first column needs to become zero using `col0`.
5. Traverse the matrix from bottom-right.
6. Set cells to zero based on row/column markers.
7. Update first column separately using `col0`.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Matrix Marking / In-Place State Encoding**

### Signals

* Matrix modification in-place.
* Need to remember row/column information.
* Constant space requirement.

### Memory Trick

> "Need row and column flags but no extra space? Store flags inside the matrix itself."

---

## 6. Interview Explanation

> I first considered storing rows and columns containing zeros in separate arrays, which would require O(m+n) extra space. Since the problem asks for an in-place solution, I used the first row and first column as marker arrays. Whenever a zero is encountered, I mark its row and column in these positions. Since matrix[0][0] cannot independently represent both the first row and first column, I maintain a separate variable for the first column. In a second pass, I use these markers to update the matrix. This achieves O(m×n) time and O(1) extra space.

---

# 289. Game of Life

## 1. Problem Understanding (Short)

Given the current state of Conway's Game of Life, compute the next state simultaneously.

Rules depend on the number of live neighbors around each cell.

The challenge is that updates must happen simultaneously, meaning modified cells should not affect neighbor calculations.

---

## 2. Brute Force Approach (Summary)

### Idea

Create a copy of the original board.

### Approach

* Use copied board to count neighbors.
* Update original board according to rules.

### Complexity

* Time: **O(m × n)**
* Space: **O(m × n)**

### Limitation

Uses additional matrix storage.

---

# 3. Most Efficient Approach

## Intuition

Use temporary states:

| Original | New | Encode |
| -------- | --- | ------ |
| 1        | 0   | -1     |
| 0        | 1   | 2      |

During neighbor counting:

* `1` and `-1` were originally alive.
* `0` and `2` were originally dead.

This preserves original information while updating in-place.

### Java Code

```java
class Solution {

    public void gameOfLife(int[][] board) {

        int rows = board.length;
        int cols = board[0].length;

        int[][] directions = {
            {-1,-1},{-1,0},{-1,1},
            {0,-1},{0,1},
            {1,-1},{1,0},{1,1}
        };

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {

                int liveNeighbors = 0;

                for(int[] dir : directions) {
                    int r = i + dir[0];
                    int c = j + dir[1];

                    if(r >= 0 && r < rows && c >= 0 && c < cols) {
                        if(board[r][c] == 1 || board[r][c] == -1) {
                            liveNeighbors++;
                        }
                    }
                }

                if(board[i][j] == 1) {
                    if(liveNeighbors < 2 || liveNeighbors > 3) {
                        board[i][j] = -1;
                    }
                } else {
                    if(liveNeighbors == 3) {
                        board[i][j] = 2;
                    }
                }
            }
        }

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {

                if(board[i][j] == -1) {
                    board[i][j] = 0;
                } else if(board[i][j] == 2) {
                    board[i][j] = 1;
                }
            }
        }
    }
}
```

### Time Complexity

```text
O(m × n)
```

### Space Complexity

```text
O(1)
```

---

## 4. Algorithm

1. Traverse each cell.
2. Count live neighbors.
3. Apply rules:

   * Live → Dead = -1
   * Dead → Live = 2
4. Complete traversal.
5. Convert:

   * -1 → 0
   * 2 → 1
6. Return updated board.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**In-Place State Transition**

### Signals

* Simultaneous updates.
* Need old state while computing new state.
* Constant space requirement.

### Memory Trick

> "Store both old and new state in the same cell using special values."

---

## 6. Interview Explanation

> The main challenge is that all updates must happen simultaneously. If I update cells directly, neighbor counts become incorrect. To avoid extra space, I encode state transitions using temporary values. A live cell becoming dead is stored as -1, and a dead cell becoming alive is stored as 2. While counting neighbors, I consider both 1 and -1 as originally alive. After processing the entire board, I perform a final pass to convert temporary states into their final values. This achieves O(m×n) time and O(1) extra space.

---

# 498. Diagonal Traverse

## 1. Problem Understanding (Short)

Given an `m × n` matrix, return all elements in diagonal order.

Traversal alternates:

* Up-right ↗
* Down-left ↙

for every diagonal.

---

## 2. Brute Force Approach (Summary)

### Idea

Simulate movement carefully with many boundary checks.

### Complexity

* Time: **O(m × n)**
* Space: **O(1)** (excluding result)

### Limitation

Boundary handling becomes complicated and error-prone.

---

# 3. Most Efficient Approach

## Intuition

All cells belonging to the same diagonal have:

```text
row + col = constant
```

For each diagonal:

* Collect elements.
* Reverse even diagonals.
* Keep odd diagonals as is.

This naturally creates the required zig-zag order.

### Java Code

```java
class Solution {
    public int[] findDiagonalOrder(int[][] mat) {

        int m = mat.length;
        int n = mat[0].length;

        int[] result = new int[m * n];
        int index = 0;

        for (int d = 0; d < m + n - 1; d++) {

            List<Integer> diagonal = new ArrayList<>();

            int row = d < n ? 0 : d - n + 1;
            int col = d < n ? d : n - 1;

            while (row < m && col >= 0) {
                diagonal.add(mat[row][col]);
                row++;
                col--;
            }

            if (d % 2 == 0) {
                Collections.reverse(diagonal);
            }

            for (int num : diagonal) {
                result[index++] = num;
            }
        }

        return result;
    }
}
```

### Time Complexity

```text
O(m × n)
```

### Space Complexity

```text
O(min(m,n))
```

---

## 4. Algorithm

1. Iterate through all diagonals.
2. For each diagonal:

   * Collect elements where `row + col = d`.
3. Reverse elements for even diagonals.
4. Append to answer.
5. Return final array.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Matrix Diagonal Traversal**

### Signals

* Traverse matrix diagonally.
* Alternate traversal direction.
* Relation involving row and column indices.

### Memory Trick

> "Same diagonal means row + col remains constant."

---

## 6. Interview Explanation

> The key observation is that all elements on a diagonal share the same value of row + column. Therefore, I iterate through each diagonal independently and collect its elements. To achieve the required zig-zag order, I reverse the elements of even-numbered diagonals while keeping odd-numbered diagonals unchanged. This avoids complex movement logic and boundary handling while still visiting every element exactly once, resulting in O(m×n) time complexity.

----------------------------------------------------------------------------------------------
Pattern 82: Prefix/Suffix Products
----------------------------------------------------------------------------------------------

# 238. Product of Array Except Self

## 1. Problem Understanding (Short)

Given an integer array `nums`, return an array `answer` where:

```text
answer[i] = product of all elements except nums[i]
```

Constraints:

* Division is not allowed.
* Solution must run in **O(n)** time.
* Extra space should be minimized.

---

## 2. Brute Force Approach (Summary)

### Idea

For every index, multiply all other elements except itself.

### Approach

* For each position `i`, iterate through the entire array.
* Skip `i`.
* Compute product.

### Complexity

* Time: **O(n²)**
* Space: **O(1)**

### Limitation

Too slow for large inputs.

---

# 3. Most Efficient Approach

## Intuition

For each index:

```text
answer[i] = (product of elements on left)
            ×
            (product of elements on right)
```

Instead of recomputing products repeatedly:

* First pass stores prefix products.
* Second pass multiplies suffix products.

This eliminates the need for division.

### Java Code

```java
class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] result = new int[n];

        result[0] = 1;

        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }

        int suffix = 1;

        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;
            suffix *= nums[i];
        }

        return result;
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

*(excluding output array)*

---

## 4. Algorithm

1. Create result array.
2. Store prefix product at every index.
3. Maintain `suffix = 1`.
4. Traverse from right to left.
5. Multiply current result with suffix product.
6. Update suffix.
7. Return result.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Prefix-Suffix Product**

### Signals

* Product excluding current element.
* Division not allowed.
* Linear-time requirement.

### Memory Trick

> "For every index, answer = Left Product × Right Product."

---

## 6. Interview Explanation

> A brute-force solution would compute the product of all other elements for every index, resulting in O(n²) time. Since division is not allowed, I use prefix and suffix products. In the first pass, I store the product of all elements to the left of each index. In the second pass, I maintain a running suffix product and multiply it with the stored prefix value. This allows every answer to be computed in O(1) time per index, giving an overall O(n) solution with constant extra space.

---

# 845. Longest Mountain in Array

## 1. Problem Understanding (Short)

A mountain is a subarray that:

```text
Strictly Increasing
then
Strictly Decreasing
```

and has length at least 3.

We need to find the length of the longest mountain.

---

## 2. Brute Force Approach (Summary)

### Idea

Treat every index as a possible peak.

### Approach

* Expand left while increasing.
* Expand right while decreasing.
* Compute mountain length.

### Complexity

* Time: **O(n²)**
* Space: **O(1)**

### Limitation

Repeated expansions lead to unnecessary work.

---

# 3. Most Efficient Approach

## Intuition

A valid peak satisfies:

```text
arr[i-1] < arr[i] > arr[i+1]
```

Once a peak is found:

* Expand left to find mountain start.
* Expand right to find mountain end.
* Update maximum length.
* Skip processed region.

### Java Code

```java
class Solution {
    public int longestMountain(int[] arr) {

        int n = arr.length;
        int longest = 0;
        int i = 1;

        while (i < n - 1) {

            boolean isPeak =
                    arr[i] > arr[i - 1] &&
                    arr[i] > arr[i + 1];

            if (!isPeak) {
                i++;
                continue;
            }

            int left = i;
            int right = i;

            while (left > 0 &&
                   arr[left] > arr[left - 1]) {
                left--;
            }

            while (right < n - 1 &&
                   arr[right] > arr[right + 1]) {
                right++;
            }

            longest = Math.max(longest,
                    right - left + 1);

            i = right;
        }

        return longest;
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

1. Traverse array looking for peaks.
2. Peak condition:

   * Greater than left element.
   * Greater than right element.
3. Expand left while increasing.
4. Expand right while decreasing.
5. Calculate mountain length.
6. Update maximum.
7. Skip processed portion.
8. Return answer.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Peak Expansion / Two-Pointer Expansion**

### Signals

* Increasing then decreasing sequence.
* Need longest valid segment.
* Local peak defines a valid structure.

### Memory Trick

> "Find the peak first, then expand both sides."

---

## 6. Interview Explanation

> A mountain must have a peak with a strictly increasing sequence before it and a strictly decreasing sequence after it. Therefore, instead of checking every subarray, I identify valid peaks directly. Once a peak is found, I expand left to find the beginning of the increasing slope and expand right to find the end of the decreasing slope. Each element is processed at most a constant number of times, resulting in an O(n) solution with O(1) extra space.

---

# 2483. Minimum Penalty for a Shop

## 1. Problem Understanding (Short)

The shop receives customers represented by:

```text
'Y' → customer arrives
'N' → no customer
```

If the shop closes at hour `i`:

### Penalty Rules

* Open during an hour with `N` → penalty +1
* Closed during an hour with `Y` → penalty +1

Return the earliest closing hour with the minimum penalty.

---

## 2. Brute Force Approach (Summary)

### Idea

Try every possible closing hour.

### Approach

For each closing hour:

* Count all `N` before closing.
* Count all `Y` after closing.

Choose minimum penalty.

### Complexity

* Time: **O(n²)**
* Space: **O(1)**

### Limitation

Repeated counting causes inefficiency.

---

# 3. Most Efficient Approach

## Intuition

Suppose shop closes at hour 0:

```text
Penalty = total number of Y
```

As we move the closing hour from left to right:

### If current char = Y

Previously:

```text
closed while customer comes
```

Penalty decreases by 1.

### If current char = N

Previously:

```text
no penalty
```

Now shop remains open unnecessarily.

Penalty increases by 1.

Track the minimum penalty while scanning.

### Java Code

```java
class Solution {
    public int bestClosingTime(String customers) {

        int penalty = 0;

        for (char ch : customers.toCharArray()) {
            if (ch == 'Y') {
                penalty++;
            }
        }

        int minPenalty = penalty;
        int answer = 0;

        for (int i = 0; i < customers.length(); i++) {

            if (customers.charAt(i) == 'Y') {
                penalty--;
            } else {
                penalty++;
            }

            if (penalty < minPenalty) {
                minPenalty = penalty;
                answer = i + 1;
            }
        }

        return answer;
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

1. Assume shop closes at hour 0.
2. Initial penalty = count of all `Y`.
3. Traverse hours from left to right.
4. If current hour contains:

   * `Y` → penalty decreases.
   * `N` → penalty increases.
5. Track minimum penalty and corresponding closing hour.
6. Return earliest hour with minimum penalty.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Prefix-Suffix Cost Optimization / Running Penalty**

### Signals

* Try every partition point.
* Need minimum cost after split.
* Cost changes incrementally while moving boundary.

### Memory Trick

> "Treat every closing hour as a partition and update penalty dynamically instead of recalculating."

---

## 6. Interview Explanation

> The brute-force approach would evaluate every possible closing hour and calculate penalties separately, resulting in O(n²) complexity. Instead, I observe that moving the closing hour by one position only changes the penalty based on the current character. If the character is 'Y', the penalty decreases because that customer is now served. If the character is 'N', the penalty increases because the shop stays open unnecessarily. By maintaining a running penalty and tracking the minimum value, I can determine the optimal closing hour in O(n) time and O(1) space.

----------------------------------------------------------------------------------------------
Pattern 83: Plus One 
----------------------------------------------------------------------------------------------
# 66. Plus One

## 1. Problem Understanding (Short)

We are given an integer represented as an array of digits, where each element contains a single digit.

We need to add **1** to the number and return the resulting digit array.

Example:

```text
[1,2,3] → [1,2,4]
[9,9,9] → [1,0,0,0]
```

The main challenge is handling carry propagation.

---

## 2. Brute Force Approach (Summary)

### Idea

Convert the array into a number, add 1, and convert it back.

### Complexity

* Time: O(n)
* Space: O(n)

### Limitation

The number can be much larger than Java's primitive data types, causing overflow.

---

# 3. Most Efficient Approach

## Intuition

Addition starts from the least significant digit.

* If a digit is less than 9, increment it and return.
* If digit is 9, it becomes 0 and carry continues.
* If all digits are 9, create a new array with leading 1.

### Java Code

```java
class Solution {
    public int[] plusOne(int[] digits) {

        int n = digits.length;

        for (int i = n - 1; i >= 0; i--) {

            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }

            digits[i] = 0;
        }

        int[] result = new int[n + 1];
        result[0] = 1;

        return result;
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

*(excluding output array when needed)*

---

## 4. Algorithm

1. Start from the last digit.
2. If digit < 9:

   * Increment it.
   * Return array.
3. Otherwise:

   * Set digit to 0.
   * Continue carry.
4. If loop finishes:

   * Create new array of size n+1.
   * Put 1 at index 0.
5. Return result.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Elementary Addition / Carry Propagation**

### Signals

* Digit array representation.
* Addition operation.
* Carry handling.

### Memory Trick

> "Start from the rightmost digit and propagate carry exactly like manual addition."

---

## 6. Interview Explanation

> Since the number is stored digit-by-digit, I simulate elementary addition. Starting from the least significant digit, if the current digit is less than 9, I increment it and return immediately because no further carry is needed. If the digit is 9, it becomes 0 and the carry moves left. If every digit becomes 0, the original number consisted entirely of 9s, so I create a new array with a leading 1. This gives O(n) time and O(1) extra space.

---

# 43. Multiply Strings

## 1. Problem Understanding (Short)

Given two non-negative integers represented as strings, return their product as a string.

Constraints:

* Cannot use `BigInteger`.
* Cannot directly convert entire strings into integers.

Example:

```text
"123" × "45" = "5535"
```

---

## 2. Brute Force Approach (Summary)

### Idea

Convert strings to integers, multiply, and convert back.

### Limitation

Numbers may exceed built-in numeric limits.

---

# 3. Most Efficient Approach

## Intuition

Simulate the multiplication process exactly as done on paper.

For numbers of lengths:

```text
m and n
```

the maximum product length is:

```text
m + n
```

Store intermediate products in an array.

### Java Code

```java
class Solution {
    public String multiply(String num1, String num2) {

        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        int m = num1.length();
        int n = num2.length();

        int[] result = new int[m + n];

        for (int i = m - 1; i >= 0; i--) {

            for (int j = n - 1; j >= 0; j--) {

                int mul =
                    (num1.charAt(i) - '0') *
                    (num2.charAt(j) - '0');

                int p1 = i + j;
                int p2 = i + j + 1;

                int sum = mul + result[p2];

                result[p2] = sum % 10;
                result[p1] += sum / 10;
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int num : result) {
            if (!(sb.length() == 0 && num == 0)) {
                sb.append(num);
            }
        }

        return sb.toString();
    }
}
```

### Time Complexity

```text
O(m × n)
```

### Space Complexity

```text
O(m + n)
```

---

## 4. Algorithm

1. Create result array of size `m + n`.
2. Multiply every digit of first number with every digit of second number.
3. Store product at correct positions.
4. Handle carry immediately.
5. Build final string by skipping leading zeros.
6. Return answer.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Simulation of Grade-School Multiplication**

### Signals

* Strings represent very large integers.
* Multiplication required.
* Numeric conversion prohibited.

### Memory Trick

> "Use the same multiplication method taught in school and store intermediate results in an array."

---

## 6. Interview Explanation

> Since the numbers can exceed primitive numeric limits, direct conversion is not possible. I simulate the traditional multiplication process digit by digit. For digits at positions i and j, their contribution goes to positions i+j and i+j+1 in the result array. I accumulate products and carries directly in this array. After processing all digit pairs, I build the final string while skipping leading zeros. This runs in O(m×n) time and uses O(m+n) space.

---

# 989. Add to Array-Form of Integer

## 1. Problem Understanding (Short)

An integer is represented as an array of digits.

Given:

* Array `num`
* Integer `k`

Return:

```text
num + k
```

as an array of digits.

---

## 2. Brute Force Approach (Summary)

### Idea

Convert array into integer, add k, then convert back.

### Limitation

Overflow for large inputs.

---

# 3. Most Efficient Approach

## Intuition

Perform addition exactly as we do manually.

Process:

* Last digit of array.
* Last digit of k.
* Carry.

No conversion is needed.

### Java Code

```java
class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {

        LinkedList<Integer> result = new LinkedList<>();

        int i = num.length - 1;
        int carry = 0;

        while (i >= 0 || k > 0 || carry > 0) {

            int sum = carry;

            if (i >= 0) {
                sum += num[i--];
            }

            if (k > 0) {
                sum += k % 10;
                k /= 10;
            }

            result.addFirst(sum % 10);
            carry = sum / 10;
        }

        return result;
    }
}
```

### Time Complexity

```text
O(max(n, digits(k)))
```

### Space Complexity

```text
O(max(n, digits(k)))
```

---

## 4. Algorithm

1. Start from end of array.
2. Extract last digit from k.
3. Add digits and carry.
4. Insert resulting digit at front.
5. Update carry.
6. Continue until all digits and carry are processed.
7. Return result.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Digit-by-Digit Addition**

### Signals

* Large integer stored as digits.
* Addition operation.
* Overflow concerns.

### Memory Trick

> "Treat k as another number and perform manual addition from right to left."

---

## 6. Interview Explanation

> Instead of converting the array into a numeric type, I perform digit-by-digit addition from the least significant side. At every step, I add the current array digit, the current digit of k, and any carry from the previous step. The generated digit is placed into the answer, and the carry is propagated forward. This approach safely handles arbitrarily large numbers while maintaining linear complexity.

---

# 67. Add Binary

## 1. Problem Understanding (Short)

Given two binary strings `a` and `b`, return their sum as a binary string.

Example:

```text
a = "11"
b = "1"

Output = "100"
```

The challenge is handling binary carry correctly.

---

## 2. Brute Force Approach (Summary)

### Idea

Convert binary strings to decimal integers, add them, and convert back.

### Limitation

Binary strings may exceed integer limits.

---

# 3. Most Efficient Approach

## Intuition

Simulate binary addition.

Binary rules:

```text
0 + 0 = 0
0 + 1 = 1
1 + 1 = 10
1 + 1 + 1 = 11
```

Process from right to left while maintaining carry.

### Java Code

```java
class Solution {
    public String addBinary(String a, String b) {

        StringBuilder result = new StringBuilder();

        int i = a.length() - 1;
        int j = b.length() - 1;

        int carry = 0;

        while (i >= 0 || j >= 0 || carry != 0) {

            int sum = carry;

            if (i >= 0) {
                sum += a.charAt(i--) - '0';
            }

            if (j >= 0) {
                sum += b.charAt(j--) - '0';
            }

            result.append(sum % 2);
            carry = sum / 2;
        }

        return result.reverse().toString();
    }
}
```

### Time Complexity

```text
O(max(m, n))
```

### Space Complexity

```text
O(max(m, n))
```

---

## 4. Algorithm

1. Initialize pointers at end of both strings.
2. Maintain carry.
3. Add current bits and carry.
4. Append `sum % 2`.
5. Update carry as `sum / 2`.
6. Continue until all digits are processed.
7. Reverse and return result.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Binary Arithmetic Simulation**

### Signals

* Binary strings.
* Addition operation.
* Large input size.

### Memory Trick

> "Exactly like decimal addition, but carry is based on division by 2."

---

## 6. Interview Explanation

> Since the binary strings can be larger than built-in numeric types, converting them to integers is not reliable. Instead, I simulate binary addition from right to left. At each step, I add the current bits and any carry from the previous step. The current result bit is obtained using modulo 2, and the new carry is obtained using integer division by 2. After processing all digits, I reverse the accumulated result and return it. This gives O(n) time complexity with linear auxiliary space.

----------------------------------------------------------------------------------------------
Pattern 84: In-place from End
----------------------------------------------------------------------------------------------

# 88. Merge Sorted Array

## 1. Problem Understanding (Short)

We are given two sorted arrays:

* `nums1` of size `m + n`, where the first `m` elements are valid and the remaining `n` positions are empty (`0` placeholders).
* `nums2` of size `n`.

We need to merge `nums2` into `nums1` such that the final array remains sorted.

The merge must be performed **in-place**.

---

## 2. Brute Force Approach (Summary)

### Idea

Copy all elements of `nums2` into the empty positions of `nums1` and then sort the entire array.

### Complexity

* Time: **O((m+n) log(m+n))**
* Space: **O(1)** (depending on sorting implementation)

### Limitation

We are not utilizing the fact that both arrays are already sorted.

---

# 3. Most Efficient Approach

## Intuition

A common mistake is to merge from the beginning.

The problem is that valid elements in `nums1` may get overwritten.

Since `nums1` already has extra space at the end, we can merge **from right to left**.

Maintain three pointers:

```text
i = last valid element in nums1
j = last element in nums2
k = last position of nums1
```

At each step:

* Place the larger element at position `k`.
* Move the corresponding pointer backward.

This avoids shifting elements.

### Java Code

```java
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while (i >= 0 && j >= 0) {

            if (nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }

        while (j >= 0) {
            nums1[k--] = nums2[j--];
        }
    }
}
```

### Time Complexity

```text
O(m + n)
```

### Space Complexity

```text
O(1)
```

---

## 4. Algorithm

1. Initialize:

   * `i = m - 1`
   * `j = n - 1`
   * `k = m + n - 1`
2. Compare `nums1[i]` and `nums2[j]`.
3. Place the larger value at `nums1[k]`.
4. Move corresponding pointers.
5. Continue until one array is exhausted.
6. Copy remaining elements of `nums2` if any.
7. Return modified `nums1`.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Two Pointers from the End**

### Signals

* Two sorted arrays.
* In-place merge required.
* Extra space available at the end of first array.

### Memory Trick

> "Whenever a sorted array has vacant space at the end, merge backwards."

---

## 6. Interview Explanation

> Since both arrays are already sorted, sorting again would be inefficient. The key observation is that nums1 has enough empty space at the end to hold all elements. To avoid overwriting valid elements, I start filling from the last index. I compare the largest unprocessed elements from both arrays and place the larger one at the end. This way every element is moved exactly once, resulting in O(m+n) time and O(1) extra space.

---

# 977. Squares of a Sorted Array

## 1. Problem Understanding (Short)

Given a sorted array that may contain:

* Negative numbers
* Zero
* Positive numbers

Return a new array containing the squares of all elements in **sorted order**.

Example:

```text
[-4,-1,0,3,10]

Squares:
[16,1,0,9,100]

Output:
[0,1,9,16,100]
```

The challenge is that squaring negative numbers can change their order.

---

## 2. Brute Force Approach (Summary)

### Idea

1. Square every element.
2. Sort the resulting array.

### Complexity

* Time: **O(n log n)**
* Space: **O(n)**

### Limitation

We ignore the fact that the original array is already sorted.

---

# 3. Most Efficient Approach

## Intuition

The largest square will always come from one of the two ends:

```text
Most negative value  OR  Largest positive value
```

Example:

```text
[-7,-3,2,3,11]

Squares:
49,9,4,9,121
```

The largest square is either:

```text
|-7| = 7
or
|11| = 11
```

Use two pointers:

```text
left = 0
right = n - 1
```

Fill the result array from the end.

### Java Code

```java
class Solution {
    public int[] sortedSquares(int[] nums) {

        int n = nums.length;

        int[] result = new int[n];

        int left = 0;
        int right = n - 1;

        int index = n - 1;

        while (left <= right) {

            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            if (leftSquare > rightSquare) {
                result[index--] = leftSquare;
                left++;
            } else {
                result[index--] = rightSquare;
                right--;
            }
        }

        return result;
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

1. Create result array.
2. Initialize:

   * `left = 0`
   * `right = n - 1`
   * `index = n - 1`
3. Compare squares of both ends.
4. Place larger square at current result position.
5. Move corresponding pointer.
6. Decrement index.
7. Continue until pointers cross.
8. Return result.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Two Pointers on Sorted Array**

### Signals

* Input array is sorted.
* Transformation (square) disturbs ordering.
* Need sorted output.
* Largest value can come from either end.

### Memory Trick

> "When negatives and positives are mixed, compare absolute values from both ends."

---

## 6. Interview Explanation

> A straightforward approach would be to square every element and then sort the result, which takes O(n log n) time. However, because the input array is already sorted, the largest squared value must come from either the most negative element or the most positive element. Therefore, I use two pointers at both ends of the array and compare their squares. The larger square is placed at the end of the result array, and the corresponding pointer moves inward. This allows me to build the sorted squared array in a single pass with O(n) time complexity.


----------------------------------------------------------------------------------------------

Pattern 85: Cyclic Sort
----------------------------------------------------------------------------------------------
# 41. First Missing Positive

## 1. Problem Understanding (Short)

Given an unsorted integer array, find the **smallest missing positive integer**.

Examples:

```text
[1,2,0]      → 3
[3,4,-1,1]   → 2
[7,8,9,11,12]→ 1
```

Key observation:

* We only care about positive numbers in the range **[1, n]** where `n = nums.length`.
* Any number ≤ 0 or > n cannot affect the answer.

---

## 2. Brute Force Approach (Summary)

### Idea

Store all positive numbers in a HashSet.

### Approach

* Insert all numbers into a set.
* Check sequentially from 1 onwards.
* Return the first missing number.

### Complexity

* Time: **O(n)**
* Space: **O(n)**

### Limitation

The problem expects constant extra space.

---

# 3. Most Efficient Approach

## Intuition

For an array of length `n`, the answer must lie in:

```text
[1, n + 1]
```

Place every number `x` at its correct index:

```text
x should be at index x - 1
```

Example:

```text
[3,4,-1,1]

After placement:

[1,-1,3,4]
```

Now scan:

```text
index 0 should contain 1
index 1 should contain 2
```

Since index 1 doesn't contain 2, answer = 2.

This is often called **Cyclic Sort / Index Placement**.

### Java Code

```java
class Solution {
    public int firstMissingPositive(int[] nums) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {

            while (
                nums[i] > 0 &&
                nums[i] <= n &&
                nums[nums[i] - 1] != nums[i]
            ) {
                int correctIndex = nums[i] - 1;

                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;
            }
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        return n + 1;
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

1. Traverse array.
2. Place every valid number `x` at index `x - 1`.
3. Continue swapping until current number is either:

   * Out of range
   * Already at correct position
4. Scan array again.
5. First index where:

   ```text
   nums[i] != i + 1
   ```

   gives the answer.
6. If all positions are correct, return `n + 1`.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Cyclic Sort / Index Placement**

### Signals

* Array contains values in a bounded range.
* Need missing or duplicate information.
* O(1) space requirement.
* Elements can be rearranged.

### Memory Trick

> "Whenever numbers belong to range [1, n], try placing each number at index (value - 1)."

---

## 6. Interview Explanation

> Since we're looking for the smallest missing positive and the array length is n, the answer must lie between 1 and n+1. I use the array itself as a hash structure by placing every number x at index x−1. After all valid numbers are positioned correctly, the first index where nums[i] ≠ i+1 indicates the smallest missing positive. This achieves O(n) time and O(1) extra space.

---

# 268. Missing Number

## 1. Problem Understanding (Short)

Given an array containing `n` distinct numbers from:

```text
[0, n]
```

exactly one number is missing.

Return the missing number.

Example:

```text
[3,0,1] → 2
```

---

## 2. Brute Force Approach (Summary)

### Idea

Sort the array and find the missing value.

### Complexity

* Time: **O(n log n)**
* Space: **O(1)**

### Limitation

Sorting is unnecessary.

---

# 3. Most Efficient Approach

## Intuition

Numbers should contain:

```text
0 + 1 + 2 + ... + n
```

Expected sum:

\frac{n(n+1)}{2}

Missing number:

```text
Expected Sum - Actual Sum
```

### Java Code

```java
class Solution {
    public int missingNumber(int[] nums) {

        int n = nums.length;

        int expectedSum = n * (n + 1) / 2;

        int actualSum = 0;

        for (int num : nums) {
            actualSum += num;
        }

        return expectedSum - actualSum;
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

1. Compute expected sum from 0 to n.
2. Compute actual array sum.
3. Return difference.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Mathematical Formula / Missing Element**

### Signals

* Range is known.
* Exactly one number missing.
* Distinct elements.

### Memory Trick

> "Known range + one missing number = Expected Sum − Actual Sum."

---

## 6. Interview Explanation

> Since the array contains numbers from 0 to n with exactly one missing value, I can calculate the expected sum of the complete range and subtract the actual sum of the array. The difference directly gives the missing number. This approach runs in O(n) time and uses O(1) extra space.

### Alternative Interview Follow-Up

Using XOR:

```java
class Solution {
    public int missingNumber(int[] nums) {

        int xor = nums.length;

        for (int i = 0; i < nums.length; i++) {
            xor ^= i ^ nums[i];
        }

        return xor;
    }
}
```

Because:

```text
a ^ a = 0
0 ^ b = b
```

all matching numbers cancel out, leaving only the missing number.

---

# 287. Find the Duplicate Number

## 1. Problem Understanding (Short)

Given:

* Array length = `n + 1`
* Numbers range from `1` to `n`
* Exactly one duplicate number exists
* Duplicate may appear multiple times
* Cannot modify array
* O(1) extra space required

Return the duplicate number.

Example:

```text
[1,3,4,2,2]
```

Output:

```text
2
```

---

## 2. Brute Force Approach (Summary)

### Approach 1: Nested Loops

Compare every pair.

### Complexity

* Time: **O(n²)**
* Space: **O(1)**

### Approach 2: HashSet

Store seen numbers.

### Complexity

* Time: **O(n)**
* Space: **O(n)**

### Limitation

Violates constant-space requirement.

---

# 3. Most Efficient Approach

## Intuition

Treat the array as a linked list.

Each value points to the next index:

```text
index -> nums[index]
```

Since one value is duplicated, two indices point to the same node, creating a cycle.

The problem becomes:

```text
Find the entrance of a cycle.
```

Use **Floyd's Cycle Detection (Tortoise and Hare)**.

### Phase 1

Find intersection point inside cycle.

### Phase 2

Move one pointer to start.

Both move one step.

Their meeting point is the duplicate number.

### Java Code

```java
class Solution {
    public int findDuplicate(int[] nums) {

        int slow = nums[0];
        int fast = nums[0];

        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        slow = nums[0];

        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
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

### Phase 1: Detect Cycle

1. Initialize slow and fast pointers.
2. Slow moves one step.
3. Fast moves two steps.
4. Continue until they meet.

### Phase 2: Find Cycle Entrance

1. Reset slow to start.
2. Move both one step.
3. Meeting point is duplicate value.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Floyd's Cycle Detection (Linked List Cycle)**

### Signals

* Array size = n + 1.
* Values range [1, n].
* Exactly one duplicate.
* O(1) space required.
* Cannot modify array.

### Memory Trick

> "Value range [1, n] with n+1 elements guarantees a cycle. Think of values as next pointers."

---

## 6. Interview Explanation

> Since the array contains n+1 elements but only n possible values, the Pigeonhole Principle guarantees a duplicate. If we interpret each value as a pointer to another index, the duplicate creates a cycle in this implicit linked list. Therefore, the problem reduces to finding the entry point of a cycle. I use Floyd's Tortoise and Hare algorithm: first detect an intersection inside the cycle, then reset one pointer to the beginning and move both one step at a time. Their meeting point is the duplicate number. This satisfies the O(n) time and O(1) space constraints.

# 442. Find All Duplicates in an Array

## 1. Problem Understanding (Short)

Given an integer array `nums` of length `n` where:

```text
1 ≤ nums[i] ≤ n
```

Each integer appears either:

* Once, or
* Twice

Return all elements that appear **twice**.

Example:

```text
nums = [4,3,2,7,8,2,3,1]

Output = [2,3]
```

The challenge is to achieve:

* **O(n)** Time
* **O(1)** Extra Space (excluding output list)

---

## 2. Brute Force Approach (Summary)

### Approach 1: Nested Loops

For each element, count its occurrences.

### Complexity

* Time: **O(n²)**
* Space: **O(1)**

### Approach 2: HashSet

* Store seen numbers.
* If already present, add to answer.

### Complexity

* Time: **O(n)**
* Space: **O(n)**

### Limitation

Extra space violates the optimal constraint.

---

# 3. Most Efficient Approach

## Intuition

Since:

```text
1 ≤ nums[i] ≤ n
```

each value can be mapped to an index:

```text
value x → index x - 1
```

Use the array itself as a visited marker.

### Key Observation

When visiting number `x`:

```text
index = abs(x) - 1
```

* If value at that index is positive:

  * Mark it negative.
* If value at that index is already negative:

  * We have seen `x` before.
  * Therefore `x` is a duplicate.

Example:

```text
[4,3,2,7,8,2,3,1]

Visit 2:
nums[1] becomes negative

Visit 2 again:
nums[1] already negative

=> Duplicate = 2
```

### Java Code

```java
class Solution {
    public List<Integer> findDuplicates(int[] nums) {

        List<Integer> result = new ArrayList<>();

        for (int num : nums) {

            int index = Math.abs(num) - 1;

            if (nums[index] < 0) {
                result.add(Math.abs(num));
            } else {
                nums[index] *= -1;
            }
        }

        return result;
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

*(excluding output list)*

---

## 4. Algorithm

1. Traverse the array.
2. Compute:

   ```text
   index = abs(nums[i]) - 1
   ```
3. If `nums[index]` is already negative:

   * Add current number to answer.
4. Otherwise:

   * Mark index as visited by making it negative.
5. Return answer list.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Index Marking / Sign Flipping**

### Signals

* Values lie in range `[1, n]`.
* Need duplicate detection.
* O(1) extra space requirement.
* Array modification allowed.

### Memory Trick

> "Range [1, n] means every value owns an index. Use the sign of that index as a visited flag."

---

## 6. Interview Explanation

> Since every value lies between 1 and n, I can map each value x to index x−1. While traversing the array, I use the sign of the element at that index to indicate whether the value has been seen before. If the corresponding index is already negative, it means we've encountered the number previously, so it's a duplicate. Otherwise, I negate the value at that index to mark it as visited. This allows duplicate detection in O(n) time and O(1) extra space.

---

# 448. Find All Numbers Disappeared in an Array

## 1. Problem Understanding (Short)

Given an array of length `n` where:

```text
1 ≤ nums[i] ≤ n
```

Some numbers appear twice and some numbers are missing.

Return all numbers in the range:

```text
[1, n]
```

that do not appear in the array.

Example:

```text
nums = [4,3,2,7,8,2,3,1]

Output = [5,6]
```

---

## 2. Brute Force Approach (Summary)

### Approach 1: For Every Number

Check whether each value from `1` to `n` exists.

### Complexity

* Time: **O(n²)**
* Space: **O(1)**

### Approach 2: HashSet

Store all values.

Then check which numbers are absent.

### Complexity

* Time: **O(n)**
* Space: **O(n)**

### Limitation

Uses extra memory.

---

# 3. Most Efficient Approach

## Intuition

Again leverage:

```text
1 ≤ nums[i] ≤ n
```

Map:

```text
value x → index x - 1
```

Every number that exists in the array will mark its corresponding index.

### Marking Rule

```text
nums[x - 1] = negative
```

After marking:

* Negative index → number exists
* Positive index → number never appeared

Example:

```text
Index: 0 1 2 3 4 5 6 7
Value: 4 3 2 7 8 2 3 1
```

After marking:

```text
[-4,-3,-2,-7,8,2,-3,-1]
```

Indices 4 and 5 remain positive.

Therefore:

```text
4 + 1 = 5
5 + 1 = 6
```

Missing numbers are:

```text
[5,6]
```

### Java Code

```java
class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {

        List<Integer> result = new ArrayList<>();

        for (int num : nums) {

            int index = Math.abs(num) - 1;

            if (nums[index] > 0) {
                nums[index] *= -1;
            }
        }

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] > 0) {
                result.add(i + 1);
            }
        }

        return result;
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

*(excluding output list)*

---

## 4. Algorithm

### Mark Existing Numbers

1. Traverse array.
2. For each value:

   ```text
   index = abs(value) - 1
   ```
3. Mark corresponding index negative.

### Find Missing Numbers

4. Traverse array again.
5. If index remains positive:

   ```text
   number = index + 1
   ```
6. Add to answer.
7. Return result.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Index Marking / Presence Tracking**

### Signals

* Values restricted to `[1, n]`.
* Need missing numbers.
* O(1) space requirement.
* Array modification allowed.

### Memory Trick

> "If a number exists, mark its home index. Unmarked homes correspond to missing numbers."

---

## 6. Interview Explanation

> Since every value belongs to the range 1 to n, each number has a natural index mapping of x−1. I use the sign of elements to record whether a number has appeared. During the first pass, I mark the corresponding index as negative for every value encountered. In the second pass, any index that remains positive indicates its corresponding number never appeared in the array. This approach uses the input array itself for bookkeeping, achieving O(n) time and O(1) extra space.

---

# Pattern Connection Between 41, 442, and 448

These three problems are frequently grouped together because they rely on the same core observation:

```text
Numbers are restricted to the range [1, n]
```

| Problem                                       | Core Technique                |
| --------------------------------------------- | ----------------------------- |
| 41. First Missing Positive                    | Cyclic Sort / Index Placement |
| 442. Find All Duplicates in an Array          | Index Marking (Negative Sign) |
| 448. Find All Numbers Disappeared in an Array | Index Marking (Negative Sign) |

### Quick Interview Heuristic

Whenever you see:

```text
Array length = n
Values belong to [1, n]
Need duplicate / missing information
O(1) extra space
```

Think immediately:

```text
"Can I use the array indices as a hash map?"
```

This observation solves an entire family of array problems efficiently.


