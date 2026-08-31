Pattern 18: DFS - Connected Components / Island Counting


This is one of the most common interview questions. The decision is less about **DFS vs. BFS** and more about **what the problem is asking you to compute**.

---

# Step 1: Ask yourself these questions

### Question 1: Do I need to explore an entire connected region?

If **yes**, use either **DFS or BFS**.

Examples:

* Number of Islands
* Surrounded Regions
* Flood Fill
* Clone Graph
* Connected Components

You're simply visiting every reachable node.

Both DFS and BFS work equally well.

---

### Question 2: Do I need the shortest path?

If **yes**, use **BFS**.

Reason:

BFS explores level by level.

Example:

```
S . .
X X .
. . E
```

BFS reaches `E` using the fewest moves.

DFS may wander into a long path first.

Typical problems:

* Shortest path in an unweighted graph
* Minimum moves
* Nearest exit
* Rotten Oranges
* Word Ladder

---

### Question 3: Do I need to explore every possible path?

Usually use **DFS**.

Examples:

* Backtracking
* Maze with all paths
* N Queens
* Sudoku
* Permutations
* Combinations

DFS naturally goes deep before backtracking.

---

# Problem Statement Clues

### Use DFS/BFS (either)

Look for words like:

* connected
* region
* island
* component
* flood
* surrounded
* reachable
* visit all

Example:

> Count the number of islands.

You're just finding connected components.

---

### Use BFS

Look for:

* shortest
* minimum
* nearest
* fewest
* minimum steps
* level

Example:

> Find minimum moves to reach destination.

That's BFS.

---

### Use DFS

Look for:

* all paths
* every possibility
* generate
* combinations
* permutations
* backtracking

Example:

> Return all paths.

DFS.

---

# Grid Example

```
X X X X
X O O X
X X O X
X O X X
```

Surrounded Regions asks:

> Mark all border-connected O's.

It doesn't ask for minimum distance.

It simply wants to explore a region.

DFS or BFS both work.

---

# DFS Logic

DFS always goes deep.

Example

```
A
|
B
|
C
|
D
```

Traversal

```
A
↓
B
↓
C
↓
D
```

Uses recursion (or an explicit stack).

---

## DFS Code

```java
void dfs(int r, int c) {

    if (invalid)
        return;

    visited[r ][c ] = true;

    for (int[ ] d : dirs)
        dfs(r + d[ 0 ], c + d[ 1 ]);
}
```

Think:

> Go as far as possible before returning.

---

# BFS Logic

BFS explores level by level.

```
      A
    / | \
   B  C  D
  / \
 E   F
```

Order

```
A

B C D

E F
```

Uses a queue.

---

## BFS Code

```java
Queue<int[ ]> q = new LinkedList<>();

q.offer(new int[ ]{r, c });
visited[r ][c ] = true;

while (!q.isEmpty()) {

    int[ ] cur = q.poll();

    for (int[ ] d : dirs) {

        int nr = cur[ 0 ] + d[ 0 ];
        int nc = cur[ 1 ] + d[ 1 ];

        if (invalid || visited[nr ][nc ])
            continue;

        visited[nr ][nc ] = true;
        q.offer(new int[ ]{nr, nc });
    }
}
```

Think:

> Visit everyone one step away, then everyone two steps away, and so on.

* **DFS:** recursion or stack (Last-In, First-Out)
* **BFS:** queue (First-In, First-Out)

---

# Memory Difference

Suppose we have:

```
A
|
B
|
C
|
D
```

DFS stack

```
D
C
B
A
```

Only one path is active.

---

Suppose we have

```
        A
     / / \ \
    B C D E
```

BFS queue

```
B C D E
```

All neighbors wait in the queue.

---

# Time Complexity

For a graph with `V` vertices and `E` edges:

| Algorithm | Time     | Space |
| --------- | -------- | ----- |
| DFS       | O(V + E) | O(V)  |
| BFS       | O(V + E) | O(V)  |

For an `m × n` grid, both become **O(m × n)** because each cell is visited at most once.

---

# Interview Cheat Sheet

| Problem asks...                                                  | Choose                          |
| ---------------------------------------------------------------- | ------------------------------- |
| Connected components / islands / flood fill / surrounded regions | DFS or BFS                      |
| Shortest path in an **unweighted** graph                         | BFS                             |
| Minimum moves / nearest / fewest steps                           | BFS                             |
| All paths / combinations / permutations / backtracking           | DFS                             |
| Detect cycles (often with recursion)                             | DFS (though BFS variants exist) |
| Topological sort                                                 | DFS or BFS (Kahn's algorithm)   |

### A practical rule of thumb

* If the goal is **"Can I reach or mark everything connected?"**, think **DFS first** (or BFS if you prefer iterative code).
* If the goal is **"What's the minimum number of steps?"**, think **BFS immediately**.
* If the goal is **"Enumerate or search through possibilities."**, think **DFS with backtracking**.


# Pattern 18: DFS – Connected Components / Island Counting

This pattern is used when you need to **find, count, or modify connected groups of cells** in a 2D grid. Cells are typically connected in **4 directions** (up, down, left, right), though some problems use 8 directions.

---

# 1. 130. Surrounded Regions

## Problem Understanding

You are given an `m × n` board containing `'X'` and `'O'`.

* Any `'O'` that is **completely surrounded** by `'X'` should be converted into `'X'`.
* If an `'O'` is connected (directly or indirectly) to any border `'O'`, it should **not** be flipped.

**Goal:** Capture only the surrounded regions.

Example:
 q
```
X X X X
X O O X
X X O X
X O X X
```

Output

```
X X X X
X X X X
X X X X
X O X X
```

The bottom `'O'` remains because it touches the border.

---

# Brute Force Approach

### Idea

For every `'O'`

* Perform DFS
* Determine whether the component touches the border
* If not, flip every cell

### Why it Works

Each component is checked independently.

### Problem

The same component may be explored many times.

### Complexity

Time:

```
O((mn)²)
```

Space:

```
O(mn)
```

Not efficient.

---

# Most Efficient Approach

## Intuition

Instead of finding surrounded regions,

**Find regions that are NOT surrounded.**

Border `'O'` cells can never be captured.

Steps:

1. Traverse all border cells.
2. Whenever an `'O'` is found, DFS from it.
3. Mark all reachable `'O'` as safe (`'#'`).
4. Traverse the board.

   * Remaining `'O'` → surrounded → convert to `'X'`
   * `'#'` → restore to `'O'`

This avoids repeated DFS.

---

# Java Solution

```java
class Solution {

    private int[ ][ ] dirs = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

    public void solve(char[ ][ ] board) {

        int rows = board.length;
        int cols = board[ 0 ].length;

        for (int i = 0; i < rows; i++) {
            dfs(board, i, 0);
            dfs(board, i, cols - 1);
        }

        for (int j = 0; j < cols; j++) {
            dfs(board, 0, j);
            dfs(board, rows - 1, j);
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (board[i ][j ] == 'O')
                    board[i ][j ] = 'X';
                else if (board[i ][j ] == '#')
                    board[i ][j ] = 'O';
            }
        }
    }

    private void dfs(char[ ][ ] board, int r, int c) {

        if (r < 0 || c < 0 || r >= board.length || c >= board[ 0 ].length)
            return;

        if (board[r ][c ] != 'O')
            return;

        board[r ][c ] = '#';

        for (int[ ] d : dirs)
            dfs(board, r + d[ 0 ], c + d[ 1 ]);
    }
}
```

---

# Algorithm

1. Traverse first and last rows.
2. DFS from every border `'O'`.
3. Mark visited cells as `'#'`.
4. Traverse entire board.
5. Convert remaining `'O'` → `'X'`.
6. Restore `'#'` → `'O'`.

---

# Pattern to Identify and Remember

### Pattern

**DFS from Border**

### Recognition

Whenever the problem says

* surrounded
* enclosed
* cannot escape
* connected to boundary

Start DFS/BFS **from the boundary**, not from every cell.

Examples:

* Surrounded Regions
* Number of Enclaves
* Closed Islands

---

# Complexity Analysis

Time:

```
O(m × n)
```

Space:

```
O(m × n) recursion stack (worst case)
```

---

# Interview Explanation

> Instead of checking whether every region is surrounded, I reverse the thinking. Any region connected to the border can never be captured. So I perform DFS from every border `'O'` and mark those cells as safe. Finally, any remaining `'O'` must be enclosed, so I convert them to `'X'`. This visits each cell at most once, giving O(m × n) time complexity.

---

# 2. 200. Number of Islands

## Problem Understanding

Given a grid of `'1'` (land) and `'0'` (water),

Return the **number of islands**.

An island is formed by connected land cells (4-directionally).

Example

```
11000
11000
00100
00011
```

Output

```
3
```

---

# Brute Force Approach

For every land cell

* Explore entire island
* Count it
* Need visited array

### Complexity

Time

```
O((mn)²)
```

Space

```
O(mn)
```

---

# Most Efficient Approach

## Intuition

Every island should be explored exactly once.

Whenever an unvisited land cell is found:

* Increase count
* DFS the entire island
* Mark visited

Each land cell is visited once.

---

# Java Solution

```java
class Solution {

    private int[ ][ ] dirs={ { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

    public int numIslands(char[ ][ ] grid) {

        int count=0;

        for(int i=0;i<grid.length;i++){

            for(int j=0;j<grid[ 0 ].length;j++){

                if(grid[i ][j ]=='1'){

                    count++;
                    dfs(grid,i,j);
                }
            }
        }

        return count;
    }

    private void dfs(char[ ][ ] grid,int r,int c){

        if(r<0||c<0||r>=grid.length||c>=grid[ 0 ].length)
            return;

        if(grid[r ][c ]=='0')
            return;

        grid[r ][c ]='0';

        for(int[ ] d:dirs)
            dfs(grid,r+d[ 0 ],c+d[ 1 ]);
    }
}
```

---

# Algorithm

1. Traverse grid.
2. If land found:

   * Increment answer.
   * DFS to sink island.
3. Continue.
4. Return count.

---

# Pattern to Identify and Remember

### Pattern

**Connected Components**

Recognition:

* Count groups
* Connected cells
* Islands
* Regions
* Clusters

---

# Complexity Analysis

Time

```
O(m × n)
```

Space

```
O(m × n)
```

(recursion stack)

---

# Interview Explanation

> I iterate through every cell. Whenever I encounter an unvisited land cell, I know I've found a new island. I increment the answer and perform DFS to mark the entire connected component as visited. Since every cell is visited only once, the overall complexity is O(m × n).

---

# 3. 417. Pacific Atlantic Water Flow

## Problem Understanding

You are given a matrix of heights.

Water can flow from a cell to neighboring cells with **equal or lower height**.

Return all cells from which water can reach **both**:

* Pacific Ocean (top and left borders)
* Atlantic Ocean (bottom and right borders)

---

# Brute Force Approach

For every cell

* DFS to Pacific
* DFS to Atlantic

If both reachable

Add answer.

### Complexity

```
O((mn)²)
```

Very expensive.

---

# Most Efficient Approach

## Intuition

Reverse the water flow.

Instead of checking where water can go,

Start DFS **from the oceans** and move to neighbors with **greater than or equal height**.

Reason:

If ocean can reach a higher cell in reverse, then water from that higher cell can flow down to the ocean.

Maintain:

```
pacific[ ][ ]
atlantic[ ][ ]
```

DFS from:

Pacific

* first row
* first column

Atlantic

* last row
* last column

Cells reachable from both are the answer.

---

# Java Solution

```java
class Solution {

    private int[ ][ ] dirs = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

    public List<List<Integer>> pacificAtlantic(int[ ][ ] heights) {
        int m = heights.length;
        int n = heights[ 0 ].length;

        boolean[ ][ ] pacific = new boolean[m ][n ];
        boolean[ ][ ] atlantic = new boolean[m ][n ];

        for (int i = 0; i < m; i++) {
            dfs(heights, pacific, i, 0);
            dfs(heights, atlantic, i, n - 1);
        }
        for (int j = 0; j < n; j++) {
            dfs(heights, pacific, 0, j);
            dfs(heights, atlantic, m - 1, j);
        }
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (pacific[i ][j ] && atlantic[i ][j ]) {
                    ans.add(Arrays.asList(i, j));
                }
            }
        }
        return ans;
    }

    private void dfs(int[ ][ ] h, boolean[ ][ ] visited, int r, int c) {

        visited[r ][c ] = true;

        for (int[ ] d : dirs) {

            int nr = r + d[ 0 ];
            int nc = c + d[ 1 ];

            if (nr < 0 || nc < 0 || nr >= h.length || nc >= h[ 0 ].length)
                continue;

            if (visited[nr ][nc ])
                continue;

            if (h[nr ][nc ] < h[r ][c ])
                continue;

            dfs(h, visited, nr, nc);
        }
    }
}
```

---

# Algorithm

1. Create `pacific` and `atlantic` visited matrices.
2. Run DFS from the Pacific borders (top row and left column).
3. Run DFS from the Atlantic borders (bottom row and right column).
4. In DFS, move only to neighbors with height greater than or equal to the current cell.
5. Mark all reachable cells for each ocean.
6. Traverse the grid and collect cells marked in both matrices.
7. Return the list of common cells.

---

# Pattern to Identify and Remember

### Pattern

**Multi-Source DFS/BFS + Reverse Traversal**

### Recognition

Look for problems where:

* Multiple starting points exist (borders, gates, sources).
* You're asked which cells can reach a destination.
* Reversing the traversal is more efficient than checking each cell independently.

Similar problems include:

* Walls and Gates
* Rotting Oranges (BFS)
* As Far from Land as Possible
* Escape the Spreading Fire

---

# Complexity Analysis

**Time Complexity:** `O(m × n)`

Each cell is visited at most once in the Pacific DFS and once in the Atlantic DFS.

**Space Complexity:** `O(m × n)`

For the two visited matrices, plus the recursion stack in the worst case.

---

# Interview Explanation

> A brute-force solution would start a DFS from every cell to see if it can reach both oceans, resulting in roughly O((m × n)²) time. Instead, I reverse the flow. I start DFS from the Pacific and Atlantic borders separately, moving only to neighboring cells with equal or greater height. This identifies all cells that can flow into each ocean. The intersection of the two visited sets gives the answer. Since each cell is processed at most twice, the solution runs in O(m × n) time.


All three problems are classic **Graph + DFS/BFS (Connected Components / Flood Fill)** problems. Once you learn one DFS traversal template, the other two become straightforward variations.

---

# 547. Number of Provinces

## 1. Problem Understanding

You are given an **n × n adjacency matrix** where:

* `isConnected[i ][j ] = 1` → city `i` is directly connected to city `j`.
* `0` → no direct connection.

A **province** is a group of cities that are directly or indirectly connected.

Your task is to return **the total number of provinces**.

### Example

```
1 1 0
1 1 0
0 0 1
```

Cities 0 and 1 belong to one province.

City 2 forms another province.

Answer = **2**

---

# 2. Brute Force Approach

### Idea

Try to explore every city repeatedly and determine all connected cities without remembering previously visited cities.

This leads to revisiting the same cities many times.

### Why it works

Eventually every connected component is discovered.

### Complexity

Time:
**O(N³)** (or worse due to repeated traversals)

Space:
**O(N)**

---

# 3. Most Efficient Approach (DFS)

### Intuition

Every province is simply a **connected component** in a graph.

Algorithm:

* Keep a visited array.
* Traverse every city.
* If a city is not visited:

  * Start DFS.
  * Mark every reachable city.
  * Increase province count.

Each DFS completely explores one province.

---

# 4. Java Solution

```java
class Solution {

    public int findCircleNum(int[ ][ ] isConnected) {

        int n = isConnected.length;
        boolean[ ] visited = new boolean[n ];
        int provinces = 0;

        for (int city = 0; city < n; city++) {

            if (!visited[city ]) {
                dfs(city, isConnected, visited);
                provinces++;
            }
        }

        return provinces;
    }

    private void dfs(int city, int[ ][ ] graph, boolean[ ] visited) {

        visited[city ] = true;

        for (int neighbor = 0; neighbor < graph.length; neighbor++) {

            if (graph[city ][neighbor ] == 1 && !visited[neighbor ]) {
                dfs(neighbor, graph, visited);
            }
        }
    }
}
```

---

# 5. Algorithm

1. Create visited array.
2. Traverse every city.
3. If city not visited:

   * Run DFS.
   * Visit every connected city.
   * Increment province count.
4. Return province count.

---

# 6. Pattern to Identify and Remember

### Pattern

**Connected Components using DFS/BFS**

Recognize when the question asks:

* Number of groups
* Number of connected components
* Friend circles
* Provinces
* Networks

Whenever you hear:

> "Count independent groups"

Think:

> **DFS/BFS Connected Components**

---

# 7. Complexity Analysis

Time:

**O(N²)**

Reason:

Each row of adjacency matrix is scanned.

Space:

**O(N)**

---

# 8. Interview Explanation

> "I model every city as a graph node. Since a province is a connected component, I traverse every unvisited city using DFS. One DFS marks an entire province, so each new DFS corresponds to one province. Since every city is visited exactly once, the solution runs in O(N²)."

---

# 695. Max Area of Island

---

## 1. Problem Understanding

Given a grid of:

* `1` = land
* `0` = water

Find the **maximum area** of any island.

Area = number of connected land cells (4-directionally connected).

---

## 2. Brute Force Approach

For every land cell:

* Run DFS.
* Count island size.

Without marking visited, the same island gets counted repeatedly.

### Complexity

Time:

O((MN)²)

Space:

O(MN)

---

## 3. Most Efficient Approach (DFS)

### Intuition

Visit each island exactly once.

Whenever you find land:

* Run DFS
* Count all connected land
* Update maximum area

---

## 4. Java Solution

```java
class Solution {

    public int maxAreaOfIsland(int[ ][ ] grid) {

        int maxArea = 0;

        for (int i = 0; i < grid.length; i++) {

            for (int j = 0; j < grid[ 0 ].length; j++) {

                if (grid[i ][j ] == 1) {
                    maxArea = Math.max(maxArea, dfs(grid, i, j));
                }
            }
        }

        return maxArea;
    }

    private int dfs(int[ ][ ] grid, int row, int col) {

        if (row < 0 || col < 0 ||
            row >= grid.length || col >= grid[ 0 ].length ||
            grid[row ][col ] == 0) {

            return 0;
        }

        grid[row ][col ] = 0;

        return 1
                + dfs(grid, row + 1, col)
                + dfs(grid, row - 1, col)
                + dfs(grid, row, col + 1)
                + dfs(grid, row, col - 1);
    }
}
```

---

## 5. Algorithm

1. Traverse grid.
2. If land found:

   * Run DFS.
   * Count area.
3. Update maximum.
4. Return maximum.

---

## 6. Pattern to Identify

Pattern:

**Flood Fill / Connected Component**

Recognition:

* Largest island
* Connected land
* Area
* Region size

---

## 7. Complexity

Time:

**O(M × N)**

Space:

**O(M × N)** (DFS recursion stack in the worst case)

---

## 8. Interview Explanation

> "Every island is a connected component. I perform DFS from each unvisited land cell, count its size recursively, and keep track of the largest area. Each cell is visited only once, giving O(MN) time complexity."

---

# 733. Flood Fill

---

## 1. Problem Understanding

Given:

* Image matrix
* Starting pixel `(sr, sc)`
* New color

Replace the starting pixel and every connected pixel having the **same original color** with the new color.

---

## 2. Brute Force Approach

Repeatedly scan the matrix until no cells remain to be recolored.

Very inefficient.

### Complexity

Time:

O((MN)²)

---

## 3. Most Efficient Approach (DFS)

### Intuition

Start from `(sr, sc)`.

Only move to neighboring cells if:

* inside grid
* same original color

Paint them with the new color.

---

## 4. Java Solution

```java
class Solution {

    public int[ ][ ] floodFill(int[ ][ ] image, int sr, int sc, int color) {

        int originalColor = image[sr ][sc ];

        if (originalColor == color)
            return image;

        dfs(image, sr, sc, originalColor, color);

        return image;
    }

    private void dfs(int[ ][ ] image, int row, int col,
                     int originalColor, int newColor) {

        if (row < 0 || col < 0 ||
            row >= image.length || col >= image[ 0 ].length ||
            image[row ][col ] != originalColor) {

            return;
        }

        image[row ][col ] = newColor;

        dfs(image, row + 1, col, originalColor, newColor);
        dfs(image, row - 1, col, originalColor, newColor);
        dfs(image, row, col + 1, originalColor, newColor);
        dfs(image, row, col - 1, originalColor, newColor);
    }
}
```

---

## 5. Algorithm

1. Store original color.
2. If original color equals new color:

   * Return image.
3. Start DFS.
4. Paint current pixel.
5. Visit four neighbors having the original color.
6. Return the modified image.

---

## 6. Pattern to Identify

Pattern:

**Flood Fill (DFS/BFS on Grid)**

Recognition:

* Paint
* Color
* Replace
* Spread
* Fill neighboring cells
* Image/grid transformation

---

## 7. Complexity

Time:

**O(M × N)**

Space:

**O(M × N)** (DFS recursion stack in the worst case)

---

## 8. Interview Explanation

> "This is a standard flood-fill problem. Starting from the source pixel, I use DFS to recursively visit neighboring cells with the same original color and repaint them. I first check if the new color is already the original color to avoid unnecessary recursion. Since each pixel is processed at most once, the algorithm runs in O(MN) time."

---

# Pattern Summary for These Problems

| Problem                  | Pattern                              | Core Idea                                        |
| ------------------------ | ------------------------------------ | ------------------------------------------------ |
| 547. Number of Provinces | Connected Components (Graph DFS/BFS) | Count disconnected groups in a graph             |
| 695. Max Area of Island  | Connected Components on Grid         | Explore each island and compute its size         |
| 733. Flood Fill          | Flood Fill (Grid DFS/BFS)            | Propagate a color change through connected cells |

**Quick recognition rule:** If the problem asks you to **explore all connected nodes or cells**, **count groups**, **measure connected regions**, or **propagate changes across neighbors**, think of **DFS/BFS traversal**. The primary variation is whether you're traversing an adjacency list/matrix (graph) or a 2D grid.


These five problems are all classic **DFS/BFS on graphs or grids**. The main challenge in interviews is recognizing **what represents a node** and **when to start a traversal**.

---

# 841. Keys and Rooms

## 1. Problem Understanding

You are given `n` rooms.

* Room `0` is unlocked initially.
* Each room contains keys to other rooms.
* A key allows you to enter another room.
* Determine whether **every room can be visited**.

This is simply checking whether **every node is reachable from node 0**.

---

## 2. Brute Force Approach

For every room:

* Try to find whether it can be reached from room 0.
* Run DFS/BFS separately for every room.

### Time Complexity

O(V × (V+E))

### Space

O(V)

Very inefficient because we repeatedly traverse the graph.

---

## 3. Most Efficient Approach

### Intuition

This is exactly a **graph reachability** problem.

Treat

* Room = Node
* Key = Directed Edge

Simply perform DFS/BFS starting from room 0.

If visited rooms == total rooms

Return true.

Otherwise false.

---

## 4. Java Solution

```java
class Solution {

    public boolean canVisitAllRooms(List<List<Integer>> rooms) {

        boolean[ ] visited = new boolean[rooms.size() ];

        dfs(0, rooms, visited);

        for (boolean room : visited)
            if (!room)
                return false;

        return true;
    }

    private void dfs(int room, List<List<Integer>> rooms, boolean[ ] visited) {

        visited[room ] = true;

        for (int next : rooms.get(room)) {

            if (!visited[next ])
                dfs(next, rooms, visited);
        }
    }
}
```

---

## 5. Algorithm

1. Create visited array.
2. Start DFS from room 0.
3. Visit all reachable rooms.
4. Check whether every room was visited.
5. Return result.

---

## 6. Pattern to Identify

**Graph Traversal (DFS/BFS)**

Recognize when:

* Rooms
* Cities
* People
* Computers
* Courses

are connected through edges.

Question asks

> "Can I reach all nodes?"

Immediately think DFS/BFS.

---

## 7. Complexity

Time:

O(V+E)

Space:

O(V)

---

## 8. Interview Explanation

"I modeled each room as a graph node and every key as a directed edge. Since the problem asks whether every room is reachable from room 0, a single DFS is sufficient. After traversal, if every node is visited, we return true."

------EXTRAS--------


# 1020. Number of Enclaves

## 1. Problem Understanding

Grid contains

* 0 = sea
* 1 = land

Return the number of land cells that **cannot reach the boundary**.

---

## 2. Brute Force

For every land cell

Run DFS

See if it reaches boundary.

Time

O((mn)²)

---

## 3. Most Efficient Approach

### Key Observation

Instead of finding enclosed land,

remove all land connected to the boundary.

Whatever remains is an enclave.

Steps

* DFS from first row
* DFS from last row
* DFS from first column
* DFS from last column

Mark visited land as water.

Finally count remaining 1's.

---

## 4. Java Solution

```java
class Solution {

    int[ ][ ] dir = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

    public int numEnclaves(int[ ][ ] grid) {

        int m = grid.length;
        int n = grid[ 0 ].length;

        for(int i=0;i<m;i++){
            dfs(grid,i, 0);
            dfs(grid,i,n-1);
        }

        for(int j=0;j<n;j++){
            dfs(grid, 0,j);
            dfs(grid,m-1,j);
        }

        int count=0;

        for(int i=0;i<m;i++)
            for(int j=0;j<n;j++)
                if(grid[i ][j ]==1)
                    count++;

        return count;
    }

    private void dfs(int[ ][ ] grid,int r,int c){

        int m=grid.length,n=grid[ 0 ].length;

        if(r<0||c<0||r>=m||c>=n||grid[r ][c ]==0)
            return;

        grid[r ][c ]=0;

        for(int[ ] d:dir)
            dfs(grid,r+d[ 0 ],c+d[ 1 ]);
    }
}
```

---

## 5. Algorithm

1. DFS from every boundary land.
2. Convert reachable land to water.
3. Count remaining land.
4. Return count.

---

## 6. Pattern

**Boundary DFS**

Whenever problem says

> cannot reach boundary

Start DFS **from boundary**, not from inside.

---

## 7. Complexity

Time

O(mn)

Space

O(mn) recursion

---

## 8. Interview Explanation

"Instead of checking every land cell individually, I reverse the problem. I remove every land connected to the boundary. The remaining land cells are exactly the enclaves."

---

# 1254. Number of Closed Islands

## 1. Problem Understanding

Grid

* 0 = land
* 1 = water

Count islands completely surrounded by water.

---

## 2. Brute Force

DFS every island.

Track whether boundary touched.

Time

O((mn)²)

---

## 3. Most Efficient Approach

Exactly like Number of Enclaves.

Difference:

First remove boundary-connected land.

Then count remaining islands.

---

## 4. Java Solution

```java
class Solution {

    int[ ][ ] dir={ { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

    public int closedIsland(int[ ][ ] grid) {

        int m=grid.length,n=grid[ 0 ].length;

        for(int i=0;i<m;i++){
            dfs(grid,i, 0);
            dfs(grid,i,n-1);
        }

        for(int j=0;j<n;j++){
            dfs(grid, 0,j);
            dfs(grid,m-1,j);
        }

        int ans=0;

        for(int i=1;i<m-1;i++){
            for(int j=1;j<n-1;j++){
                if(grid[i ][j ]==0){
                    ans++;
                    dfs(grid,i,j);
                }
            }
        }

        return ans;
    }

    void dfs(int[ ][ ] grid,int r,int c){

        int m=grid.length,n=grid[ 0 ].length;

        if(r<0||c<0||r>=m||c>=n||grid[r ][c ]==1)
            return;

        grid[r ][c ]=1;

        for(int[ ] d:dir)
            dfs(grid,r+d[ 0 ],c+d[ 1 ]);
    }
}
```

---

## 5. Algorithm

1. Remove boundary-connected islands.
2. Traverse remaining grid.
3. DFS each island.
4. Count them.

---

## 6. Pattern

**Boundary Elimination**

Questions containing

* closed
* enclosed
* surrounded

often require removing boundary-connected components first.

---

## 7. Complexity

Time

O(mn)

Space

O(mn)

---

## 8. Interview Explanation

"I first eliminate every island touching the boundary because such islands cannot be closed. Afterwards, every remaining island is guaranteed to be closed, so I simply count them."

---

# 1905. Count Sub Islands

## 1. Problem Understanding

Two grids:

* grid1
* grid2

Count islands in grid2 that are completely contained within an island in grid1.

---

## 2. Brute Force

For every island in grid2,

store coordinates,

then compare with grid1.

Expensive.

---

## 3. Most Efficient Approach

DFS every island in grid2.

Maintain a boolean

```text
isSub = true
```

During DFS

If any cell

```
grid2 == 1
grid1 == 0
```

then

```
isSub = false
```

Continue exploring the whole island.

Return `isSub` from DFS.

---

## 4. Java Solution

```java
class Solution {

    int[ ][ ] dir={ { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

    public int countSubIslands(int[ ][ ] grid1, int[ ][ ] grid2) {

        int m=grid1.length,n=grid1[ 0 ].length;

        int ans=0;

        for(int i=0;i<m;i++){

            for(int j=0;j<n;j++){

                if(grid2[i ][j ]==1){

                    if(dfs(grid1,grid2,i,j))
                        ans++;
                }
            }
        }

        return ans;
    }

    boolean dfs(int[ ][ ] g1,int[ ][ ] g2,int r,int c){

        int m=g1.length,n=g1[ 0 ].length;

        if(r<0||c<0||r>=m||c>=n||g2[r ][c ]==0)
            return true;

        g2[r ][c ]=0;

        boolean res = g1[r ][c ]==1;

        for(int[ ] d:dir)
            res &= dfs(g1,g2,r+d[ 0 ],c+d[ 1 ]);

        return res;
    }
}
```

---

## 5. Algorithm

1. Traverse grid2.
2. For every unvisited island, run DFS.
3. Check corresponding cells in grid1.
4. If every visited cell also exists in grid1, increment answer.
5. Return answer.

---

## 6. Pattern

**Simultaneous DFS on Two Grids**

Recognize when the problem asks to compare corresponding connected components across two matrices.

---

## 7. Complexity

Time

O(mn)

Space

O(mn)

---

## 8. Interview Explanation

"I traverse each island in `grid2` once. While exploring, I verify that every land cell aligns with land in `grid1`. If any cell does not, the island cannot be a sub-island. Since each cell is visited once, the solution is linear."

---

# 2101. Detonate the Maximum Bombs

## 1. Problem Understanding

Each bomb has:

* x-coordinate
* y-coordinate
* radius

If bomb A's radius reaches bomb B, detonating A triggers B. Determine the maximum number of bombs that can be detonated starting from a single bomb.

---

## 2. Brute Force

Try every starting bomb.

Use DFS/BFS without preprocessing, recomputing reachability each time.

Approximately O(n³).

---

## 3. Most Efficient Approach

### Intuition

Build a directed graph:

* Node = bomb
* Edge A → B if B lies within A's explosion radius.

Then, for each bomb:

* Perform DFS/BFS.
* Count reachable bombs.
* Track the maximum.

Distance comparison uses squared values to avoid floating-point operations:

[
(x_1-x_2)^2 + (y_1-y_2)^2 \le r^2
]

---

## 4. Java Solution

```java
class Solution {

    public int maximumDetonation(int[ ][ ] bombs) {

        int n = bombs.length;

        List<List<Integer>> graph = new ArrayList<>();

        for(int i=0;i<n;i++)
            graph.add(new ArrayList<>());

        for(int i=0;i<n;i++){

            long x1=bombs[i ][ 0 ];
            long y1=bombs[i ][ 1 ];
            long r=bombs[i ][ 2 ];

            for(int j=0;j<n;j++){

                if(i==j)
                    continue;

                long dx=x1-bombs[j ][ 0 ];
                long dy=y1-bombs[j ][ 1 ];

                if(dx*dx+dy*dy<=r*r)
                    graph.get(i).add(j);
            }
        }

        int ans=1;

        for(int i=0;i<n;i++){

            boolean[ ] visited=new boolean[n ];

            ans=Math.max(ans,dfs(i,graph,visited));
        }

        return ans;
    }

    int dfs(int node,List<List<Integer>> graph,boolean[ ] visited){

        visited[node ]=true;

        int count=1;

        for(int next:graph.get(node))

            if(!visited[next ])
                count+=dfs(next,graph,visited);

        return count;
    }
}
```

---

## 5. Algorithm

1. Build a directed graph by checking which bombs can trigger others.
2. For each bomb, perform DFS/BFS to count all reachable bombs.
3. Keep the maximum count found.
4. Return the maximum.

---

## 6. Pattern

**Graph Construction + DFS**

Recognize problems where:

* Objects can trigger, influence, or reach other objects based on a condition.
* First build an adjacency list from the given data, then run DFS/BFS from each starting node.

---

## 7. Complexity

* **Time Complexity:** O(n²) to build the graph + O(n × (n + e)) for DFS from each node. In the worst case where the graph is dense, this is **O(n³)**.
* **Space Complexity:** O(n²) for the adjacency list in the worst case, plus O(n) for the visited array.

---

## 8. Interview Explanation

"I model each bomb as a graph node. An edge from bomb A to bomb B exists if B lies within A's explosion radius. After constructing this directed graph in O(n²), I start a DFS from every bomb to count how many bombs can be reached through chain reactions. The largest reachable count is the answer. This separates the geometric reachability check from the graph traversal, making the solution clean and easy to analyze."


----------------------------------------------------------------------------------------------
Pattern 20: DFS - Cycle Detection 
----------------------------------------------------------------------------------------------
These four problems belong to one family:

# **Pattern 20: DFS – Cycle Detection in Directed Graphs**

The core idea is to determine whether a **directed graph contains a cycle** or to classify nodes based on whether they can eventually reach a cycle.

The most common interview technique is using **3-state DFS (graph coloring)**:

* **0** → Unvisited
* **1** → Visiting (currently in recursion stack)
* **2** → Visited (fully processed, no cycle through this node)

If DFS reaches a node in state **1**, a **back edge** is found, indicating a cycle.

---

# 207. Course Schedule

## 1. Problem Understanding

There are `numCourses` courses and a list of prerequisite pairs `[a, b ]`, meaning you must complete course `b` before course `a`.

Determine whether it is possible to finish all courses.

Essentially, check whether the prerequisite graph is **acyclic**.

---

## 2. Brute Force Approach

For every course:

* Start DFS.
* Maintain a recursion stack.
* If a cycle is found, return false.

Without memoization, the same subgraphs may be explored repeatedly.

### Time Complexity

O(V × (V + E))

### Space Complexity

O(V)

---

## 3. Most Efficient Approach

### Intuition

Represent courses as nodes and prerequisites as directed edges:

```
b → a
```

Perform DFS using three states:

* 0 = Unvisited
* 1 = Visiting
* 2 = Safe (already processed)

If DFS reaches a node already marked **Visiting**, a cycle exists.

---

## 4. Java Solution

```java
class Solution {

    public boolean canFinish(int numCourses, int[ ][ ] prerequisites) {

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < numCourses; i++)
            graph.add(new ArrayList<>());

        for (int[ ] p : prerequisites)
            graph.get(p[ 1 ]).add(p[ 0 ]);

        int[ ] state = new int[numCourses ];

        for (int i = 0; i < numCourses; i++) {
            if (state[i ] == 0 && hasCycle(i, graph, state))
                return false;
        }

        return true;
    }

    private boolean hasCycle(int node,
                             List<List<Integer>> graph,
                             int[ ] state) {

        if (state[node ] == 1)
            return true;

        if (state[node ] == 2)
            return false;

        state[node ] = 1;

        for (int next : graph.get(node)) {
            if (hasCycle(next, graph, state))
                return true;
        }

        state[node ] = 2;

        return false;
    }
}
```

---

## 5. Algorithm

1. Build adjacency list.
2. Maintain a 3-state array.
3. Run DFS from every unvisited node.
4. If a node is revisited while still visiting, a cycle exists.
5. Otherwise mark the node as processed.
6. Return true if no cycle is found.

---

## 6. Pattern to Identify

**Cycle Detection in Directed Graph**

Recognize when the problem asks:

* Can all tasks be completed?
* Is scheduling possible?
* Are dependencies valid?
* Is there a circular dependency?

---

## 7. Complexity

Time: **O(V + E)**

Space: **O(V)**

---

## 8. Interview Explanation

"I modeled prerequisites as a directed graph and used DFS with three states. If DFS encounters a node already in the recursion stack, a cycle exists, making it impossible to finish all courses."

---

# 210. Course Schedule II

## 1. Problem Understanding

Return one valid order to complete all courses.

If impossible, return an empty array.

---

## 2. Brute Force

Generate all permutations and verify.

Time:

O(N!)

Clearly infeasible.

---

## 3. Most Efficient Approach

This is **Topological Sorting**.

Using DFS:

* Detect cycles.
* After visiting all neighbors, add the node to the answer.
* Reverse the result.

If a cycle exists, return an empty array.

---

## 4. Java Solution

```java
class Solution {

    public int[ ] findOrder(int numCourses, int[ ][ ] prerequisites) {

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < numCourses; i++)
            graph.add(new ArrayList<>());

        for (int[ ] p : prerequisites)
            graph.get(p[ 1 ]).add(p[ 0 ]);

        int[ ] state = new int[numCourses ];
        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            if (state[i ] == 0 && hasCycle(i, graph, state, order))
                return new int[ 0 ];
        }

        Collections.reverse(order);

        int[ ] ans = new int[numCourses ];

        for (int i = 0; i < numCourses; i++)
            ans[i ] = order.get(i);

        return ans;
    }

    private boolean hasCycle(int node,
                             List<List<Integer>> graph,
                             int[ ] state,
                             List<Integer> order) {

        if (state[node ] == 1)
            return true;

        if (state[node ] == 2)
            return false;

        state[node ] = 1;

        for (int next : graph.get(node)) {
            if (hasCycle(next, graph, state, order))
                return true;
        }

        state[node ] = 2;
        order.add(node);

        return false;
    }
}
```

---

## 5. Algorithm

1. Build graph.
2. DFS each node.
3. Detect cycles.
4. Add node after exploring neighbors.
5. Reverse the list.
6. Return it.

---

## 6. Pattern

**DFS Topological Sort + Cycle Detection**

Look for:

* Valid order
* Dependency resolution
* Build order
* Compilation order

---

## 7. Complexity

Time:

O(V + E)

Space:

O(V)

---

## 8. Interview Explanation

"Since prerequisites form a dependency graph, I perform DFS while detecting cycles. Each node is added after all its dependencies are processed, producing a reverse topological order."

---

# 802. Find Eventual Safe States

## 1. Problem Understanding

A node is **safe** if every possible path starting from it eventually reaches a terminal node.

Nodes that can reach a cycle are **unsafe**.

Return all safe nodes.

---

## 2. Brute Force

Run DFS independently from every node without memoization.

Repeated traversals make it inefficient.

---

## 3. Most Efficient Approach

### Intuition

Again use three states.

If DFS reaches a cycle, the node is unsafe.

If every path reaches only safe nodes, mark it safe.

State meaning:

* 0 = Unvisited
* 1 = Visiting
* 2 = Safe

Only nodes marked state 2 are included in the answer.

---

## 4. Java Solution

```java
class Solution {

    public List<Integer> eventualSafeNodes(int[ ][ ] graph) {

        int n = graph.length;

        int[ ] state = new int[n ];

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (dfs(i, graph, state))
                ans.add(i);
        }

        return ans;
    }

    private boolean dfs(int node,
                        int[ ][ ] graph,
                        int[ ] state) {

        if (state[node ] != 0)
            return state[node ] == 2;

        state[node ] = 1;

        for (int next : graph[node ]) {

            if (state[next ] == 1)
                return false;

            if (!dfs(next, graph, state))
                return false;
        }

        state[node ] = 2;

        return true;
    }
}
```

---

## 5. Algorithm

1. DFS every node.
2. If DFS reaches a cycle, return false.
3. Otherwise mark node safe.
4. Collect all safe nodes.

---

## 6. Pattern

**DFS Classification**

Recognize phrases like:

* Safe nodes
* Eventually reaches destination
* Cannot reach a cycle
* Guaranteed termination

---

## 7. Complexity

Time:

O(V + E)

Space:

O(V)

---

## 8. Interview Explanation

"I classify each node as safe or unsafe using DFS with memoization. Nodes involved in or leading to cycles are unsafe, while nodes whose outgoing edges all lead to safe nodes are marked safe."

------EXTRAS--------

# 1059. All Paths from Source Lead to Destination

## 1. Problem Understanding

Given:

* Directed graph
* Source
* Destination

Return true if:

* Every path from source ends at destination.
* No path ends elsewhere.
* No infinite paths exist.

---

## 2. Brute Force

Enumerate all possible paths.

Impossible because graphs may contain cycles.

---

## 3. Most Efficient Approach

### Intuition

Use DFS with three states.

During DFS:

* If a leaf node is reached, it must be the destination.
* If a cycle is detected, return false.
* Every outgoing edge must also satisfy the condition.

---

## 4. Java Solution

```java
class Solution {

    public boolean leadsToDestination(int n,
                                      int[ ][ ] edges,
                                      int source,
                                      int destination) {

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++)
            graph.add(new ArrayList<>());

        for (int[ ] e : edges)
            graph.get(e[ 0 ]).add(e[ 1 ]);

        int[ ] state = new int[n ];

        return dfs(source, destination, graph, state);
    }

    private boolean dfs(int node,
                        int dest,
                        List<List<Integer>> graph,
                        int[ ] state) {

        if (graph.get(node).isEmpty())
            return node == dest;

        if (state[node ] == 1)
            return false;

        if (state[node ] == 2)
            return true;

        state[node ] = 1;

        for (int next : graph.get(node)) {

            if (!dfs(next, dest, graph, state))
                return false;
        }

        state[node ] = 2;

        return true;
    }
}
```

---

## 5. Algorithm

1. Build adjacency list.
2. DFS from the source.
3. If a leaf is not the destination, return false.
4. If a cycle is detected, return false.
5. All outgoing paths must return true.
6. Mark verified nodes as safe.
7. Return the final result.

---

## 6. Pattern to Identify and Remember

**DFS + Cycle Detection + Path Validation**

Use this pattern when the problem asks:

* Do all paths end at a specific node?
* Is there any infinite path?
* Must every execution terminate successfully?
* Are all routes guaranteed to reach the same destination?

The common technique is a **3-state DFS**:

* **0** → Unvisited
* **1** → Visiting (in recursion stack)
* **2** → Verified/Safe

---

## 7. Complexity Analysis

| Problem                                         | Time     | Space |
| ----------------------------------------------- | -------- | ----- |
| 207. Course Schedule                            | O(V + E) | O(V)  |
| 210. Course Schedule II                         | O(V + E) | O(V)  |
| 802. Find Eventual Safe States                  | O(V + E) | O(V)  |
| 1059. All Paths from Source Lead to Destination | O(V + E) | O(V)  |

---

# Pattern Summary (Interview Memory)

| Problem | Key Idea                                                               |
| ------- | ---------------------------------------------------------------------- |
| 207     | Detect whether a directed graph has a cycle.                           |
| 210     | Detect cycles and produce a topological ordering.                      |
| 802     | Classify nodes as safe if they cannot reach a cycle.                   |
| 1059    | Verify every path ends at the destination without cycles or dead ends. |

**Recognition shortcut:** If the problem involves **directed dependencies**, **task scheduling**, **eventual termination**, **safe states**, or **ensuring all paths satisfy a condition**, think **DFS with 3-state cycle detection (graph coloring)**. This approach detects back edges efficiently while memoizing processed nodes to achieve **O(V + E)** time.


----------------------------------------------------------------------------------------------
Pattern 19: BFS - Connected Components / Island Counting
----------------------------------------------------------------------------------------------
These three problems belong to the same family:

# **Pattern 21: Multi-Source BFS (Shortest Distance / Spread Simulation)**

Unlike normal BFS, where we start from **one source**, here we start from **multiple sources simultaneously**. This ensures that each cell is reached in the minimum number of steps.

---

# 542. 01 Matrix

## 1. Problem Understanding

You are given a binary matrix:

* `0` = source
* `1` = cell whose distance is needed

For every `1`, return the distance to the **nearest 0**.

---

## 2. Brute Force Approach

For every cell containing `1`:

* Perform BFS until a `0` is found.
* Store the shortest distance.

### Why it works

BFS always finds the shortest path in an unweighted graph.

### Time Complexity

O((mn)²)

### Space Complexity

O(mn)

Very inefficient because BFS is repeated for every `1`.

---

## 3. Most Efficient Approach

### Intuition

Instead of starting BFS from every `1`, reverse the thinking.

Start BFS from **all 0's simultaneously**.

Every `1` is reached for the first time via its nearest `0`.

This is exactly **Multi-Source BFS**.

---

## 4. Java Solution

```java
class Solution {

    public int[ ][ ] updateMatrix(int[ ][ ] mat) {

        int m = mat.length, n = mat[ 0 ].length;

        Queue<int[ ]> queue = new LinkedList<>();
        boolean[ ][ ] visited = new boolean[m ][n ];

        int[ ][ ] dir = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i ][j ]==0){
                    queue.offer(new int[ ]{i,j });
                    visited[i ][j ]=true;
                }
            }
        }

        while(!queue.isEmpty()){

            int[ ] cell=queue.poll();

            int r=cell[ 0 ];
            int c=cell[ 1 ];

            for(int[ ] d:dir){

                int nr=r+d[ 0 ];
                int nc=c+d[ 1 ];

                if(nr>=0&&nc>=0&&nr<m&&nc<n&&!visited[nr ][nc ]){

                    mat[nr ][nc ]=mat[r ][c ]+1;

                    visited[nr ][nc ]=true;

                    queue.offer(new int[ ]{nr,nc });
                }
            }
        }

        return mat;
    }
}
```

---

## 5. Algorithm

1. Push all `0`s into the queue.
2. Mark them visited.
3. Perform BFS.
4. Every neighboring `1` gets distance = parent + 1.
5. Return the updated matrix.

---

## 6. Pattern to Identify

**Multi-Source BFS**

Recognize phrases like:

* Nearest source
* Distance to nearest
* Closest hospital
* Closest gate
* Closest exit

Start BFS from **all sources together**.

---

## 7. Complexity Analysis

Time:

O(m × n)

Space:

O(m × n)

---

## 8. Interview Explanation

"Instead of running BFS from every `1`, I reverse the process by starting BFS from all `0`s simultaneously. Since BFS explores level by level, the first time a cell is visited corresponds to its shortest distance from any `0`, giving an O(mn) solution."

---

# 994. Rotting Oranges

## 1. Problem Understanding

Grid values:

* `0` = Empty
* `1` = Fresh Orange
* `2` = Rotten Orange

Every minute,

rotten oranges infect adjacent fresh oranges.

Return

* minimum minutes
* or -1 if impossible.

---

## 2. Brute Force Approach

Every minute:

* Scan the whole matrix.
* Find rotten oranges.
* Infect neighbors.

Repeat until no changes.

### Time

O((mn)²)

---

## 3. Most Efficient Approach

### Intuition

Initially, every rotten orange spreads infection simultaneously.

Therefore,

enqueue **all rotten oranges** first.

Process BFS level by level.

Each BFS level represents **one minute**.

---

## 4. Java Solution

```java
class Solution {

    public int orangesRotting(int[ ][ ] grid) {

        int m=grid.length,n=grid[ 0 ].length;

        Queue<int[ ]> queue=new LinkedList<>();

        int fresh=0;

        int[ ][ ] dir={ { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){

                if(grid[i ][j ]==2)
                    queue.offer(new int[ ]{i,j });

                else if(grid[i ][j ]==1)
                    fresh++;
            }
        }

        int minutes=0;

        while(!queue.isEmpty()&&fresh>0){

            int size=queue.size();

            minutes++;

            while(size-->0){

                int[ ] cell=queue.poll();

                for(int[ ] d:dir){

                    int nr=cell[ 0 ]+d[ 0 ];
                    int nc=cell[ 1 ]+d[ 1 ];

                    if(nr>=0&&nc>=0&&nr<m&&nc<n&&grid[nr ][nc ]==1){

                        grid[nr ][nc ]=2;

                        fresh--;

                        queue.offer(new int[ ]{nr,nc });
                    }
                }
            }
        }

        return fresh==0?minutes: -1;
    }
}
```

---

## 5. Algorithm

1. Count fresh oranges.
2. Push all rotten oranges into the queue.
3. BFS level by level.
4. Each level = one minute.
5. Infect neighbors.
6. Return answer.

---

## 6. Pattern

**Spread Simulation using Multi-Source BFS**

Whenever something spreads simultaneously:

* Virus
* Fire
* Rot
* Water
* Infection

Think Multi-Source BFS.

---

## 7. Complexity

Time

O(mn)

Space

O(mn)

---

## 8. Interview Explanation

"Since every rotten orange spreads at the same time, I initialize the BFS queue with all rotten oranges. Each BFS level represents one minute, and newly rotten oranges are added to the queue for the next minute. This naturally models the simultaneous spreading process."

------EXTRAS--------

# 1091. Shortest Path in Binary Matrix

## 1. Problem Understanding

Find the shortest path from

Top-left

to

Bottom-right

Moving in **8 directions**.

Return path length.

If impossible,

return -1.

---

## 2. Brute Force Approach

DFS

Try every path.

Take minimum.

### Time

Exponential

Not feasible.

---

## 3. Most Efficient Approach

### Intuition

Every move has equal cost.

This is an **unweighted graph**.

Whenever we need the shortest path in an unweighted graph, use BFS.

Unlike the previous two problems, this is a **single-source BFS** because we start from only one cell.

---

## 4. Java Solution

```java
class Solution {

    public int shortestPathBinaryMatrix(int[ ][ ] grid) {

        int n=grid.length;

        if(grid[ 0 ][ 0 ]==1||grid[n-1 ][n-1 ]==1)
            return -1;

        Queue<int[ ]> queue=new LinkedList<>();

        queue.offer(new int[ ]{ 0, 0, 1 });

        grid[ 0 ][ 0 ]=1;

        int[ ][ ] dir={
            { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 },
            { 1, 1 }, { 1, -1 }, { -1, 1 }, { -1, -1 }
        };

        while(!queue.isEmpty()){

            int[ ] cur=queue.poll();

            int r=cur[ 0 ];
            int c=cur[ 1 ];
            int dist=cur[ 2 ];

            if(r==n-1&&c==n-1)
                return dist;

            for(int[ ] d:dir){

                int nr=r+d[ 0 ];
                int nc=c+d[ 1 ];

                if(nr>=0&&nc>=0&&nr<n&&nc<n&&grid[nr ][nc ]==0){

                    grid[nr ][nc ]=1;

                    queue.offer(new int[ ]{nr,nc,dist+1 });
                }
            }
        }

        return -1;
    }
}
```

---

## 5. Algorithm

1. If the start or destination is blocked, return `-1`.
2. Start BFS from `(0, 0)` with distance `1`.
3. Explore all 8 neighboring cells.
4. Mark visited cells immediately.
5. When the destination is reached, return the current distance.
6. If BFS finishes without reaching the destination, return `-1`.

---

## 6. Pattern to Identify and Remember

### **Shortest Path in an Unweighted Graph (BFS)**

Recognize phrases like:

* Shortest path
* Minimum moves
* Minimum steps
* Minimum distance
* Equal cost for every move

If every move has the same cost, **BFS guarantees the shortest path**.

For grid problems:

* **Single starting point** → Single-Source BFS
* **Multiple starting points** → Multi-Source BFS

---

## 7. Complexity Analysis

### 542. 01 Matrix

* **Time:** O(m × n)
* **Space:** O(m × n)

### 994. Rotting Oranges

* **Time:** O(m × n)
* **Space:** O(m × n)

### 1091. Shortest Path in Binary Matrix

* **Time:** O(n²)
* **Space:** O(n²)

---

# Interview Explanation

| Problem                                  | Key Insight                                                                                                                                        |
| ---------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| **542. 01 Matrix**                       | Reverse the problem by starting BFS from all `0`s, ensuring every `1` gets its nearest distance.                                                   |
| **994. Rotting Oranges**                 | Treat all initially rotten oranges as simultaneous BFS sources, with each BFS level representing one minute.                                       |
| **1091. Shortest Path in Binary Matrix** | Model the grid as an unweighted graph and use BFS from the start cell, since BFS always finds the shortest path in graphs with equal edge weights. |

## Pattern Summary

* **542** → Multi-Source BFS for nearest distance.
* **994** → Multi-Source BFS for spread simulation.
* **1091** → Single-Source BFS for shortest path.

**Recognition shortcut:** If the problem asks for the **nearest source**, **simultaneous spreading**, or **minimum steps in an unweighted grid**, BFS is the first algorithm to consider. The distinction is simply whether you initialize the queue with **one source** or **multiple sources**.

----------------------------------------------------------------------------------------------
Pattern 21: BFS - Topological Sort(Kahn's Algorithm)
----------------------------------------------------------------------------------------------

Topological Sort is used on **Directed Acyclic Graphs (DAGs)** to process nodes in an order that respects dependencies.

### Core Idea (Kahn's Algorithm)

1. Compute the **indegree** of every node.
2. Add all nodes with **indegree = 0** to a queue.
3. Repeatedly:

   * Remove a node from the queue.
   * Add it to the answer.
   * Decrease the indegree of its neighbors.
   * If a neighbor's indegree becomes 0, push it into the queue.
4. If all nodes are processed, a valid ordering exists.
5. Otherwise, the graph contains a cycle.

---

# 210. Course Schedule II

## 1. Problem Understanding

There are `numCourses` courses and prerequisite pairs `[a, b ]`, meaning **course `b` must be completed before course `a`**.

Return one valid order to complete all courses.

If impossible (cycle exists), return an empty array.

---

## 2. Brute Force Approach

Generate every possible ordering and verify whether it satisfies all prerequisites.

### Why it works

Eventually, one valid order (if any) will be found.

### Time Complexity

O(N!)

### Space Complexity

O(N)

Not practical.

---

## 3. Most Efficient Approach

### Intuition

The prerequisite graph forms a **Directed Acyclic Graph (DAG)** if completion is possible.

Courses with **indegree 0** have no prerequisites and can be taken immediately.

After taking a course:

* Remove its outgoing edges.
* Update indegrees.
* Newly unlocked courses become available.

This is exactly **Kahn's Algorithm**.

---

## 4. Java Solution

```java
class Solution {

    public int[ ] findOrder(int numCourses, int[ ][ ] prerequisites) {

        List<List<Integer>> graph = new ArrayList<>();

        for(int i=0;i<numCourses;i++)
            graph.add(new ArrayList<>());

        int[ ] indegree = new int[numCourses ];

        for(int[ ] p : prerequisites){

            graph.get(p[ 1 ]).add(p[ 0 ]);

            indegree[p[ 0 ] ]++;
        }

        Queue<Integer> queue = new LinkedList<>();

        for(int i=0;i<numCourses;i++)
            if(indegree[i ]==0)
                queue.offer(i);

        int[ ] ans = new int[numCourses ];

        int index=0;

        while(!queue.isEmpty()){

            int course=queue.poll();

            ans[index++ ]=course;

            for(int next:graph.get(course)){

                indegree[next ]--;

                if(indegree[next ]==0)
                    queue.offer(next);
            }
        }

        if(index!=numCourses)
            return new int[ 0 ];

        return ans;
    }
}
```

---

## 5. Algorithm

1. Build adjacency list.
2. Compute indegree of every course.
3. Push all indegree-0 courses into the queue.
4. Perform BFS.
5. Reduce neighbors' indegrees.
6. Add newly unlocked courses.
7. Return the ordering if all courses are processed.

---

## 6. Pattern to Identify

**Topological Sorting**

Recognize words like:

* Dependencies
* Order of execution
* Build order
* Compilation order
* Prerequisites

---

## 7. Complexity Analysis

Time:

O(V + E)

Space:

O(V + E)

---

## 8. Interview Explanation

"I modeled courses and prerequisites as a directed graph. Using Kahn's Algorithm, I repeatedly process courses with no remaining prerequisites. If all courses are processed, the resulting sequence is a valid topological ordering; otherwise, a cycle prevents completion."

---

# 269. Alien Dictionary

## 1. Problem Understanding

Given words sorted according to an unknown alphabet, determine the order of characters in that alphabet.

Return any valid character ordering.

If the ordering is invalid, return an empty string.

---

## 2. Brute Force Approach

Try all permutations of the unique characters and verify which one satisfies every adjacent pair of words.

### Time Complexity

O(k!)

where `k` is the number of unique characters.

Clearly infeasible.

---

## 3. Most Efficient Approach

### Intuition

Compare every pair of adjacent words.

The **first differing character** determines the ordering.

Example:

```text
wrt
wrf
```

The first mismatch gives:

```text
t → f
```

Build a graph from these relationships and perform **Topological Sort**.

Important edge case:

```text
abc
ab
```

This is invalid because a longer word appears before its prefix.

---

## 4. Java Solution

```java
class Solution {

    public String alienOrder(String[ ] words) {

        Map<Character, List<Character>> graph = new HashMap<>();
        Map<Character, Integer> indegree = new HashMap<>();

        for(String word : words){
            for(char ch : word.toCharArray()){
                graph.putIfAbsent(ch, new ArrayList<>());
                indegree.putIfAbsent(ch, 0);
            }
        }

        for(int i=0;i<words.length-1;i++){

            String w1=words[i ];
            String w2=words[i+1 ];

            if(w1.length()>w2.length() && w1.startsWith(w2))
                return "";

            int len=Math.min(w1.length(),w2.length());

            for(int j=0;j<len;j++){

                char c1=w1.charAt(j);
                char c2=w2.charAt(j);

                if(c1!=c2){

                    graph.get(c1).add(c2);

                    indegree.put(c2, indegree.get(c2)+1);

                    break;
                }
            }
        }

        Queue<Character> queue=new LinkedList<>();

        for(char ch:indegree.keySet())
            if(indegree.get(ch)==0)
                queue.offer(ch);

        StringBuilder ans=new StringBuilder();

        while(!queue.isEmpty()){

            char cur=queue.poll();

            ans.append(cur);

            for(char next:graph.get(cur)){

                indegree.put(next, indegree.get(next)-1);

                if(indegree.get(next)==0)
                    queue.offer(next);
            }
        }

        if(ans.length()!=indegree.size())
            return "";

        return ans.toString();
    }
}
```

---

## 5. Algorithm

1. Initialize all characters.
2. Compare adjacent words.
3. Add an edge from the first differing character.
4. Compute indegrees.
5. Perform Kahn's Algorithm.
6. Detect cycles.
7. Return the character ordering.

---

## 6. Pattern to Identify

**Topological Sort on Characters**

Whenever the problem states:

* Unknown alphabet
* Ordering constraints
* Dictionary order
* Symbol precedence

think **Topological Sort**.

---

## 7. Complexity

Time:

O(C)

where `C` is the total number of characters.

Space:

O(V + E)

---

## 8. Interview Explanation

"Each adjacent pair of words provides one ordering constraint between characters. I build a directed graph using these constraints and apply Kahn's Algorithm. If all characters are processed, the generated order is valid; otherwise, conflicting constraints imply a cycle."

--------EXTRAS---------

# 310. Minimum Height Trees

## 1. Problem Understanding

Given an undirected tree with `n` nodes, return all possible roots that produce the **minimum tree height**.

---

## 2. Brute Force Approach

For every node:

* Treat it as the root.
* Compute the tree height using BFS/DFS.
* Keep the minimum height.

### Time Complexity

O(N²)

Too slow for large trees.

---

## 3. Most Efficient Approach

### Intuition

The optimal roots are the **center(s)** of the tree.

Instead of finding centers directly, repeatedly remove all current **leaf nodes**.

This is similar to topological peeling:

* Leaves have degree 1.
* Remove all leaves simultaneously.
* Update neighbors' degrees.
* Continue until at most two nodes remain.

Those remaining nodes are the tree centers.

---

## 4. Java Solution

```java
class Solution {

    public List<Integer> findMinHeightTrees(int n, int[ ][ ] edges) {

        if(n==1)
            return Arrays.asList(0);

        List<List<Integer>> graph=new ArrayList<>();

        for(int i=0;i<n;i++)
            graph.add(new ArrayList<>());

        int[ ] degree=new int[n ];

        for(int[ ] e:edges){

            graph.get(e[ 0 ]).add(e[ 1 ]);
            graph.get(e[ 1 ]).add(e[ 0 ]);

            degree[e[ 0 ] ]++;
            degree[e[ 1 ] ]++;
        }

        Queue<Integer> queue=new LinkedList<>();

        for(int i=0;i<n;i++)
            if(degree[i ]==1)
                queue.offer(i);

        int remaining=n;

        while(remaining>2){

            int size=queue.size();

            remaining-=size;

            while(size-->0){

                int leaf=queue.poll();

                for(int next:graph.get(leaf)){

                    degree[next ]--;

                    if(degree[next ]==1)
                        queue.offer(next);
                }
            }
        }

        return new ArrayList<>(queue);
    }
}
```

---

## 5. Algorithm

1. Build the undirected graph.
2. Compute each node's degree.
3. Push all leaves (degree = 1) into the queue.
4. Remove one layer of leaves at a time.
5. Update neighboring degrees.
6. Continue until at most two nodes remain.
7. Return the remaining node(s).

---

## 6. Pattern to Identify and Remember

**Topological Leaf Peeling**

Although this uses a queue like Kahn's Algorithm, it is applied to an **undirected tree** instead of a DAG.

Recognize phrases like:

* Minimum height tree
* Tree center
* Optimal root
* Remove leaves repeatedly

Think of **peeling the tree from the outside inward** until only the center(s) remain.

---

## 7. Complexity Analysis

### 210. Course Schedule II

* **Time:** O(V + E)
* **Space:** O(V + E)

### 269. Alien Dictionary

* **Time:** O(C + E), where `C` is the total number of characters.
* **Space:** O(V + E)

### 310. Minimum Height Trees

* **Time:** O(V + E)
* **Space:** O(V + E)

---

# Interview Explanation

| Problem                       | Key Insight                                                                                                  |
| ----------------------------- | ------------------------------------------------------------------------------------------------------------ |
| **210. Course Schedule II**   | Use Kahn's Algorithm to process courses with no remaining prerequisites and build a valid topological order. |
| **269. Alien Dictionary**     | Infer character precedence from adjacent words, then topologically sort the resulting graph.                 |
| **310. Minimum Height Trees** | Repeatedly remove leaf nodes until one or two center nodes remain; these centers minimize the tree height.   |

## Pattern Summary

* **210** → Classic Topological Sort on a DAG.
* **269** → Topological Sort on character precedence constraints.
* **310** → Queue-based leaf trimming to find tree centers.

**Recognition shortcut:** When you see **dependency ordering**, **precedence constraints**, or **build order**, think **Kahn's Topological Sort**. When you see **minimum-height tree** or **optimal root**, think **iteratively removing leaves** until the center(s) remain.


----------------------------------------------------------------------------------------------
Pattern 22: Deep Copy / Cloning
----------------------------------------------------------------------------------------------

# 133. Clone Graph (LeetCode)

## 1. Problem Understanding

You are given a reference to a node in a **connected undirected graph**.

Each node contains:

* `val` → Unique integer
* `neighbors` → List of adjacent nodes

Your task is to create a **deep copy (clone)** of the entire graph and return the cloned starting node.

A deep copy means:

* Every node must be newly created.
* Neighbor relationships must remain exactly the same.
* No node in the cloned graph should reference any original node.

Example:

```
Original

1 ----- 2
|       |
|       |
4 ----- 3

Clone

1' ---- 2'
|        |
|        |
4' ---- 3'
```

---

# 2. Brute Force Approach

### Intuition

A natural idea is:

* Visit every node.
* Create a copy.
* Connect copied neighbors.

### Problem

Graphs can contain:

* Cycles
* Multiple paths leading to the same node

Example:

```
1 → 2
↑   ↓
4 ← 3
```

If we don't remember already cloned nodes:

```
clone(1)
    clone(2)
        clone(3)
            clone(4)
                clone(1)  // infinite recursion
```

The recursion never ends.

Therefore, brute force without remembering visited nodes **doesn't work**.

---

### Time Complexity

Infinite for cyclic graphs.

(If graph had no cycle: O(V+E))

### Space Complexity

O(V)

---

# 3. Most Efficient Approach (DFS + HashMap)

## Intuition

Whenever we clone a node:

* Immediately store

```
Original Node  ->  Cloned Node
```

inside a HashMap.

```
Map<Original, Clone>
```

Now suppose another node points to the same original node.

Instead of creating another copy,

just return the existing cloned node.

This avoids

* duplicate copies
* infinite recursion

---

### Example

Graph

```
1 ---- 2
|      |
4 ---- 3
```

Step 1

Clone 1

```
Map

1 -> 1'
```

---

Visit neighbor 2

```
Map

1 ->1'
2 ->2'
```

---

Visit neighbor 3

```
Map

1 ->1'
2 ->2'
3 ->3'
```

---

Visit neighbor 4

```
Map

1 ->1'
2 ->2'
3 ->3'
4 ->4'
```

---

Neighbor is again 1

Already exists.

Return cloned node.

No recursion.

Done.

---

## Why HashMap?

It acts as

```
Visited Set
+
Clone Storage
```

One data structure solves both problems.

---

# 4. Java Solution

```java
/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;

    public Node() {
        val = 0;
        neighbors = new ArrayList<>();
    }

    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<>();
    }

    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {

    private Map<Node, Node> map = new HashMap<>();

    public Node cloneGraph(Node node) {

        if (node == null)
            return null;

        // Already cloned
        if (map.containsKey(node))
            return map.get(node);

        // Clone current node
        Node clone = new Node(node.val);

        map.put(node, clone);

        // Clone neighbors
        for (Node neighbor : node.neighbors) {
            clone.neighbors.add(cloneGraph(neighbor));
        }

        return clone;
    }
}
```

---

# 5. Algorithm

1. If node is null, return null.
2. If node already exists in HashMap, return its clone.
3. Create a new cloned node.
4. Store original → clone in HashMap.
5. Traverse every neighbor.
6. Clone each neighbor recursively.
7. Add cloned neighbor to cloned node.
8. Return cloned node.

---

# 6. Pattern to Identify and Remember

### Pattern

**Graph Traversal + DFS + HashMap (Visited Map)**

### Recognition Tips

Whenever a graph problem asks you to:

* Clone graph
* Copy graph
* Deep copy
* Duplicate nodes
* Preserve connections

Think:

```
DFS/BFS

+

HashMap<Original, Clone>
```

Rule:

> Whenever graph nodes can be visited multiple times, maintain a visited map.

---

# 7. Complexity Analysis

### Time Complexity

```
O(V + E)
```

Each node is cloned once.

Each edge is visited once.

---

### Space Complexity

```
O(V)
```

HashMap stores every node.

Recursive stack is also O(V) in worst case.

---

# 8. Interview Explanation

"I'll perform a DFS traversal of the graph. Since graphs may contain cycles, revisiting nodes can lead to infinite recursion and duplicate clones. To prevent this, I maintain a `HashMap<Node, Node>` that maps each original node to its cloned counterpart. Whenever I encounter a node, I first check whether it has already been cloned. If so, I return the existing clone; otherwise, I create a new clone, store it in the map, recursively clone all neighbors, and connect them. This ensures each node is cloned exactly once while preserving the graph structure. The algorithm runs in **O(V + E)** time with **O(V)** extra space."

---

# 138. Copy List with Random Pointer (LeetCode)

## 1. Problem Understanding

You are given a linked list where each node has:

* `next`
* `random`

The `random` pointer can point to:

* Any node in the list
* Or `null`

Create a **deep copy** of the list.

Example

```
Original

7 -> 13 -> 11 -> 10 -> 1

Random

13 -> 7
11 -> 1
10 -> 11
1 -> 7
```

The copied list must have identical `next` and `random` relationships, but consist entirely of new nodes.

---

# 2. Brute Force Approach

### Intuition

For every node:

* Create a copy.
* Find where its random pointer points.
* Search the copied list to locate that node.

### Problem

Finding the corresponding random node by searching the list takes **O(n)** for each node.

Overall complexity becomes:

```
n nodes × n search

= O(n²)
```

---

### Time Complexity

```
O(n²)
```

### Space Complexity

```
O(n)
```

---

# 3. Most Efficient Approach (HashMap)

## Intuition

Maintain a mapping:

```
Original Node

↓

Copied Node
```

```
HashMap<Original, Copy>
```

### Pass 1

Create every copied node.

Store:

```
Original → Copy
```

### Pass 2

Assign:

```
copy.next

copy.random
```

using the map.

Since lookup is O(1),

everything becomes linear.

---

Example

```
Original

A -> B -> C

Map

A -> A'
B -> B'
C -> C'
```

Random

```
A.random = C

↓

A'.random = map.get(C)
```

Done.

---

# 4. Java Solution

```java
/*
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {

    public Node copyRandomList(Node head) {

        if (head == null)
            return null;

        Map<Node, Node> map = new HashMap<>();

        Node curr = head;

        // First pass: create copies
        while (curr != null) {
            map.put(curr, new Node(curr.val));
            curr = curr.next;
        }

        curr = head;

        // Second pass: connect next and random
        while (curr != null) {
            Node copy = map.get(curr);

            copy.next = map.get(curr.next);
            copy.random = map.get(curr.random);

            curr = curr.next;
        }

        return map.get(head);
    }
}
```

---

# 5. Algorithm

1. If head is null, return null.
2. Traverse the list and create copies of all nodes.
3. Store each original-to-copy mapping in a HashMap.
4. Traverse the list again.
5. Set the copied node's `next` using the map.
6. Set the copied node's `random` using the map.
7. Return the copied head.

---

# 6. Pattern to Identify and Remember

### Pattern

**HashMap for Deep Copy of Linked Structures**

### Recognition Tips

When the problem asks you to:

* Copy linked list
* Clone list
* Random pointers
* Arbitrary pointers
* Deep copy

Think:

```
Original Node

↓

Copied Node
```

using a `HashMap`.

For linked structures with arbitrary references, map originals to copies before wiring pointers.

---

# 7. Complexity Analysis

### Time Complexity

```
O(n)
```

Two linear traversals.

### Space Complexity

```
O(n)
```

HashMap stores one entry per node.

> **Interview note:** There is also an **O(1) extra space** solution that interleaves cloned nodes within the original list, assigns random pointers using adjacent nodes, and then separates the two lists. Mentioning this optimization is a good way to demonstrate deeper understanding if the interviewer asks for further improvements.

---

# 8. Interview Explanation

"I'll use a two-pass approach with a `HashMap` from original nodes to cloned nodes. In the first pass, I create a copy of every node and store the mapping. In the second pass, I use that mapping to assign both the `next` and `random` pointers of each cloned node in O(1) time per assignment. This guarantees that each node is copied exactly once and that all pointer relationships are preserved. The solution runs in **O(n)** time with **O(n)** auxiliary space. If space optimization is requested, I can also explain the O(1) extra-space interleaving technique."


These three problems are all variations of **Dijkstra's Algorithm**, but each modifies what is stored or optimized:

| Problem                                           | Dijkstra Variation | Key Idea                                         |
| ------------------------------------------------- | ------------------ | ------------------------------------------------ |
| **743. Network Delay Time**                       | Standard Dijkstra  | Find shortest distance to every node             |
| **1631. Path With Minimum Effort**                | Minimax Dijkstra   | Minimize the **maximum edge weight** on the path |
| **1976. Number of Ways to Arrive at Destination** | Dijkstra + DP      | Count the number of shortest paths               |

---

# 743. Network Delay Time

## 1. Problem Understanding

You are given:

* `n` nodes numbered from `1` to `n`
* Directed weighted edges `(u, v, w)`
* A source node `k`

Find the **minimum time required for the signal to reach every node**.

If some node is unreachable, return **-1**.

Example:

```
2 --1--> 1
|
1
|
v
3
```

Signal starts at node 2.

Need the maximum shortest distance from node 2 to all nodes.

---

# 2. Brute Force Approach

### Intuition

Use **Bellman-Ford**.

Relax every edge repeatedly.

Works because shortest paths eventually stabilize.

### Time Complexity

```
O(V × E)
```

Too slow for large graphs.

### Space

```
O(V)
```

---

# 3. Most Efficient Approach (Dijkstra)

## Intuition

All edge weights are positive.

This immediately suggests **Dijkstra's Algorithm**.

Maintain:

```
dist[i] = shortest distance from source
```

Use a Min Heap.

Whenever we remove a node from the heap,

its shortest distance is finalized.

Finally,

take the maximum value in `dist[]`.

If any node is still Infinity,

return -1.

---

# 4. Java Solution

```java
class Solution {

    public int networkDelayTime(int[][] times, int n, int k) {

        List<int[]>[] graph = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++)
            graph[i] = new ArrayList<>();

        for (int[] edge : times)
            graph[edge[0]].add(new int[]{edge[1], edge[2]});

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq =
                new PriorityQueue<>((a, b) -> a[1] - b[1]);

        dist[k] = 0;
        pq.offer(new int[]{k, 0});

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int node = curr[0];
            int d = curr[1];

            if (d > dist[node])
                continue;

            for (int[] nei : graph[node]) {

                int next = nei[0];
                int wt = nei[1];

                if (dist[node] + wt < dist[next]) {

                    dist[next] = dist[node] + wt;
                    pq.offer(new int[]{next, dist[next]});
                }
            }
        }

        int ans = 0;

        for (int i = 1; i <= n; i++) {

            if (dist[i] == Integer.MAX_VALUE)
                return -1;

            ans = Math.max(ans, dist[i]);
        }

        return ans;
    }
}
```

---

# 5. Algorithm

1. Build adjacency list.
2. Initialize distance array with Infinity.
3. Set source distance to 0.
4. Push source into Min Heap.
5. Pop smallest-distance node.
6. Relax all neighbors.
7. Update distances when shorter paths are found.
8. Return the maximum shortest distance.
9. If any node is unreachable, return -1.

---

# 6. Pattern to Identify and Remember

### Pattern

**Classic Dijkstra**

### Recognition

Keywords:

* Positive edge weights
* Shortest path
* Minimum time
* Minimum cost
* Minimum distance

---

# 7. Complexity Analysis

**Time**

```
O((V + E) log V)
```

**Space**

```
O(V + E)
```

---

# 8. Interview Explanation

"I'll model the graph using an adjacency list and run Dijkstra's algorithm from the source node since all edge weights are non-negative. Dijkstra efficiently computes the shortest distance to every node. After the traversal, if any node remains unreachable I return -1; otherwise, I return the maximum shortest distance because the signal reaches all nodes only after the farthest node receives it."

---

# 1631. Path With Minimum Effort

## 1. Problem Understanding

You have a grid.

Moving to adjacent cells has cost:

```
abs(height difference)
```

The effort of a path is **not the sum**.

It is:

```
Maximum edge weight along the path.
```

Need to minimize this maximum effort.

---

# 2. Brute Force Approach

DFS every possible path.

For every path,

compute maximum difference.

Return minimum.

Impossible.

---

### Time

```
Exponential
```

---

# 3. Most Efficient Approach (Modified Dijkstra)

## Intuition

Instead of storing

```
distance = sum
```

store

```
effort = maximum edge seen so far
```

Transition becomes

```
newEffort = max(currentEffort, edgeWeight)
```

If this is smaller,

update.

Everything else remains Dijkstra.

---

# 4. Java Solution

```java
class Solution {

    public int minimumEffortPath(int[][] heights) {

        int m = heights.length;
        int n = heights[0].length;

        int[][] effort = new int[m][n];

        for (int[] row : effort)
            Arrays.fill(row, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq =
                new PriorityQueue<>((a, b) -> a[2] - b[2]);

        pq.offer(new int[]{0, 0, 0});
        effort[0][0] = 0;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int r = curr[0];
            int c = curr[1];
            int e = curr[2];

            if (r == m - 1 && c == n - 1)
                return e;

            if (e > effort[r][c])
                continue;

            for (int i = 0; i < 4; i++) {

                int nr = r + dr[i];
                int nc = c + dc[i];

                if (nr < 0 || nc < 0 || nr >= m || nc >= n)
                    continue;

                int diff = Math.abs(heights[r][c] - heights[nr][nc]);

                int newEffort = Math.max(e, diff);

                if (newEffort < effort[nr][nc]) {

                    effort[nr][nc] = newEffort;
                    pq.offer(new int[]{nr, nc, newEffort});
                }
            }
        }

        return 0;
    }
}
```

---

# 5. Algorithm

1. Create an effort matrix initialized to Infinity.
2. Push the start cell into a Min Heap with effort 0.
3. Pop the cell with the smallest current effort.
4. For each neighbor:

   * Compute height difference.
   * `newEffort = max(currentEffort, difference)`.
5. If the new effort is smaller, update and push.
6. When the destination is removed from the heap, return its effort.

---

# 6. Pattern to Identify and Remember

### Pattern

**Modified Dijkstra (Minimax Path)**

### Recognition

Look for statements like:

* Minimize the maximum
* Minimum effort
* Maximum edge on path
* Bottleneck path

Replace:

```
distance + weight
```

with

```
max(distance, weight)
```

---

# 7. Complexity

Time

```
O(mn log(mn))
```

Space

```
O(mn)
```

---

# 8. Interview Explanation

"This is a variation of Dijkstra's algorithm. The path cost is defined as the maximum edge weight encountered rather than the sum of edge weights. Therefore, during relaxation I compute the candidate cost as `max(currentEffort, edgeDifference)` instead of adding weights. The priority queue always processes the path with the smallest current effort, ensuring the optimal minimax path is found."

---

# 1976. Number of Ways to Arrive at Destination

## 1. Problem Understanding

Given an undirected weighted graph,

find:

1. Shortest distance from node `0` to node `n-1`.
2. Number of different shortest paths.

Return the count modulo **1e9+7**.

---

# 2. Brute Force Approach

Enumerate every path.

Find shortest.

Count matching paths.

Impossible.

---

# 3. Most Efficient Approach (Dijkstra + DP)

## Intuition

Maintain two arrays:

```
dist[i]
```

Shortest distance.

and

```
ways[i]
```

Number of shortest paths.

Initially:

```
dist[0] = 0

ways[0] = 1
```

While relaxing an edge:

### Found shorter path

```
dist[next] = newDist

ways[next] = ways[curr]
```

### Found another shortest path

```
ways[next] += ways[curr]
```

This is the only additional logic compared with standard Dijkstra.

---

# 4. Java Solution

```java
class Solution {

    public int countPaths(int n, int[][] roads) {

        List<long[]>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++)
            graph[i] = new ArrayList<>();

        for (int[] road : roads) {
            graph[road[0]].add(new long[]{road[1], road[2]});
            graph[road[1]].add(new long[]{road[0], road[2]});
        }

        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);

        long[] ways = new long[n];

        PriorityQueue<long[]> pq =
                new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));

        int MOD = 1_000_000_007;

        dist[0] = 0;
        ways[0] = 1;

        pq.offer(new long[]{0, 0});

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            int node = (int) curr[0];
            long d = curr[1];

            if (d > dist[node])
                continue;

            for (long[] next : graph[node]) {

                int v = (int) next[0];
                long wt = next[1];

                if (d + wt < dist[v]) {

                    dist[v] = d + wt;
                    ways[v] = ways[node];

                    pq.offer(new long[]{v, dist[v]});

                } else if (d + wt == dist[v]) {

                    ways[v] = (ways[v] + ways[node]) % MOD;
                }
            }
        }

        return (int) ways[n - 1];
    }
}
```

---

# 5. Algorithm

1. Build an adjacency list.
2. Initialize `dist[]` to Infinity and `ways[]` to 0.
3. Set `dist[0] = 0` and `ways[0] = 1`.
4. Run Dijkstra using a Min Heap.
5. During edge relaxation:

   * If a shorter path is found, update `dist` and copy the number of ways.
   * If an equally short path is found, add the current number of ways modulo (10^9 + 7).
6. Return `ways[n - 1]`.

---

# 6. Pattern to Identify and Remember

### Pattern

**Dijkstra + Dynamic Programming**

### Recognition

Whenever a shortest-path problem also asks:

* Number of shortest paths
* Count minimum-cost routes
* Count optimal paths

Think:

```
Distance Array

+

Ways Array
```

---

# 7. Complexity

Time

```
O((V + E) log V)
```

Space

```
O(V + E)
```

---

# 8. Interview Explanation

"I'll use Dijkstra's algorithm to compute shortest distances because all edge weights are non-negative. Alongside the distance array, I'll maintain a `ways` array where `ways[i]` stores the number of shortest paths to node `i`. When I discover a strictly shorter path, I replace both the distance and the path count. When I find another path with the same shortest distance, I accumulate the count modulo (10^9 + 7). This combines shortest-path computation with dynamic programming while preserving Dijkstra's optimal time complexity."


----------------------------------------------------------------------------------------------
Pattern 25: Union-Find
----------------------------------------------------------------------------------------------

## When to Think of Union-Find

Use **Union-Find (DSU)** whenever the problem involves:

* Checking if two nodes belong to the same group.
* Dynamically connecting nodes.
* Detecting cycles in an undirected graph.
* Counting connected components.
* Building a tree by adding edges.

Core operations:

* **Find(x)** → Returns the representative (parent/root) of x's set.
* **Union(x, y)** → Merges the sets containing x and y.

With **Path Compression** and **Union by Rank/Size**, each operation runs in almost constant time: **O(α(n))**, where α is the inverse Ackermann function.

---

# DSU Template (Java)

```java
class UnionFind {

    int[] parent;
    int[] rank;

    public UnionFind(int n) {
        parent = new int[n + 1];
        rank = new int[n + 1];

        for (int i = 0; i <= n; i++)
            parent[i] = i;
    }

    public int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]); // Path Compression
        return parent[x];
    }

    public boolean union(int x, int y) {

        int px = find(x);
        int py = find(y);

        if (px == py)
            return false;

        if (rank[px] < rank[py]) {
            parent[px] = py;
        } else if (rank[px] > rank[py]) {
            parent[py] = px;
        } else {
            parent[py] = px;
            rank[px]++;
        }

        return true;
    }
}
```

---

# 261. Graph Valid Tree

## 1. Problem Understanding

Given:

* `n` nodes
* Undirected edges

Determine whether the graph forms a **valid tree**.

A valid tree must satisfy:

1. No cycles.
2. Exactly one connected component.

---

## 2. Brute Force Approach

Use DFS/BFS:

* Detect cycles.
* Check whether all nodes are visited.

### Time Complexity

**O(V + E)**

### Space Complexity

**O(V)**

---

# 3. Most Efficient Approach (Union-Find)

## Intuition

A tree has exactly:

```text
n - 1 edges
```

First check:

```text
edges.length == n - 1
```

If not,

return false immediately.

Now process every edge.

If two endpoints already belong to the same component,

a cycle exists.

Otherwise,

union them.

If all unions succeed,

graph is a tree.

---

# 4. Java Solution

```java
class Solution {

    class UnionFind {

        int[] parent;
        int[] rank;

        UnionFind(int n) {
            parent = new int[n];

            rank = new int[n];

            for (int i = 0; i < n; i++)
                parent[i] = i;
        }

        int find(int x) {

            if (parent[x] != x)
                parent[x] = find(parent[x]);

            return parent[x];
        }

        boolean union(int x, int y) {

            int px = find(x);
            int py = find(y);

            if (px == py)
                return false;

            if (rank[px] < rank[py])
                parent[px] = py;
            else if (rank[px] > rank[py])
                parent[py] = px;
            else {
                parent[py] = px;
                rank[px]++;
            }

            return true;
        }
    }

    public boolean validTree(int n, int[][] edges) {

        if (edges.length != n - 1)
            return false;

        UnionFind uf = new UnionFind(n);

        for (int[] edge : edges) {
            if (!uf.union(edge[0], edge[1]))
                return false;
        }

        return true;
    }
}
```

---

# 5. Algorithm

1. If the number of edges is not `n - 1`, return `false`.
2. Initialize DSU.
3. For every edge:

   * If both nodes already have the same parent, return `false`.
   * Otherwise, union them.
4. Return `true`.

---

# 6. Pattern to Identify and Remember

**Pattern:** Union-Find for tree validation.

Recognition:

* "Is this graph a tree?"
* "Detect cycle in an undirected graph."
* "Merge components."

---

# 7. Complexity

**Time**

```text
O(E · α(N))
```

**Space**

```text
O(N)
```

---

# 8. Interview Explanation

"A valid tree must have exactly `n - 1` edges and contain no cycles. I first verify the edge count. Then I use Union-Find to process each edge. If an edge connects two nodes already in the same set, it creates a cycle, so I return `false`. If all unions succeed, the graph is connected and acyclic, making it a valid tree."

---

# 323. Number of Connected Components in an Undirected Graph

## 1. Problem Understanding

Given:

* `n` nodes
* Undirected edges

Return the number of connected components.

---

## 2. Brute Force Approach

Run DFS from every unvisited node.

Each DFS discovers one component.

Time: **O(V + E)**

---

# 3. Most Efficient Approach (Union-Find)

## Intuition

Initially:

```text
Every node is its own component.
```

```text
components = n
```

Whenever two different sets are merged:

```text
components--
```

Final answer is the remaining component count.

---

# 4. Java Solution

```java
class Solution {

    class UnionFind {

        int[] parent;
        int[] rank;
        int components;

        UnionFind(int n) {

            components = n;

            parent = new int[n];
            rank = new int[n];

            for (int i = 0; i < n; i++)
                parent[i] = i;
        }

        int find(int x) {

            if (parent[x] != x)
                parent[x] = find(parent[x]);

            return parent[x];
        }

        void union(int x, int y) {

            int px = find(x);
            int py = find(y);

            if (px == py)
                return;

            if (rank[px] < rank[py])
                parent[px] = py;
            else if (rank[px] > rank[py])
                parent[py] = px;
            else {
                parent[py] = px;
                rank[px]++;
            }

            components--;
        }
    }

    public int countComponents(int n, int[][] edges) {

        UnionFind uf = new UnionFind(n);

        for (int[] edge : edges)
            uf.union(edge[0], edge[1]);

        return uf.components;
    }
}
```

---

# 5. Algorithm

1. Initialize DSU with `components = n`.
2. Process each edge.
3. Union different components.
4. Decrease component count on successful union.
5. Return the component count.

---

# 6. Pattern

**Union-Find for component counting**

Recognition:

* Count groups.
* Count connected components.
* Merge sets.

---

# 7. Complexity

Time:

```text
O(E · α(N))
```

Space:

```text
O(N)
```

---

# 8. Interview Explanation

"I start with every node in its own component. Every successful union merges two previously separate components, so I decrement the component count. After processing all edges, the remaining count equals the number of connected components."

---

# 684. Redundant Connection

## 1. Problem Understanding

A graph started as a tree.

One additional edge was added.

Return the extra edge that creates a cycle.

---

## 2. Brute Force Approach

For every edge:

* Remove it.
* Check if the graph becomes a tree.

Time:

```text
O(E × (V + E))
```

Very inefficient.

---

# 3. Most Efficient Approach (Union-Find)

## Intuition

Process edges one by one.

If an edge connects nodes already in the same component,

it forms the cycle.

Return that edge immediately.

---

# 4. Java Solution

```java
class Solution {

    class UnionFind {

        int[] parent;
        int[] rank;

        UnionFind(int n) {

            parent = new int[n + 1];
            rank = new int[n + 1];

            for (int i = 1; i <= n; i++)
                parent[i] = i;
        }

        int find(int x) {

            if (parent[x] != x)
                parent[x] = find(parent[x]);

            return parent[x];
        }

        boolean union(int x, int y) {

            int px = find(x);
            int py = find(y);

            if (px == py)
                return false;

            if (rank[px] < rank[py])
                parent[px] = py;
            else if (rank[px] > rank[py])
                parent[py] = px;
            else {
                parent[py] = px;
                rank[px]++;
            }

            return true;
        }
    }

    public int[] findRedundantConnection(int[][] edges) {

        UnionFind uf = new UnionFind(edges.length);

        for (int[] edge : edges) {

            if (!uf.union(edge[0], edge[1]))
                return edge;
        }

        return new int[0];
    }
}
```

---

# 5. Algorithm

1. Initialize DSU.
2. Traverse each edge.
3. If `union()` fails, return that edge.
4. Otherwise, continue.
5. If no redundant edge is found, return an empty array.

---

# 6. Pattern

**Cycle Detection using Union-Find**

Recognition:

* Extra edge.
* Detect first cycle.
* Redundant edge.

---

# 7. Complexity

Time:

```text
O(E · α(N))
```

Space:

```text
O(N)
```

---

# 8. Interview Explanation

"I process edges incrementally using Union-Find. If two endpoints already belong to the same connected component, adding that edge creates a cycle, making it the redundant connection. Since Union-Find efficiently tracks connected components, the solution runs in near-linear time."

---

# 685. Redundant Connection II

## 1. Problem Understanding

Given a **directed** graph that should be a rooted tree except for one extra edge, return the edge whose removal restores a valid rooted tree.

There are **three possible cases**:

1. A node has **two parents**, but no cycle.
2. A **cycle** exists, but no node has two parents.
3. Both a **cycle** and a **two-parent** conflict exist.

---

## 2. Brute Force Approach

Try removing every edge and verify whether the remaining graph is a valid rooted tree.

### Time Complexity

**O(E × (V + E))**

Too slow.

---

# 3. Most Efficient Approach (Union-Find + Parent Tracking)

## Intuition

Unlike the undirected version, a directed graph can fail because:

* One node receives two incoming edges.
* A cycle forms.
* Both happen simultaneously.

Steps:

1. Scan all edges to detect whether any node has two parents.
2. Store the two conflicting edges (`candidate1` and `candidate2`).
3. Temporarily ignore `candidate2` and run Union-Find.
4. Based on whether a cycle is detected:

   * **No cycle:** remove `candidate2`.
   * **Cycle exists:** remove `candidate1`.
5. If no node has two parents, simply return the edge that creates the cycle.

This combines **parent tracking** with **Union-Find**, making it one of the most subtle DSU interview problems.

---

# 4. Java Solution

```java
class Solution {

    public int[] findRedundantDirectedConnection(int[][] edges) {

        int n = edges.length;
        int[] parent = new int[n + 1];

        int[] candidate1 = null;
        int[] candidate2 = null;

        // Step 1: Detect a node with two parents
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            if (parent[v] == 0) {
                parent[v] = u;
            } else {
                candidate1 = new int[]{parent[v], v};
                candidate2 = new int[]{u, v};
                edge[1] = 0; // Mark second edge to skip later
            }
        }

        // Reset DSU
        for (int i = 0; i <= n; i++)
            parent[i] = i;

        // Step 2: Union-Find
        for (int[] edge : edges) {
            if (edge[1] == 0)
                continue;

            int u = edge[0];
            int v = edge[1];

            int pu = find(parent, u);

            if (pu == v) {
                if (candidate1 == null)
                    return edge;
                return candidate1;
            }

            parent[v] = pu;
        }

        return candidate2;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x)
            parent[x] = find(parent, parent[x]);
        return parent[x];
    }
}
```

---

# 5. Algorithm

1. Traverse all edges to detect if any node has two parents.
2. Save both conflicting edges if found.
3. Temporarily ignore the second conflicting edge.
4. Run Union-Find on the remaining edges.
5. If a cycle is found:

   * Return the first conflicting edge if one exists.
   * Otherwise, return the edge that caused the cycle.
6. If no cycle is found, return the second conflicting edge.

---

# 6. Pattern to Identify and Remember

**Pattern:** Union-Find + Parent Tracking

### Recognition

Think of this approach when the problem involves:

* A **directed** graph.
* A rooted tree with **one extra edge**.
* A node having **two parents**.
* Restoring a valid tree by removing one edge.

Unlike standard DSU problems, you must first handle the **in-degree (parent) constraint** before checking connectivity.

---

# 7. Complexity Analysis

**Time**

```text
O(N · α(N))
```

**Space**

```text
O(N)
```

---

# 8. Interview Explanation

"This problem extends the standard redundant connection problem to directed graphs. A valid rooted tree requires that every node except the root has exactly one parent. I first detect whether any node has two parents. Then I use Union-Find to detect cycles while temporarily skipping one of the conflicting edges. Depending on whether a cycle still exists, I can determine which edge must be removed. The solution efficiently handles all three possible scenarios in near-linear time."




----------------------------------------------------------------------------------------------
**Pattern 28: Minimum Spanning Tree (Kruskal / Prim / DSU + heap)**
----------------------------------------------------------------------------------------------

# Pattern 28: Minimum Spanning Tree (MST)

## When to Think of MST

Use **Minimum Spanning Tree (MST)** when the problem asks:

* Connect all nodes.
* Minimum total cost.
* Build a network.
* No cycles.
* Every node must be reachable.

A Minimum Spanning Tree always has:

* Exactly **n - 1 edges**
* Connects every node
* Has **minimum total edge weight**
* Contains **no cycles**

There are two standard algorithms:

| Algorithm   | Best Used When               |
| ----------- | ---------------------------- |
| **Kruskal** | Edge list is given           |
| **Prim**    | Adjacency list / dense graph |
| **DSU**     | Used inside Kruskal          |

---

# Kruskal Algorithm

### Steps

1. Sort all edges by weight.
2. Start with every node in its own component.
3. Pick the smallest edge.
4. If it connects two different components:

   * Add its cost.
   * Union the components.
5. Ignore edges that create cycles.
6. Stop after selecting `n-1` edges.

Time

```text
O(E log E)
```

---

# Prim Algorithm

### Steps

1. Start from any node.
2. Push all outgoing edges into a Min Heap.
3. Repeatedly pick the smallest edge leading to an unvisited node.
4. Add its cost.
5. Continue until all nodes are visited.

Time

```text
O(E log V)
```

---

# DSU Template

```java
class UnionFind {

    int[] parent;
    int[] rank;

    UnionFind(int n) {

        parent = new int[n + 1];
        rank = new int[n + 1];

        for (int i = 0; i <= n; i++)
            parent[i] = i;
    }

    int find(int x) {

        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }

    boolean union(int x, int y) {

        int px = find(x);
        int py = find(y);

        if (px == py)
            return false;

        if (rank[px] < rank[py])
            parent[px] = py;
        else if (rank[px] > rank[py])
            parent[py] = px;
        else {
            parent[py] = px;
            rank[px]++;
        }

        return true;
    }
}
```

---

# 1584. Min Cost to Connect All Points

## 1. Problem Understanding

Given `n` points on a 2D plane.

Cost of connecting two points:

```text
|x1-x2| + |y1-y2|
```

Need to connect **all points** with **minimum total cost**.

This is a complete graph because every pair of points can be connected.

---

# 2. Brute Force Approach

Generate every possible spanning tree.

Find the minimum cost.

Impossible.

Time:

```text
Exponential
```

---

# 3. Most Efficient Approach (Prim's Algorithm)

## Intuition

The graph is complete.

Building every edge would require

```text
O(n²)
```

edges.

Instead,

generate distances only when needed.

Maintain:

* Min Heap
* Visited array

Repeatedly connect the cheapest unvisited point.

---

# 4. Java Solution

```java
class Solution {

    public int minCostConnectPoints(int[][] points) {

        int n = points.length;

        boolean[] visited = new boolean[n];

        PriorityQueue<int[]> pq =
                new PriorityQueue<>((a, b) -> a[1] - b[1]);

        pq.offer(new int[]{0, 0});

        int cost = 0;
        int edgesUsed = 0;

        while (edgesUsed < n) {

            int[] curr = pq.poll();

            int node = curr[0];
            int wt = curr[1];

            if (visited[node])
                continue;

            visited[node] = true;
            cost += wt;
            edgesUsed++;

            for (int next = 0; next < n; next++) {

                if (!visited[next]) {

                    int dist = Math.abs(points[node][0] - points[next][0]) +
                               Math.abs(points[node][1] - points[next][1]);

                    pq.offer(new int[]{next, dist});
                }
            }
        }

        return cost;
    }
}
```

---

# 5. Algorithm

1. Start from any point.
2. Push it into the Min Heap with cost 0.
3. Repeatedly extract the minimum-cost edge.
4. Ignore already visited nodes.
5. Add the node's cost to the answer.
6. Push distances from this node to every unvisited point.
7. Continue until all points are connected.

---

# 6. Pattern to Identify and Remember

### Pattern

**Prim's MST**

Recognition:

* Connect all nodes.
* Minimum total cost.
* Complete graph.
* Manhattan or Euclidean distance.

---

# 7. Complexity

Time

```text
O(n² log n)
```

Space

```text
O(n²)
```

(Heap may hold many candidate edges.)

---

# 8. Interview Explanation

"The graph is complete, so explicitly generating all edges for Kruskal would require O(n²) edges. Prim's algorithm is a better fit because it grows the MST incrementally without materializing the entire graph. Starting from an arbitrary point, I repeatedly connect the cheapest unvisited point using a priority queue until all points are included."

---

# 1135. Connecting Cities With Minimum Cost

## 1. Problem Understanding

There are `n` cities.

Each connection:

```text
city1 city2 cost
```

Need minimum total cost to connect every city.

If impossible,

return **-1**.

---

# 2. Brute Force

Try every subset of edges.

Impossible.

---

# 3. Most Efficient Approach (Kruskal)

## Intuition

Edges are already provided.

Sort by cost.

Take the smallest edge that doesn't create a cycle.

Continue until

```text
n-1
```

edges are chosen.

---

# 4. Java Solution

```java
class Solution {

    class UnionFind {

        int[] parent;
        int[] rank;

        UnionFind(int n) {

            parent = new int[n + 1];
            rank = new int[n + 1];

            for (int i = 1; i <= n; i++)
                parent[i] = i;
        }

        int find(int x) {

            if (parent[x] != x)
                parent[x] = find(parent[x]);

            return parent[x];
        }

        boolean union(int x, int y) {

            int px = find(x);
            int py = find(y);

            if (px == py)
                return false;

            if (rank[px] < rank[py])
                parent[px] = py;
            else if (rank[px] > rank[py])
                parent[py] = px;
            else {
                parent[py] = px;
                rank[px]++;
            }

            return true;
        }
    }

    public int minimumCost(int n, int[][] connections) {

        Arrays.sort(connections, (a, b) -> a[2] - b[2]);

        UnionFind uf = new UnionFind(n);

        int cost = 0;
        int edges = 0;

        for (int[] edge : connections) {

            if (uf.union(edge[0], edge[1])) {

                cost += edge[2];
                edges++;
            }
        }

        return edges == n - 1 ? cost : -1;
    }
}
```

---

# 5. Algorithm

1. Sort edges by cost.
2. Initialize DSU.
3. Traverse sorted edges.
4. Union different components.
5. Add edge cost if the union succeeds.
6. Return the cost if `n-1` edges are selected; otherwise return `-1`.

---

# 6. Pattern

**Kruskal + DSU**

Recognition:

* Edge list given.
* Minimum connection cost.
* Network design.

---

# 7. Complexity

Time

```text
O(E log E)
```

Space

```text
O(N)
```

---

# 8. Interview Explanation

"I sort all edges by weight and process them in increasing order. Using Union-Find, I only add an edge if it connects two different components, preventing cycles. After selecting `n-1` edges, I have the minimum spanning tree. If fewer than `n-1` edges can be selected, the graph is disconnected, so I return `-1`."

---

# 1168. Optimize Water Distribution in a Village (hard)

## 1. Problem Understanding

Each house has two choices:

* Build its own well.
* Connect via pipes.

Need minimum total cost.

---

# 2. Brute Force

Try every combination.

Exponential.

---

# 3. Most Efficient Approach (Virtual Node + Kruskal)

## Intuition

Introduce a **virtual node 0**.

* Edge `(0, i)` has weight `wells[i]` (building a well).
* Existing pipe connections remain unchanged.

Now the problem becomes a standard MST on `n + 1` nodes.

Run Kruskal normally.

---

# 4. Java Solution

```java
class Solution {

    class UnionFind {

        int[] parent;
        int[] rank;

        UnionFind(int n) {

            parent = new int[n + 1];
            rank = new int[n + 1];

            for (int i = 0; i <= n; i++)
                parent[i] = i;
        }

        int find(int x) {

            if (parent[x] != x)
                parent[x] = find(parent[x]);

            return parent[x];
        }

        boolean union(int x, int y) {

            int px = find(x);
            int py = find(y);

            if (px == py)
                return false;

            if (rank[px] < rank[py])
                parent[px] = py;
            else if (rank[px] > rank[py])
                parent[py] = px;
            else {
                parent[py] = px;
                rank[px]++;
            }

            return true;
        }
    }

    public int minCostToSupplyWater(int n, int[] wells, int[][] pipes) {

        List<int[]> edges = new ArrayList<>();

        for (int i = 1; i <= n; i++)
            edges.add(new int[]{0, i, wells[i - 1]});

        for (int[] pipe : pipes)
            edges.add(pipe);

        edges.sort((a, b) -> a[2] - b[2]);

        UnionFind uf = new UnionFind(n);

        int cost = 0;

        for (int[] edge : edges) {
            if (uf.union(edge[0], edge[1]))
                cost += edge[2];
        }

        return cost;
    }
}
```

---

# 5. Algorithm

1. Create a virtual node `0`.
2. Add an edge from node `0` to every house with the well cost.
3. Add all pipe edges.
4. Sort all edges by cost.
5. Run Kruskal's algorithm.
6. Return the total MST cost.

---

# 6. Pattern to Identify and Remember

### Pattern

**Virtual Node + MST**

Recognition:

* Multiple ways to connect a node.
* Either connect directly or via network.
* Choose the cheapest overall infrastructure.

---

# 7. Complexity

Time

```text
O(E log E)
```

Space

```text
O(E)
```

---

# 8. Interview Explanation

"I model building a well as connecting the house to a virtual source node with an edge equal to the well cost. This converts the problem into a standard minimum spanning tree problem. Running Kruskal on the augmented graph naturally chooses the cheaper option between drilling a well and using pipes while guaranteeing the minimum total cost."

---

# Pattern Summary

| Problem                                            | Algorithm              | Core Idea                                                      |
| -------------------------------------------------- | ---------------------- | -------------------------------------------------------------- |
| **1584. Min Cost to Connect All Points**           | Prim                   | Grow the MST without explicitly building all edges             |
| **1135. Connecting Cities With Minimum Cost**      | Kruskal + DSU          | Sort edges and add the cheapest non-cycling edges              |
| **1168. Optimize Water Distribution in a Village** | Virtual Node + Kruskal | Model wells as edges from a virtual source and compute the MST |

## Interview Recognition Cheat Sheet

Choose **Prim** when:

* You can easily explore neighbors.
* The graph is dense or effectively complete (e.g., all points can connect to each other).

Choose **Kruskal** when:

* The input is already an edge list.
* You need to select the cheapest edges while avoiding cycles.

Use a **virtual node** when:

* A node can either connect to a network or use an independent resource (such as a well, power station, or central hub). Converting those independent options into edges often reduces the problem to a standard MST.



----------------------------------------------------------------------------------------------
**Pattern 29: Bidirectional BFS**
----------------------------------------------------------------------------------------------
# Pattern 29: Bidirectional BFS

## When to Think of Bidirectional BFS

Use **Bidirectional BFS** when:

* You need the **shortest path** in an **unweighted graph**.
* You know **both the start and destination**.
* The search space is large.
* Regular BFS would explore too many nodes.

Instead of searching only from the source,

Bidirectional BFS searches simultaneously from:

```text
Start  ---> <---  Target
```

The search stops when the two frontiers meet.

This reduces the search space significantly.

If the branching factor is `b` and the shortest path length is `d`:

* **Normal BFS:** `O(b^d)`
* **Bidirectional BFS:** `O(b^(d/2))`

---

# Pattern Summary

| Problem              | Graph Type     | Technique                               |
| -------------------- | -------------- | --------------------------------------- |
| **127. Word Ladder** | Word graph     | Bidirectional BFS                       |
| **815. Bus Routes**  | Bus-stop graph | BFS (or Bidirectional BFS optimization) |

---

# 127. Word Ladder (hard)

## 1. Problem Understanding

Given:

* `beginWord`
* `endWord`
* Dictionary of valid words

You may change **one character at a time**.

Every intermediate word must exist in the dictionary.

Return the **length of the shortest transformation sequence**.

Example

```text
hit

↓

hot

↓

dot

↓

dog

↓

cog
```

Answer = **5**

---

# 2. Brute Force Approach

### Intuition

Generate every possible transformation.

Explore using DFS.

Eventually reach the destination.

### Problem

There are

```text
26 × wordLength
```

possible transformations for every word.

DFS explores many unnecessary paths.

---

### Time

Exponential.

---

# 3. Most Efficient Approach (Bidirectional BFS)

## Intuition

Instead of searching only from `beginWord`,

search from **both ends**.

```text
hit  --->

<--- cog
```

Always expand the **smaller frontier**.

Eventually,

both searches meet.

This greatly reduces the number of explored words.

---

### Example

```text
Start

hit

↓

hot


End

cog

↓

dog

↓

dot
```

Both meet at

```text
dot
```

Done.

---

# 4. Java Solution

```java
class Solution {

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        Set<String> dict = new HashSet<>(wordList);

        if (!dict.contains(endWord))
            return 0;

        Set<String> begin = new HashSet<>();
        Set<String> end = new HashSet<>();

        begin.add(beginWord);
        end.add(endWord);

        int level = 1;

        while (!begin.isEmpty() && !end.isEmpty()) {

            if (begin.size() > end.size()) {
                Set<String> temp = begin;
                begin = end;
                end = temp;
            }

            Set<String> next = new HashSet<>();

            for (String word : begin) {

                char[] arr = word.toCharArray();

                for (int i = 0; i < arr.length; i++) {

                    char old = arr[i];

                    for (char c = 'a'; c <= 'z'; c++) {

                        arr[i] = c;

                        String newWord = new String(arr);

                        if (end.contains(newWord))
                            return level + 1;

                        if (dict.contains(newWord)) {

                            next.add(newWord);
                            dict.remove(newWord);
                        }
                    }

                    arr[i] = old;
                }
            }

            begin = next;
            level++;
        }

        return 0;
    }
}
```

---

# 5. Algorithm

1. Store all words in a HashSet.
2. Create two sets:

   * Begin frontier.
   * End frontier.
3. Always expand the smaller frontier.
4. Generate every one-letter transformation.
5. If the transformed word exists in the opposite frontier, return the answer.
6. Otherwise, continue BFS.
7. If both frontiers become empty, return 0.

---

# 6. Pattern to Identify and Remember

### Pattern

**Bidirectional BFS**

### Recognition

Keywords:

* Shortest transformation
* Word transformation
* Start and end both known
* Huge search space
* Unweighted graph

Whenever both endpoints are known, consider expanding from **both ends** instead of one.

---

# 7. Complexity Analysis

Suppose:

* `N` = number of words
* `L` = word length

### Time

```text
O(N × L × 26)
```

In practice, Bidirectional BFS explores far fewer states than one-sided BFS.

### Space

```text
O(N)
```

---

# 8. Interview Explanation

"Since every transformation has equal cost, this is an unweighted shortest-path problem, making BFS appropriate. However, exploring from only the start can be expensive. Because both the source and destination are known, I perform Bidirectional BFS, expanding the smaller frontier each iteration. When the two frontiers meet, I have found the shortest transformation sequence. This significantly reduces the search space compared to standard BFS."

---

# 815. Bus Routes

## 1. Problem Understanding

You are given:

* Bus routes
* Source stop
* Target stop

Each bus repeatedly travels through its assigned route.

Return the **minimum number of buses** required to travel from the source to the destination.

Example

```text
Bus 0

1 → 2 → 7

Bus 1

3 → 6 → 7

Source = 1

Target = 6
```

Take:

```text
Bus 0

↓

Stop 7

↓

Bus 1
```

Answer = **2**

---

# 2. Brute Force Approach

Try every possible sequence of buses.

This quickly becomes exponential.

---

# 3. Most Efficient Approach (BFS)

## Intuition

The graph is not between stops directly.

Instead:

```text
Stop

↓

Buses passing through stop

↓

Other stops
```

Build:

```text
Stop

↓

List of buses
```

Then perform BFS.

State:

```text
Current Stop
```

Each BFS level corresponds to taking one additional bus.

Although this problem is sometimes grouped with Bidirectional BFS, the standard accepted solution uses **ordinary BFS**. A bidirectional variant is possible but is more complex and rarely necessary.

---

# 4. Java Solution

```java
class Solution {

    public int numBusesToDestination(int[][] routes, int source, int target) {

        if (source == target)
            return 0;

        Map<Integer, List<Integer>> stopToBus = new HashMap<>();

        for (int bus = 0; bus < routes.length; bus++) {

            for (int stop : routes[bus]) {

                stopToBus
                        .computeIfAbsent(stop, k -> new ArrayList<>())
                        .add(bus);
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        queue.offer(source);

        Set<Integer> visitedStops = new HashSet<>();
        visitedStops.add(source);

        boolean[] visitedBus = new boolean[routes.length];

        int buses = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();
            buses++;

            while (size-- > 0) {

                int stop = queue.poll();

                List<Integer> busList = stopToBus.get(stop);

                if (busList == null)
                    continue;

                for (int bus : busList) {

                    if (visitedBus[bus])
                        continue;

                    visitedBus[bus] = true;

                    for (int nextStop : routes[bus]) {

                        if (nextStop == target)
                            return buses;

                        if (visitedStops.add(nextStop))
                            queue.offer(nextStop);
                    }
                }
            }
        }

        return -1;
    }
}
```

---

# 5. Algorithm

1. Build a map from each stop to the buses that visit it.
2. Start BFS from the source stop.
3. For every stop:

   * Explore all buses serving that stop.
4. For every unvisited bus:

   * Visit all stops on its route.
5. If the target stop is reached, return the number of buses taken.
6. If BFS ends without reaching the target, return `-1`.

---

# 6. Pattern to Identify and Remember

### Pattern

**BFS on an Implicit Graph**

### Recognition

Look for problems involving:

* Stops and routes
* Bus/train/flight transfers
* Minimum transfers
* Unweighted transitions

The graph is often **implicit**: nodes may be stops, buses, or both, depending on the modeling.

---

# 7. Complexity Analysis

Let:

* `N` = number of routes
* `M` = total number of stops across all routes

### Time

```text
O(M)
```

Each bus is processed at most once, and each stop on a visited bus route is examined once.

### Space

```text
O(M + N)
```

---

# 8. Interview Explanation

"I model the problem as an implicit graph. Instead of connecting stops directly, I map each stop to the buses that service it. During BFS, each level represents taking one more bus. For every stop, I board all unvisited buses available there and enqueue every stop on those routes. Marking buses as visited ensures each route is processed only once, giving an efficient linear-time solution relative to the input size."

---

# Pattern Summary

| Problem              | Algorithm                    | Key Insight                                                              |
| -------------------- | ---------------------------- | ------------------------------------------------------------------------ |
| **127. Word Ladder** | **Bidirectional BFS**        | Expand simultaneously from the start and end to reduce the search space. |
| **815. Bus Routes**  | **BFS on an implicit graph** | Model the graph as stops ↔ buses and count bus transfers by BFS levels.  |

> **Interview tip:** Not every shortest-path problem belongs to Bidirectional BFS. Use **Bidirectional BFS** when the graph is **unweighted**, **both endpoints are known**, and expanding from both sides is straightforward (like Word Ladder). For problems like **Bus Routes**, a well-modeled single BFS is usually the simplest and most efficient solution.
