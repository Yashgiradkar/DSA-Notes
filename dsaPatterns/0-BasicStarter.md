This is one of the most common Java interview topics. Let's break it down.

A method declaration like this:

```java
public static int findLargest(int[] nums)
```

has four parts:

```java
public    static    int    findLargest(int[] nums)
│          │         │          │
Access     Modifier  Return     Method Name
Modifier             Type
```

---

# 1. `public`

`public` is an **access modifier**.

It decides **who can access the method**.

Example:

```java
public static int findLargest(int[] nums)
```

This means the method can be called from **any class**.

Example:

```java
LargestElement.findLargest(arr);
```

Other access modifiers are:

```java
private
protected
default (no modifier)
public
```

---

# 2. `static`

This is one of the most important keywords.

A `static` method **belongs to the class**, not to an object.

Without `static`

```java
class Student {

    public void display() {
        System.out.println("Hello");
    }
}
```

You **must create an object**.

```java
Student s = new Student();

s.display();
```

---

With `static`

```java
class Student {

    public static void display() {
        System.out.println("Hello");
    }
}
```

No object is needed.

```java
Student.display();
```

Notice we call it using the **class name**.

---

### Why use `static`?

Use `static` when the method **doesn't depend on object-specific data**.

Example:

Finding the largest element

```java
public static int findLargest(int[] nums)
```

This method only needs the array.

It doesn't use any object variables.

So making it `static` is correct.

---

Another example:

```java
Math.sqrt(25);
```

Why don't we write

```java
Math m = new Math();
m.sqrt(25);
```

Because `sqrt()` is static.

It belongs to the `Math` class.

---

# 3. `int`

This is the **return type**.

It tells Java what the method returns.

Example:

```java
public static int add(int a, int b) {
    return a + b;
}
```

Returns an integer.

```java
int result = add(5, 7);

System.out.println(result);
```

Output:

```
12
```

---

If a method returns a String

```java
public static String name() {
    return "John";
}
```

---

If it returns a boolean

```java
public static boolean isEven(int n) {
    return n % 2 == 0;
}
```

---

# 4. `void`

`void` means

> **This method does NOT return anything.**

Example:

```java
public static void greet() {
    System.out.println("Welcome");
}
```

Call it

```java
greet();
```

Output

```
Welcome
```

Notice there is **no `return` value**.

---

## `int` vs `void`

### Returns something

```java
public static int square(int x) {
    return x * x;
}
```

Usage

```java
int ans = square(5);

System.out.println(ans);
```

Output

```
25
```

---

### Doesn't return anything

```java
public static void square(int x) {
    System.out.println(x * x);
}
```

Usage

```java
square(5);
```

Output

```
25
```

But now you **cannot** do

```java
int ans = square(5);   // ❌ Error
```

because the method returns nothing.

---

# Why does `main()` use `public static void`?

Every Java program starts from

```java
public static void main(String[] args)
```

Why?

### `public`

The JVM must be able to access it.

---

### `static`

The JVM starts the program **before any object exists**.

So it cannot do

```java
Main obj = new Main();
obj.main();
```

Instead, it calls

```java
Main.main(args);
```

---

### `void`

The JVM doesn't expect `main()` to return any value.

It simply executes your program.

---

# When to use each?

### Use `public static int`

When your method **calculates and returns an integer**.

Example

```java
public static int max(int[] arr)
```

```java
public static int factorial(int n)
```

```java
public static int sum(int a, int b)
```

---

### Use `public static void`

When your method **performs an action but doesn't need to return a value**.

Examples

```java
public static void printArray(int[] arr)
```

```java
public static void displayMenu()
```

```java
public static void greet()
```

---

## Quick summary

| Declaration | Meaning                                  | Example                 |
| ----------- | ---------------------------------------- | ----------------------- |
| `public`    | Accessible from anywhere                 | `public void show()`    |
| `static`    | Belongs to the class; no object required | `Math.sqrt()`           |
| `int`       | Returns an integer                       | `return 100;`           |
| `void`      | Returns nothing                          | `System.out.println();` |

### Interview tip

A simple way to remember `static` is:

* **Needs object data (`this`, instance variables)?** → Don't use `static`.
* **Works only with parameters or other static members?** → Make it `static`.

For utility methods like `findLargest()`, `isPrime()`, `factorial()`, and `gcd()`, using `public static` is the standard interview practice because they don't depend on any object's state.



# Topic 1: Arrays

# 1. Find the Largest Element in an Array

## Why It Works
- **Intuition**: As we traverse the array, keeping track of the maximum value seen so far ensures that by the end of the traversal, we have found the absolute largest element.
- **Why the Optimal Approach Works**: It performs a single pass over the array. Since any unsorted array requires checking every element at least once to determine if it is the largest, a linear scan ($O(N)$) is mathematically optimal.
- **Key Observations**: Initializing the tracking variable to `nums[0]` rather than `Integer.MIN_VALUE` avoids assumptions about the number range and handles arrays of negative numbers gracefully.

## Most Efficient Approach
- **Algorithm**: Initialize a variable `max` with the first element of the array. Iterate through the array from index `1` to `N-1`. At each step, if the current element is greater than `max`, update `max` to the current element.
- **Pattern/Data Structure**: Single-pointer linear scan.

## Java Solution
```java
public class LargestElement {
     * Time Complexity: O(N)
     * Space Complexity: O(1)
    public static int findLargest(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        
        int max = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }
        return max;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ because we iterate through the array of size $N$ exactly once.
- **Space Complexity**: $O(1)$ as we only use a single integer variable `max` to store the result.

## Interview Summary
- Present the solution by starting with the base case check for a null or empty array.
- Explain the choice of initializing `max = nums[0]` to handle negative numbers correctly.
- Contrast with a brute-force sorting approach ($O(N \log N)$) to demonstrate understanding of optimal time complexity.
- Emphasize that $O(N)$ is the lower bound for this problem since every element must be inspected.
- Keep the code clean, avoiding unnecessary checks inside the loop.

---

# 2. Find the Second Largest Element in an Array

## Why It Works
- **Intuition**: By tracking both the largest and second largest elements simultaneously, we can update them dynamically as we discover new numbers.
- **Why the Optimal Approach Works**: A single pass allows us to update the two positions on the fly. If a new number is greater than our current largest, the old largest becomes the second largest, and the new number becomes the largest.
- **Key Observations**: If a number is not larger than the largest, it could still be larger than the second largest. We must ensure we do not consider duplicates of the largest element as the second largest.

## Most Efficient Approach
- **Algorithm**: Maintain two variables, `largest` and `secondLargest`, initialized to `Integer.MIN_VALUE`. For each element `num` in the array:
  1. If `num > largest`, update `secondLargest = largest` and `largest = num`.
  2. Else if `num > secondLargest` and `num != largest`, update `secondLargest = num`.
- **Pattern/Data Structure**: Two-variable tracking pattern.

## Java Solution
```java
public class SecondLargest {
     * Returns -1 if no second largest element exists.
    public static int findSecondLargest(int[] nums) {
        if (nums == null || nums.length < 2) {
            return -1;
        }
        
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        
        for (int num : nums) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num < largest) {
                secondLargest = num;
            }
        }
        
        return secondLargest == Integer.MIN_VALUE ? -1 : secondLargest;
    }
}
```

Note:- Update secondLargest only if the current number is greater than the existing second largest but still strictly smaller than the largest, ensuring the two values remain distinct."

## Complexity Analysis
- **Time Complexity**: $O(N)$ because the array is traversed only once.
- **Space Complexity**: $O(1)$ since only two tracking variables are used.

## Interview Summary
- Explain how the single-pass approach updates both `largest` and `secondLargest` dynamically.
- Mention that this avoids the two-pass approach (find max, then find max excluding first max) which is also $O(N)$ but performs twice the operations.
- Clearly state the handling of duplicates using the condition `num < largest` when updating the second largest.
- Note how the sentinel value `-1` (or throwing an exception) is returned if all elements are identical.
- Highlight that sorting the array ($O(N \log N)$) is the naive approach, which is suboptimal.

---

# 3. Find the Smallest and Second Smallest Element in an Array

## Why It Works
- **Intuition**: Similar to finding the second largest, we track the two smallest values (`smallest` and `secondSmallest`) dynamically during a single traversal.
- **Why the Optimal Approach Works**: By updating the variables progressively, we ensure that every element is evaluated against the current two minimums.
- **Key Observations**: A new element smaller than `smallest` displaces it, moving the old `smallest` to `secondSmallest`. If an element is between the two, it only updates `secondSmallest`. Duplicate values of `smallest` must be ignored.

## Most Efficient Approach
- **Algorithm**: Initialize `smallest` and `secondSmallest` to `Integer.MAX_VALUE`. Traverse the array:
  1. If `num < smallest`, set `secondSmallest = smallest` and `smallest = num`.
  2. Else if `num < secondSmallest` and `num != smallest`, set `secondSmallest = num`.
- **Pattern/Data Structure**: Two-variable tracking pattern.

## Java Solution
```java
public class SmallestAndSecondSmallest {
     * Returns an array containing {smallest, secondSmallest}.
     * Returns {smallest, -1} if no second smallest element exists.
    public static int[] findSmallestAndSecond(int[] nums) {
        if (nums == null || nums.length < 2) {
            return new int[]{-1, -1};
        }
        
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        
        for (int num : nums) {
            if (num < smallest) {
                secondSmallest = smallest;
                smallest = num;
            } else if (num < secondSmallest && num > smallest) {
                secondSmallest = num;
            }
        }
        
        if (secondSmallest == Integer.MAX_VALUE) {
            return new int[]{smallest, -1};
        }
        return new int[]{smallest, secondSmallest};
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ as we traverse the array exactly once.
- **Space Complexity**: $O(1)$ since we only store two integer tracking variables.

## Interview Summary
- Start by checking if the array length is less than 2, returning an error configuration if so.
- Explain the logic for cascading updates: when a new minimum is found, the previous minimum shifts to the second position.
- Emphasize the importance of strict inequalities (`num > smallest`) to ignore duplicates of the absolute minimum.
- Compare it to sorting ($O(N \log N)$) and show that this solution executes in linear time.
- Emphasize how this scales efficiently with large input streams.

---

# 4. Reverse an Array (In-Place)

## Why It Works
- **Intuition**: Reversing an array means swapping symmetric elements relative to the middle. The first element swaps with the last, the second with the second-to-last, and so on.
- **Why the Optimal Approach Works**: Using two pointers converging at the center ensures we visit each element index at most once and perform exactly $\lfloor N/2 \rfloor$ swaps.
- **Key Observations**: Swapping in-place eliminates the need for allocating any extra arrays, achieving optimal space usage.

## Most Efficient Approach
- **Algorithm**: Initialize `start = 0` and `end = nums.length - 1`. While `start < end`:
  1. Swap `nums[start]` and `nums[end]`.
  2. Increment `start` and decrement `end`.
- **Pattern/Data Structure**: Two-pointer approach.

## Java Solution
```java
public class ReverseArray {
     * Time Complexity: O(N)
     * Space Complexity: O(1)
    public static void reverse(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        
        int start = 0;
        int end = nums.length - 1;
        
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since the loop runs $N/2$ times and swaps elements.
- **Space Complexity**: $O(1)$ because we modify the array in-place using a single temporary variable.

## Interview Summary
- Explain that the two-pointer approach converges at the center, handling both odd and even length arrays.
- Highlight the memory efficiency of modifying the input array in-place rather than allocating a new array.
- Discuss how the loop termination condition `start < end` avoids redundant swaps.
- Mention that this algorithm is highly cache-friendly as memory is accessed sequentially from both ends.

---

# 5. Check if an Array is Sorted (Ascending/Descending)

## Why It Works
- **Intuition**: An array is sorted if all adjacent elements satisfy the same ordered relationship (either non-decreasing or non-increasing) throughout the entire array.
- **Why the Optimal Approach Works**: By checking adjacent pairs `nums[i]` and `nums[i+1]` in a single loop, we can verify both ascending and descending properties at once.
- **Key Observations**: We can use two flags (`isAscending` and `isDescending`). If both flags become false during the iteration, the array is unsorted, allowing an early-exit optimization.

## Most Efficient Approach
- **Algorithm**: Initialize two boolean flags, `isAscending = true` and `isDescending = true`. Loop from `i = 0` to `nums.length - 2`:
  - If `nums[i] > nums[i+1]`, set `isAscending = false`.
  - If `nums[i] < nums[i+1]`, set `isDescending = false`.
  - If both flags are false, return `false` early.
- **Pattern/Data Structure**: Single-pass adjacent comparison.

## Java Solution
```java
public class SortedCheck {
    public static boolean isSorted(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return true;
        }
        
        boolean isAscending = true;
        boolean isDescending = true;
        
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > nums[i + 1]) {
                isAscending = false;
            }
            if (nums[i] < nums[i + 1]) {
                isDescending = false;
            }
            
            // Early exit if it is neither ascending nor descending
            if (!isAscending && !isDescending) {
                return false;
            }
        }
        
        return isAscending || isDescending;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ in the worst case. Can be $O(1)$ in the best case if an unsorted state is detected early.
- **Space Complexity**: $O(1)$ since only a couple of boolean flags are maintained.

## Interview Summary
- Clearly define the definition of sorted (handles both ascending and descending directions).
- Mention the early-exit optimization which makes the code run faster on random, unsorted arrays.
- Note that an empty array or an array of size 1 is vacuously sorted.
- Emphasize that this requires a single pass, which is optimal.

---

# 6. Find the Sum and Average of Array Elements

## Why It Works
- **Intuition**: Computing the sum requires accumulating all elements. The average is the total sum divided by the number of elements.
- **Why the Optimal Approach Works**: A single iteration accumulates the total sum. Divisor operations are done at the very end, preventing redundant work.
- **Key Observations**: When working with large arrays or large numbers, the sum can exceed the limit of standard 32-bit integers. Using a 64-bit `long` accumulator prevents integer overflow.

## Most Efficient Approach
- **Algorithm**: Initialize a `long sum = 0`. Iterate through the array, adding each element to `sum`. Calculate `average = (double) sum / nums.length`. Return both values.
- **Pattern/Data Structure**: Linear accumulation.

## Java Solution
```java
public class SumAndAverage {
     * Returns a double array: [sum, average].
    public static double[] getSumAndAverage(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new double[]{0.0, 0.0};
        }
        
        long sum = 0;
        for (int num : nums) {
            sum += num;
        }
        
        double average = (double) sum / nums.length;
        return new double[]{(double) sum, average};
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ as we must visit each element to calculate the sum.
- **Space Complexity**: $O(1)$ since we store only the tracking variables.

## Interview Summary
- Highlight the defensive programming practice of checking for empty/null arrays to prevent a `DivisionByZeroException`.
- Emphasize using `long` to store the sum to handle overflow scenarios safely.
- Explicitly cast to `double` during the average calculation to avoid integer division truncation (e.g., `5 / 2` becoming `2.0` instead of `2.5`).
- State that linear scanning is optimal since computing the sum requires looking at all elements.

---

# 7. Move All Zeroes to the End of the Array

## Why It Works
- **Intuition**: Think of this as squeezing out the zeroes. If we collect all non-zero elements first and place them sequentially starting from index 0, we can fill the remaining array positions with zeroes.
- **Why the Optimal Approach Works**: By tracking a write position for non-zero elements, we can scan the array once to move non-zeroes forward, and then fill the tail of the array with zeroes.
- **Key Observations**: This approach maintains the relative ordering of non-zero elements (stability) and updates the array in-place.

## Most Efficient Approach
- **Algorithm**: 
  1. Maintain a pointer `writeIndex = 0`.
  2. Traverse the array. If the current element is non-zero, write it to `nums[writeIndex]` and increment `writeIndex`.
  3. After the traversal, run a loop from `writeIndex` to the end of the array, setting all remaining elements to `0`.
- **Pattern/Data Structure**: Two-pointer read/write index.

## Java Solution
```java
public class MoveZeroes {
     * the relative order of non-zero elements intact.
    public static void moveZeroesToEnd(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        
        int writeIndex = 0;
        
        // Step 1: Move all non-zero elements forward
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[writeIndex++] = nums[i];
            }
        }
        
        // Step 2: Fill the rest of the array with zeroes
        while (writeIndex < nums.length) {
            nums[writeIndex++] = 0;
        }
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we perform a single scan of the array followed by a partial scan to write zeroes.
- **Space Complexity**: $O(1)$ because we modify the input array in-place.

## Interview Summary
- Emphasize that this solution is stable, preserving the relative order of non-zero elements.
- Discuss how it uses a read/write index two-pointer technique to solve the problem in-place.
- Contrast this with a brute-force approach that uses an auxiliary array ($O(N)$ extra space).
- Highlight that the second loop only writes the necessary number of zeroes, keeping operations optimal.

---

# 8. Find Duplicate Elements in an Array

## Why It Works
- **Intuition**: As we traverse the array, we check if we have already encountered the current element. If we have, it is a duplicate.
- **Why the Optimal Approach Works**: A hash set provides $O(1)$ average time complexity for lookups and insertions. This allows us to track visited elements efficiently.
- **Key Observations**: We must be careful not to add the same duplicate element multiple times to our output list. A second set can track duplicates that have already been recorded.

## Most Efficient Approach
- **Algorithm**: Use two sets: `seen` and `duplicates`. Traverse the array. For each element:
  - If it is already in `seen`, try adding it to `duplicates`. If it succeeds, add it to our results list.
  - If it is not in `seen`, add it to `seen`.
- **Pattern/Data Structure**: Hashing (HashSet).

## Java Solution
```java
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public static List<Integer> findDuplicates(int[] nums) {

    List<Integer> result = new ArrayList<>();

    if (nums == null || nums.length == 0) {
        return result;
    }

    Set<Integer> seen = new HashSet<>();
    Set<Integer> duplicates = new HashSet<>();

    for (int num : nums) {

        if (!seen.add(num) && duplicates.add(num)) {
            result.add(num);
        }

    }

    return result;
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ because checking/inserting into a HashSet takes $O(1)$ average time.
- **Space Complexity**: $O(N)$ since in the worst case (all unique elements), the `seen` set will store all $N$ elements.

## Interview Summary
- Explain that using a Set allows us to trade space for time, achieving $O(N)$ time instead of $O(N^2)$ brute-force.
- Clarify the role of the `duplicates` set to avoid duplicate entries in the final output.
- Mention that if the array elements are restricted to the range `[0, N-1]`, we could optimize space to $O(1)$ using index-marking (in-place negation).
- Mention sorting ($O(N \log N)$ time, $O(1)$ space) as another space-constrained alternative.

---

# 9. Remove Duplicates from a Sorted Array

## Why It Works
- **Intuition**: In a sorted array, all duplicate elements are grouped together. This means we only need to compare the current element with the last unique element written.
- **Why the Optimal Approach Works**: By maintaining a `writeIndex` pointer, we can overwrite duplicate entries in-place as we scan the array.
- **Key Observations**: We only advance the `writeIndex` and overwrite when we find a new, unique element.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `writeIndex = 0`.
  2. Iterate through the array with `readIndex` from `1` to `N-1`.
  3. If `nums[readIndex] != nums[writeIndex]`, increment `writeIndex` and set `nums[writeIndex] = nums[readIndex]`.
  4. Return `writeIndex + 1` as the new length.
- **Pattern/Data Structure**: Two-pointer in-place write.

## Java Solution
```java
public class RemoveDuplicatesSorted {
     * Returns the number of unique elements.
    public static int removeDuplicates(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int writeIndex = 0;
        
        for (int readIndex = 1; readIndex < nums.length; readIndex++) {
            if (nums[readIndex] != nums[writeIndex]) {
                writeIndex++;
                nums[writeIndex] = nums[readIndex];
            }
        }
        
        return writeIndex + 1;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ as we traverse the array of length $N$ exactly once.
- **Space Complexity**: $O(1)$ because we modify the array in-place.

## Interview Summary
- Emphasize that the sorted property is critical for this $O(1)$ space optimization.
- Explain the role of the two pointers: `writeIndex` tracks the boundary of unique elements, and `readIndex` scans the array.
- Note that the elements beyond the returned length can be left as-is, as they are ignored by the caller.
- Mention that this solution avoids creating any new data structures, making it extremely memory-efficient.

---

# 10. Left Rotate / Right Rotate an Array by K Positions

## Why It Works
- **Intuition**: Rotation shifts elements across boundaries. Reversing subsets of the array changes their relative offsets in a way that aligns with a rotation after a final full reversal.
- **Why the Optimal Approach Works**: The reversal algorithm rotates the array in $O(N)$ time with $O(1)$ auxiliary space.
- **Key Observations**: 
  - To rotate left by $K$ (normalized to $K \% N$): reverse the first $K$ elements, reverse the remaining $N-K$ elements, then reverse the entire array.
  - To rotate right by $K$: reverse the entire array, reverse the first $K$ elements, then reverse the remaining $N-K$ elements.

## Most Efficient Approach
- **Algorithm**:
  - Normalize $K = K \% N$. If $K < 0$, adjust it by adding $N$.
  - Implement a helper `reverse(nums, start, end)`.
  - For left rotation:
    1. `reverse(nums, 0, k - 1)`
    2. `reverse(nums, k, n - 1)`
    3. `reverse(nums, 0, n - 1)`
  - For right rotation:
    1. `reverse(nums, 0, n - 1)`
    2. `reverse(nums, 0, k - 1)`
    3. `reverse(nums, k, n - 1)`
- **Pattern/Data Structure**: Reversal Algorithm.

## Java Solution
```java
public class RotateArray {
    public static void rotateLeft(int[] nums, int k) {
        if (nums == null || nums.length <= 1) return;
        int n = nums.length;
        k = k % n;
        if (k < 0) k += n;
        
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
        reverse(nums, 0, n - 1);
    }

    public static void rotateRight(int[] nums, int k) {
        if (nums == null || nums.length <= 1) return;
        int n = nums.length;
        k = k % n;
        if (k < 0) k += n;
        
        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since each element is reversed/swapped a constant number of times.
- **Space Complexity**: $O(1)$ as the rotations are done entirely in-place.

## Interview Summary
- Present the reversal algorithm as the gold standard because it avoids the $O(N)$ auxiliary space of copying elements.
- Always explain how to normalize $K$ using $K \% N$ to handle bounds where $K \ge N$.
- Explain the mathematical symmetry of reversing subgroups to shift positions.
- Walk through a small trace (e.g., rotating `[1, 2, 3, 4, 5]` left by 2) to illustrate the three reversal steps.

---

# 11. Find the Missing Number in an Array of 1 to N

## Why It Works
- **Intuition**: A missing number in a sequence of $1$ to $N$ can be found by isolating the difference between the complete set and the incomplete array.
- **Why the Optimal Approach Works**: Using the XOR operator is optimal because XORing a value with itself cancels it out ($A \oplus A = 0$). By XORing all numbers from $1$ to $N$ and then XORing all elements in the array, the only remaining value is the missing number.
- **Key Observations**: While the summation formula ($\sum = \frac{N(N+1)}{2}$) is also $O(N)$ and $O(1)$, it can cause integer overflow for large values of $N$. XOR is bitwise and completely immune to overflow issues.

## Most Efficient Approach
- **Algorithm**: Initialize `xor = 0`. XOR all numbers from `1` to `N` into `xor`. Then, XOR all elements of the array into `xor`. The final value of `xor` is the missing number.
- **Pattern/Data Structure**: Bitwise XOR.

## Java Solution
```java
public class MissingNumber {
    public static int findMissing(int[] nums, int n) {
        int xor = 0;
        
        // XOR all numbers from 1 to N
        for (int i = 1; i <= n; i++) {
            xor ^= i;
        }
        
        // XOR all elements in the array
        for (int num : nums) {
            xor ^= num;
        }
        
        return xor;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ as we iterate through both the sequence $1 \dots N$ and the array once.
- **Space Complexity**: $O(1)$ since only a single integer tracking variable is used.

## Interview Summary
- Start by discussing the sum formula ($\frac{N(N+1)}{2}$) and explain why it is vulnerable to integer overflow in Java.
- Introduce XOR as the preferred interview solution because it is immune to overflow.
- Explain the key properties of XOR: $A \oplus A = 0$ and $A \oplus 0 = A$.
- Emphasize that this achieves optimal linear time and constant space complexity.

---

# 12. Find the Maximum and Minimum Element in a Single Traversal

## Why It Works
- **Intuition**: Typically, finding both min and max requires $2N - 2$ comparisons. We can optimize this by comparing elements in pairs first, then updating our global minimum and maximum.
- **Why the Optimal Approach Works**: Comparing pairs first reduces the total number of comparisons to $\approx 1.5N$. We determine the local minimum and maximum of the pair, then compare the local minimum with the global minimum, and the local maximum with the global maximum.
- **Key Observations**: If the array size is odd, initialize both min and max to the first element. If even, compare the first two and initialize accordingly.

## Most Efficient Approach
- **Algorithm**:
  1. Determine if the array length is odd or even to initialize `min` and `max`.
  2. Loop through the remaining elements in pairs (step size of 2).
  3. Compare the two elements. Compare the smaller one with `min` and the larger one with `max`.
- **Pattern/Data Structure**: Pairwise linear scan.

## Java Solution
```java
public class MinMaxSingleTraversal {
     * Returns an array: [min, max].
    public static int[] findMinMax(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new int[]{-1, -1};
        }
        
        int min, max;
        int i;
        
        // Initialization based on array size parity
        if (nums.length % 2 == 0) {
            if (nums[0] > nums[1]) {
                max = nums[0];
                min = nums[1];
            } else {
                max = nums[1];
                min = nums[0];
            }
            i = 2; // start loop from index 2
        } else {
            max = nums[0];
            min = nums[0];
            i = 1; // start loop from index 1
        }
        
        // Process elements in pairs
        while (i < nums.length - 1) {
            int val1 = nums[i];
            int val2 = nums[i + 1];
            
            if (val1 > val2) {
                if (val1 > max) max = val1;
                if (val2 < min) min = val2;
            } else {
                if (val2 > max) max = val2;
                if (val1 < min) min = val1;
            }
            i += 2;
        }
        
        return new int[]{min, max};
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ with exactly $3 \times \lfloor N/2 \rfloor$ comparisons in total, compared to the naive $2N$ comparisons.
- **Space Complexity**: $O(1)$ since only `min` and `max` are stored.

## Interview Summary
- Highlight that this is an advanced optimization question designed to test comparison cost reductions.
- Explain the math: naive implementation performs $2N$ comparisons; the pairwise approach reduces this to $1.5N$ comparisons.
- Walk through the initialization phase for both even and odd arrays.
- Emphasize that it maintains $O(N)$ time and $O(1)$ space.

---

# 13. Find the Frequency of Each Element in an Array

## Why It Works
- **Intuition**: To find frequencies, we need to map unique elements to their respective occurrence counts.
- **Why the Optimal Approach Works**: A hash map allows us to store key-value pairs with $O(1)$ average time complexity for retrieval and updates.
- **Key Observations**: Using Java's `Map.getOrDefault()` keeps the code clean and concise.

## Most Efficient Approach
- **Algorithm**: Initialize an empty `HashMap<Integer, Integer>`. Traverse the array, and for each element, update its count in the map using `map.put(num, map.getOrDefault(num, 0) + 1)`.
- **Pattern/Data Structure**: Hashing (HashMap).

## Java Solution
```java
import java.util.HashMap;
import java.util.Map;

public class ElementFrequency {
    public static Map<Integer, Integer> getFrequency(int[] nums) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        if (nums == null) {
            return freqMap;
        }
        
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        
        return freqMap;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ because iterating through the array takes $O(N)$ time, and hash map updates take $O(1)$ average time.
- **Space Complexity**: $O(N)$ to store the frequencies of up to $N$ unique elements.

## Interview Summary
- Explain that a HashMap is the most general solution because it handles any range of integers (positive, negative, large).
- Mention that if the array elements are bounded (e.g., $0$ to $K$), a frequency array of size $K+1$ could be used to avoid hash overhead.
- Clarify that sorting first and then counting adjacent occurrences takes $O(N \log N)$ time, which is suboptimal compared to hashing.
- Showcase Java 8+ features like `getOrDefault` to write clean, professional code.

---

# 14. Find the Intersection of Two Arrays

## Why It Works
- **Intuition**: An intersection contains elements that appear in both arrays. We can identify these elements by tracking what we've seen in the first array and matching against the second.
- **Why the Optimal Approach Works**: By loading the first array into a HashSet, we can check for the existence of elements from the second array in $O(1)$ average time.
- **Key Observations**: To avoid duplicates in the output, the intersection results should also be stored in a set before being converted back to an array.

## Most Efficient Approach
- **Algorithm**:
  1. Create a `Set<Integer> set1` and populate it with elements from `nums1`.
  2. Create a `Set<Integer> intersectionSet`.
  3. Iterate through `nums2`. If an element is present in `set1`, add it to `intersectionSet`.
  4. Convert `intersectionSet` to a primitive `int[]` array and return it.
- **Pattern/Data Structure**: Hashing (HashSet).

## Java Solution
```java
import java.util.HashSet;
import java.util.Set;

public class ArrayIntersection {
    public static int[] findIntersection(int[] nums1, int[] nums2) {
        if (nums1 == null || nums2 == null) {
            return new int[0];
        }
        
        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) {
            set1.add(num);
        }
        
        Set<Integer> intersectionSet = new HashSet<>();
        for (int num : nums2) {
            if (set1.contains(num)) {
                intersectionSet.add(num);
            }
        }
        
        // Convert set to array
        int[] result = new int[intersectionSet.size()];
        int index = 0;
        for (int num : intersectionSet) {
            result[index++] = num;
        }
        
        return result;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N + M)$ where $N$ and $M$ are the lengths of `nums1` and `nums2`.
- **Space Complexity**: $O(N)$ to store elements of `nums1` in a set. (Optimization: populate the set with the smaller array to minimize space).

## Interview Summary
- Mention the space optimization technique of loading the smaller array into the first set.
- Discuss the alternative two-pointer approach if both arrays are pre-sorted ($O(N \log N + M \log M)$ time, $O(1)$ space).
- Highlight the use of sets to handle the unique elements requirement.
- Note the conversion from a collection object back to primitive `int[]` arrays.

---

# 15. Find the Union of Two Arrays

## Why It Works
- **Intuition**: The union of two arrays contains all unique elements present in either array.
- **Why the Optimal Approach Works**: A HashSet inherently guarantees unique elements. By inserting all elements from both arrays, the set handles duplication checks automatically.
- **Key Observations**: Inserting into a HashSet takes $O(1)$ average time, leading to a linear time overall solution.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize a `HashSet<Integer> unionSet`.
  2. Iterate through `nums1` and add all elements to `unionSet`.
  3. Iterate through `nums2` and add all elements to `unionSet`.
  4. Convert `unionSet` to a primitive `int[]` array.
- **Pattern/Data Structure**: Hashing (HashSet).

## Java Solution
```java
import java.util.HashSet;
import java.util.Set;

public class ArrayUnion {
    public static int[] findUnion(int[] nums1, int[] nums2) {
        if (nums1 == null || nums2 == null) {
            return new int[0];
        }
        
        Set<Integer> unionSet = new HashSet<>();
        
        for (int num : nums1) {
            unionSet.add(num);
        }
        for (int num : nums2) {
            unionSet.add(num);
        }
        
        // Convert set to array
        int[] result = new int[unionSet.size()];
        int index = 0;
        for (int num : unionSet) {
            result[index++] = num;
        }
        
        return result;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N + M)$ where $N$ and $M$ are the lengths of the two arrays.
- **Space Complexity**: $O(N + M)$ to store the union of all elements in the set.

## Interview Summary
- Explain that a HashSet is used to filter out duplicate values across both arrays in $O(1)$ average time.
- Discuss how this compares to sorting both arrays first ($O(N \log N + M \log M)$) and doing a two-pointer merge.
- Mention that this solution is optimal when memory is not constrained.
- Show confidence in using standard collections API and converting results back to primitive types.

---

# 16. Segregate 0s, 1s, and 2s in an Array (Dutch National Flag)

## Why It Works
- **Intuition**: We want to partition the array into three segments: 0s on the left, 1s in the middle, and 2s on the right.
- **Why the Optimal Approach Works**: By using three pointers (`low`, `mid`, and `high`), we maintain three zones. Elements to the left of `low` are 0s, elements to the right of `high` are 2s, and elements between `low` and `mid - 1` are 1s.
- **Key Observations**: When we swap a `2` with the element at `high`, we do not increment `mid` because the element swapped from `high` is unexamined and must be processed in the next step.

## Most Efficient Approach
- **Algorithm**:
  - Initialize `low = 0`, `mid = 0`, and `high = nums.length - 1`.
  - While `mid <= high`:
    - If `nums[mid] == 0`, swap `nums[low]` and `nums[mid]`, then increment `low` and `mid`.
    - If `nums[mid] == 1`, increment `mid`.
    - If `nums[mid] == 2`, swap `nums[mid]` and `nums[high]`, then decrement `high`.
- **Pattern/Data Structure**: Dutch National Flag Algorithm (Three-pointer partition).

## Java Solution
```java
public class SortColors {
    public static void sortColors(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;
        
        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else { // nums[mid] == 2
                swap(nums, mid, high);
                high--;
            }
        }
    }
    
    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since the `mid` pointer travels across the array exactly once.
- **Space Complexity**: $O(1)$ because sorting is done in-place without extra memory.

## Interview Summary
- Introduce this as the classic Dutch National Flag sorting algorithm.
- Emphasize that this is a single-pass, in-place sorting algorithm.
- Explain why `mid` is not incremented when swapping with `high` (the swapped element from the end of the array is unexamined).
- Compare this with a counting-sort-based approach (which requires two passes: count frequencies, then rewrite) to show why the single-pass partition is preferred.

---

# 17. Find the Equilibrium Point of an Array

## Why It Works
- **Intuition**: An equilibrium point is an index where the sum of elements on its left equals the sum of elements on its right.
- **Why the Optimal Approach Works**: By calculating the total sum first, we can determine the right sum at any index in $O(1)$ time using the formula: `rightSum = totalSum - leftSum - nums[i]`.
- **Key Observations**: This allows us to find the equilibrium point in a single pass after computing the total sum, avoiding the naive nested-loop sum calculations.

## Most Efficient Approach
- **Algorithm**:
  1. Calculate the total sum of all elements in the array.
  2. Initialize `leftSum = 0`.
  3. Iterate through the array. For each index `i`:
     - Calculate `rightSum = totalSum - leftSum - nums[i]`.
     - If `leftSum == rightSum`, return `i`.
     - Add `nums[i]` to `leftSum`.
  4. Return `-1` if no equilibrium point is found.
- **Pattern/Data Structure**: Prefix/suffix running sum.

## Java Solution
```java
public class EquilibriumPoint {
     * Returns -1 if no equilibrium point exists.
    public static int findEquilibrium(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        
        long leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            long rightSum = totalSum - leftSum - nums[i];
            
            if (leftSum == rightSum) {
                return i;
            }
            
            leftSum += nums[i];
        }
        
        return -1;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we perform two sequential passes (one to sum, one to find the point).
- **Space Complexity**: $O(1)$ as we only track running sums using scalar variables.

## Interview Summary
- State that the brute-force approach takes $O(N^2)$ time by recalculating left and right sums at each index.
- Explain how storing `totalSum` allows us to derive `rightSum` in $O(1)$ time, reducing complexity to $O(N)$.
- Note the use of `long` for sum variables to prevent integer overflow in large datasets.
- Clarify that if the array has only 1 element, index 0 is the equilibrium point (left and right sums are both 0).

---

# 18. Find Pairs in an Array Whose Sum Equals a Given Number

## Why It Works
- **Intuition**: For any element `x`, we want to find if its complement `target - x` has already been seen in the array.
- **Why the Optimal Approach Works**: Storing visited elements in a HashSet allows us to look up the complement in $O(1)$ average time, enabling a single-pass solution.
- **Key Observations**: To avoid returning duplicate pairs (e.g., matching `(2, 3)` and then `(3, 2)` later), we can store a normalized string representation of found pairs in a set.

## Most Efficient Approach
- **Algorithm**:
  - Initialize a `List<int[]>` for results, a `seen` set, and a `uniquePairs` set.
  - Iterate through the array. For each element `num`:
    - Calculate `complement = target - num`.
    - If `seen` contains `complement`, format the pair by sorting it (`min, max`), check if it's already in `uniquePairs`, and add it if unique.
    - Add `num` to `seen`.
- **Pattern/Data Structure**: Hashing (HashSet).

## Java Solution
```java
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TwoSumPairs {
    public static List<int[]> findPairs(int[] nums, int target) {
        List<int[]> result = new ArrayList<>();
        if (nums == null) {
            return result;
        }
        
        Set<Integer> seen = new HashSet<>();
        Set<String> uniquePairs = new HashSet<>();
        
        for (int num : nums) {
            int complement = target - num;
            if (seen.contains(complement)) {
                int min = Math.min(num, complement);
                int max = Math.max(num, complement);
                String pairKey = min + "," + max;
                
                if (uniquePairs.add(pairKey)) {
                    result.add(new int[]{complement, num});
                }
            }
            seen.add(num);
        }
        
        return result;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we iterate through the array once and perform $O(1)$ lookup operations.
- **Space Complexity**: $O(N)$ to store elements in the `seen` and `uniquePairs` sets.

## Interview Summary
- Highlight the use of hashing to search for the complement in $O(1)$ average time.
- Discuss how sorting the array first would allow a Two-Pointer approach ($O(N \log N)$ time, $O(1)$ space).
- Walk through the duplication avoidance logic using `uniquePairs` keys.
- Show how the solution scales cleanly to handle arrays containing negative numbers.

---

# 19. Find the Maximum Subarray Sum (Kadane's Algorithm)

## Why It Works
- **Intuition**: At any index, the maximum subarray ending there is either the element itself, or the sum of the element and the maximum subarray ending at the previous index.
- **Why the Optimal Approach Works**: Kadane's algorithm keeps track of the local maximum at each position, updating the global maximum whenever a larger subarray sum is found.
- **Key Observations**: If `maxEndingHere` drops below 0, it is better to reset it and start a new subarray at the next element.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `maxSoFar = nums[0]` and `maxEndingHere = nums[0]`.
  2. Loop from index `1` to `N-1`.
  3. Update `maxEndingHere = Math.max(nums[i], maxEndingHere + nums[i])`.
  4. Update `maxSoFar = Math.max(maxSoFar, maxEndingHere)`.
  5. Return `maxSoFar`.
- **Pattern/Data Structure**: Dynamic Programming (Kadane's Algorithm).

## Java Solution
```java
public class MaxSubArray {
    public static int maxSubArraySum(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }
        
        int maxSoFar = nums[0];
        int maxEndingHere = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            maxEndingHere = Math.max(nums[i], maxEndingHere + nums[i]);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }
        
        return maxSoFar;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ because we traverse the array of size $N$ exactly once.
- **Space Complexity**: $O(1)$ since only scalar tracking variables are used.

## Interview Summary
- Introduce this as a classic Dynamic Programming problem solved in linear time.
- Explain the key decision at each step: "Should we extend the existing subarray or start a new one?".
- Explain why starting initialization with `nums[0]` is correct, especially for arrays containing only negative numbers.
- Contrast this with the brute-force $O(N^2)$ solution to emphasize the efficiency gains.

---

# 20. Find the Leaders in an Array

## Why It Works
- **Intuition**: A leader is an element that is greater than all elements to its right. The rightmost element is always a leader.
- **Why the Optimal Approach Works**: By scanning from right to left, we can keep track of the maximum element seen so far. Any element greater than this running maximum is a leader.
- **Key Observations**: Scanning from left to right would require nested loops ($O(N^2)$) to inspect all elements to the right. Scanning right to left reduces comparisons to $O(1)$ per element.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize a list `leaders`.
  2. Set `maxFromRight = nums[n-1]`. Add it to `leaders`.
  3. Loop from `i = n - 2` down to `0`.
  4. If `nums[i] > maxFromRight`, add `nums[i]` to `leaders` and update `maxFromRight = nums[i]`.
  5. Reverse the `leaders` list to restore the original left-to-right order.
- **Pattern/Data Structure**: Right-to-left scan.

## Java Solution
```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LeadersInArray {
    public static List<Integer> findLeaders(int[] nums) {
        List<Integer> leaders = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            return leaders;
        }
        
        int n = nums.length;
        int maxFromRight = nums[n - 1];
        leaders.add(maxFromRight);
        
        // Scan right to left
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] > maxFromRight) {
                leaders.add(nums[i]);
                maxFromRight = nums[i];
            }
        }
        
        // Reverse to maintain original order
        Collections.reverse(leaders);
        return leaders;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ to scan the array and $O(L)$ to reverse the leaders list (where $L \le N$).
- **Space Complexity**: $O(1)$ auxiliary space if we do not count the list used to store the output.

## Interview Summary
- Explain why a right-to-left scan is optimal compared to a left-to-right scan.
- Highlight that the rightmost element is always a leader.
- Explain the need to reverse the result list to match the original left-to-right ordering of the array.
- Highlight the $O(1)$ auxiliary space complexity.

---

# Topic 2: Strings

# 1. Reverse a String

## Why It Works
- **Intuition**: Reversing a string requires swapping characters at symmetric indices relative to the center of the string.
- **Why the Optimal Approach Works**: In Java, String objects are immutable, so we must copy the string characters into a mutable character array. Once copied, we can reverse the character array in-place by using two pointers converging at the center, performing exactly $\lfloor N/2 \rfloor$ swaps.
- **Key Observations**: Swapping starts from both ends and terminates when the pointers meet or cross, ensuring each index is visited at most once.

## Most Efficient Approach
- **Algorithm**:
  1. Convert the String to a character array `chars`.
  2. Initialize pointers `start = 0` and `end = chars.length - 1`.
  3. While `start < end`, swap `chars[start]` and `chars[end]`, then increment `start` and decrement `end`.
  4. Return a new String constructed from the character array.
- **Pattern/Data Structure**: Two-pointer swaps.

## Java Solution
```java
public class ReverseString {
     * Time Complexity: O(N)
     * Space Complexity: O(N) (due to Java String immutability)
    public static String reverse(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }
        
        char[] chars = s.toCharArray();
        int start = 0;
        int end = chars.length - 1;
        
        while (start < end) {
            char temp = chars[start];
            chars[start] = chars[end];
            chars[end] = temp;
            start++;
            end--;
        }
        
        return new String(chars);
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we perform $N/2$ swaps.
- **Space Complexity**: $O(N)$ auxiliary memory to hold the characters because Java strings cannot be modified in-place.

## Interview Summary
- Clarify that Java Strings are immutable, which is why an auxiliary character array of size $N$ is required.
- Explain the two-pointer swap approach and why it terminates when `start >= end`.
- Show how the base case handles null and empty inputs.
- Contrast with the built-in `StringBuilder.reverse()` to show you understand the underlying mechanics.

---

# 2. Check if a String is a Palindrome

## Why It Works
- **Intuition**: A string is a palindrome if it reads the same from left-to-right as it does from right-to-left. Therefore, characters at matching symmetric offsets from both ends must be identical.
- **Why the Optimal Approach Works**: By using two pointers that converge from the start and end of the string, we can compare characters in-place. If any mismatch occurs, we can terminate immediately, achieving an early-exit optimization.
- **Key Observations**: In-place comparisons avoid any extra memory allocations, unlike reversing the string and checking for equality.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `start = 0` and `end = s.length() - 1`.
  2. While `start < end`, compare `s.charAt(start)` with `s.charAt(end)`.
  3. If they do not match, return `false` immediately.
  4. Otherwise, increment `start`, decrement `end`, and repeat.
  5. Return `true` if pointers cross without mismatch.
- **Pattern/Data Structure**: Two-pointer converging check.

## Java Solution
```java
public class PalindromeCheck {
    public static boolean isPalindrome(String s) {
        if (s == null) {
            return false;
        }
        
        int start = 0;
        int end = s.length() - 1;
        
        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        
        return true;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we inspect at most $N/2$ pairs of characters.
- **Space Complexity**: $O(1)$ auxiliary space as we only use two integer pointers.

## Interview Summary
- Mention the early-exit optimization which returns `false` at the first mismatch.
- Highlight the memory advantage of in-place checking ($O(1)$ space) over the naive reversing-and-comparing approach ($O(N)$ space).
- Clarify that a null check is performed first to avoid runtime exceptions.
- Discuss how to adapt the algorithm if case insensitivity or punctuation filtering is required.

---

# 3. Check if Two Strings are Anagrams of Each Other

## Why It Works
- **Intuition**: Two strings are anagrams if they contain the exact same characters with the exact same frequencies.
- **Why the Optimal Approach Works**: Using a frequency array allows us to record and subtract character occurrences in a single pass. Incrementing counts for the first string and decrementing for the second string must result in all zeros if they are anagrams.
- **Key Observations**: A quick length comparison serves as an early gatekeeper. If lengths differ, the strings cannot be anagrams.

## Most Efficient Approach
- **Algorithm**:
  1. If `s1.length() != s2.length()`, return `false`.
  2. Initialize an integer frequency array `charCounts` of size 256 (assuming ASCII).
  3. Iterate from `0` to `length - 1`: increment `charCounts[s1.charAt(i)]` and decrement `charCounts[s2.charAt(i)]`.
  4. Iterate through `charCounts`. If any count is not `0`, return `false`.
  5. Return `true`.
- **Pattern/Data Structure**: Hashing / Frequency counting.

## Java Solution
```java
public class AnagramCheck {
    public static boolean isAnagram(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length()) {
            return false;
        }
        
        int[] charCounts = new int[256];
        
        for (int i = 0; i < s1.length(); i++) {
            charCounts[s1.charAt(i)]++;
            charCounts[s2.charAt(i)]--;
        }
        
        for (int count : charCounts) {
            if (count != 0) {
                return false;
            }
        }
        
        return true;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ where $N$ is the length of the strings.
- **Space Complexity**: $O(1)$ auxiliary space because the size of the frequency array is fixed at 256.

## Interview Summary
- Clarify the assumption about character set size (ASCII 256 vs. Unicode). For Unicode, explain that a `HashMap<Character, Integer>` would be used instead.
- Contrast this $O(N)$ frequency counting approach with the $O(N \log N)$ sorting approach (sorting both strings and comparing).
- Point out the length check optimization at the top of the function.
- Emphasize the clean dual-increment/decrement pattern inside the single loop.

---

# 4. Count Vowels and Consonants in a String

## Why It Works
- **Intuition**: Vowels and consonants are classifications of alphabetic letters. Any non-alphabetic character should be ignored.
- **Why the Optimal Approach Works**: A single pass inspects each character, classifying it into a vowel bucket, consonant bucket, or ignoring it if it's not a letter.
- **Key Observations**: Using a vowel lookup string simplifies classification. Keeping track of uppercase and lowercase vowel sets in a single string handles case sensitivity cleanly.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize counters `vowels = 0` and `consonants = 0`.
  2. Create a lookup string `vowelsList = "aeiouAEIOU"`.
  3. Loop through each character `ch` of the string:
     - Check if `Character.isLetter(ch)` is true.
     - If true, check if `vowelsList.indexOf(ch) != -1`. If so, increment `vowels`; else, increment `consonants`.
  4. Return `[vowels, consonants]`.
- **Pattern/Data Structure**: Linear scan with lookup constraints.

## Java Solution
```java
public class VowelsConsonantsCount {
     * Returns an array: [vowelsCount, consonantsCount].
    public static int[] countVowelsAndConsonants(String s) {
        if (s == null) {
            return new int[]{0, 0};
        }
        
        int vowels = 0;
        int consonants = 0;
        String vowelsList = "aeiouAEIOU";
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLetter(ch)) {
                if (vowelsList.indexOf(ch) != -1) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        
        return new int[]{vowels, consonants};
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we iterate through the string of size $N$ exactly once.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain that non-alphabetic characters (like spaces, punctuation, or numbers) are correctly ignored using `Character.isLetter()`.
- Explain how lookup using `indexOf()` on a static string avoids large, complex `if-else` or switch statements.
- State that case sensitivity is handled by including both uppercase and lowercase vowels in the lookup pattern.
- Emphasize that the approach takes linear time.

---

# 5. Find the First Non-Repeating Character in a String

## Why It Works
- **Intuition**: We must count the frequency of all characters in the string before we can declare any character to be unique.
- **Why the Optimal Approach Works**: By splitting the task into two linear phases—first counting occurrences, and then scanning the string to find the first character with a count of 1—we achieve a linear time bound.
- **Key Observations**: A single-pass approach cannot guarantee that a character seen once won't reappear later, making a two-pass strategy (or storing index offsets) necessary.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize an integer array `freq` of size 256 to 0.
  2. In the first pass, loop through the string to increment counts in `freq`.
  3. In the second pass, loop through the string from left to right.
  4. The first character `ch` with `freq[ch] == 1` is returned.
  5. Return `\0` if all characters repeat.
- **Pattern/Data Structure**: Two-pass frequency counting.

## Java Solution
```java
public class FirstNonRepeatingChar {
     * Returns '\0' if none exists.
    public static char findFirstNonRepeating(String s) {
        if (s == null || s.isEmpty()) {
            return '\0';
        }
        
        int[] freq = new int[256];
        
        // Pass 1: Count character frequencies
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        
        // Pass 2: Find the first character with frequency of 1
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i)] == 1) {
                return s.charAt(i);
            }
        }
        
        return '\0';
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ because we make at most two linear passes over the string.
- **Space Complexity**: $O(1)$ auxiliary space since our frequency map is represented by a fixed-size 256-element array.

## Interview Summary
- Contrast this $O(N)$ solution with the brute-force $O(N^2)$ approach (nested loops checking every character against all other characters).
- Emphasize why the second pass iterates over the string, not the frequency table, to preserve the "first" occurrence constraint.
- Explain the choice of `\0` as a sentinel value for missing results.
- Mention how to extend the logic to handle Unicode characters using a LinkedHashMap.

---

# 6. Count the Occurrence of Each Character in a String

## Why It Works
- **Intuition**: We want to compute counts for all characters while preserving the order in which they first appear in the string.
- **Why the Optimal Approach Works**: Using a `LinkedHashMap` offers the $O(1)$ average insertion and lookup performance of a hash map, while maintaining a doubly-linked list of entries to preserve insertion order.
- **Key Observations**: `getOrDefault()` simplifies map updates by handling new keys automatically.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize a `LinkedHashMap<Character, Integer> countMap`.
  2. Iterate through the string.
  3. For each character `ch`, update the map: `countMap.put(ch, countMap.getOrDefault(ch, 0) + 1)`.
  4. Return `countMap`.
- **Pattern/Data Structure**: Hashing (LinkedHashMap).

## Java Solution
```java
import java.util.LinkedHashMap;
import java.util.Map;

public class CharOccurrence {
    public static Map<Character, Integer> countOccurrences(String s) {
        Map<Character, Integer> countMap = new LinkedHashMap<>();
        if (s == null) {
            return countMap;
        }
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            countMap.put(ch, countMap.getOrDefault(ch, 0) + 1);
        }
        
        return countMap;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since map operations run in $O(1)$ average time.
- **Space Complexity**: $O(K)$ where $K$ is the number of unique characters in the string. $K$ is bounded by the character set size ($K \le 256$ for ASCII).

## Interview Summary
- Explain why a `LinkedHashMap` is selected: it guarantees that the output elements are ordered by their first occurrence in the string, which is standard in interview specs.
- Discuss how standard `HashMap` does not guarantee any ordering, and `TreeMap` sorts keys lexicographically.
- Explain how this handles Unicode characters automatically, unlike character arrays.

---

# 7. Check if a String Contains Only Digits or Only Alphabets

## Why It Works
- **Intuition**: A uniform classification requires that all characters pass the same validation test. Any single violation invalidates the state.
- **Why the Optimal Approach Works**: A linear scan checking both options simultaneously allows us to make a decision at the end based on validation flags.
- **Key Observations**: Using standard character properties (`Character.isDigit` and `Character.isLetter`) is safer and faster than custom ASCII range checks.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `onlyDigits = true` and `onlyAlphabets = true`.
  2. Loop through every character `ch` of the string:
     - If `!Character.isDigit(ch)`, set `onlyDigits = false`.
     - If `!Character.isLetter(ch)`, set `onlyAlphabets = false`.
  3. Evaluate the flags. Return `"Only Digits"`, `"Only Alphabets"`, or `"Mixed/Others"`.
- **Pattern/Data Structure**: Single-pass state flags.

## Java Solution
```java
public class CheckDigitsOrAlphabets {
    public static String verifyContent(String s) {
        if (s == null || s.isEmpty()) {
            return "Empty/Null String";
        }
        
        boolean onlyDigits = true;
        
        boolean onlyAlphabets = true;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!Character.isDigit(ch)) {
                onlyDigits = false;
            }
            if (!Character.isLetter(ch)) {
                onlyAlphabets = false;
            }
        }
        
        if (onlyDigits) return "Only Digits";
        if (onlyAlphabets) return "Only Alphabets";
        return "Mixed/Others";
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ to scan the string characters.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Advise against regular expressions (e.g. `s.matches("[0-9]+")`) in hot execution paths due to compilation and pattern matching overhead.
- Walk through how early-termination could optimize the loop if we only checked for one condition.
- Emphasize that the check is robust, handling spaces, special characters, and numbers as "Mixed/Others".

---

# 8. Remove All Duplicate Characters from a String

## Why It Works
- **Intuition**: We want to keep only the first occurrence of each character.
- **Why the Optimal Approach Works**: A HashSet stores elements uniquely. As we scan the string, we check if the character is in the set. If it isn't, we add it to the set and append it to our results builder.
- **Key Observations**: `Set.add()` returns `true` only if the element was not already present in the set, making our conditional check extremely clean.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize a `Set<Character> seen` and a `StringBuilder sb`.
  2. Loop through each character of the string:
     - If `seen.add(ch)` returns `true`, append `ch` to `sb`.
  3. Return `sb.toString()`.
- **Pattern/Data Structure**: Hashing (HashSet) with a StringBuilder.

## Java Solution
```java
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicateChars {
    public static String removeDuplicates(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }
        
        Set<Character> seen = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (seen.add(ch)) {
                sb.append(ch);
            }
        }
        
        return sb.toString();
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ because set operations take $O(1)$ average time.
- **Space Complexity**: $O(K)$ where $K$ is the number of unique characters in the string.

## Interview Summary
- Highlight the choice of `StringBuilder` over raw String concatenation to prevent $O(N^2)$ copy overhead.
- Explain the neat trick of using the boolean return value of `Set.add()`.
- Mention that this maintains the original order of characters (stable removal).
- Note that if memory is a major bottleneck, a bitmask could be used for ASCII character subsets.

---

# 9. Convert a String to Uppercase/Lowercase Without Built-in Functions

## Why It Works
- **Intuition**: ASCII and Unicode systems index uppercase and lowercase letters systematically. The difference between `'a'` (97) and `'A'` (65) is exactly 32.
- **Why the Optimal Approach Works**: By converting the immutable string to a character array, we can modify character values in-place based on their offsets, avoiding object re-allocations.
- **Key Observations**: Checking boundaries (e.g. `chars[i] >= 'a' && chars[i] <= 'z'`) ensures that numbers, whitespaces, and punctuation are left untouched.

## Most Efficient Approach
- **Algorithm**:
  - Convert the string to a character array.
  - To uppercase: traverse the array, and if a character is between `'a'` and `'z'`, subtract 32 from its value.
  - To lowercase: traverse the array, and if a character is between `'A'` and `'Z'`, add 32 to its value.
  - Reconstruct and return the string.
- **Pattern/Data Structure**: In-place character array updates.

## Java Solution
```java
public class CaseConverter {
    public static String toUpperCase(String s) {
        if (s == null) return null;
        char[] chars = s.toCharArray();
        
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] >= 'a' && chars[i] <= 'z') {
                chars[i] = (char) (chars[i] - 32);
            }
        }
        
        return new String(chars);
    }

    public static String toLowerCase(String s) {
        if (s == null) return null;
        char[] chars = s.toCharArray();
        
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] >= 'A' && chars[i] <= 'Z') {
                chars[i] = (char) (chars[i] + 32);
            }
        }
        
        return new String(chars);
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ to iterate through all characters.
- **Space Complexity**: $O(N)$ to hold the character array of size $N$ for the new string.

## Interview Summary
- Show knowledge of standard character representations: `'a' - 'A' = 32`.
- Emphasize range constraints to avoid corrupting symbols and numeric characters.
- Explain that character arithmetic in Java returns integers, necessitating an explicit cast back to `(char)`.
- Discuss that this operates in optimal linear time.

---

# 10. Find the Length of a String Without Using a Built-in Length Function

## Why It Works
- **Intuition**: Reading character positions one-by-one must eventually hit the end boundary of the string.
- **Why the Optimal Approach Works**: Java's `String.charAt(index)` checks array bounds internally and throws an `IndexOutOfBoundsException` when the index exceeds the string length. We can catch this error to identify the length.
- **Key Observations**: This is the only way to find length without calling `length()` or implicitly calling it via loops on `s.toCharArray()`.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `count = 0`.
  2. Start an infinite loop.
  3. Inside the loop, call `s.charAt(count)` and increment `count`.
  4. Catch `IndexOutOfBoundsException` to exit the loop.
  5. Return `count`.
- **Pattern/Data Structure**: Boundary exception detection.

## Java Solution
```java
public class StringLength {
    public static int getLength(String s) {
        if (s == null) return 0;
        int count = 0;
        
        try {
            while (true) {
                s.charAt(count);
                count++;
            }
        } catch (IndexOutOfBoundsException e) {
            // Reached the end of the string
        }
        
        return count;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we read every character of the string.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Point out that this is an intellectual exercise, as catching exceptions for control flow is an anti-pattern in production code.
- Clarify that converting to a character array (`s.toCharArray()`) and counting in a foreach loop implicitly calls `length()` under the hood to allocate the array.
- Highlight that this runs in linear time.

---

# 11. Check if One String is a Rotation of Another String

## Why It Works
- **Intuition**: A rotation shifts characters in a circular loop. If we concatenate `s1` with itself (`s1 + s1`), the resulting string contains all possible rotations of `s1`.
- **Why the Optimal Approach Works**: By verifying if `s2` is a substring of `s1 + s1`, we can check all possible rotation outcomes in a single substring matching step.
- **Key Observations**: The strings must have matching lengths to be valid rotations.

## Most Efficient Approach
- **Algorithm**:
  1. Check if `s1.length() == s2.length()`. If not, return `false`.
  2. Concatenate `s1` with itself: `String concatenated = s1 + s1`.
  3. Check if `concatenated.contains(s2)`.
  4. Return the result.
- **Pattern/Data Structure**: Concatenation substring search.

## Java Solution
```java
public class StringRotation {
    public static boolean isRotation(String s1, String s2) {
        if (s1 == null || s2 == null) {
            return false;
        }
        if (s1.length() != s2.length()) {
            return false;
        }
        
        String concatenated = s1 + s1;
        return concatenated.contains(s2);
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ where $N$ is the string length. Java's `contains()` uses a search algorithm that runs in $O(N)$ average time.
- **Space Complexity**: $O(N)$ to allocate the concatenated string of length $2N$.

## Interview Summary
- Present the concatenation pattern (`s1 + s1`) as it eliminates manual rotation simulation.
- Mention length validation as a necessary first step.
- Discuss how substring search algorithms (like KMP) can guarantee a worst-case $O(N)$ runtime.
- Highlight that this is cleaner and less error-prone than manual index offset calculations.

---

# 12. Find All Permutations of a String

## Why It Works
- **Intuition**: We want to generate all possible orderings of the string's characters. This can be done by recursively picking a character for the current position and permuting the rest.
- **Why the Optimal Approach Works**: Backtracking swaps elements dynamically in a single character array, avoiding the overhead of creating sub-arrays or sub-strings.
- **Key Observations**: Swapping back (backtracking) resets the state of the array, allowing other paths in the recursion tree to process correctly.

## Most Efficient Approach
- **Algorithm**:
  1. Convert the string to a character array.
  2. Implement a recursive helper `permute(chars, index, result)`:
     - If `index == chars.length - 1`, add the current string to `result`.
     - Otherwise, loop `i` from `index` to `chars.length - 1`:
       - Swap `chars[index]` and `chars[i]`.
       - Recurse on `index + 1`.
       - Swap `chars[index]` and `chars[i]` to backtrack.
- **Pattern/Data Structure**: Backtracking.

## Java Solution
```java
import java.util.ArrayList;
import java.util.List;

public class Permutations {
    public static List<String> findPermutations(String s) {
        List<String> result = new ArrayList<>();
        if (s == null || s.isEmpty()) {
            return result;
        }
        permute(s.toCharArray(), 0, result);
        return result;
    }

    private static void permute(char[] chars, int index, List<String> result) {
        if (index == chars.length - 1) {
            result.add(new String(chars));
            return;
        }
        
        for (int i = index; i < chars.length; i++) {
            swap(chars, index, i);
            permute(chars, index + 1, result);
            swap(chars, index, i); // Backtrack
        }
    }

    private static void swap(char[] chars, int i, int j) {
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N \cdot N!)$ where $N$ is the length of the string. There are $N!$ permutations, and creating a string from the array takes $O(N)$ time.
- **Space Complexity**: $O(N)$ stack depth for recursion.

## Interview Summary
- Classify this as a backtracking problem.
- Explain the swap-recurse-swap cycle to generate permutations in-place.
- Clarify that because there are $N!$ permutations, a factorial time complexity is unavoidable.
- Mention that sorting or keeping a set might be needed if the input contains duplicates and only unique permutations are requested.

---

# 13. Check Whether a String Has All Unique Characters

## Why It Works
- **Intuition**: We want to check if any character appears more than once.
- **Why the Optimal Approach Works**: By using a lookup array of size 256, we can record seen characters.
- **Key Observations**: Applying the Pigeonhole Principle allows us to return `false` immediately if the string length exceeds the alphabet size (256 for ASCII), avoiding any loop iterations.

## Most Efficient Approach
- **Algorithm**:
  1. Check if `s.length() > 256`. If so, return `false`.
  2. Initialize a boolean array `charSet` of size 256.
  3. Loop through the string. For each character, check if `charSet[val]` is true.
     - If true, return `false` (duplicate found).
     - Otherwise, set `charSet[val] = true`.
  4. Return `true` if the loop finishes.
- **Pattern/Data Structure**: Hashing (Boolean array lookup).

## Java Solution
```java
public class UniqueCharsCheck {
    public static boolean hasAllUnique(String s) {
        if (s == null) {
            return true;
        }
        
        // Pigeonhole Principle optimization
        if (s.length() > 256) {
            return false;
        }
        
        boolean[] charSet = new boolean[256];
        for (int i = 0; i < s.length(); i++) {
            int val = s.charAt(i);
            if (charSet[val]) {
                return false;
            }
            charSet[val] = true;
        }
        
        return true;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(\min(N, C))$ where $C$ is the size of the character set (256). This makes it $O(1)$ asymptotically.
- **Space Complexity**: $O(1)$ auxiliary space because the array size is fixed at 256.

## Interview Summary
- Bring up the Pigeonhole Principle (`s.length() > 256`) as it shows deep analytical thinking.
- Compare this with the brute-force approach ($O(N^2)$ time, $O(1)$ space) and the sorting approach ($O(N \log N)$ time, $O(1)$ space).
- Highlight the constant space profile of the boolean lookup array.
- Discuss how to support Unicode using a HashSet or a larger bit vector.

---

# 14. Find the Longest Word in a Sentence

## Why It Works
- **Intuition**: Words are separated by whitespace. By splitting the sentence into words, we can perform a linear comparison of their lengths to find the longest one.
- **Why the Optimal Approach Works**: Splitting the sentence allows us to isolate each word, and a single loop updates the longest word seen so far.
- **Key Observations**: Using the regex pattern `\\s+` handles multiple consecutive spaces cleanly.

## Most Efficient Approach
- **Algorithm**:
  1. Trim the sentence. If empty, return `""`.
  2. Split the sentence into an array of words using `split("\\s+")`.
  3. Initialize `longest = ""`.
  4. Iterate through each word. If `word.length() > longest.length()`, update `longest = word`.
  5. Return `longest`.
- **Pattern/Data Structure**: String splitting and linear scan.

## Java Solution
```java
public class LongestWord {
    public static String findLongest(String sentence) {
        if (sentence == null || sentence.trim().isEmpty()) {
            return "";
        }
        
        String[] words = sentence.split("\\s+");
        String longest = "";
        
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        
        return longest;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ where $N$ is the number of characters in the sentence.
- **Space Complexity**: $O(N)$ to store the array of split words.

## Interview Summary
- Explain the role of the regex `\\s+` in resolving multiple spaces or tabs.
- Handle empty or whitespace-only sentences defensively.
- Discuss how punctuation could be stripped if needed (e.g. `word.replaceAll("[^a-zA-Z]", "")`).
- Emphasize that the approach takes linear time.

---

# 15. Count the Number of Words in a String

## Why It Works
- **Intuition**: Words are non-whitespace character blocks. Splitting the string by whitespaces isolates these blocks, and the size of the resulting array is the word count.
- **Why the Optimal Approach Works**: Trimming the string removes leading/trailing spaces, and splitting by `\\s+` ensures that any layout of spaces is parsed correctly.
- **Key Observations**: An empty or whitespace-only string should be handled as 0 words.

## Most Efficient Approach
- **Algorithm**:
  1. If `s` is null or `s.trim().isEmpty()`, return 0.
  2. Split `s.trim()` using `split("\\s+")`.
  3. Return the length of the resulting array.
- **Pattern/Data Structure**: String splitting.

## Java Solution
```java
public class WordCount {
    public static int countWords(String s) {
        if (s == null || s.trim().isEmpty()) {
            return 0;
        }
        
        String[] words = s.trim().split("\\s+");
        return words.length;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ to parse the string characters.
- **Space Complexity**: $O(N)$ to allocate the array of words.

## Interview Summary
- Highlight the edge case where the input contains only spaces.
- Explain why simple character counting (e.g. counting spaces) fails when there are multiple consecutive spaces.
- Show how `s.trim().split("\\s+")` correctly resolves whitespace layouts.
- State that the approach runs in linear time.

---

# 16. Print Duplicate Characters in a String

## Why It Works
- **Intuition**: A character is a duplicate if its frequency in the string is greater than 1.
- **Why the Optimal Approach Works**: Using a frequency array allows us to count occurrences of all characters in a single pass. A second loop extracts characters with counts greater than 1.
- **Key Observations**: A fixed-size array works well for ASCII characters.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize an array `freq` of size 256 to 0.
  2. Loop through the string and increment counts in `freq`.
  3. Loop through `freq` from index 0 to 255.
  4. If `freq[i] > 1`, add `(char) i` to the results list.
  5. Return the list.
- **Pattern/Data Structure**: Hashing (Frequency array).

## Java Solution
```java
import java.util.ArrayList;
import java.util.List;

public class DuplicateChars {
    public static List<Character> getDuplicateChars(String s) {
        List<Character> duplicates = new ArrayList<>();
        if (s == null || s.isEmpty()) {
            return duplicates;
        }
        
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        
        for (int i = 0; i < 256; i++) {
            if (freq[i] > 1) {
                duplicates.add((char) i);
            }
        }
        
        return duplicates;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since the string scan is linear and the frequency array scan takes constant time ($O(256)$).
- **Space Complexity**: $O(1)$ auxiliary space for the fixed-size array.

## Interview Summary
- Explain why a frequency array is more efficient than nested loops ($O(N^2)$) or a HashMap ($O(N)$ but with object overhead).
- State the ASCII 256 assumption.
- Explain the cast `(char) i` used to convert indices back to characters.
- Highlight the linear runtime performance.

---

# 17. Check if a String is a Subsequence of Another String

## Why It Works
- **Intuition**: A string `sub` is a subsequence of `str` if we can find all characters of `sub` in `str` in the same relative order, possibly with gaps.
- **Why the Optimal Approach Works**: Using two pointers to scan both strings allows us to match characters in order. When a match is found, we advance the subsequence pointer.
- **Key Observations**: If the subsequence pointer reaches the end, all characters were matched in order.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize pointers `i = 0` (for `sub`) and `j = 0` (for `str`).
  2. While `i < sub.length() && j < str.length()`:
     - If `sub.charAt(i) == str.charAt(j)`, increment `i`.
     - Always increment `j`.
  3. Return `i == sub.length()`.
- **Pattern/Data Structure**: Two-pointer scan.

## Java Solution
```java
public class SubsequenceCheck {
    public static boolean isSubsequence(String sub, String str) {
        if (sub == null || str == null) {
            return false;
        }
        if (sub.isEmpty()) {
            return true;
        }
        
        int i = 0;
        int j = 0;
        
        while (i < sub.length() && j < str.length()) {
            if (sub.charAt(i) == str.charAt(j)) {
                i++;
            }
            j++;
        }
        
        return i == sub.length();
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(M)$ where $M$ is the length of `str`, since we scan it at most once.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Differentiate between a substring (must be contiguous) and a subsequence (can have gaps).
- Explain the role of the two pointers in matching order.
- Note the early-termination potential if `i` reaches `sub.length()` before the loop finishes.
- Emphasize that the space complexity is $O(1)$.

---

# 18. Reverse the Words in a Sentence

## Why It Works
- **Intuition**: Reversing the entire string changes the word order but also reverses the characters of each word. Reversing the characters of each word individually restores them to their original order.
- **Why the Optimal Approach Works**: The double-reversal algorithm reverses the sentence in-place, which is highly efficient.
- **Key Observations**: This approach avoids allocating separate strings for each word.

## Most Efficient Approach
- **Algorithm**:
  1. Convert the string to a character array.
  2. Reverse the entire character array.
  3. Loop through the array. When a word boundary (space) or the end of the array is hit, reverse that word.
  4. Convert the character array back to a string and return it.
- **Pattern/Data Structure**: Double-reversal algorithm.

## Java Solution
```java
public class ReverseSentenceWords {
    public static String reverseWords(String s) {
        if (s == null) {
            return null;
        }
        
        char[] chars = s.toCharArray();
        int n = chars.length;
        
        // Step 1: Reverse the entire character array
        reverse(chars, 0, n - 1);
        
        // Step 2: Reverse each word individually
        int start = 0;
        for (int end = 0; end < n; end++) {
            if (chars[end] == ' ') {
                reverse(chars, start, end - 1);
                start = end + 1;
            } else if (end == n - 1) {
                reverse(chars, start, end);
            }
        }
        
        return new String(chars);
    }

    private static void reverse(char[] chars, int start, int end) {
        while (start < end) {
            char temp = chars[start];
            chars[start] = chars[end];
            chars[end] = temp;
            start++;
            end--;
        }
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since each character is reversed twice.
- **Space Complexity**: $O(N)$ to allocate the character array.

## Interview Summary
- Present the double-reversal algorithm as the classic space-efficient approach.
- Explain how reversing the entire array shifts the words, and reversing individual words restores their characters.
- Contrast this with `split(" ")` and joining, which allocates multiple intermediate strings and is memory inefficient.
- Show how the algorithm identifies word boundaries using spaces and the end of the array.

---

# 19. Find the Frequency of the Most Occurring Character in a String

## Why It Works
- **Intuition**: We count the occurrences of all characters and keep track of the largest count.
- **Why the Optimal Approach Works**: By updating the maximum frequency dynamically during the count phase, we can find the answer in a single pass.
- **Key Observations**: A fixed-size array handles ASCII characters efficiently.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize an array `freq` of size 256 to 0, and `maxFreq = 0`.
  2. Loop through the string. For each character:
     - Increment its count in `freq`.
     - Update `maxFreq = Math.max(maxFreq, freq[ch])`.
  3. Return `maxFreq`.
- **Pattern/Data Structure**: Dynamic tracking with frequency mapping.

## Java Solution
```java
public class MaxOccurringChar {
    public static int findMaxFrequency(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        
        int[] freq = new int[256];
        int maxFreq = 0;
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            freq[ch]++;
            if (freq[ch] > maxFreq) {
                maxFreq = freq[ch];
            }
        }
        
        return maxFreq;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ as we scan the string once.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain that tracking the maximum value dynamically avoids a second loop over the frequency array.
- State the ASCII 256 assumption.
- Explain how a HashMap would be used to support Unicode.
- Highlight the optimal linear runtime.

---

# 20. Convert a String to an Integer and Vice Versa Without Built-in Functions

## Why It Works
- **Intuition**:
  - String to Int: Parse characters from left to right. Multiply the running total by 10 and add the current digit.
  - Int to String: Repeatedly extract the last digit using modulo 10, convert it to a character, and divide by 10. Reverse the digits at the end.
- **Why the Optimal Approach Works**: Using 64-bit integers (`long`) during parsing prevents overflow, and handling signs and boundary limits explicitly ensures correctness.
- **Key Observations**: `Integer.MIN_VALUE` must be handled carefully when converting to string since its absolute value exceeds `Integer.MAX_VALUE`.

## Most Efficient Approach
- **Algorithm**:
  - `stringToInt`:
    1. Parse sign characters (`-` or `+`).
    2. Loop through characters. Verify they are digits, and accumulate: `result = result * 10 + (ch - '0')`.
    3. Check for boundary overflow/underflow.
  - `intToString`:
    1. If `0`, return `"0"`.
    2. Track negative state. Use `long n = Math.abs((long) num)` to avoid overflow for `Integer.MIN_VALUE`.
    3. Loop: extract digit `n % 10`, append `(char)(digit + '0')`, set `n /= 10`.
    4. Append sign if negative. Reverse and return.
- **Pattern/Data Structure**: Bitwise mapping and math.

## Java Solution
```java
public class StringIntConversion {
    public static int stringToInt(String s) {
        if (s == null || s.isEmpty()) {
            throw new NumberFormatException("Null or empty string");
        }
        
        int i = 0;
        int sign = 1;
        
        if (s.charAt(0) == '-') {
            sign = -1;
            i++;
        } else if (s.charAt(0) == '+') {
            i++;
        }
        
        long result = 0;
        while (i < s.length()) {
            char ch = s.charAt(i);
            if (ch < '0' || ch > '9') {
                throw new NumberFormatException("Invalid character: " + ch);
            }
            
            result = result * 10 + (ch - '0');
            
            // Check overflow limits
            if (sign * result > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (sign * result < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
            i++;
        }
        
        return (int) (sign * result);
    }

    public static String intToString(int num) {
        if (num == 0) {
            return "0";
        }
        
        boolean isNegative = num < 0;
        StringBuilder sb = new StringBuilder();
        
        // Cast to long to handle Integer.MIN_VALUE without absolute overflow
        long n = Math.abs((long) num);
        while (n > 0) {
            int digit = (int) (n % 10);
            sb.append((char) (digit + '0'));
            n /= 10;
        }
        
        if (isNegative) {
            sb.append('-');
        }
        
        return sb.reverse().toString();
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(D)$ where $D$ is the number of digits in the integer (bounded by 10 for 32-bit integers, effectively $O(1)$).
- **Space Complexity**: $O(D)$ to store characters in the builder.

## Interview Summary
- Explain that using `long` prevents intermediate overflow issues.
- Discuss how to convert characters to digits using `ch - '0'`.
- Explain why converting `Integer.MIN_VALUE` using absolute values can overflow, and how casting to `long` avoids this.
- Highlight the sign parsing and boundary checking details.

---

# Topic 3: Searching

# 1. Implement Linear Search in an Array

## Why It Works
- **Intuition**: In an unsorted collection, there is no structural relationship between elements, so the target can be anywhere. The only way to find it is to inspect elements one by one.
- **Why the Optimal Approach Works**: Sequential scanning guarantees that if the target exists, it will be found.
- **Key Observations**: This is the only general search algorithm that works on completely unsorted data.

## Most Efficient Approach
- **Algorithm**:
  - Loop from index `0` to `N-1`.
  - At each index `i`, compare `nums[i]` with the target.
  - If equal, return `i`.
  - If the loop ends without a match, return `-1`.
- **Pattern/Data Structure**: Sequential scan.

## Java Solution
```java
public class LinearSearch {
    public static int search(int[] nums, int target) {
        if (nums == null) {
            return -1;
        }
        
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                return i;
            }
        }
        return -1;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since in the worst case we inspect all $N$ elements.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Present this as the baseline search algorithm for unsorted collections.
- Explain that the time complexity is linear ($O(N)$) and space complexity is constant ($O(1)$).
- Clarify that it does not require sorted data.
- Mention that this is optimal for unsorted data since any algorithm must examine every element at least once in the worst case.

---

# 2. Implement Binary Search in a Sorted Array

## Why It Works
- **Intuition**: In a sorted collection, comparing the target with the middle element tells us if the target lies in the left half or the right half.
- **Why the Optimal Approach Works**: By discarding half of the search space in each step, the search space decreases exponentially ($N \to N/2 \to N/4 \dots$), achieving logarithmic runtime.
- **Key Observations**: Using `low + (high - low) / 2` instead of `(low + high) / 2` prevents integer overflow if the sum of `low` and `high` exceeds `Integer.MAX_VALUE`.

## Most Efficient Approach
- **Algorithm**:
  1. Set `low = 0` and `high = nums.length - 1`.
  2. While `low <= high`:
     - Calculate `mid = low + (high - low) / 2`.
     - If `nums[mid] == target`, return `mid`.
     - If `nums[mid] < target`, update `low = mid + 1`.
     - Else, update `high = mid - 1`.
  3. Return `-1` if not found.
- **Pattern/Data Structure**: Divide and conquer (Binary Search).

## Java Solution
```java
public class BinarySearch {
    public static int search(int[] nums, int target) {
        if (nums == null) {
            return -1;
        }
        
        int low = 0;
        int high = nums.length - 1;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        
        return -1;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(\log N)$ because the search space is halved in each step.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Highlight the requirement that the input array must be sorted.
- Point out the `low + (high - low) / 2` overflow prevention technique.
- Discuss how binary search runs in $O(\log N)$ time, which is vastly superior to $O(N)$ linear search for large datasets.
- Show how the algorithm handles missing values when `low` becomes greater than `high`.

---

# 3. Find the Index of the First Occurrence of an Element

## Why It Works
- **Intuition**: In a sorted array containing duplicates, multiple elements match the target. We modify binary search so that when we find a match, we don't stop; instead, we record it and continue searching the left half for a potential earlier occurrence.
- **Why the Optimal Approach Works**: It uses binary search to locate matches and narrow the search space to the left, maintaining the logarithmic time complexity.
- **Key Observations**: A variable `res` stores the most recent matched index found.

## Most Efficient Approach
- **Algorithm**:
  - Set `low = 0`, `high = nums.length - 1`, and `res = -1`.
  - While `low <= high`:
    - Calculate `mid = low + (high - low) / 2`.
    - If `nums[mid] == target`, update `res = mid` and search the left side: `high = mid - 1`.
    - If `nums[mid] < target`, set `low = mid + 1`.
    - Else, set `high = mid - 1`.
  - Return `res`.
- **Pattern/Data Structure**: Modified Binary Search.

## Java Solution
```java
public class FirstOccurrence {
    public static int findFirst(int[] nums, int target) {
        if (nums == null) {
            return -1;
        }
        
        int low = 0;
        int high = nums.length - 1;
        int res = -1;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            if (nums[mid] == target) {
                res = mid;
                high = mid - 1; // Continue searching left
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        
        return res;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(\log N)$ as we halve the search space at each step.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain that we do not terminate immediately on finding the target; instead, we search left.
- Contrast this with the naive approach of binary searching and then scanning left linearly (which is $O(N)$ if all elements are duplicates).
- Emphasize that the $O(\log N)$ worst-case time complexity is preserved.
- Highlight the use of the `res` variable to cache the best match.

---

# 4. Find the Index of the Last Occurrence of an Element

## Why It Works
- **Intuition**: Similar to finding the first occurrence, when we find a match, we search the right half to see if there is a later matching index.
- **Why the Optimal Approach Works**: It uses binary search to target the rightward direction after matches, keeping the search logarithmic.
- **Key Observations**: Storing matches in `res` ensures that we do not lose track of the valid index as we move boundaries.

## Most Efficient Approach
- **Algorithm**:
  - Set `low = 0`, `high = nums.length - 1`, and `res = -1`.
  - While `low <= high`:
    - Calculate `mid = low + (high - low) / 2`.
    - If `nums[mid] == target`, update `res = mid` and search the right side: `low = mid + 1`.
    - If `nums[mid] < target`, set `low = mid + 1`.
    - Else, set `high = mid - 1`.
  - Return `res`.
- **Pattern/Data Structure**: Modified Binary Search.

## Java Solution
```java
public class LastOccurrence {
    public static int findLast(int[] nums, int target) {
        if (nums == null) {
            return -1;
        }
        
        int low = 0;
        int high = nums.length - 1;
        int res = -1;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            if (nums[mid] == target) {
                res = mid;
                low = mid + 1; // Continue searching right
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        
        return res;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(\log N)$ as we divide the search space by half at each step.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain that we do not terminate on matching the target; instead, we search right.
- Note how this avoids the $O(N)$ scanning trap for arrays filled with duplicates.
- Ensure the interviewer knows that `res` holds the correct index if no further matches are found.
- State the time complexity is $O(\log N)$ and space complexity is $O(1)$.

---

# 5. Check if a Given Element Exists in an Array

## Why It Works
- **Intuition**: To check existence in an unsorted array, we inspect every element.
- **Why the Optimal Approach Works**: A linear scan verifies matches. (If sorted, binary search would be used).
- **Key Observations**: We return `true` at the first match to optimize performance.

## Most Efficient Approach
- **Algorithm**:
  - Loop through each element in the array.
  - If element matches target, return `true`.
  - If loop ends, return `false`.
- **Pattern/Data Structure**: Sequential scan.

## Java Solution
```java
public class ElementExists {
    public static boolean exists(int[] nums, int target) {
        if (nums == null) {
            return false;
        }
        
        for (int num : nums) {
            if (num == target) {
                return true;
            }
        }
        return false;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ worst case.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Clarify whether the array is sorted. If unsorted, explain why $O(N)$ linear search is optimal.
- Mention early exit: returning `true` as soon as the target is found.
- Note that this requires $O(1)$ extra space.
- Handle null inputs defensively.

---

# 6. Find the Position of an Element in a Rotated Sorted Array

## Why It Works
- **Intuition**: If you divide a rotated sorted array in half, at least one half will always be normally sorted. We can find which half is sorted and check if the target lies within its boundaries.
- **Why the Optimal Approach Works**: By identifying which half is sorted and determining if the target is in it, we can discard the other half, preserving binary search's logarithmic runtime.
- **Key Observations**:
  - If `nums[low] <= nums[mid]`, the left half is sorted.
  - Otherwise, the right half is sorted.

## Most Efficient Approach
- **Algorithm**:
  - Set `low = 0` and `high = nums.length - 1`.
  - While `low <= high`:
    - Find `mid`. If `nums[mid] == target`, return `mid`.
    - If `nums[low] <= nums[mid]` (left is sorted):
      - If `target >= nums[low] && target < nums[mid]`, search left: `high = mid - 1`.
      - Else, search right: `low = mid + 1`.
    - Else (right is sorted):
      - If `target > nums[mid] && target <= nums[high]`, search right: `low = mid + 1`.
      - Else, search left: `high = mid - 1`.
  - Return `-1`.
- **Pattern/Data Structure**: Binary Search variation.

## Java Solution
```java
public class RotatedSortedArraySearch {
    public static int search(int[] nums, int target) {
        if (nums == null) {
            return -1;
        }
        
        int low = 0;
        int high = nums.length - 1;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            if (nums[mid] == target) {
                return mid;
            }
            
            // Check if left half is sorted
            if (nums[low] <= nums[mid]) {
                if (target >= nums[low] && target < nums[mid]) {
                    high = mid - 1; // Target lies in the left sorted half
                } else {
                    low = mid + 1;  // Target lies in the right half
                }
            } 
            // Otherwise, right half must be sorted
            else {
                if (target > nums[mid] && target <= nums[high]) {
                    low = mid + 1;  // Target lies in the right sorted half
                } else {
                    high = mid - 1; // Target lies in the left half
                }
            }
        }
        
        return -1;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(\log N)$ because the search space is halved in each step.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain that a key property of rotated sorted arrays is that at least one half is always sorted.
- Detail how we decide which half is sorted using `nums[low] <= nums[mid]`.
- Note how this enables $O(\log N)$ search time instead of a linear search.
- Show how the algorithm handles index bounds and target comparisons.

---

# 7. Count the Number of Occurrences of an Element in a Sorted Array

## Why It Works
- **Intuition**: In a sorted array, all occurrences of a target element are contiguous. The total count is the difference between the indices of its last and first occurrences plus 1.
- **Why the Optimal Approach Works**: By using two binary search functions, we can find both boundaries in $O(\log N)$ time, avoiding linear scans.
- **Key Observations**: If the first occurrence is `-1`, the element does not exist, so we can return `0` immediately.

## Most Efficient Approach
- **Algorithm**:
  1. Find the first occurrence index `first` using binary search.
  2. If `first == -1`, return `0`.
  3. Find the last occurrence index `last` using binary search.
  4. Return `last - first + 1`.
- **Pattern/Data Structure**: Dual Binary Search.

## Java Solution
```java
public class OccurrencesCount {
    public static int count(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int first = findFirst(nums, target);
        if (first == -1) {
            return 0;
        }
        
        int last = findLast(nums, target);
        return last - first + 1;
    }

    private static int findFirst(int[] nums, int target) {
        int low = 0, high = nums.length - 1, res = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                res = mid;
                high = mid - 1;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return res;
    }

    private static int findLast(int[] nums, int target) {
        int low = 0, high = nums.length - 1, res = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                res = mid;
                low = mid + 1;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return res;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(\log N)$ because we run two binary searches.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain why a naive binary search followed by a linear scan to count occurrences can degrade to $O(N)$ time in the worst case (e.g., when the array contains only the target element).
- Show how the dual binary search approach guarantees $O(\log N)$ time.
- Emphasize the early-exit check: if the first occurrence is not found, return 0 immediately.
- State that the space complexity remains $O(1)$.

---

# 8. Find the Smallest Missing Positive Number

## Why It Works
- **Intuition**: For an array of size $N$, the smallest missing positive integer must fall in the range `[1, N+1]`. We can place each positive number $X$ at index $X-1$ in the array to sort the numbers in-place.
- **Why the Optimal Approach Works**: By using cycle sort logic to place each element at its correct index in a single pass, we can identify the missing number by finding the first index `i` where `nums[i] != i + 1`.
- **Key Observations**: Ignore values $\le 0$ or $> N$, and ignore duplicates to prevent infinite loops.

## Most Efficient Approach
- **Algorithm**:
  1. Loop through the array from `i = 0` to `N-1`.
  2. While `nums[i]` is in the range `[1, N]` and `nums[nums[i] - 1] != nums[i]`:
     - Swap `nums[i]` with the element at index `nums[i] - 1`.
  3. Traverse the array again. The first index `i` where `nums[i] != i + 1` is the missing number `i + 1`.
  4. If all elements are in place, return `N + 1`.
- **Pattern/Data Structure**: Cycle Sort (In-place index mapping).

## Java Solution
```java
public class SmallestMissingPositive {
    public static int findMissing(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 1;
        }
        
        int n = nums.length;
        
        // Place each number at its correct index position if possible
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                swap(nums, i, nums[i] - 1);
            }
        }
        
        // Find the first index that does not contain the correct number
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        
        return n + 1;
    }
    
    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ because each swap places an element at its correct index, meaning no element is swapped more than twice on average.
- **Space Complexity**: $O(1)$ auxiliary space as we modify the input array in-place.

## Interview Summary
- Explain that the smallest missing positive must be in the range `[1, N+1]`.
- Detail the cycle sort technique of placing `nums[i]` at index `nums[i] - 1`.
- Clarify the conditions to avoid infinite loops: skip values that are negative, larger than $N$, or duplicates.
- Show that this approach achieves $O(1)$ auxiliary space complexity, unlike solutions using a HashSet ($O(N)$ space).

---

# 9. Search in a 2D Matrix (Row-wise and Column-wise Sorted)

## Why It Works
- **Intuition**: If we start from the top-right corner of the matrix, the elements to the left are smaller, and the elements below are larger. This allows us to navigate the matrix like a binary search tree.
- **Why the Optimal Approach Works**: By starting at the top-right corner `(0, C-1)`, we can eliminate a row or a column at each step, ensuring we find the target efficiently.
- **Key Observations**: 
  - If current element $>$ target, move left (`c--`).
  - If current element $<$ target, move down (`r++`).

## Most Efficient Approach
- **Algorithm**:
  1. Start at `r = 0` and `c = matrix[0].length - 1`.
  2. While `r < matrix.length` and `c >= 0`:
     - If `matrix[r][c] == target`, return `true`.
     - If `matrix[r][c] > target`, decrement `c` (move left).
     - Else, increment `r` (move down).
  3. Return `false` if the boundary is exceeded.
- **Pattern/Data Structure**: Step-wise elimination search.

## Java Solution
```java
public class Search2DMatrix {
    public static boolean search(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        
        int r = 0;
        int c = matrix[0].length - 1; // Start at top-right corner
        
        while (r < matrix.length && c >= 0) {
            if (matrix[r][c] == target) {
                return true;
            } else if (matrix[r][c] > target) {
                c--; // Move left
            } else {
                r++; // Move down
            }
        }
        
        return false;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(R + C)$ where $R$ is the number of rows and $C$ is the number of columns.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Present this as the "Staircase Search" or top-right/bottom-left search pattern.
- Explain how starting at the top-right corner allows us to make decisions that eliminate either a row or a column at each step.
- Point out that starting at the top-left corner doesn't work because both directions (right and down) increase the values, making decisions ambiguous.
- Highlight the $O(R + C)$ time complexity.

---

# 10. Find the Peak Element in an Array

## Why It Works
- **Intuition**: A peak element is greater than its neighbors. In any array, if a middle element is smaller than the element to its right, a peak must exist on the right side. If it is larger, a peak must exist on the left side (inclusive of mid).
- **Why the Optimal Approach Works**: By comparing `nums[mid]` and `nums[mid + 1]`, we can determine the direction of the peak, allowing us to perform binary search even on unsorted arrays.
- **Key Observations**: This is a classic example of using binary search on an unsorted array by leveraging local gradients.

## Most Efficient Approach
- **Algorithm**:
  - Set `low = 0` and `high = nums.length - 1`.
  - While `low < high`:
    - Calculate `mid = low + (high - low) / 2`.
    - If `nums[mid] < nums[mid + 1]`, the peak lies on the right: `low = mid + 1`.
    - Else, the peak lies on the left: `high = mid`.
  - Return `low`.
- **Pattern/Data Structure**: Binary Search on gradients.

## Java Solution
```java
public class PeakElement {
    public static int findPeak(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        
        int low = 0;
        int high = nums.length - 1;
        
        while (low < high) {
            int mid = low + (high - low) / 2;
            
            if (nums[mid] < nums[mid + 1]) {
                low = mid + 1; // Peak must be in the right half
            } else {
                high = mid;    // Peak must be in the left half (inclusive of mid)
            }
        }
        
        return low;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(\log N)$ because the search space is halved in each step.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain that binary search does not always require a fully sorted array; it only requires a way to discard half of the search space.
- Show how comparing `nums[mid]` with `nums[mid+1]` provides a direction to find a peak.
- Note how the loop terminates when `low == high`, pointing to a peak element index.
- Emphasize the optimal $O(\log N)$ runtime.

---

# 11. Find the Floor and Ceiling of a Number in a Sorted Array

## Why It Works
- **Intuition**:
  - The floor of $X$ is the largest element in the array $\le X$.
  - The ceiling of $X$ is the smallest element in the array $\ge X$.
- **Why the Optimal Approach Works**: We can search for the target using binary search. If we find it, both floor and ceiling are the target itself. Otherwise, the search bounds help us identify the closest elements.
- **Key Observations**: As we narrow the boundaries, we update the floor whenever we find an element smaller than the target, and update the ceiling whenever we find an element larger.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `floor = -1` and `ceiling = -1`.
  2. While `low <= high`:
     - If `nums[mid] == target`, return `[target, target]`.
     - If `nums[mid] < target`, update `floor = nums[mid]` and search the right half: `low = mid + 1`.
     - Else, update `ceiling = nums[mid]` and search the left half: `high = mid - 1`.
  3. Return `[floor, ceiling]`.
- **Pattern/Data Structure**: Binary Search boundary tracking.

## Java Solution
```java
public class FloorCeiling {
     * Returns an array: [floor, ceiling]. Returns -1 if not found.
    public static int[] findFloorCeiling(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return new int[]{-1, -1};
        }
        
        int low = 0;
        int high = nums.length - 1;
        int floor = -1;
        int ceiling = -1;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            if (nums[mid] == target) {
                return new int[]{nums[mid], nums[mid]};
            } else if (nums[mid] < target) {
                floor = nums[mid];
                low = mid + 1; // Look for a larger value that is still <= target
            } else {
                ceiling = nums[mid];
                high = mid - 1; // Look for a smaller value that is still >= target
            }
        }
        
        return new int[]{floor, ceiling};
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(\log N)$ as we perform a binary search.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Define floor and ceiling clearly.
- Show how the tracking variables (`floor` and `ceiling`) are updated during the binary search.
- Mention that if the target is found, it is returned as both floor and ceiling.
- Explain that the time complexity is $O(\log N)$ and the space complexity is $O(1)$.

---

# 12. Find the Closest Element to a Given Number in a Sorted Array

## Why It Works
- **Intuition**: The closest element to a target $T$ must be either the floor (largest element $\le T$) or the ceiling (smallest element $\ge T$) of $T$ in the array.
- **Why the Optimal Approach Works**: By using binary search, we can find the floor and ceiling in logarithmic time, and then compare their differences to the target.
- **Key Observations**: When binary search ends without finding the target, `high` points to the floor and `low` points to the ceiling.

## Most Efficient Approach
- **Algorithm**:
  1. Handle edge cases where target is smaller than the first element or larger than the last.
  2. Perform binary search.
  3. If target is found, return it.
  4. If search ends, compare `Math.abs(nums[low] - target)` with `Math.abs(nums[high] - target)`.
  5. Return the element with the smaller absolute difference.
- **Pattern/Data Structure**: Binary Search floor/ceiling comparison.

## Java Solution
```java
public class ClosestElement {
    public static int findClosest(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        
        int n = nums.length;
        if (target <= nums[0]) return nums[0];
        if (target >= nums[n - 1]) return nums[n - 1];
        
        int low = 0;
        int high = n - 1;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            if (nums[mid] == target) {
                return nums[mid];
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        
        // low points to ceiling, high points to floor
        if (Math.abs(nums[low] - target) < Math.abs(nums[high] - target)) {
            return nums[low];
        }
        
        return nums[high];
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(\log N)$ because we use binary search.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Highlight the edge case optimizations: check boundaries first (`target <= nums[0]` or `target >= nums[n-1]`).
- Explain that after binary search finishes, `low` and `high` point to the two closest candidate elements.
- Discuss how comparing the absolute differences yields the closest value.
- Emphasize that the approach takes $O(\log N)$ time and $O(1)$ space.

---

# 13. Search in a Nearly Sorted Array (Element ±1 from its Sorted Position)

## Why It Works
- **Intuition**: In a nearly sorted array, an element that would be at index `i` in a fully sorted array can be at index `i-1`, `i`, or `i+1`.
- **Why the Optimal Approach Works**: By comparing the target with elements at `mid`, `mid-1`, and `mid+1`, we can safely identify the target. If it is not found, we can adjust the binary search boundaries by stepping by 2.
- **Key Observations**: Adjust boundaries to `mid - 2` or `mid + 2` to avoid duplicate evaluations of indices.

## Most Efficient Approach
- **Algorithm**:
  - Set `low = 0` and `high = nums.length - 1`.
  - While `low <= high`:
    - Calculate `mid`.
    - If `nums[mid] == target`, return `mid`.
    - If `mid - 1 >= low` and `nums[mid - 1] == target`, return `mid - 1`.
    - If `mid + 1 <= high` and `nums[mid + 1] == target`, return `mid + 1`.
    - If `nums[mid] > target`, search left: `high = mid - 2`.
    - If `nums[mid] < target`, search right: `low = mid + 2`.
  - Return `-1`.
- **Pattern/Data Structure**: Modified Binary Search.

## Java Solution
```java
public class NearlySortedArraySearch {
    public static int search(int[] nums, int target) {
        if (nums == null) {
            return -1;
        }
        
        int low = 0;
        int high = nums.length - 1;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            if (nums[mid] == target) {
                return mid;
            }
            if (mid - 1 >= low && nums[mid - 1] == target) {
                return mid - 1;
            }
            if (mid + 1 <= high && nums[mid + 1] == target) {
                return mid + 1;
            }
            
            // Adjust search boundaries by stepping by 2
            if (nums[mid] > target) {
                high = mid - 2;
            } else {
                low = mid + 2;
            }
        }
        
        return -1;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(\log N)$ because the search space is halved in each step.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Define a "nearly sorted" array (elements are offset by at most 1 position).
- Explain how we check three indices (`mid-1`, `mid`, `mid+1`) at each step.
- Detail why the search bounds are updated by 2 (`mid - 2` or `mid + 2`) to prevent duplicate inspections.
- Emphasize the optimal $O(\log N)$ runtime.

---

# 14. Find the Number of Times a Sorted Array is Rotated

## Why It Works
- **Intuition**: The number of times a sorted array has been rotated is equal to the index of its minimum element.
- **Why the Optimal Approach Works**: By using binary search to find the minimum element in the rotated sorted array, we can determine the rotation count in logarithmic time.
- **Key Observations**: The minimum element is the only element that is smaller than its neighbors. If the segment is already sorted (`nums[low] <= nums[high]`), the rotation count is `low`.

## Most Efficient Approach
- **Algorithm**:
  - Set `low = 0` and `high = nums.length - 1`.
  - While `low <= high`:
    - If `nums[low] <= nums[high]`, return `low`.
    - Calculate `mid`.
    - Find `next = (mid + 1) % N` and `prev = (mid - 1 + N) % N`.
    - If `nums[mid] <= nums[next]` and `nums[mid] <= nums[prev]`, return `mid`.
    - If `nums[mid] >= nums[low]`, search right: `low = mid + 1`.
    - Else, search left: `high = mid - 1`.
  - Return `0`.
- **Pattern/Data Structure**: Binary Search variation.

## Java Solution
```java
public class RotationCount {
    public static int findCount(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int n = nums.length;
        int low = 0;
        int high = n - 1;
        
        while (low <= high) {
            // Case 1: Subarray is already sorted
            if (nums[low] <= nums[high]) {
                return low;
            }
            
            int mid = low + (high - low) / 2;
            int next = (mid + 1) % n;
            int prev = (mid - 1 + n) % n;
            
            // Case 2: Check if mid is the minimum element
            if (nums[mid] <= nums[next] && nums[mid] <= nums[prev]) {
                return mid;
            }
            
            // Case 3: Decide which half is unsorted to continue search
            if (nums[mid] >= nums[low]) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        
        return 0;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(\log N)$ because the search space is halved in each step.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain the key connection: the rotation count equals the index of the minimum element.
- Discuss how the modulo operator prevents array index out-of-bounds exceptions when finding `next` and `prev` elements.
- Explain the check `nums[low] <= nums[high]` to detect if a segment is already sorted.
- State the time complexity is $O(\log N)$ and the space complexity is $O(1)$.

---

# 15. Find the First Bad Version / First True in a Boolean-Monotonic Array

## Why It Works
- **Intuition**: In a boolean-monotonic array (`[false, false, ..., true, true]`), we want to find the boundary index where the value changes from `false` to `true`.
- **Why the Optimal Approach Works**: By using binary search, we check the middle element. If it is `true`, a boundary must exist at or to the left of `mid`. If it is `false`, the boundary must lie to the right of `mid`.
- **Key Observations**: Setting `high = mid` (not `mid - 1`) ensures we do not lose track of a potential boundary element.

## Most Efficient Approach
- **Algorithm**:
  - Set `low = 1` and `high = n`.
  - While `low < high`:
    - Calculate `mid = low + (high - low) / 2`.
    - If `isBadVersion(mid)` is true, search left: `high = mid`.
    - Else, search right: `low = mid + 1`.
  - Return `low`.
- **Pattern/Data Structure**: Binary Search on boolean state boundaries.

## Java Solution
```java
public class FirstBadVersion {
    // Mock API provided by system
    private static boolean isBadVersion(int version) {
        // Implementation details hidden in production
        return version >= 4;
    }

    public static int findFirstBad(int n) {
        int low = 1;
        int high = n;
        
        while (low < high) {
            int mid = low + (high - low) / 2;
            
            if (isBadVersion(mid)) {
                high = mid;    // mid could be the first bad version, search left inclusive
            } else {
                low = mid + 1; // mid is good, search right exclusive
            }
        }
        
        return low; // low and high meet at the first bad version
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(\log N)$ as we halve the search space at each step.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain that the search space is monotonic (`[G, G, G, B, B, B]`), allowing us to use binary search.
- Emphasize the loop condition `low < high` and boundaries updates (`high = mid` vs `low = mid + 1`) to prevent infinite loops.
- Discuss how this reduces API calls from $O(N)$ to $O(\log N)$.
- State that the space complexity remains $O(1)$.

---

# Topic 4: Sorting

# 1. Implement Bubble Sort

## Why It Works
- **Intuition**: Bubble Sort works by repeatedly swapping adjacent elements that are out of order, causing the largest unsorted element to "bubble up" to its correct position at the end of the array in each pass.
- **Why the Optimal Approach Works**: An optimized implementation tracks if any swaps occurred in a pass. If no swaps occur, the array is already sorted, and we can terminate early.
- **Key Observations**: In each pass, the unsorted segment decreases by one element, as the tail elements stabilize.

## Most Efficient Approach
- **Algorithm**:
  - Loop `i` from `0` to `N-2`.
  - Maintain a flag `swapped = false`.
  - Loop `j` from `0` to `N-i-2`.
  - If `nums[j] > nums[j+1]`, swap them and set `swapped = true`.
  - If `!swapped`, break early.
- **Pattern/Data Structure**: In-place adjacent swaps.

## Java Solution
```java
public class BubbleSort {
    public static void sort(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        
        int n = nums.length;
        boolean swapped;
        
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (nums[j] > nums[j + 1]) {
                    // Swap adjacent elements
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                    swapped = true;
                }
            }
            // If no swaps occurred, the array is already sorted
            if (!swapped) {
                break;
            }
        }
    }
}
```

## Complexity Analysis
- **Time Complexity**:
  - Worst Case: $O(N^2)$ when the array is sorted in reverse order.
  - Best Case: $O(N)$ when the array is already sorted (thanks to the `swapped` flag optimization).
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain that Bubble Sort is stable and in-place.
- Detail the early-exit optimization using the `swapped` flag to improve best-case runtime.
- Note how the inner loop limit `n - i - 1` avoids re-checking already sorted elements at the tail.
- Acknowledge that while simple to implement, it is inefficient for large datasets compared to Merge Sort or Quick Sort.

---

# 2. Implement Selection Sort

## Why It Works
- **Intuition**: Selection Sort builds the sorted array by repeatedly finding the minimum element from the unsorted segment and swapping it with the first element of the unsorted segment.
- **Why the Optimal Approach Works**: By scanning the unsorted portion, we identify the exact minimum value and make at most one swap per pass.
- **Key Observations**: Unlike Bubble Sort, Selection Sort performs at most $O(N)$ swaps, which can be useful when swap operations are expensive.

## Most Efficient Approach
- **Algorithm**:
  - Loop `i` from `0` to `N-2`.
  - Set `minIdx = i`.
  - Loop `j` from `i+1` to `N-1`. If `nums[j] < nums[minIdx]`, update `minIdx = j`.
  - Swap `nums[i]` and `nums[minIdx]`.
- **Pattern/Data Structure**: Index minimum selection.

## Java Solution
```java
public class SelectionSort {
    public static void sort(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        
        int n = nums.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            // Find the minimum element in the remaining unsorted array
            for (int j = i + 1; j < n; j++) {
                if (nums[j] < nums[minIdx]) {
                    minIdx = j;
                }
            }
            // Swap the found minimum element with the first element of unsorted portion
            int temp = nums[minIdx];
            nums[minIdx] = nums[i];
            nums[i] = temp;
        }
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N^2)$ in all cases (best, worst, and average) because the nested loops always run completely.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain that Selection Sort is an in-place algorithm.
- Note that it is **unstable** (swapping elements can change the relative order of equal elements).
- Highlight that it performs a minimum number of swaps ($O(N)$ swaps in the worst case).
- Clarify that it is inefficient for general use on large datasets due to its quadratic time profile.

---

# 3. Implement Insertion Sort

## Why It Works
- **Intuition**: Insertion Sort works like sorting playing cards. We insert each element from the unsorted portion into its correct relative position within the already sorted prefix.
- **Why the Optimal Approach Works**: By shifting elements to the right to clear a path for the key element, we maintain a sorted prefix in-place.
- **Key Observations**: Highly efficient for small datasets or arrays that are already partially sorted.

## Most Efficient Approach
- **Algorithm**:
  - Loop `i` from `1` to `N-1`.
  - Set `key = nums[i]`, and `j = i - 1`.
  - While `j >= 0` and `nums[j] > key`, shift elements: `nums[j + 1] = nums[j]`, decrement `j`.
  - Insert `nums[j + 1] = key`.
- **Pattern/Data Structure**: In-place insertion shifting.

## Java Solution
```java
public class InsertionSort {
    public static void sort(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        
        int n = nums.length;
        for (int i = 1; i < n; i++) {
            int key = nums[i];
            int j = i - 1;
            
            // Shift elements of nums[0..i-1] that are greater than key
            while (j >= 0 && nums[j] > key) {
                nums[j + 1] = nums[j];
                j--;
            }
            nums[j + 1] = key;
        }
    }
}
```

## Complexity Analysis
- **Time Complexity**:
  - Worst/Average Case: $O(N^2)$ when the array is sorted in reverse order.
  - Best Case: $O(N)$ when the array is already sorted (as the inner loop exits immediately).
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Emphasize that Insertion Sort is stable and in-place.
- Highlight its utility in online sorting algorithms (sorting a stream of data as it arrives).
- Point out its best-case $O(N)$ performance on nearly sorted inputs.
- Explain the key difference between shifting elements and swapping: shifting performs fewer write operations.

---

# 4. Implement Merge Sort

## Why It Works
- **Intuition**: Divide and conquer. Recursively split the array in half until we reach single elements, then merge the sorted halves back together.
- **Why the Optimal Approach Works**: The merge step combines two sorted arrays into a single sorted array by comparing elements pointer-by-pointer in linear time, guaranteeing a predictable $O(N \log N)$ runtime.
- **Key Observations**: Requires auxiliary arrays during the merge step, making it less memory efficient than Quick Sort.

## Most Efficient Approach
- **Algorithm**:
  - `mergeSort(nums, l, r)`:
    - If `l < r`, find `m = l + (r - l) / 2`.
    - Recursively call `mergeSort(nums, l, m)` and `mergeSort(nums, m+1, r)`.
    - Call `merge(nums, l, m, r)` to combine the sorted halves.
- **Pattern/Data Structure**: Divide and conquer recursion.

## Java Solution
```java
public class MergeSort {
    public static void sort(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        mergeSort(nums, 0, nums.length - 1);
    }

    private static void mergeSort(int[] nums, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            
            // Sort first and second halves
            mergeSort(nums, l, m);
            mergeSort(nums, m + 1, r);
            
            // Merge the sorted halves
            merge(nums, l, m, r);
        }
    }

    private static void merge(int[] nums, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;
        
        int[] L = new int[n1];
        int[] R = new int[n2];
        
        System.arraycopy(nums, l, L, 0, n1);
        System.arraycopy(nums, m + 1, R, 0, n2);
        
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                nums[k++] = L[i++];
            } else {
                nums[k++] = R[j++];
            }
        }
        
        while (i < n1) {
            nums[k++] = L[i++];
        }
        while (j < n2) {
            nums[k++] = R[j++];
        }
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N \log N)$ in all cases (best, worst, average) because dividing the array takes $O(\log N)$ steps, and merging elements at each level takes $O(N)$ time.
- **Space Complexity**: $O(N)$ auxiliary space to allocate arrays `L` and `R` during the merge steps.

## Interview Summary
- Highlight that Merge Sort is **stable** and has a guaranteed $O(N \log N)$ runtime.
- Note the disadvantage: it requires $O(N)$ auxiliary memory, unlike Quick Sort.
- Discuss how it is preferred for sorting Linked Lists because lists do not require contiguous memory allocations during merges.
- Showcase array copy performance using `System.arraycopy()`.

---

# 5. Implement Quick Sort

## Why It Works
- **Intuition**: Divide and conquer. Select a pivot element and partition the array so that elements smaller than the pivot are placed on the left, and elements larger are on the right. Recursively apply this to the sub-arrays.
- **Why the Optimal Approach Works**: By sorting around pivots in-place, Quick Sort avoids the auxiliary memory overhead of Merge Sort.
- **Key Observations**: Choice of pivot affects performance. Choosing the last element as the pivot is standard for demonstration, but choosing random or median-of-three pivots is preferred in production to avoid worst-case scenarios.

## Most Efficient Approach
- **Algorithm**:
  - `quickSort(nums, low, high)`:
    - If `low < high`, partition the array around a pivot: `pi = partition(nums, low, high)`.
    - Recursively sort sub-arrays: `quickSort(nums, low, pi - 1)` and `quickSort(nums, pi + 1, high)`.
  - `partition(nums, low, high)`:
    - Set pivot as `nums[high]`. Maintain `i = low - 1`.
    - Loop `j` from `low` to `high - 1`. If `nums[j] < pivot`, increment `i` and swap `nums[i]` with `nums[j]`.
    - Swap `nums[i + 1]` with `nums[high]`. Return `i + 1`.
- **Pattern/Data Structure**: Divide and conquer recursion.

## Java Solution
```java
public class QuickSort {
    public static void sort(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        quickSort(nums, 0, nums.length - 1);
    }

    private static void quickSort(int[] nums, int low, int high) {
        if (low < high) {
            int pi = partition(nums, low, high);
            
            // Recursively sort elements before and after partition index
            quickSort(nums, low, pi - 1);
            quickSort(nums, pi + 1, high);
        }
    }

    private static int partition(int[] nums, int low, int high) {
        int pivot = nums[high];
        int i = low - 1; // Index of smaller element
        
        for (int j = low; j < high; j++) {
            if (nums[j] < pivot) {
                i++;
                swap(nums, i, j);
            }
        }
        swap(nums, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
```

## Complexity Analysis
- **Time Complexity**:
  - Average/Best Case: $O(N \log N)$.
  - Worst Case: $O(N^2)$ when the pivot is consistently the smallest or largest element (e.g., when sorting an already sorted array using the last element as pivot).
- **Space Complexity**: $O(\log N)$ average stack space for recursion. Runs in-place with $O(1)$ auxiliary space.

## Interview Summary
- Note that Quick Sort is **unstable** but operates in-place.
- Discuss how Quick Sort is generally faster than Merge Sort in practice because it has better cache locality and avoids allocation overhead.
- Explain worst-case scenarios ($O(N^2)$) and how random pivot selection or median-of-three partitioning mitigates it.
- Clearly explain the in-place partitioning mechanics.

---

# 6. Sort an Array of 0s, 1s, and 2s Without Extra Space

## Why It Works
- **Intuition**: We want to sort the array in a single pass without extra memory. This is the classic Dutch National Flag partitioning problem.
- **Why the Optimal Approach Works**: By maintaining boundaries for 0s (`low`) and 2s (`high`), and scanning with `mid`, we can swap elements into their correct zones in a single pass.
- **Key Observations**: Elements to the left of `low` are 0s, elements to the right of `high` are 2s, and elements in between are 1s.

## Most Efficient Approach
- **Algorithm**:
  - Initialize `low = 0`, `mid = 0`, and `high = nums.length - 1`.
  - While `mid <= high`:
    - If `nums[mid] == 0`, swap `nums[low]` and `nums[mid]`, increment `low` and `mid`.
    - If `nums[mid] == 1`, increment `mid`.
    - If `nums[mid] == 2`, swap `nums[mid]` and `nums[high]`, decrement `high` (do not increment `mid`).
- **Pattern/Data Structure**: Three-pointer partitioning (Dutch National Flag).

## Java Solution
```java
public class SortColors {
    public static void sort(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;
        
        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else { // nums[mid] == 2
                swap(nums, mid, high);
                high--;
            }
        }
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since the `mid` pointer scans the array once.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Refer to this as the Dutch National Flag algorithm.
- Emphasize that it solves the problem in a single pass with $O(1)$ extra memory.
- Explain why `mid` is not incremented when swapping with `high` (the swapped element is unexamined).
- Contrast this with the counting sort alternative (which requires two passes: count frequencies, then rewrite) to show performance differences.

---

# 7. Find the Kth Smallest Element in an Array

# Why It Works

### Intuition

Rather than sorting the entire array, we maintain a **Max Heap of size `k`**. The heap always stores the **k smallest elements seen so far**. The largest element among these `k` elements is at the root of the max heap, which is exactly the **k-th smallest element**.

### Why the Optimal Approach Works

As we iterate through the array:

* Insert the current element into the max heap.
* If the heap size exceeds `k`, remove the largest element.
* This ensures the heap always contains only the **k smallest elements** encountered so far.

After processing all elements, the root of the max heap is the **k-th smallest element**.

### Key Observations

* The heap size never exceeds **`k`**.
* The root (`peek()`) always represents the **largest among the k smallest elements**, i.e., the k-th smallest element overall.
* This approach is especially useful when `k` is much smaller than `n` or when processing streaming data.

### Algorithm

1. Create a **Max Heap**.
2. Traverse each element in the array.
3. Insert the current element into the heap.
4. If the heap size exceeds `k`, remove the maximum element (`poll()`).
5. After processing all elements, return `peek()`, which is the k-th smallest element.

### Pattern / Data Structure

* Heap
* Priority Queue (Max Heap)


## Java Solution
```java
import java.util.PriorityQueue;

public class KthSmallest {
    public static int kthSmallest(int[] nums, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        for (int num : nums) {
            maxHeap.offer(num);

            if (maxHeap.size() > k)
                maxHeap.poll();
        }
        return maxHeap.peek();
    }
}
```


---

# Complexity Analysis

### Time Complexity

* Each insertion/removal from the heap takes **O(log k)**.
* For `n` elements, the total time complexity is:

```text
O(n log k)
```

### Space Complexity

```text
O(k)
```

since the heap stores at most `k` elements.

---

# Interview Summary

* A naive approach is to **sort the array**, which takes **O(n log n)**.
* Using a **Max Heap of size `k`** improves the complexity to **O(n log k)** while using only **O(k)** extra space.
* The heap always maintains the **k smallest elements** encountered so far.
* After processing the complete array, the heap's root is the **k-th smallest element**.
* This approach is preferred when:

  * `k` is much smaller than `n`.
  * The input arrives as a stream.
  * Sorting the entire array is unnecessary.

> **Note:** If the interviewer asks for the **most optimal average-case solution for a static array**, mention **QuickSelect**, which achieves **O(n)** average time with **O(1)** auxiliary space (excluding recursion). The Max Heap approach is simpler to implement and is often preferred for streaming or online scenarios.

---

# 8. Find the Kth Largest Element in an Array

## Why It Works
- **Intuition**: The Kth largest element in an array of size $N$ is equivalent to the $(N - K + 1)$th smallest element.
- **Why the Optimal Approach Works**: By converting the target index to the equivalent smallest index, we can reuse the QuickSelect algorithm.
- **Key Observations**: `targetIndex = N - K` in 0-indexed systems.

## Most Efficient Approach
- **Algorithm**:
  - Calculate `target = nums.length - k`.
  - Perform QuickSelect to locate the element at index `target`.
- **Pattern/Data Structure**: QuickSelect.

## Java Solution
```java
public class KthLargest {
    public static int find(int[] nums, int k) {
        if (nums == null || k < 1 || k > nums.length) {
            throw new IllegalArgumentException("Invalid index parameter K");
        }
        int n = nums.length;
        return quickSelect(nums, 0, n - 1, n - k);
    }

    private static int quickSelect(int[] nums, int low, int high, int k) {
        int pi = partition(nums, low, high);
        
        if (pi == k) {
            return nums[pi];
        } else if (pi < k) {
            return quickSelect(nums, pi + 1, high, k);
        } else {
            return quickSelect(nums, low, pi - 1, k);
        }
    }

    private static int partition(int[] nums, int low, int high) {
        int pivot = nums[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (nums[j] < pivot) {
                i++;
                swap(nums, i, j);
            }
        }
        swap(nums, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
```

## Complexity Analysis
- **Time Complexity**:
  - Average Case: $O(N)$ because the search space shrinks geometrically.
  - Worst Case: $O(N^2)$ under poor pivot conditions.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain that the Kth largest element matches the $(N-K)$th element in a sorted index.
- Discuss how QuickSelect performs selection in linear average time.
- Contrast with standard sorting ($O(N \log N)$) or using a Min-Heap ($O(N \log K)$ time, $O(K)$ space).
- Highlight the in-place partition updates.

---

# 9. Sort an Array in Descending Order

## Why It Works
- **Intuition**: Sorting in descending order requires inverting the comparison logic used in standard sorting algorithms.
- **Why the Optimal Approach Works**: By updating comparison operators in QuickSort partitioning (e.g. swapping when `nums[j] > pivot` instead of `nums[j] < pivot`), elements are sorted in descending order.
- **Key Observations**: This logic avoids the need to sort ascending and then reverse the array, reducing operations.

## Most Efficient Approach
- **Algorithm**:
  - Implement QuickSort.
  - In the `partition` method, swap elements when `nums[j] > pivot` to place larger elements to the left.
- **Pattern/Data Structure**: Divide and conquer recursion (reversed comparisons).

## Java Solution
```java
public class SortDescending {
    public static void sort(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        quickSort(nums, 0, nums.length - 1);
    }

    private static void quickSort(int[] nums, int low, int high) {
        if (low < high) {
            int pi = partition(nums, low, high);
            quickSort(nums, low, pi - 1);
            quickSort(nums, pi + 1, high);
        }
    }

    private static int partition(int[] nums, int low, int high) {
        int pivot = nums[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            // Invert comparison for descending order
            if (nums[j] > pivot) {
                i++;
                swap(nums, i, j);
            }
        }
        swap(nums, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N \log N)$ average runtime.
- **Space Complexity**: $O(\log N)$ stack space.

## Interview Summary
- Explain that descending sort is achieved by inverting comparisons during partitioning.
- Discuss how this avoids the double operation of sorting ascending and then reversing.
- State the time complexity is $O(N \log N)$ and the space complexity is $O(\log N)$ stack space.
- Highlight the in-place updates.

---

# 10. Sort a Nearly Sorted (K-Sorted) Array

## Why It Works
- **Intuition**: In a K-sorted array, each element is at most $K$ positions away from its sorted index. This means the minimum element in the array must reside within the first $K+1$ indices.
- **Why the Optimal Approach Works**: By maintaining a Min-Heap of size $K+1$, we can find the minimum element in this range, place it at the sorted index, and push the next element to update the heap.
- **Key Observations**: Heap size is bounded by $K+1$, which guarantees efficient updates.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize a `PriorityQueue` as Min-Heap.
  2. Add the first `K+1` elements to the heap.
  3. Loop through the remaining elements: pop the min element to the array and insert the current element.
  4. Pop remaining elements from the heap into the array.
- **Pattern/Data Structure**: Heap (PriorityQueue).

## Java Solution
```java
import java.util.PriorityQueue;

public class KSortedArray {
    public static void sort(int[] nums, int k) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        int index = 0;
        
        // Add first k + 1 elements
        for (int i = 0; i <= Math.min(nums.length - 1, k); i++) {
            minHeap.add(nums[i]);
        }
        
        // Process remaining elements
        for (int i = k + 1; i < nums.length; i++) {
            nums[index++] = minHeap.poll();
            minHeap.add(nums[i]);
        }
        
        // Drain the heap
        while (!minHeap.isEmpty()) {
            nums[index++] = minHeap.poll();
        }
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N \log K)$ since insertion/extraction on a heap of size $K$ takes $O(\log K)$ time.
- **Space Complexity**: $O(K)$ auxiliary space to store elements in the heap.

## Interview Summary
- Explain the definition of a K-sorted array.
- Show how the Min-Heap of size $K+1$ guarantees that the smallest element is popped at each step.
- Compare with general sorting ($O(N \log N)$ time) and explain how this optimizes the time bound to $O(N \log K)$.
- Detail the space efficiency of storing only $K$ elements in the heap.

---

# 11. Count Inversions in an Array

## Why It Works
- **Intuition**: An inversion is a pair `(i, j)` where `i < j` and `nums[i] > nums[j]`. This tracks how far the array is from being sorted.
- **Why the Optimal Approach Works**: We can count inversions during the merge step of Merge Sort. If `L[i] > R[j]`, then all remaining elements in `L` (which are sorted) are also greater than `R[j]`, giving us `(mid + 1) - (l + i)` inversions in one step.
- **Key Observations**: This modifies Merge Sort to count inversions without increasing the $O(N \log N)$ time complexity.

## Most Efficient Approach
- **Algorithm**:
  - Implement a recursive Merge Sort that returns the inversion count.
  - During the merge step, when appending from the right array `R[j]`, add `(mid + 1) - (l + i)` to the running count.
- **Pattern/Data Structure**: Modified Merge Sort.

## Java Solution
```java
public class InversionCount {
    public static long count(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return 0;
        }
        return mergeSortAndCount(nums, 0, nums.length - 1);
    }

    private static long mergeSortAndCount(int[] nums, int l, int r) {
        long count = 0;
        if (l < r) {
            int m = l + (r - l) / 2;
            
            count += mergeSortAndCount(nums, l, m);
            count += mergeSortAndCount(nums, m + 1, r);
            count += mergeAndCount(nums, l, m, r);
        }
        return count;
    }

    private static long mergeAndCount(int[] nums, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;
        
        int[] L = new int[n1];
        int[] R = new int[n2];
        
        System.arraycopy(nums, l, L, 0, n1);
        System.arraycopy(nums, m + 1, R, 0, n2);
        
        long count = 0;
        int i = 0, j = 0, k = l;
        
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                nums[k++] = L[i++];
            } else {
                nums[k++] = R[j++];
                // Core logic: all remaining elements in L are greater than R[j]
                count += (m + 1) - (l + i);
            }
        }
        
        while (i < n1) {
            nums[k++] = L[i++];
        }
        while (j < n2) {
            nums[k++] = R[j++];
        }
        
        return count;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N \log N)$ as it uses Merge Sort partitioning.
- **Space Complexity**: $O(N)$ auxiliary space for merge segments.

## Interview Summary
- Define an inversion clearly.
- Explain the key step: when `L[i] > R[j]`, all remaining elements in the left sorted array are also greater than `R[j]`.
- Contrast this with the naive brute-force $O(N^2)$ double loop check.
- Emphasize that the array sorting speed is not reduced (remains $O(N \log N)$).

---

# 12. Sort an Array of Strings Alphabetically

## Why It Works
- **Intuition**: Sorting strings alphabetically requires comparing character segments lexicographically.
- **Why the Optimal Approach Works**: Using standard comparison sorting (like QuickSort) combined with String's native `compareTo()` method resolves order.
- **Key Observations**: `compareTo()` returns a negative value if the current string precedes the argument string lexicographically.

## Most Efficient Approach
- **Algorithm**:
  - Implement QuickSort.
  - In partitioning comparisons, evaluate `arr[j].compareTo(pivot) < 0`.
- **Pattern/Data Structure**: QuickSort with lexicographical comparison.

## Java Solution
```java
public class AlphabeticalStringSort {
    public static void sort(String[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        quickSort(arr, 0, arr.length - 1);
    }

    private static void quickSort(String[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(String[] arr, int low, int high) {
        String pivot = arr[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (arr[j].compareTo(pivot) < 0) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void swap(String[] arr, int i, int j) {
        String temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(L \cdot N \log N)$ where $L$ is the maximum length of a string, and $N$ is the number of strings. Comparing two strings takes $O(L)$ time.
- **Space Complexity**: $O(\log N)$ stack space.

## Interview Summary
- Explain the role of `String.compareTo()` in alphabetical comparisons.
- Note the time complexity factor $L$ representing the cost of string comparisons.
- Detail that the sort is performed in-place.
- Discuss how sorting is case-sensitive by default (ASCII order) unless `compareToIgnoreCase()` is used.

---

# 13. Sort an Array Based on Frequency of Elements

## Why It Works
- **Intuition**: We want to sort elements by their occurrences (highest count first). If frequencies match, we can maintain the original elements sorting order.
- **Why the Optimal Approach Works**: Using a HashMap to count frequencies first allows us to sort elements using a custom comparator that references the map.
- **Key Observations**: A custom comparator must sort based on the frequency map values.

## Most Efficient Approach
- **Algorithm**:
  1. Record frequencies of all elements in a HashMap.
  2. Create a list of elements.
  3. Sort the list using a custom comparator:
     - Compare frequencies from the map.
     - If frequencies differ, sort descending.
     - If frequencies match, sort ascending (or maintain stability).
  4. Write sorted elements back to the array.
- **Pattern/Data Structure**: Hashing and Custom Sorting.

## Java Solution
```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FrequencySort {
    public static void sort(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        
        List<Integer> list = new ArrayList<>();
        for (int num : nums) {
            list.add(num);
        }
        
        // Sort elements based on frequency
        list.sort((a, b) -> {
            int freqA = freqMap.get(a);
            int freqB = freqMap.get(b);
            if (freqA != freqB) {
                return freqB - freqA; // High frequency first
            }
            return a - b;             // Ascending order if frequencies match
        });
        
        for (int i = 0; i < nums.length; i++) {
            nums[i] = list.get(i);
        }
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N \log N)$ to sort the list of size $N$. Map operations take $O(1)$ time.
- **Space Complexity**: $O(N)$ to store the frequency map and list.

## Interview Summary
- Explain the two-step strategy: count frequencies using a map, then sort using a custom comparator.
- Detail how the comparator breaks ties when frequencies are equal (e.g., sorting ascending).
- Discuss the $O(N \log N)$ time complexity.
- Mention that this requires $O(N)$ extra space.

---

# 14. Merge Two Sorted Arrays into One Sorted Array

## Why It Works
- **Intuition**: Since both input arrays are already sorted, we can build the sorted result by comparing the smallest remaining elements from each array and merging them.
- **Why the Optimal Approach Works**: By using two pointers to track indices in each array, we can construct the sorted array in a single linear pass.
- **Key Observations**: Copy any remaining elements to the result array when one index reaches its end.

## Most Efficient Approach
- **Algorithm**:
  - Initialize pointers `i = 0` (for `arr1`), `j = 0` (for `arr2`), and `k = 0` (for `result`).
  - While `i < arr1.length` and `j < arr2.length`:
    - If `arr1[i] <= arr2[j]`, set `result[k++] = arr1[i++]`.
    - Else, set `result[k++] = arr2[j++]`.
  - Copy remaining elements from `arr1` or `arr2`.
  - Return `result`.
- **Pattern/Data Structure**: Two-pointer merge.

## Java Solution
```java
public class MergeSortedArrays {
    public static int[] merge(int[] arr1, int[] arr2) {
        if (arr1 == null) return arr2;
        if (arr2 == null) return arr1;
        
        int n1 = arr1.length;
        int n2 = arr2.length;
        int[] result = new int[n1 + n2];
        
        int i = 0, j = 0, k = 0;
        
        while (i < n1 && j < n2) {
            if (arr1[i] <= arr2[j]) {
                result[k++] = arr1[i++];
            } else {
                result[k++] = arr2[j++];
            }
        }
        
        // Copy remaining elements
        while (i < n1) {
            result[k++] = arr1[i++];
        }
        while (j < n2) {
            result[k++] = arr2[j++];
        }
        
        return result;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N + M)$ where $N$ and $M$ are the sizes of the two arrays.
- **Space Complexity**: $O(N + M)$ to store the merged result array.

## Interview Summary
- Explain that the sorted property allows us to merge the arrays in a single linear pass.
- Highlight the use of two pointers to track progress in both arrays.
- Discuss how the remaining elements are copied when one array is fully parsed.
- Emphasize that the approach takes $O(N + M)$ time.

---

# 15. Check Whether an Array Can Be Sorted Using at Most One Swap

## Why It Works
- **Intuition**: If an array is already sorted, it requires 0 swaps. If it can be sorted with 1 swap, it must have at most two index positions that violate the sorted order.
- **Why the Optimal Approach Works**: By identifying the indices of these violations and swapping them, we can check if the array becomes fully sorted.
- **Key Observations**: If there are more than two violations, the array cannot be sorted with a single swap.

## Most Efficient Approach
- **Algorithm**:
  1. Find all indices `i` where `nums[i] > nums[i+1]`.
  2. If 0 violations, return `true`.
  3. If 1 or 2 violations, identify indices `first` and `second`. Swap them.
  4. Verify if the array is sorted.
  5. Swap back to restore original state, and return the result.
- **Pattern/Data Structure**: Violation tracking.

## Java Solution
```java
public class OneSwapSortedCheck {
    public static boolean canBeSorted(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return true;
        }
        
        int first = -1;
        int second = -1;
        
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > nums[i + 1]) {
                if (first == -1) {
                    first = i; // First violation
                } else {
                    second = i + 1; // Second violation
                }
            }
        }
        
        // Already sorted
        if (first == -1) {
            return true;
        }
        
        // If only one violation, the elements to swap must be adjacent
        if (second == -1) {
            second = first + 1;
        }
        
        // Perform swap
        swap(nums, first, second);
        
        // Check if sorted
        boolean isSorted = true;
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > nums[i + 1]) {
                isSorted = false;
                break;
            }
        }
        
        // Revert swap
        swap(nums, first, second);
        
        return isSorted;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we perform two linear passes over the array.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain that we locate sorted order violations to identify potential swap candidates.
- Detail why we handle single-violation (adjacent swap) vs. dual-violation cases differently.
- Show how performing the swap, checking sorted order, and reverting the swap keeps the space profile $O(1)$.
- Emphasize the linear runtime.

---

# 16. Find the Minimum Number of Swaps Required to Sort an Array

## Why It Works
- **Intuition**: This can be modeled as a graph cycle detection problem. Each element has a current index and a final sorted index. By connecting elements from their current positions to their sorted positions, we form closed cycles.
- **Why the Optimal Approach Works**: A cycle of size $S$ requires $S - 1$ swaps to be fully resolved. The total number of swaps is the sum of $(S - 1)$ for all cycles.
- **Key Observations**: Elements that are already in their correct sorted positions form cycles of size 1, requiring 0 swaps.

## Most Efficient Approach
- **Algorithm**:
  1. Map array elements to their original indices in a 2D array.
  2. Sort this array based on element values.
  3. Initialize a `visited` boolean array.
  4. Loop through indices. If visited or already in place, skip.
  5. Otherwise, traverse the cycle to find its size $S$. Add $S-1$ to the swap count.
  6. Return the total count.
- **Pattern/Data Structure**: Cycle detection in graph topology.

## Java Solution
```java
import java.util.Arrays;
import java.util.Comparator;

public class MinSwapsToSort {
    public static int minSwaps(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return 0;
        }
        
        int n = nums.length;
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; i++) {
            arr[i][0] = nums[i]; // Value
            arr[i][1] = i;       // Original index
        }
        
        // Sort pairs based on value
        Arrays.sort(arr, Comparator.comparingInt(a -> a[0]));
        
        boolean[] visited = new boolean[n];
        int ans = 0;
        
        for (int i = 0; i < n; i++) {
            // Skip if visited or already in correct sorted index
            if (visited[i] || arr[i][1] == i) {
                continue;
            }
            
            // Find cycle size
            int cycleSize = 0;
            int j = i;
            while (!visited[j]) {
                visited[j] = true;
                j = arr[j][1]; // Move to next node in the cycle
                cycleSize++;
            }
            
            if (cycleSize > 0) {
                ans += (cycleSize - 1);
            }
        }
        
        return ans;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N \log N)$ to sort the index mapping array. The cycle traversal is $O(N)$ as each element is visited at most once.
- **Space Complexity**: $O(N)$ to store the element mappings and visited states.

## Interview Summary
- Present this as a graph cycle detection problem to impress the interviewer.
- Explain the cycle size formula: a cycle of size $S$ requires $S - 1$ swaps.
- Walk through how index mapping tracks element destinations.
- Highlight the $O(N \log N)$ time complexity due to the sorting step.

---

# Topic 5: Hashing

# 1. Find the First Repeating Element in an Array

## Why It Works
- **Intuition**: We want to find the repeating element that has the lowest starting index in the array. If we scan the array from right to left, we can track seen elements. The last duplicate element we encounter when scanning backwards is the first duplicate from the left.
- **Why the Optimal Approach Works**: By scanning backwards and using a HashSet to track seen elements, we can identify repeating elements in $O(N)$ time.
- **Key Observations**: A right-to-left scan ensures that our tracked repeating candidate naturally updates to the leftmost duplicate element.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `minIndex = -1`.
  2. Create a `Set<Integer> seen`.
  3. Loop from `i = nums.length - 1` down to `0`.
     - If `seen` contains `nums[i]`, update `minIndex = i`.
     - Otherwise, add `nums[i]` to `seen`.
  4. Return `nums[minIndex]` if `minIndex != -1`, else return `-1`.
- **Pattern/Data Structure**: Hashing (HashSet) with right-to-left scan.

## Java Solution
```java
import java.util.HashSet;
import java.util.Set;

public class FirstRepeating {
    public static int findFirstRepeating(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        
        int minIndex = -1;
        Set<Integer> seen = new HashSet<>();
        
        // Scan from right to left
        for (int i = nums.length - 1; i >= 0; i--) {
            if (seen.contains(nums[i])) {
                minIndex = i; // Update candidate to current leftmost duplicate index
            } else {
                seen.add(nums[i]);
            }
        }
        
        return minIndex == -1 ? -1 : nums[minIndex];
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we perform a single pass over the array.
- **Space Complexity**: $O(N)$ auxiliary space to store elements in the set.

## Interview Summary
- Explain why a naive nested loop takes $O(N^2)$ time.
- Detail why scanning right-to-left is preferred over left-to-right (left-to-right requires storing first seen indices and doing a second pass to find the minimum index).
- Mention that HashSet lookup is $O(1)$ on average.
- Highlight the $O(N)$ time and $O(N)$ space complexity.

---

# 2. Find the First Non-Repeating Element in an Array

## Why It Works
- **Intuition**: To identify if an element is unique, we must count its occurrences across the entire array.
- **Why the Optimal Approach Works**: By using a HashMap to store occurrence counts during a first pass, we can check the counts of elements in their original order in a second pass.
- **Key Observations**: The second pass must iterate over the original array to find the first non-repeating element.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize a `HashMap<Integer, Integer> counts`.
  2. In the first pass, count the frequencies of all elements.
  3. In the second pass, loop through the array from index 0.
  4. Return the first element with a count of 1.
  5. Return `-1` if all elements repeat.
- **Pattern/Data Structure**: Hashing (HashMap) frequency counting.

## Java Solution
```java
import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeating {
    public static int findFirstNonRepeating(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        
        Map<Integer, Integer> counts = new HashMap<>();
        
        // Pass 1: Count element frequencies
        for (int num : nums) {
            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }
        
        // Pass 2: Identify the first element with count == 1
        for (int num : nums) {
            if (counts.get(num) == 1) {
                return num;
            }
        }
        
        return -1;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ as we make two linear passes over the array.
- **Space Complexity**: $O(N)$ to store frequencies in the map.

## Interview Summary
- Contrast this $O(N)$ solution with the brute-force $O(N^2)$ approach (nested loops checking each element).
- Explain why a one-pass approach cannot guarantee the "first non-repeating" status without seeing the remainder of the array.
- Emphasize that the second pass iterates over the array, not the map, to preserve the "first" occurrence constraint.
- Highlight the use of `getOrDefault()` to simplify map updates.

---

# 3. Count the Frequency of Each Element Using a HashMap

## Why It Works
- **Intuition**: We want to map each unique array value to its total occurrence count.
- **Why the Optimal Approach Works**: A HashMap allows us to insert and retrieve count elements in $O(1)$ average time.
- **Key Observations**: This is the standard abstraction for statistical counters in collections.

## Most Efficient Approach
- **Algorithm**:
  - Initialize a `HashMap<Integer, Integer> freqMap`.
  - Loop through elements. Update count using `freqMap.put(num, freqMap.getOrDefault(num, 0) + 1)`.
  - Return `freqMap`.
- **Pattern/Data Structure**: Hashing (HashMap).

## Java Solution
```java
import java.util.HashMap;
import java.util.Map;

public class FrequencyCount {
    public static Map<Integer, Integer> countFrequency(int[] nums) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        if (nums == null) {
            return freqMap;
        }
        
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        
        return freqMap;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since map operations run in $O(1)$ average time.
- **Space Complexity**: $O(N)$ to store counts for up to $N$ unique elements.

## Interview Summary
- Explain that a HashMap is the most general solution because it handles any range of integers.
- Highlight the use of `getOrDefault` to write clean, professional code.
- Mention that if the array elements are bounded (e.g., $0$ to $K$), an array of size $K+1$ could be used to avoid hash overhead.
- State the time complexity is $O(N)$ and the space complexity is $O(N)$.

---

# 4. Check if Two Arrays are Equal (Same Elements, Same Frequency)

## Why It Works
- **Intuition**: Two arrays are equal if they have the same size and contain the same set of elements with matching occurrences.
- **Why the Optimal Approach Works**: By counting frequencies of elements in the first array, we can verify the second array by decrementing counts. If any element in the second array is missing or its count drops below zero, they are not equal.
- **Key Observations**: Initial size validation acts as an early gatekeeper.

## Most Efficient Approach
- **Algorithm**:
  1. Check if `arr1.length != arr2.length`. If so, return `false`.
  2. Populate a HashMap with frequencies from `arr1`.
  3. Loop through `arr2`. For each element:
     - If it is not present in the map or its count is `0`, return `false`.
     - Otherwise, decrement its count in the map.
  4. Return `true`.
- **Pattern/Data Structure**: Hashing / Frequency matching.

## Java Solution
```java
import java.util.HashMap;
import java.util.Map;

public class ArraysEqualCheck {
    public static boolean areEqual(int[] arr1, int[] arr2) {
        if (arr1 == arr2) return true;
        if (arr1 == null || arr2 == null) return false;
        if (arr1.length != arr2.length) return false;
        
        Map<Integer, Integer> counts = new HashMap<>();
        
        // Count frequencies of elements in the first array
        for (int num : arr1) {
            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }
        
        // Verify elements of the second array against counts
        for (int num : arr2) {
            if (!counts.containsKey(num)) {
                return false;
            }
            int count = counts.get(num);
            if (count == 0) {
                return false; // More occurrences in arr2 than arr1
            }
            counts.put(num, count - 1);
        }
        
        return true;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ where $N$ is the size of the arrays, since we make two linear passes.
- **Space Complexity**: $O(N)$ auxiliary space to store counts.

## Interview Summary
- Highlight the length validation check at the top.
- Detail why decrementing counts in the second pass is memory-efficient and avoids a second map allocation.
- Contrast this $O(N)$ hashing approach with sorting both arrays ($O(N \log N)$).
- State the time complexity is $O(N)$ and the space complexity is $O(N)$.

---

# 5. Find Pairs with a Given Sum (Two Sum Problem)

## Why It Works
- **Intuition**: For any element `x`, we want to find if its complement `target - x` has already been seen in the array.
- **Why the Optimal Approach Works**: Using a HashMap to store elements and their indices allows us to look up the complement in $O(1)$ average time, enabling a single-pass solution.
- **Key Observations**: Storing indices allows us to return the exact coordinate pair.

## Most Efficient Approach
- **Algorithm**:
  - Initialize a `HashMap<Integer, Integer> map`.
  - Loop through elements with index `i`.
  - Calculate `complement = target - nums[i]`.
  - If `map` contains `complement`, return `[map.get(complement), i]`.
  - Otherwise, insert `map.put(nums[i], i)`.
  - Return `[-1, -1]` if no pair is found.
- **Pattern/Data Structure**: Hashing (HashMap lookup).

## Java Solution
```java
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static int[] findPair(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return new int[]{-1, -1};
        }
        
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i); // Store number and its index
        }
        
        return new int[]{-1, -1};
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we iterate through the array once and perform $O(1)$ lookup operations.
- **Space Complexity**: $O(N)$ to store elements in the map.

## Interview Summary
- Introduce this as the classic Two Sum problem solved in linear time.
- Explain that using a hash map allows us to trade space for time, achieving $O(N)$ time instead of $O(N^2)$ brute-force.
- Discuss how storing indices in the value field resolves the index tracking constraint.
- Highlight the single-pass traversal optimization.

---

# 6. Find the Majority Element in an Array (Appears More Than N/2 Times)

## Why It Works
- **Intuition**: If we cancel out two different elements, the majority element (which appears more than $N/2$ times) will always remain at the end.
- **Why the Optimal Approach Works**: The Boyer-Moore Voting Algorithm maintains a candidate and a counter. When the count is 0, we select the current element as candidate. If we match candidate, we increment count, otherwise we decrement count.
- **Key Observations**: This is a classic algorithm that finds the majority element in linear time and $O(1)$ space, bypassing the need for a frequency map.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `candidate = nums[0]` and `count = 1`.
  2. Loop from index 1:
     - If `count == 0`, set `candidate = nums[i]` and `count = 1`.
     - Else if `nums[i] == candidate`, increment `count`.
     - Else, decrement `count`.
  3. Verify if `candidate` actually appears more than $N/2$ times.
  4. Return `candidate` if verified, else return `-1`.
- **Pattern/Data Structure**: Boyer-Moore Voting Algorithm.

## Java Solution
```java
public class MajorityElement {
    public static int findMajority(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        
        int candidate = nums[0];
        int count = 1;
        
        // Pass 1: Find candidate
        for (int i = 1; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
                count = 1;
            } else if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }
        
        // Pass 2: Verify candidate
        int actualCount = 0;
        for (int num : nums) {
            if (num == candidate) {
                actualCount++;
            }
        }
        
        return actualCount > nums.length / 2 ? candidate : -1;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we perform two sequential passes.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Present Boyer-Moore Voting Algorithm as the optimal standard because it uses $O(1)$ space.
- Compare with the Hashing approach ($O(N)$ time, $O(N)$ space) to show you understand space optimization.
- Explain the logic: different elements cancel each other out, leaving the majority element standing.
- Detail the second pass verification step to handle arrays where no majority element exists.

---

# 7. Check if an Array Contains Any Duplicates

## Why It Works
- **Intuition**: An element occurs at most once in a set of unique elements. If we try to insert an element into a Set and it fails, a duplicate exists.
- **Why the Optimal Approach Works**: A HashSet stores elements uniquely. `Set.add()` returns `false` if the element was already present, allowing an early-exit check.
- **Key Observations**: This runs in linear time with a constant factor.

## Most Efficient Approach
- **Algorithm**:
  - Initialize a `HashSet<Integer> set`.
  - Loop through elements. If `!set.add(num)`, return `true`.
  - Return `false` if the loop ends.
- **Pattern/Data Structure**: Hashing (HashSet).

## Java Solution
```java
import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicates {
    public static boolean checkDuplicates(int[] nums) {
        if (nums == null) {
            return false;
        }
        
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (!set.add(num)) {
                return true; // Duplicate found, early exit
            }
        }
        
        return false;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ worst case.
- **Space Complexity**: $O(N)$ auxiliary space.

## Interview Summary
- Explain that using a Set allows us to trade space for time, achieving $O(N)$ time instead of $O(N^2)$ brute-force.
- Highlight the early-exit condition inside the loop.
- Mention that sorting the array ($O(N \log N)$ time, $O(1)$ space) is a space-constrained alternative.
- State the time complexity is $O(N)$ and the space complexity is $O(N)$.

---

# 8. Find All Pairs with a Given Difference

## Why It Works
- **Intuition**: We want to find pairs `(x, y)` such that `x - y = diff` (i.e., `x = y + diff`). By storing elements in a set, we can lookup if `y + diff` exists for each element `y` in $O(1)$ time.
- **Why the Optimal Approach Works**: A HashSet enables $O(1)$ average lookup times, allowing us to find matching differences in a single pass.
- **Key Observations**: To avoid returning duplicate pairs in different orders, we can normalize pair keys.

## Most Efficient Approach
- **Algorithm**:
  1. Add all elements to a `Set<Integer> set`.
  2. Initialize `uniquePairs` set to record reported pairs.
  3. Loop through elements. Calculate `target = num + diff`.
  4. If `set` contains `target`, check if pair `(num, target)` is already in `uniquePairs` and add it if unique.
- **Pattern/Data Structure**: Hashing (HashSet).

## Java Solution
```java
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PairsWithDifference {
    public static List<int[]> findPairs(int[] nums, int diff) {
        List<int[]> result = new ArrayList<>();
        if (nums == null) {
            return result;
        }
        
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        
        Set<String> uniquePairs = new HashSet<>();
        
        for (int num : nums) {
            int target1 = num + diff;
            if (set.contains(target1)) {
                int min = Math.min(num, target1);
                int max = Math.max(num, target1);
                String key = min + "," + max;
                
                if (uniquePairs.add(key)) {
                    result.add(new int[]{num, target1});
                }
            }
        }
        
        return result;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ because set insertions and lookups are $O(1)$ on average.
- **Space Complexity**: $O(N)$ to store elements in the sets.

## Interview Summary
- Highlight the use of hashing to search for the difference target in $O(1)$ average time.
- Discuss how sorting the array first would allow a Two-Pointer approach ($O(N \log N)$ time, $O(1)$ space).
- Detail the duplication avoidance logic using `uniquePairs` keys.
- State the time complexity is $O(N)$ and the space complexity is $O(N)$.

---

# 9. Group Anagrams Together from a List of Strings

## Why It Works
- **Intuition**: Anagrams contain the same characters with the same frequencies. If we sort the characters of each string, all anagrams of that string will yield the exact same sorted representation.
- **Why the Optimal Approach Works**: By using the sorted string as a key in a HashMap, we can group all matching anagram strings into a list.
- **Key Observations**: HashMap mapping makes grouping efficient.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `Map<String, List<String>> map`.
  2. For each string `s` in the array:
     - Convert `s` to character array, sort it, and convert it back to a string `key`.
     - Add `s` to the list mapped by `key`: `map.computeIfAbsent(key, k -> new ArrayList<>()).add(s)`.
  3. Return a list of all map values: `new ArrayList<>(map.values())`.
- **Pattern/Data Structure**: Hashing (HashMap) and Sorting.

## Java Solution
```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {
    public static List<List<String>> group(String[] strs) {
        if (strs == null || strs.length == 0) {
            return new ArrayList<>();
        }
        
        Map<String, List<String>> map = new HashMap<>();
        
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        
        return new ArrayList<>(map.values());
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N \cdot L \log L)$ where $N$ is the number of strings and $L$ is the maximum length of a string, since we sort each string.
- **Space Complexity**: $O(N \cdot L)$ to store grouped elements in the map.

## Interview Summary
- Explain that sorting the characters of each string creates a normalized key representing the character signature.
- Highlight the use of `Map.computeIfAbsent` to keep code clean and concise.
- Discuss how this compares to using character frequency arrays as map keys ($O(N \cdot L)$ time, avoiding the sort step, but with higher key overhead).
- State the time complexity is $O(N \cdot L \log L)$ and the space complexity is $O(N \cdot L)$.

---

# 10. Find the Longest Consecutive Sequence in an Array

## Why It Works
- **Intuition**: A consecutive sequence has a start element (where `element - 1` does not exist in the array). We can find the start of each sequence and count how far it extends.
- **Why the Optimal Approach Works**: By using a HashSet, we can check for the existence of elements in $O(1)$ time. This allows us to find sequence starts and count lengths without sorting.
- **Key Observations**: Checking `!set.contains(num - 1)` ensures that we only count sequences from their actual starting points, preventing redundant iterations and guaranteeing linear time.

## Most Efficient Approach
- **Algorithm**:
  1. Add all elements to a `Set<Integer> set`.
  2. Initialize `maxLen = 0`.
  3. Loop through elements. If `set` does not contain `num - 1` (meaning `num` is a sequence start):
     - Initialize `currentNum = num` and `currentLen = 1`.
     - While `set` contains `currentNum + 1`: increment `currentNum` and `currentLen`.
     - Update `maxLen = Math.max(maxLen, currentLen)`.
  4. Return `maxLen`.
- **Pattern/Data Structure**: Hashing (HashSet) sequence tracking.

## Java Solution
```java
import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
    public static int findLongestSequence(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        
        int maxLen = 0;
        
        for (int num : nums) {
            // Check if current element is the start of a sequence
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int currentLen = 1;
                
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    currentLen++;
                }
                
                maxLen = Math.max(maxLen, currentLen);
            }
        }
        
        return maxLen;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ because each element is visited at most twice (once in the outer loop, and at most once during sequence counting).
- **Space Complexity**: $O(N)$ auxiliary space to store elements in the set.

## Interview Summary
- Explain that sorting the array takes $O(N \log N)$ time.
- Show how using a HashSet reduces the time complexity to $O(N)$.
- Emphasize the critical sequence start check (`!set.contains(num - 1)`) which prevents the runtime from degrading to $O(N^2)$.
- Detail why each element is visited a constant number of times.

---

# 11. Check if Two Strings are Anagrams Using Hashing

## Why It Works
- **Intuition**: Anagrams contain the same characters with the same counts. A HashMap records frequencies dynamically to compare character occurrences.
- **Why the Optimal Approach Works**: By tracking frequencies in a map, we can verify matching counts in a single pass.
- **Key Observations**: Map count balances to 0 if strings are anagrams.

## Most Efficient Approach
- **Algorithm**:
  1. Check if `s1.length() != s2.length()`. If so, return `false`.
  2. Initialize `Map<Character, Integer> counts`.
  3. Loop through indices. Increment count for `s1.charAt(i)` and decrement count for `s2.charAt(i)`.
  4. Loop through map values. If any count is not 0, return `false`.
  5. Return `true`.
- **Pattern/Data Structure**: Hashing (HashMap frequency counting).

## Java Solution
```java
import java.util.HashMap;
import java.util.Map;

public class AnagramHashing {
    public static boolean isAnagram(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length()) {
            return false;
        }
        
        Map<Character, Integer> counts = new HashMap<>();
        
        for (int i = 0; i < s1.length(); i++) {
            char ch1 = s1.charAt(i);
            char ch2 = s2.charAt(i);
            
            counts.put(ch1, counts.getOrDefault(ch1, 0) + 1);
            counts.put(ch2, counts.getOrDefault(ch2, 0) - 1);
        }
        
        for (int val : counts.values()) {
            if (val != 0) {
                return false;
            }
        }
        
        return true;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ where $N$ is the length of the strings.
- **Space Complexity**: $O(K)$ where $K$ is the unique character set size, mapping to $O(1)$ auxiliary space for standard alphabet bounds.

## Interview Summary
- Explain why a HashMap is used to support general Unicode character configurations.
- Highlight the dual increment/decrement counting optimization inside a single loop.
- Compare with fixed-size arrays for ASCII inputs to demonstrate analytical tradeoffs.
- State the time complexity is $O(N)$ and the space complexity is $O(K)$.

---

# 12. Find the Subarray with a Given Sum Using Hashing

## Why It Works
- **Intuition**: A prefix sum tracks the running sum of elements. If a subarray between index `i` and `j` sums to `target`, then `currSum[j] - currSum[i] = target` which means `currSum[i] = currSum[j] - target`.
- **Why the Optimal Approach Works**: Storing prefix sums and their index positions in a HashMap allows us to locate target sum differences in $O(1)$ average time.
- **Key Observations**: Inserting `(0, -1)` into the map handles cases where the subarray starts at index 0.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `HashMap<Integer, Integer> map` and put `(0, -1)`.
  2. Maintain `currSum = 0`.
  3. Loop through elements with index `i`.
     - Update `currSum += nums[i]`.
     - If `map` contains `currSum - target`, return `[map.get(currSum - target) + 1, i]`.
     - Otherwise, insert `map.put(currSum, i)`.
  4. Return `[-1, -1]`.
- **Pattern/Data Structure**: Prefix Sum + Hashing.

## Java Solution
```java
import java.util.HashMap;
import java.util.Map;

public class SubarraySum {
    public static int[] findSubarray(int[] nums, int target) {
        if (nums == null) {
            return new int[]{-1, -1};
        }
        
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1); // Handles subarrays starting at index 0
        
        int currSum = 0;
        for (int i = 0; i < nums.length; i++) {
            currSum += nums[i];
            
            // Check if complement prefix sum exists
            if (map.containsKey(currSum - target)) {
                return new int[]{map.get(currSum - target) + 1, i};
            }
            
            // Record current prefix sum if not already present
            map.putIfAbsent(currSum, i);
        }
        
        return new int[]{-1, -1};
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we make a single pass over the array.
- **Space Complexity**: $O(N)$ auxiliary space to store prefix sums in the map.

## Interview Summary
- Explain the key prefix sum math: `currSum[j] - currSum[i] = target`.
- Detail why the base case `(0, -1)` is loaded into the map first.
- Mention that `putIfAbsent` is preferred over `put` to record the earliest index for a prefix sum (critical if target is 0 or array has negative elements).
- Highlight the optimal linear runtime.

---

# 13. Count Distinct Elements in Every Window of Size K

## Why It Works
- **Intuition**: As a window of size $K$ slides across the array, one element exits the window and one element enters the window. We want to update counts dynamically.
- **Why the Optimal Approach Works**: By using a HashMap to track frequencies of elements in the current window, we can adjust counts in $O(1)$ time, yielding the distinct count as the size of the map.
- **Key Observations**: If an element's count drops to 0 when exiting the window, it must be removed from the map.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `Map<Integer, Integer> map` and `List<Integer> result`.
  2. Populate the first window (first `k` elements). Add `map.size()` to `result`.
  3. Loop `i` from `k` to `N-1`:
     - Exiting element: decrement count of `nums[i - k]`. If count becomes 0, remove it from `map`.
     - Entering element: increment count of `nums[i]`.
     - Add `map.size()` to `result`.
  4. Return `result`.
- **Pattern/Data Structure**: Sliding Window + HashMap.

## Java Solution
```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DistinctWindowElements {
    public static List<Integer> countDistinct(int[] nums, int k) {
        List<Integer> result = new ArrayList<>();
        if (nums == null || nums.length < k || k <= 0) {
            return result;
        }
        
        Map<Integer, Integer> map = new HashMap<>();
        
        // Count elements in the first window
        for (int i = 0; i < k; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        result.add(map.size());
        
        // Slide the window
        for (int i = k; i < nums.length; i++) {
            // Remove exiting element
            int exiting = nums[i - k];
            if (map.get(exiting) == 1) {
                map.remove(exiting);
            } else {
                map.put(exiting, map.get(exiting) - 1);
            }
            
            // Add entering element
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            
            result.add(map.size());
        }
        
        return result;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ because sliding the window performs $O(1)$ map updates at each step.
- **Space Complexity**: $O(K)$ auxiliary space to store elements in the sliding window of size $K$.

## Interview Summary
- Present this as a classic Sliding Window application.
- Explain why a naive recount of size-$K$ windows takes $O(N \cdot K)$ time.
- Detail the $O(1)$ entry/exit update step using the HashMap to achieve $O(N)$ runtime.
- Emphasize the importance of removing keys when count reaches 0.

---

# 14. Find the Intersection and Union of Two Arrays Using Hashing

## Why It Works
- **Intuition**:
  - Intersection: Find common elements. Store the first array in a Set, and match elements from the second array.
  - Union: Collect all unique elements. Adding all elements from both arrays to a single Set filters out duplicates automatically.
- **Why the Optimal Approach Works**: HashSet lookups are $O(1)$ on average, enabling linear time bounds.
- **Key Observations**: Result set structures avoid duplicates in outputs.

## Most Efficient Approach
- **Algorithm**:
  - For union: add all elements of both arrays to a `HashSet<Integer> unionSet`. Convert to array.
  - For intersection: add `nums1` to a `HashSet<Integer> set1`. Loop `nums2` and check if present in `set1`, adding matches to `intersectionSet`. Convert to array.
- **Pattern/Data Structure**: Hashing (HashSet).

## Java Solution
```java
import java.util.HashSet;
import java.util.Set;

public class SetOperationsHashing {
     * Returns a 2D array: [union, intersection].
    public static int[][] findUnionAndIntersection(int[] nums1, int[] nums2) {
        if (nums1 == null || nums2 == null) {
            return new int[2][0];
        }
        
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> unionSet = new HashSet<>();
        
        for (int num : nums1) {
            set1.add(num);
            unionSet.add(num);
        }
        
        Set<Integer> intersectionSet = new HashSet<>();
        for (int num : nums2) {
            if (set1.contains(num)) {
                intersectionSet.add(num);
            }
            unionSet.add(num);
        }
        
        int[] union = unionSet.stream().mapToInt(Integer::intValue).toArray();
        int[] intersection = intersectionSet.stream().mapToInt(Integer::intValue).toArray();
        
        return new int[][]{union, intersection};
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N + M)$ where $N$ and $M$ are the sizes of the two arrays.
- **Space Complexity**: $O(N + M)$ auxiliary space to store elements in sets.

## Interview Summary
- Detail the HashSet properties used to enforce element uniqueness.
- Note how intersection duplicates are avoided using the `intersectionSet` structure.
- Showcase standard stream conversions from Integer objects to primitive `int[]` arrays.
- Highlight the linear runtime bounds.

---

# 15. Find the Element That Appears Only Once (All Others Appear Twice)

## Why It Works
- **Intuition**: While a HashMap can solve this in linear space, we can optimize space to $O(1)$ using the properties of the bitwise XOR operator.
- **Why the Optimal Approach Works**: XOR is commutative and associative. Any number XORed with itself cancels out ($X \oplus X = 0$), and any number XORed with 0 remains unchanged ($X \oplus 0 = X$).
- **Key Observations**: XORing all numbers in the array cancels out all duplicates, leaving only the single element.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `xor = 0`.
  2. Loop through all elements in the array.
  3. Update `xor ^= num`.
  4. Return `xor`.
- **Pattern/Data Structure**: Bitwise XOR.

## Java Solution
```java
public class SingleElement {
    public static int findSingle(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }
        
        return xor;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we scan the array once.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Start by discussing the Hashing approach ($O(N)$ time, $O(N)$ space) and explain how XOR optimizes space to $O(1)$.
- Explain the key properties of XOR: $A \oplus A = 0$ and $A \oplus 0 = A$.
- Emphasize that this is a single-pass solution.
- Highlight the memory efficiency of this approach.

---

# Topic 7: Matrix

# 1. Print a Matrix in Row-Major Order

## Why It Works
- **Intuition**: A matrix is physically stored in memory in row-major order (consecutive rows placed sequentially). Printing in row-major order means visiting elements from left to right along each row, starting from the first row down to the last.
- **Why the Optimal Approach Works**: By using nested loops where the outer loop controls the row index and the inner loop controls the column index, we access elements in exactly the sequence they are stored, which is optimal for cache locality.
- **Key Observations**: Highly cache-friendly because it reads contiguous memory addresses sequentially.

## Most Efficient Approach
- **Algorithm**:
  - Run outer loop `r` from `0` to `matrix.length - 1`.
  - Run inner loop `c` from `0` to `matrix[r].length - 1`.
  - Print `matrix[r][c]`.
- **Pattern/Data Structure**: Horizontal grid scan.

## Java Solution
```java
public class RowMajor {
    public static void print(int[][] matrix) {
        if (matrix == null) {
            return;
        }
        
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                System.out.print(matrix[r][c] + " ");
            }
        }
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(R \cdot C)$ where $R$ is the number of rows and $C$ is the number of columns.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain that row-major format matches Java's representation of 2D arrays as arrays of arrays.
- Emphasize that this sequence is cache-friendly due to spatial locality.
- Highlight the $O(R \cdot C)$ time and $O(1)$ space constraints.
- Note how the code handles ragged/jagged arrays dynamically by using `matrix[r].length`.

---

# 2. Print a Matrix in Column-Major Order

## Why It Works
- **Intuition**: Printing in column-major order means traversing down column by column, visiting elements from top to bottom along each column.
- **Why the Optimal Approach Works**: By structuring our nested loops such that the outer loop controls columns and the inner loop controls rows, we print each column completely before moving to the next.
- **Key Observations**: This is less cache-friendly in Java because Java arrays are row-oriented, meaning we hop across memory addresses in each step.

## Most Efficient Approach
- **Algorithm**:
  - Assumes a rectangular matrix.
  - Run outer loop `c` from `0` to `cols - 1`.
  - Run inner loop `r` from `0` to `rows - 1`.
  - Print `matrix[r][c]`.
- **Pattern/Data Structure**: Vertical grid scan.

## Java Solution
```java
public class ColumnMajor {
    public static void print(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return;
        }
        
        int rows = matrix.length;
        int cols = matrix[0].length;
        
        for (int c = 0; c < cols; c++) {
            for (int r = 0; r < rows; r++) {
                System.out.print(matrix[r][c] + " ");
            }
        }
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(R \cdot C)$ where $R$ is rows and $C$ is columns.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Contrast column-major order with row-major order, explaining why column-major causes cache misses in row-major language runtimes like Java.
- Clarify the loop ordering choice: columns in the outer loop, rows in the inner.
- Point out the prerequisite assumption of a rectangular matrix layout.
- State the time complexity is $O(R \cdot C)$ and the space complexity is $O(1)$.

---

# 3. Find the Sum of All Elements in a Matrix

## Why It Works
- **Intuition**: Finding the sum requires accumulating every single element in the 2D array.
- **Why the Optimal Approach Works**: A linear scan of all cells adds elements to a single accumulator.
- **Key Observations**: Using a 64-bit `long` accumulator avoids integer overflow for large matrices.

## Most Efficient Approach
- **Algorithm**:
  - Initialize `totalSum = 0`.
  - Traverse the matrix in row-major order.
  - Add each element to `totalSum`.
  - Return `totalSum`.
- **Pattern/Data Structure**: Row-major accumulator.

## Java Solution
```java
public class MatrixSum {
    public static long sum(int[][] matrix) {
        if (matrix == null) {
            return 0;
        }
        
        long totalSum = 0;
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                totalSum += matrix[r][c];
            }
        }
        
        return totalSum;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(R \cdot C)$ where $R$ is rows and $C$ is columns.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Present this as a simple reduction operation over the 2D grid.
- Detail why row-major traversal is chosen for cache locality benefits.
- Emphasize the use of a 64-bit `long` to protect against integer overflows.
- Note how the code handles ragged arrays gracefully.

---

# 4. Find the Transpose of a Matrix

## Why It Works
- **Intuition**: Transposing a matrix flips it over its diagonal, switching row and column indices. The element at `[r][c]` moves to `[c][r]`.
- **Why the Optimal Approach Works**: By allocating a new matrix with inverted dimensions (`cols x rows`) and populating each cell directly, we perform a clean copy.
- **Key Observations**: For a square matrix, transposing can be done in-place by swapping `matrix[i][j]` with `matrix[j][i]` for all `j > i`. For rectangular matrices, a new matrix must be returned.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize a result matrix `result` of size `cols x rows`.
  2. Iterate `r` from `0` to `rows - 1` and `c` from `0` to `cols - 1`.
  3. Set `result[c][r] = matrix[r][c]`.
  4. Return `result`.
- **Pattern/Data Structure**: Matrix index mapping.

## Java Solution
```java
public class MatrixTranspose {
    public static int[][] transpose(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return new int[0][0];
        }
        
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] result = new int[cols][rows];
        
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                result[c][r] = matrix[r][c];
            }
        }
        
        return result;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(R \cdot C)$ to copy all elements.
- **Space Complexity**: $O(R \cdot C)$ to allocate the transposed output matrix.

## Interview Summary
- Define the transpose operation mathematically: $A^T_{c,r} = A_{r,c}$.
- Distinguish between in-place transposition (square matrices only, $O(1)$ space) and out-of-place transposition (general rectangular matrices, $O(R \cdot C)$ space).
- Showcase row-major memory access patterns for the input matrix.
- Highlight the inversion of dimensions in the output matrix.

---

# 5. Print the Diagonal Elements of a Matrix

## Why It Works
- **Intuition**:
  - Primary diagonal elements have matching row and column indices: `matrix[i][i]`.
  - Secondary diagonal elements have indices that sum to $N-1$: `matrix[i][n - 1 - i]`.
- **Why the Optimal Approach Works**: By using a single loop index `i` from `0` to `N-1`, we can print both diagonals in a single pass, avoiding nested loops.
- **Key Observations**: This assumes a square matrix layout.

## Most Efficient Approach
- **Algorithm**:
  - Iterate `i` from `0` to `N - 1`.
  - Print primary element: `matrix[i][i]`.
  - Print secondary element: `matrix[i][N - 1 - i]`.
- **Pattern/Data Structure**: Single-loop diagonal traversal.

## Java Solution
```java
public class MatrixDiagonals {
    public static void printDiagonals(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix.length != matrix[0].length) {
            return;
        }
        
        int n = matrix.length;
        
        System.out.print("Primary Diagonal: ");
        for (int i = 0; i < n; i++) {
            System.out.print(matrix[i][i] + " ");
        }
        System.out.println();
        
        System.out.print("Secondary Diagonal: ");
        for (int i = 0; i < n; i++) {
            System.out.print(matrix[i][n - 1 - i] + " ");
        }
        System.out.println();
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ where $N$ is the matrix dimension size, as we make two linear loops of size $N$.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Point out that diagonal coordinates follow simple mathematical equations: $row = col$ for primary, and $row + col = N - 1$ for secondary.
- Explain why a single loop index `i` is optimal, avoiding the $O(N^2)$ brute-force check.
- State the assumption that the input matrix must be square.
- Highlight the $O(N)$ time and $O(1)$ space profiles.

---

# 6. Search an Element in a Row-wise and Column-wise Sorted Matrix

## Why It Works
- **Intuition**: Starting from the top-right corner, values decrease to the left and increase downwards.
- **Why the Optimal Approach Works**: By evaluating `matrix[r][c]` against the target, we can eliminate either a row or a column at each step, ensuring a linear scan.
- **Key Observations**: Starting at the top-left does not work because both options (right/down) increase values, making decisions ambiguous.

## Most Efficient Approach
- **Algorithm**:
  1. Start at `r = 0` and `c = cols - 1`.
  2. While `r < rows` and `c >= 0`:
     - If `matrix[r][c] == target`, return `true`.
     - If `matrix[r][c] > target`, decrement `c` (move left).
     - Else, increment `r` (move down).
  3. Return `false`.
- **Pattern/Data Structure**: Staircase search (binary search tree-like navigation).

## Java Solution
```java
public class SearchSortedMatrix {
    public static boolean search(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        
        int r = 0;
        int c = matrix[0].length - 1; // Start at top-right corner
        
        while (r < matrix.length && c >= 0) {
            if (matrix[r][c] == target) {
                return true;
            } else if (matrix[r][c] > target) {
                c--; // Target is smaller, eliminate current column
            } else {
                r++; // Target is larger, eliminate current row
            }
        }
        
        return false;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(R + C)$ where $R$ is rows and $C$ is columns.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Present this as a "Staircase Search".
- Explain the choice of top-right or bottom-left corners as start coordinates.
- Contrast with binary searching each row ($O(R \log C)$) or brute force ($O(R \cdot C)$).
- Highlight the linear $O(R + C)$ worst-case complexity.

---

# 7. Print the Boundary Elements of a Matrix

## Why It Works
- **Intuition**: Boundary elements reside in the first row, last column, last row, and first column.
- **Why the Optimal Approach Works**: By using four separate loops, we print the edges clockwise.
- **Key Observations**: We must be careful not to print corner elements twice. Single-row or single-column matrices require boundary guard conditions to prevent duplicate outputs.

## Most Efficient Approach
- **Algorithm**:
  1. Print the first row from left to right.
  2. Print the last column from top to bottom (excluding corner).
  3. If rows $> 1$, print the last row from right to left (excluding corners).
  4. If cols $> 1$, print the first column from bottom to top (excluding corners).
- **Pattern/Data Structure**: Perimeter traversal.

## Java Solution
```java
public class MatrixBoundary {
    public static void printBoundary(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            return;
        }
        
        int rows = matrix.length;
        int cols = matrix[0].length;
        
        // 1. Print first row
        for (int i = 0; i < cols; i++) {
            System.out.print(matrix[0][i] + " ");
        }
        
        // 2. Print last column (excluding top-right corner)
        for (int i = 1; i < rows; i++) {
            System.out.print(matrix[i][cols - 1] + " ");
        }
        
        // 3. Print last row (excluding bottom-right corner, if applicable)
        if (rows > 1) {
            for (int i = cols - 2; i >= 0; i--) {
                System.out.print(matrix[rows - 1][i] + " ");
            }
        }
        
        // 4. Print first column (excluding corners, if applicable)
        if (cols > 1) {
            for (int i = rows - 2; i > 0; i--) {
                System.out.print(matrix[i][0] + " ");
            }
        }
        System.out.println();
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(R + C)$ since we only traverse the outer perimeter of the matrix.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain the perimeter partitioning strategy.
- Detail why the conditions `rows > 1` and `cols > 1` are critical to avoid duplicate prints in single-row/single-column matrices.
- Highlight the $O(R + C)$ time complexity.
- Mention that this requires $O(1)$ extra space.

---

# 8. Check if a Matrix is Symmetric

## Why It Works
- **Intuition**: A matrix is symmetric if it is equal to its transpose, meaning `matrix[r][c] == matrix[c][r]` for all coordinates.
- **Why the Optimal Approach Works**: By checking values across the main diagonal (`c = r + 1` onwards) in a square matrix, we can verify symmetry in half the operations of a full scan.
- **Key Observations**: The matrix must be square.

## Most Efficient Approach
- **Algorithm**:
  1. Check if `matrix.length != matrix[0].length`. If so, return `false`.
  2. Iterate `r` from `0` to `n - 1`.
  3. Iterate `c` from `r + 1` to `n - 1`.
  4. If `matrix[r][c] != matrix[c][r]`, return `false`.
  5. Return `true`.
- **Pattern/Data Structure**: Upper-triangular matrix scan.

## Java Solution
```java
public class SymmetricMatrix {
    public static boolean isSymmetric(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix.length != matrix[0].length) {
            return false;
        }
        
        int n = matrix.length;
        
        // Only scan the upper triangle of the matrix
        for (int r = 0; r < n; r++) {
            for (int c = r + 1; c < n; c++) {
                if (matrix[r][c] != matrix[c][r]) {
                    return false;
                }
            }
        }
        
        return true;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N^2)$ in the worst case (checks $\frac{N(N-1)}{2}$ cells).
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Define symmetric matrices ($A = A^T$).
- Explain how checking only the upper triangle (`c > r`) halves the total comparisons.
- Emphasize checking square dimensions at the start.
- Highlight the $O(1)$ space complexity.

---

# 9. Rotate a Matrix by 90 Degrees (Clockwise/Counter-Clockwise)

## Why It Works
- **Intuition**:
  - Rotate Clockwise by 90 degrees: Transpose the matrix first, then reverse each row.
  - Rotate Counter-clockwise by 90 degrees: Transpose the matrix first, then reverse each column (top-to-bottom).
- **Why the Optimal Approach Works**: This double-step logic achieves the rotation in-place without using extra grid buffers.
- **Key Observations**: This assumes a square matrix.

## Most Efficient Approach
- **Algorithm**:
  - `rotateClockwise`:
    1. Transpose: swap `matrix[r][c]` and `matrix[c][r]` for `c > r`.
    2. Reverse rows: for each row, swap elements from both ends.
  - `rotateCounterClockwise`:
    1. Transpose: swap `matrix[r][c]` and `matrix[c][r]` for `c > r`.
    2. Reverse columns: for each column `c`, swap elements from top to bottom.
- **Pattern/Data Structure**: In-place double reversal.

## Java Solution
```java
public class RotateMatrix {
    public static void rotateClockwise(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix.length != matrix[0].length) {
            return;
        }
        
        int n = matrix.length;
        
        // Step 1: Transpose
        for (int r = 0; r < n; r++) {
            for (int c = r + 1; c < n; c++) {
                swap(matrix, r, c, c, r);
            }
        }
        
        // Step 2: Reverse each row
        for (int r = 0; r < n; r++) {
            int start = 0;
            int end = n - 1;
            while (start < end) {
                int temp = matrix[r][start];
                matrix[r][start] = matrix[r][end];
                matrix[r][end] = temp;
                start++;
                end--;
            }
        }
    }

    public static void rotateCounterClockwise(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix.length != matrix[0].length) {
            return;
        }
        
        int n = matrix.length;
        
        // Step 1: Transpose
        for (int r = 0; r < n; r++) {
            for (int c = r + 1; c < n; c++) {
                swap(matrix, r, c, c, r);
            }
        }
        
        // Step 2: Reverse each column
        for (int c = 0; c < n; c++) {
            int start = 0;
            int end = n - 1;
            while (start < end) {
                int temp = matrix[start][c];
                matrix[start][c] = matrix[end][c];
                matrix[end][c] = temp;
                start++;
                end--;
            }
        }
    }

    private static void swap(int[][] matrix, int r1, int c1, int r2, int c2) {
        int temp = matrix[r1][c1];
        matrix[r1][c1] = matrix[r2][c2];
        matrix[r2][c2] = temp;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N^2)$ to process all elements.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Present the transpose-and-reverse method as the clean standard for in-place rotations.
- Walk through the clockwise vs. counter-clockwise transposition steps.
- Explain the index mapping swaps.
- State the time complexity is $O(N^2)$ and the space complexity is $O(1)$.

---

# 10. Print a Matrix in Spiral Order

## Why It Works
- **Intuition**: Spiral order traverses layer-by-layer, moving inward from the boundaries.
- **Why the Optimal Approach Works**: By tracking four boundaries (`top`, `bottom`, `left`, `right`) and shrinking them after completing each side of a layer, we visit all elements in a spiral pattern.
- **Key Observations**: Boundary checks must be re-evaluated before traversing bottom-to-left and left-to-top to avoid duplicate prints in single-row/single-column paths.

## Most Efficient Approach
- **Algorithm**:
  - Initialize boundaries: `top = 0`, `bottom = rows - 1`, `left = 0`, `right = cols - 1`.
  - While `top <= bottom && left <= right`:
    1. Print from `left` to `right` along `top`. Increment `top`.
    2. Print from `top` to `bottom` along `right`. Decrement `right`.
    3. If `top <= bottom`, print from `right` to `left` along `bottom`. Decrement `bottom`.
    4. If `left <= right`, print from `bottom` to `top` along `left`. Increment `left`.
- **Pattern/Data Structure**: Boundary contraction traversal.

## Java Solution
```java
import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return result;
        }
        
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;
        
        while (top <= bottom && left <= right) {
            // 1. Move right
            for (int i = left; i <= right; i++) {
                result.add(matrix[top][i]);
            }
            top++;
            
            // 2. Move down
            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }
            right--;
            
            // 3. Move left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.add(matrix[bottom][i]);
                }
                bottom--;
            }
            
            // 4. Move up
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
                left++;
            }
        }
        
        return result;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(R \cdot C)$ to visit all elements.
- **Space Complexity**: $O(1)$ auxiliary space (ignoring the output list).

## Interview Summary
- Detail the boundary contraction strategy using `top`, `bottom`, `left`, and `right` variables.
- Explain the necessity of the inner `if (top <= bottom)` and `if (left <= right)` checks to handle non-square matrices correctly without duplicate prints.
- Highlight the $O(R \cdot C)$ time complexity.
- Mention that this requires $O(1)$ extra space.

---

# 11. Find the Sum of Each Row and Each Column of a Matrix

## Why It Works
- **Intuition**: We want to compute individual sums for each row and column.
- **Why the Optimal Approach Works**: A single nested loop visits each cell `(r, c)` once, adding its value to both the row accumulator at index `r` and the column accumulator at index `c`.
- **Key Observations**: This requires allocating arrays of sizes `R` and `C` to store the output values.

## Most Efficient Approach
- **Algorithm**:
  1. Allocate arrays `rowSums` of size `rows` and `colSums` of size `cols`.
  2. Loop `r` from `0` to `rows - 1` and `c` from `0` to `cols - 1`.
  3. Accumulate: `rowSums[r] += matrix[r][c]` and `colSums[c] += matrix[r][c]`.
  4. Print or return the sum arrays.
- **Pattern/Data Structure**: Parallel accumulation.

## Java Solution
```java
public class RowColSums {
    public static void computeSums(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return;
        }
        
        int rows = matrix.length;
        int cols = matrix[0].length;
        
        int[] rowSums = new int[rows];
        int[] colSums = new int[cols];
        
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                rowSums[r] += matrix[r][c];
                colSums[c] += matrix[r][c];
            }
        }
        
        // Print results
        System.out.print("Row Sums: ");
        for (int sum : rowSums) {
            System.out.print(sum + " ");
        }
        System.out.println();
        
        System.out.print("Column Sums: ");
        for (int sum : colSums) {
            System.out.print(sum + " ");
        }
        System.out.println();
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(R \cdot C)$ to process all cells.
- **Space Complexity**: $O(R + C)$ auxiliary space to allocate the sum arrays.

## Interview Summary
- Explain that we compute row and column sums simultaneously in a single pass.
- Highlight the space trade-off: allocating $O(R + C)$ memory for accumulator buckets.
- Point out that this is optimal since every cell must be visited.
- State the time complexity is $O(R \cdot C)$ and the space complexity is $O(R + C)$.

---

# 12. Check if Two Matrices are Equal

## Why It Works
- **Intuition**: Two matrices are equal if they have matching dimensions and identical values at corresponding cells.
- **Why the Optimal Approach Works**: By validating dimensions first, we can immediately reject matrices that cannot match. A cell-by-cell comparison then verifies equality with early-exit.
- **Key Observations**: Checking null states prevents NullPointerExceptions.

## Most Efficient Approach
- **Algorithm**:
  1. Compare matrix references. If equal, return `true`.
  2. If either is null or dimensions differ, return `false`.
  3. Loop through all indices. If `m1[r][c] != m2[r][c]`, return `false`.
  4. Return `true`.
- **Pattern/Data Structure**: Parallel cell comparison.

## Java Solution
```java
public class MatrixEquality {
    public static boolean areEqual(int[][] m1, int[][] m2) {
        if (m1 == m2) return true;
        if (m1 == null || m2 == null) return false;
        if (m1.length != m2.length) return false;
        
        for (int r = 0; r < m1.length; r++) {
            if (m1[r] == null || m2[r] == null) {
                return false;
            }
            if (m1[r].length != m2[r].length) {
                return false; // Row length mismatch (supports jagged grids)
            }
            for (int c = 0; c < m1[r].length; c++) {
                if (m1[r][c] != m2[r][c]) {
                    return false;
                }
            }
        }
        
        return true;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(R \cdot C)$ worst case. Can be $O(1)$ if dimensions mismatch.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Start by checking array references and dimensions.
- Mention that this solution supports jagged matrices by checking individual row lengths `m1[r].length != m2[r].length`.
- Highlight the early-exit check to optimize runtime.
- State the space complexity is $O(1)$.

---

# 13. Multiply Two Matrices

## Why It Works
- **Intuition**: Matrix multiplication $A \times B$ is defined if the number of columns in $A$ equals the number of rows in $B$.
- **Why the Optimal Approach Works**: By calculating the dot product of rows from $A$ and columns from $B$, we construct each cell in the result matrix.
- **Key Observations**: Dimension checks at the start prevent out-of-bounds errors.

## Most Efficient Approach
- **Algorithm**:
  1. If `a[0].length != b.length`, throw an exception.
  2. Initialize result matrix `c` of size `a.length x b[0].length`.
  3. Loop `i` from `0` to `rowsA - 1`.
  4. Loop `j` from `0` to `colsB - 1`.
  5. Loop `k` from `0` to `colsA - 1`.
     - Update `c[i][j] += a[i][k] * b[k][j]`.
  6. Return `c`.
- **Pattern/Data Structure**: Matrix dot product.

## Java Solution
```java
public class MatrixMultiplication {
    public static int[][] multiply(int[][] a, int[][] b) {
        if (a == null || b == null || a.length == 0 || b.length == 0) {
            throw new IllegalArgumentException("Matrices must not be null or empty");
        }
        if (a[0].length != b.length) {
            throw new IllegalArgumentException("Inner dimensions must match for multiplication");
        }
        
        int rA = a.length;
        int cA = a[0].length;
        int cB = b[0].length;
        int[][] c = new int[rA][cB];
        
        for (int i = 0; i < rA; i++) {
            for (int j = 0; j < cB; j++) {
                for (int k = 0; k < cA; k++) {
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        
        return c;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(R_A \cdot C_A \cdot C_B)$ where $R_A$ is rows in $A$, $C_A$ is columns in $A$, and $C_B$ is columns in $B$.
- **Space Complexity**: $O(R_A \cdot C_B)$ to allocate the output matrix.

## Interview Summary
- State the necessary condition for matrix multiplication.
- Explain the role of the three nested loops.
- Highlight the memory complexity of allocating the result matrix.
- Discuss how caching could be optimized by reordering loops (e.g., `i-k-j` traversal to improve spatial locality).

---

# 14. Find the Maximum Element in Each Row of a Matrix

## Why It Works
- **Intuition**: Scanning each row independently and keeping track of the largest value seen yields the row maximums.
- **Why the Optimal Approach Works**: By using a separate loop for each row, we isolate the search, ensuring a linear scan.
- **Key Observations**: Start row checks with `Integer.MIN_VALUE` to handle negative numbers correctly.

## Most Efficient Approach
- **Algorithm**:
  1. Allocate an array `maxValues` of size `rows`.
  2. For each row `r`:
     - Initialize `max = Integer.MIN_VALUE`.
     - For each column `c`, update `max = Math.max(max, matrix[r][c])`.
     - Set `maxValues[r] = max`.
  3. Return `maxValues`.
- **Pattern/Data Structure**: Row-level reduction.

## Java Solution
```java
public class RowMax {
    public static int[] findRowMax(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            return new int[0];
        }
        
        int[] maxValues = new int[matrix.length];
        
        for (int r = 0; r < matrix.length; r++) {
            int max = Integer.MIN_VALUE;
            for (int c = 0; c < matrix[r].length; c++) {
                if (matrix[r][c] > max) {
                    max = matrix[r][c];
                }
            }
            maxValues[r] = max;
        }
        
        return maxValues;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(R \cdot C)$ to visit all elements.
- **Space Complexity**: $O(R)$ to store the result array.

## Interview Summary
- Explain that we scan each row sequentially.
- Explain the choice of `Integer.MIN_VALUE` initialization.
- State the time complexity is $O(R \cdot C)$ and the space complexity is $O(R)$ to store results.
- Mention that this also supports jagged matrices.

---

# 15. Set Matrix Row and Column to Zero If an Element is Zero

## Why It Works
- **Intuition**: We want to set entire rows and columns to zero if they contain any zero elements. Rather than allocating $O(R \cdot C)$ extra space, we can reuse the first row and first column of the matrix itself as markers.
- **Why the Optimal Approach Works**: Using the first row and column as tracking buffers allows us to solve the problem in $O(1)$ auxiliary space.
- **Key Observations**: We must use two boolean variables (`firstRowZero`, `firstColZero`) to track if the first row and first column themselves should be zeroed out at the very end.

## Most Efficient Approach
- **Algorithm**:
  1. Scan the first row and first column to set `firstRowZero` and `firstColZero` flags.
  2. Use the first row and column as markers: if `matrix[r][c] == 0`, set `matrix[r][0] = 0` and `matrix[0][c] = 0`.
  3. Update inner cells based on markers.
  4. Zero out the first row and column based on the initial flags if needed.
- **Pattern/Data Structure**: In-place matrix markers.

## Java Solution
```java
public class SetMatrixZeroes {
    public static void setZeroes(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return;
        }
        
        int rows = matrix.length;
        int cols = matrix[0].length;
        
        boolean firstRowZero = false;
        boolean firstColZero = false;
        
        // 1. Check if first row has any zeroes
        for (int c = 0; c < cols; c++) {
            if (matrix[0][c] == 0) {
                firstRowZero = true;
                break;
            }
        }
        
        // 2. Check if first column has any zeroes
        for (int r = 0; r < rows; r++) {
            if (matrix[r][0] == 0) {
                firstColZero = true;
                break;
            }
        }
        
        // 3. Use first row and column as markers for the rest of the matrix
        for (int r = 1; r < rows; r++) {
            for (int c = 1; c < cols; c++) {
                if (matrix[r][c] == 0) {
                    matrix[r][0] = 0;
                    matrix[0][c] = 0;
                }
            }
        }
        
        // 4. Zero out cells based on markers
        for (int r = 1; r < rows; r++) {
            for (int c = 1; c < cols; c++) {
                if (matrix[r][0] == 0 || matrix[0][c] == 0) {
                    matrix[r][c] = 0;
                }
            }
        }
        
        // 5. Zero out first row if flag is true
        if (firstRowZero) {
            for (int c = 0; c < cols; c++) {
                matrix[0][c] = 0;
            }
        }
        
        // 6. Zero out first column if flag is true
        if (firstColZero) {
            for (int r = 0; r < rows; r++) {
                matrix[r][0] = 0;
            }
        }
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(R \cdot C)$ to scan and update the matrix.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Present this as the optimal $O(1)$ space solution.
- Contrast with naive approaches using $O(R \cdot C)$ space (matrix copy) or $O(R + C)$ space (boolean arrays for rows and columns).
- Detail why the first row and column can be reused as markers.
- Explain the necessity of separate tracking flags for the first row and column to avoid corrupting the markers.

---

# Topic 8: Prefix Sum

# 1. Build a Prefix Sum Array from a Given Array

## Why It Works
- **Intuition**: A prefix sum array accumulates values sequentially, where the element at index `i` stores the sum of all elements from index `0` to `i`.
- **Why the Optimal Approach Works**: By using the recurrence relation `prefix[i] = prefix[i-1] + nums[i]`, we can compute all prefix sums in a single pass, avoiding redundant additions.
- **Key Observations**: This precomputation serves as the base layer for $O(1)$ range sum query optimizations.

## Most Efficient Approach
- **Algorithm**:
  1. Allocate an array `prefix` of size $N$.
  2. Set `prefix[0] = nums[0]`.
  3. Loop `i` from `1` to `N-1`.
  4. Update `prefix[i] = prefix[i-1] + nums[i]`.
  5. Return `prefix`.
- **Pattern/Data Structure**: Linear recurrence.

## Java Solution
```java
public class PrefixSumBuilder {
    public static int[] build(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new int[0];
        }
        
        int[] prefix = new int[nums.length];
        prefix[0] = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        
        return prefix;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we traverse the array once.
- **Space Complexity**: $O(N)$ to allocate the prefix sum array.

## Interview Summary
- Explain the core recurrence relation: `prefix[i] = prefix[i - 1] + nums[i]`.
- Detail how precomputing this array enables subsequent query optimizations.
- Highlight the $O(N)$ time and space profiles.
- Note that this handles negative numbers and zeroes automatically.

---

# 2. Find the Sum of Elements in a Given Range [L, R] Using Prefix Sum

## Why It Works
- **Intuition**: The sum of elements between indices $L$ and $R$ can be derived by taking the total sum from $0$ to $R$ and subtracting the sum from $0$ to $L-1$.
- **Why the Optimal Approach Works**: Mathematically, $S(L, R) = \sum_{i=L}^{R} nums[i] = prefix[R] - prefix[L - 1]$. Since these values are precomputed, we resolve the query in $O(1)$ time.
- **Key Observations**: If $L = 0$, the sum is simply `prefix[R]`, avoiding array index out-of-bounds.

## Most Efficient Approach
- **Algorithm**:
  - If $L = 0$, return `prefix[R]`.
  - Else, return `prefix[R] - prefix[L - 1]`.
- **Pattern/Data Structure**: Difference of prefix sums.

## Java Solution
```java
public class RangeSum {
    public static int getSum(int[] prefix, int L, int R) {
        if (prefix == null || L > R || L < 0 || R >= prefix.length) {
            throw new IllegalArgumentException("Invalid query range indices");
        }
        
        if (L == 0) {
            return prefix[R];
        }
        return prefix[R] - prefix[L - 1];
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(1)$ to answer each query.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Present the query formula: $Sum(L, R) = Prefix[R] - Prefix[L - 1]$.
- Emphasize the boundary guard check for the $L = 0$ case.
- Contrast with naive loop-based summing ($O(N)$ per query) to demonstrate query performance gains.
- Highlight the constant $O(1)$ query runtime.

---

# 3. Find the Equilibrium Index of an Array (Left Sum = Right Sum)

## Why It Works
- **Intuition**: An equilibrium index partition splits the array such that elements to the left sum up to elements to the right.
- **Why the Optimal Approach Works**: By building a prefix sum array first, we can find the left sum at index `i` as `prefix[i-1]`, and the right sum as `totalSum - prefix[i]` in $O(1)$ time.
- **Key Observations**: This generalizes equilibrium checks to a single linear sweep after precomputation.

## Most Efficient Approach
- **Algorithm**:
  1. Build a prefix sum array `prefix`.
  2. Set `totalSum = prefix[N - 1]`.
  3. Loop through indices `i`.
  4. Compare `leftSum = (i == 0) ? 0 : prefix[i - 1]` with `rightSum = totalSum - prefix[i]`.
  5. Return `i` if they match.
  6. Return `-1` if no equilibrium point exists.
- **Pattern/Data Structure**: Prefix Sum partitioning.

## Java Solution
```java
public class EquilibriumIndex {
    public static int findEquilibrium(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        
        int n = nums.length;
        int[] prefix = new int[n];
        prefix[0] = nums[0];
        
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        
        int totalSum = prefix[n - 1];
        
        for (int i = 0; i < n; i++) {
            int leftSum = (i == 0) ? 0 : prefix[i - 1];
            int rightSum = totalSum - prefix[i];
            
            if (leftSum == rightSum) {
                return i;
            }
        }
        
        return -1;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we perform two linear passes (one to build prefix, one to search).
- **Space Complexity**: $O(N)$ space for the prefix sum array. (Note: Can be optimized to $O(1)$ space by using a scalar accumulator, but prefix sum array highlights the pattern).

## Interview Summary
- Detail how `prefix` values yield left and right sums in constant time.
- Discuss the boundary cases where equilibrium is at the first index (left sum is 0) or last index (right sum is 0).
- Highlight the $O(N)$ time complexity.
- Mention that if memory is tight, we can optimize space to $O(1)$ by using a single variable `totalSum` instead of the prefix array.

---

# 4. Count the Number of Subarrays with a Sum Equal to Zero

## Why It Works
- **Intuition**: If two different indices have the exact same prefix sum, the sum of elements between them must be 0.
- **Why the Optimal Approach Works**: By using a HashMap to count how many times each prefix sum has appeared, we can add the count of previous matching sums to our result whenever we see the prefix sum again.
- **Key Observations**: Initializing the map with `(0, 1)` handles subarrays starting at index 0.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `currSum = 0` and `count = 0`.
  2. Initialize `Map<Integer, Integer> map` and put `(0, 1)`.
  3. Loop through elements. Update `currSum += num`.
  4. If `map` contains `currSum`, add its frequency count to `count`.
  5. Increment the count of `currSum` in the map.
  6. Return `count`.
- **Pattern/Data Structure**: Prefix Sum + Hashing.

## Java Solution
```java
import java.util.HashMap;
import java.util.Map;

public class ZeroSumSubarraysCount {
    public static int count(int[] nums) {
        if (nums == null) {
            return 0;
        }
        
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // Base case: prefix sum of 0 appears once initially
        
        int currSum = 0;
        int count = 0;
        
        for (int num : nums) {
            currSum += num;
            
            if (map.containsKey(currSum)) {
                count += map.get(currSum);
            }
            
            map.put(currSum, map.getOrDefault(currSum, 0) + 1);
        }
        
        return count;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ because map operations run in $O(1)$ average time.
- **Space Complexity**: $O(N)$ to store prefix sums in the map.

## Interview Summary
- Explain the key mathematical condition: if `PrefixSum[j] == PrefixSum[i]`, then `Sum(i+1, j) = 0`.
- Detail the purpose of the base case `(0, 1)` in the map.
- Highlight the use of the map to count frequencies, adding counts to the total count of zero-sum subarrays.
- State the time complexity is $O(N)$ and the space complexity is $O(N)$.

---

# 5. Count the Number of Subarrays with a Sum Equal to K

## Why It Works
- **Intuition**: If the sum of a subarray ending at index `j` is `K`, then `prefix[j] - prefix[i] = K` where `i` is a previous index. This translates to `prefix[i] = prefix[j] - K`.
- **Why the Optimal Approach Works**: By using a HashMap to store the frequencies of prefix sums, we can check if `currSum - K` exists in the map at each step, and add its frequency count to our result.
- **Key Observations**: This is a generalization of the zero-sum counting pattern.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `currSum = 0` and `count = 0`.
  2. Initialize `Map<Integer, Integer> map` and put `(0, 1)`.
  3. Loop through elements. Update `currSum += num`.
  4. If `map` contains `currSum - k`, add its frequency count to `count`.
  5. Increment the count of `currSum` in the map.
  6. Return `count`.
- **Pattern/Data Structure**: Prefix Sum + Hashing.

## Java Solution
```java
import java.util.HashMap;
import java.util.Map;

public class SubarraysWithSumK {
    public static int count(int[] nums, int k) {
        if (nums == null) {
            return 0;
        }
        
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // Base case
        
        int currSum = 0;
        int count = 0;
        
        for (int num : nums) {
            currSum += num;
            
            if (map.containsKey(currSum - k)) {
                count += map.get(currSum - k);
            }
            
            map.put(currSum, map.getOrDefault(currSum, 0) + 1);
        }
        
        return count;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ because map operations run in $O(1)$ average time.
- **Space Complexity**: $O(N)$ to store prefix sums in the map.

## Interview Summary
- Present the prefix equation: `prefix[i] = prefix[j] - K`.
- Detail the base case `(0, 1)` initialization.
- Explain why this hashing approach is preferred over brute-force nested loops ($O(N^2)$).
- State the time complexity is $O(N)$ and the space complexity is $O(N)$.

---

# 6. Find the Maximum Sum of a Subarray of Fixed Size Using Prefix Sum

## Why It Works
- **Intuition**: For a fixed window size $K$, the sum of any subarray starting at index `i` is `prefix[i + K - 1] - prefix[i - 1]` (or `prefix[K - 1]` if `i = 0`).
- **Why the Optimal Approach Works**: Precomputing the prefix sum array allows us to evaluate the sum of each window of size $K$ in $O(1)$ time, yielding the maximum sum.
- **Key Observations**: This is an application of prefix sums to sliding window problems.

## Most Efficient Approach
- **Algorithm**:
  1. Build a prefix sum array `prefix`.
  2. Initialize `maxSum = prefix[k - 1]`.
  3. Loop `i` from `1` to `N - k`.
  4. Calculate `currSum = prefix[i + k - 1] - prefix[i - 1]`.
  5. Update `maxSum = Math.max(maxSum, currSum)`.
  6. Return `maxSum`.
- **Pattern/Data Structure**: Prefix Sum range calculation.

## Java Solution
```java
public class MaxSubarrayFixedSize {
    public static int findMaxSum(int[] nums, int k) {
        if (nums == null || nums.length < k || k <= 0) {
            throw new IllegalArgumentException("Invalid window parameters");
        }
        
        int n = nums.length;
        int[] prefix = new int[n];
        prefix[0] = nums[0];
        
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        
        int maxSum = prefix[k - 1]; // First window sum [0 to k-1]
        
        for (int i = 1; i <= n - k; i++) {
            int currSum = prefix[i + k - 1] - prefix[i - 1];
            maxSum = Math.max(maxSum, currSum);
        }
        
        return maxSum;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we build the prefix sum and iterate through the windows.
- **Space Complexity**: $O(N)$ space to store prefix sums. (Note: Can be optimized to $O(1)$ space using a sliding window sum variable, but the prefix sum implementation is standard for demonstration).

## Interview Summary
- Show how prefix sums derive subarray sums in constant time.
- Emphasize range validation checks at the start of the function.
- Detail the index offsets: the window of size $K$ ending at index `j` starts at `j - K + 1`.
- State the time complexity is $O(N)$ and the space complexity is $O(N)$.

---

# 7. Check If an Array Can Be Split into Two Parts with Equal Sum

## Why It Works
- **Intuition**: If an array can be split into two parts with equal sum, the sum of each part must be exactly `totalSum / 2`.
- **Why the Optimal Approach Works**: By calculating the total sum first, we can check if there is a prefix sum that equals `totalSum / 2`. If one exists, the remaining elements must also sum to `totalSum / 2`, proving that a valid split point exists.
- **Key Observations**: If the total sum is odd, it is impossible to partition the array into two integer equal sums.

## Most Efficient Approach
- **Algorithm**:
  1. Calculate the `totalSum` of the array.
  2. If `totalSum` is odd, return `false`.
  3. Set `target = totalSum / 2`.
  4. Iterate through the array, accumulating a running `currSum`.
  5. If `currSum == target` at any point, return `true`.
  6. Return `false` if the loop ends.
- **Pattern/Data Structure**: Prefix sum partition logic.

## Java Solution
```java
public class EqualSumSplit {
    public static boolean canSplit(int[] nums) {
        if (nums == null || nums.length < 2) {
            return false;
        }
        
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        
        // If total sum is odd, it cannot be divided into two equal integer halves
        if (totalSum % 2 != 0) {
            return false;
        }
        
        long target = totalSum / 2;
        long currSum = 0;
        
        for (int num : nums) {
            currSum += num;
            if (currSum == target) {
                return true; // Found partition index
            }
        }
        
        return false;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we perform two sequential passes (one to sum, one to search).
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain that split partitions require left and right halves to equal `totalSum / 2`.
- Point out the odd-sum parity optimization check at the top.
- Detail why this approach is highly efficient, running in constant space.
- Highlight the linear time complexity.

---

# 8. Find the Running Sum of an Array

## Why It Works
- **Intuition**: Running sum is equivalent to prefix sum, where `nums[i]` is replaced by the sum of elements from index `0` to `i`.
- **Why the Optimal Approach Works**: By updating the elements of the input array in-place, we can compute the running sums without allocating any extra memory.
- **Key Observations**: Using the recurrence relation `nums[i] = nums[i] + nums[i-1]` resolves the values sequentially.

## Most Efficient Approach
- **Algorithm**:
  - Loop `i` from `1` to `N-1`.
  - Update `nums[i] += nums[i - 1]`.
  - Return `nums`.
- **Pattern/Data Structure**: In-place running sum.

## Java Solution
```java
public class RunningSum {
    public static int[] runningSum(int[] nums) {
        if (nums == null || nums.length == 0) {
            return nums;
        }
        
        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1]; // Accumulate in-place
        }
        
        return nums;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we traverse the array of size $N$ once.
- **Space Complexity**: $O(1)$ auxiliary space as the array is updated in-place.

## Interview Summary
- Explain the in-place array updates that avoid extra memory allocations.
- Highlight the simplicity of the recurrence loop.
- Discuss how this serves as the foundation for prefix sum query optimizations.
- State the time complexity is $O(N)$ and the space complexity is $O(1)$.

---

# 9. Answer Multiple Range-Sum Queries Efficiently Using Prefix Sum

## Why It Works
- **Intuition**: If we precompute a prefix sum array once, we can answer any subsequent range sum query $[L, R]$ in $O(1)$ time by evaluating the difference `prefix[R] - prefix[L - 1]`.
- **Why the Optimal Approach Works**: The query operation involves a single subtraction, reducing the time complexity of queries from linear to constant.
- **Key Observations**: A class-based structure caches the precomputed array for future query calls.

## Most Efficient Approach
- **Algorithm**:
  - Constructor: allocate and build a `prefix` array from the input.
  - Query method: evaluate and return `L == 0 ? prefix[R] : prefix[R] - prefix[L - 1]`.
- **Pattern/Data Structure**: Prefix Sum query caching.

## Java Solution
```java
public class RangeSumQueries {
    private final int[] prefix;

    public RangeSumQueries(int[] nums) {
        if (nums == null || nums.length == 0) {
            this.prefix = new int[0];
        } else {
            this.prefix = new int[nums.length];
            this.prefix[0] = nums[0];
            for (int i = 1; i < nums.length; i++) {
                this.prefix[i] = this.prefix[i - 1] + nums[i];
            }
        }
    }

    public int query(int L, int R) {
        if (prefix.length == 0 || L > R || L < 0 || R >= prefix.length) {
            throw new IllegalArgumentException("Query indices out of bounds");
        }
        
        return L == 0 ? prefix[R] : prefix[R] - prefix[L - 1];
    }
}
```

## Complexity Analysis
- **Time Complexity**:
  - Precomputation: $O(N)$ (done once in the constructor).
  - Query: $O(1)$ per query call.
- **Space Complexity**: $O(N)$ space to store the precomputed prefix sum array.

## Interview Summary
- Explain the offline precomputation strategy: pay the $O(N)$ time cost once to enable $O(1)$ query speeds.
- Detail why this is critical for applications that make thousands of query calls on static arrays.
- Emphasize the boundary checks for queries that start at index 0.
- State the query time complexity is $O(1)$.

---

# 10. Find the Length of the Longest Subarray with Sum Equal to Zero

## Why It Works
- **Intuition**: If two indices have matching prefix sums, the subarray between them sums to 0. To find the longest such subarray, we want to maximize the distance between these matching indices.
- **Why the Optimal Approach Works**: By using a HashMap to store the *first* occurrence index of each prefix sum, we can calculate subarray lengths when we encounter the same sum again.
- **Key Observations**: Initializing the map with `(0, -1)` handles subarrays starting at index 0.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `currSum = 0` and `maxLen = 0`.
  2. Initialize `Map<Integer, Integer> map` and put `(0, -1)`.
  3. Loop through elements with index `i`.
     - Update `currSum += nums[i]`.
     - If `map` contains `currSum`, update `maxLen = Math.max(maxLen, i - map.get(currSum))`.
     - Otherwise, insert `map.put(currSum, i)` to record the earliest occurrence.
  4. Return `maxLen`.
- **Pattern/Data Structure**: Prefix Sum + Hashing.

## Java Solution
```java
import java.util.HashMap;
import java.util.Map;

public class LongestZeroSumSubarray {
    public static int findMaxLength(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1); // Handles subarrays starting at index 0
        
        int currSum = 0;
        int maxLen = 0;
        
        for (int i = 0; i < nums.length; i++) {
            currSum += nums[i];
            
            if (map.containsKey(currSum)) {
                maxLen = Math.max(maxLen, i - map.get(currSum));
            } else {
                map.put(currSum, i); // Only store the earliest index of the prefix sum
            }
        }
        
        return maxLen;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ because map operations run in $O(1)$ average time.
- **Space Complexity**: $O(N)$ to store prefix sums in the map.

## Interview Summary
- Explain the mathematical premise: if `PrefixSum[j] == PrefixSum[i]`, then `Sum(i+1, j) = 0`.
- Detail why we only insert the prefix sum in the map if it is not already present (we want the earliest index to maximize the subarray length).
- Emphasize the role of the base case `(0, -1)` to handle full-prefix match cases.
- State the time complexity is $O(N)$ and the space complexity is $O(N)$.

---

# Topic 9: Sliding Window

# 1. Find the Maximum Sum Subarray of Size K

## Why It Works
- **Intuition**: Rather than recalculating the sum of each window of size $K$ from scratch, we can compute the sum of the next window by subtracting the element that is exiting the window and adding the element that is entering the window.
- **Why the Optimal Approach Works**: Using this dynamic update step, we reduce the sum computation to $O(1)$ per transition, achieving a linear scan.
- **Key Observations**: This is the classic sliding window template.

## Most Efficient Approach
- **Algorithm**:
  1. Calculate sum of the first `k` elements. Set `maxSum = currentSum`.
  2. Slide the window from `i = k` to `N-1`.
  3. Update `currentSum += nums[i] - nums[i - k]`.
  4. Update `maxSum = Math.max(maxSum, currentSum)`.
  5. Return `maxSum`.
- **Pattern/Data Structure**: Fixed-size sliding window.

## Java Solution
```java
public class MaxSumSubarrayK {
    public static int findMaxSum(int[] nums, int k) {
        if (nums == null || nums.length < k || k <= 0) {
            return 0;
        }
        
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }
        
        int maxSum = windowSum;
        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i] - nums[i - k]; // Slide: add next, subtract first of previous
            maxSum = Math.max(maxSum, windowSum);
        }
        
        return maxSum;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we iterate through the array once.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Detail how the sliding window transitions in $O(1)$ time by adjusting the sum instead of looping.
- Contrast this with the brute-force $O(N \cdot K)$ solution.
- Emphasize boundary checks for cases where $K$ is larger than the array length.
- Highlight the constant $O(1)$ space footprint.

---

# 2. Find the Minimum Sum Subarray of Size K

## Why It Works
- **Intuition**: Similar to finding the maximum sum window, we can track the minimum sum by adjusting the window sum dynamically at each transition step.
- **Why the Optimal Approach Works**: The transition step runs in $O(1)$ time, yielding a linear runtime.
- **Key Observations**: Perfect symmetry to the maximum sum problem.

## Most Efficient Approach
- **Algorithm**:
  1. Calculate sum of the first `k` elements. Set `minSum = currentSum`.
  2. Slide the window from `i = k` to `N-1`.
  3. Update `currentSum += nums[i] - nums[i - k]`.
  4. Update `minSum = Math.min(minSum, currentSum)`.
  5. Return `minSum`.
- **Pattern/Data Structure**: Fixed-size sliding window.

## Java Solution
```java
public class MinSumSubarrayK {
    public static int findMinSum(int[] nums, int k) {
        if (nums == null || nums.length < k || k <= 0) {
            return 0;
        }
        
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }
        
        int minSum = windowSum;
        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i] - nums[i - k];
            minSum = Math.min(minSum, windowSum);
        }
        
        return minSum;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we perform a single pass over the array.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Highlight the similarity to the max sum sliding window.
- Walk through the transition step arithmetic: `windowSum += next - exiting`.
- Explain why this scales to massive datasets where $O(N \cdot K)$ is too slow.
- State the space complexity is $O(1)$.

---

# 3. Find the Maximum of Every Window of Size K in an Array

## Why It Works
- **Intuition**: We want to track the maximum value in a sliding window of size $K$. By maintaining indices in a Monotonic Queue (specifically a Deque), we can keep elements in decreasing order of value.
- **Why the Optimal Approach Works**:
  - The front of the Deque always stores the index of the maximum element in the current window.
  - When a new element `nums[i]` enters, any indices in the Deque that point to values smaller than `nums[i]` are removed from the back because they can never be the maximum of any future window.
  - Indices that fall outside the window boundaries are removed from the front.
- **Key Observations**: Each index is added and removed from the Deque at most once, yielding an amortized $O(N)$ total time complexity.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize a `Deque<Integer> deque` to store indices.
  2. Iterate `i` from `0` to `N-1`.
  3. Remove indices from the front of the Deque if they are $< i - k + 1$.
  4. Remove indices from the back of the Deque if `nums[deque.peekLast()] <= nums[i]`.
  5. Add `i` to the back.
  6. If `i >= k - 1`, record the maximum: `result[i - k + 1] = nums[deque.peekFirst()]`.
- **Pattern/Data Structure**: Monotonic Deque.

## Java Solution
```java
import java.util.ArrayDeque;
import java.util.Deque;

public class MaxOfWindowsK {
    public static int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
        
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>(); // Monotonic queue storing indices
        
        for (int i = 0; i < n; i++) {
            // 1. Remove indices that are out of the current window boundary
            if (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }
            
            // 2. Remove elements from back that are smaller than the current element
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }
            
            // 3. Add current element's index
            deque.offerLast(i);
            
            // 4. Record result once the first window is fully processed
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        
        return result;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since each element is pushed to and popped from the Deque at most once.
- **Space Complexity**: $O(K)$ space to store indices in the Deque.

## Interview Summary
- Present this as a "Monotonic Deque" application to show advanced data structure proficiency.
- Explain why a PriorityQueue / Max-Heap is less optimal, running in $O(N \log K)$ due to heap adjustments.
- Walk through the element removal conditions: boundary expiration from the front, and dominance elimination from the back.
- Explain why the overall time complexity is $O(N)$ despite the inner while loop (amortized analysis).

---

# 4. Find the First Negative Number in Every Window of Size K

## Why It Works
- **Intuition**: We want to identify the first negative number appearing in each sliding window. By keeping a queue of indices of negative numbers, the element at the front of the queue is always the first negative number in the window.
- **Why the Optimal Approach Works**: Sliding the window requires us to pop expired indices from the front of our queue. If the queue is not empty, the index at the front represents the first negative number in the window.
- **Key Observations**: If the queue is empty, the window contains no negative numbers.

## Most Efficient Approach
- **Algorithm**:
  1. Maintain a `Deque<Integer> deque` of indices of negative numbers.
  2. Iterate `i` from `0` to `N-1`.
  3. If `nums[i] < 0`, add `i` to the back of the queue.
  4. If the front index is $< i - k + 1$, remove it.
  5. If `i >= k - 1`, record the first negative: `result = deque.isEmpty() ? 0 : nums[deque.peekFirst()]`.
- **Pattern/Data Structure**: Queue-based window tracking.

## Java Solution
```java
import java.util.ArrayDeque;
import java.util.Deque;

public class FirstNegativeWindowK {
    public static int[] findFirstNegative(int[] nums, int k) {
        if (nums == null || nums.length < k || k <= 0) {
            return new int[0];
        }
        
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>(); // Stores indices of negative numbers
        
        for (int i = 0; i < n; i++) {
            // 1. Remove indices that are out of the current window boundary
            if (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }
            
            // 2. Add current index if the number is negative
            if (nums[i] < 0) {
                deque.offerLast(i);
            }
            
            // 3. Record result once window is ready
            if (i >= k - 1) {
                if (!deque.isEmpty()) {
                    result[i - k + 1] = nums[deque.peekFirst()];
                } else {
                    result[i - k + 1] = 0; // No negative number in this window
                }
            }
        }
        
        return result;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since each element is processed in constant time.
- **Space Complexity**: $O(K)$ space to store indices of negative numbers in the queue.

## Interview Summary
- Detail the queue tracking strategy for negative values.
- Explain why tracking indices is safer than tracking values directly (we need indices to verify if an element has expired and fallen out of the window boundary).
- Highlight the $O(N)$ time complexity and the $O(K)$ space bound.
- Discuss how the code defaults to 0 when no negative numbers are present.

---

# 5. Find the Longest Substring Without Repeating Characters

## Why It Works
- **Intuition**: We maintain a sliding window of unique characters bounded by two pointers `left` and `right`.
- **Why the Optimal Approach Works**: By using a HashMap to store the last seen index of each character, we can immediately adjust the `left` pointer to `seenIndex + 1` if we encounter a duplicate character, bypassing redundant character checks.
- **Key Observations**: The `left` pointer must only move forward (`left = Math.max(left, lastSeenIndex + 1)`) to avoid sliding back into older segments of the string.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `left = 0`, `maxLen = 0`.
  2. Create a `HashMap<Character, Integer> lastSeen`.
  3. Loop `right` from `0` to `S.length() - 1`.
     - If character exists in map, update `left = Math.max(left, lastSeen.get(ch) + 1)`.
     - Update map entry: `lastSeen.put(ch, right)`.
     - Update `maxLen = Math.max(maxLen, right - left + 1)`.
  4. Return `maxLen`.
- **Pattern/Data Structure**: Variable sliding window / Last-occurrence hashing.

## Java Solution
```java
import java.util.HashMap;
import java.util.Map;

public class LongestSubstringUnique {
    public static int findLength(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        Map<Character, Integer> lastSeen = new HashMap<>();
        int maxLen = 0;
        int left = 0;
        
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            
            // If the character is repeated in the current window, shrink the window
            if (lastSeen.containsKey(ch)) {
                left = Math.max(left, lastSeen.get(ch) + 1);
            }
            
            lastSeen.put(ch, right); // Record last seen index
            maxLen = Math.max(maxLen, right - left + 1);
        }
        
        return maxLen;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ where $N$ is the length of the string, since we perform a single linear sweep.
- **Space Complexity**: $O(K)$ where $K$ is the alphabet character set size (e.g., $O(1)$ for fixed-size character sets like ASCII).

## Interview Summary
- Explain why a HashMap is used to track the latest index positions of characters.
- Detail why the `Math.max` check on `left` is critical (prevents the window from shrinking backward if we see duplicate characters that occurred before the current window's starting point).
- Highlight the $O(N)$ time complexity.
- Mention that this requires $O(K)$ space.

---

# 6. Find the Smallest Subarray with a Sum Greater Than or Equal to a Given Value

## Why It Works
- **Intuition**: We want to find the shortest contiguous segment that reaches a target sum. We can expand our window by moving the `right` pointer to increase the sum, and shrink the window from the left by moving the `left` pointer once the sum meets or exceeds the target.
- **Why the Optimal Approach Works**: By dynamically shrinking the window as soon as the target condition is met, we can find the minimum window size in a single pass.
- **Key Observations**: The nested while loop runs in amortized constant time because each element is added and removed from the sum at most once.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `left = 0`, `sum = 0`, `minLen = Integer.MAX_VALUE`.
  2. Loop `right` from `0` to `N - 1`.
     - Add `nums[right]` to `sum`.
     - While `sum >= target`:
       - Update `minLen = Math.min(minLen, right - left + 1)`.
       - Subtract `nums[left]` from `sum`.
       - Increment `left`.
  3. Return `minLen` if updated, else `0`.
- **Pattern/Data Structure**: Variable-size sliding window (shrinkable).

## Java Solution
```java
public class SmallestSubarraySum {
    public static int findMinSubarrayLen(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int minLen = Integer.MAX_VALUE;
        int left = 0;
        int sum = 0;
        
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            
            // Shrink the window as long as the target sum condition is met
            while (sum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= nums[left];
                left++;
            }
        }
        
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since the two pointers `left` and `right` only traverse the array from left to right once.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Contrast this sliding window approach with the brute-force $O(N^2)$ solution.
- Detail why the time complexity remains $O(N)$ (amortized analysis: each element enters and exits the window sum at most once).
- Emphasize handling cases where no subarray meets the target condition, returning 0.
- Highlight the $O(1)$ space complexity.

---

# 7. Count the Number of Subarrays of Size K with a Given Average/Sum Condition

## Why It Works
- **Intuition**: For a fixed window size $K$, checking an average condition (e.g., `average >= target`) is equivalent to checking a sum condition (e.g., `sum >= target * K`).
- **Why the Optimal Approach Works**: By calculating the sum of the first window of size $K$ and sliding it to the right, we can check the sum condition in $O(1)$ time for each window.
- **Key Observations**: This is a direct application of fixed-size sliding window transitions.

## Most Efficient Approach
- **Algorithm**:
  1. Calculate `targetSum = targetAverage * k` (or use the given sum target directly).
  2. Compute the sum of the first window of size `k`.
  3. If `sum >= targetSum`, increment count.
  4. Slide window across array: `sum += nums[i] - nums[i - k]`.
  5. Check condition for each window.
  6. Return the total count.
- **Pattern/Data Structure**: Fixed-size sliding window count.

## Java Solution
```java
public class SubarraysConditionSizeK {
    public static int countSubarrays(int[] nums, int k, int targetSum) {
        if (nums == null || nums.length < k || k <= 0) {
            return 0;
        }
        
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }
        
        int count = 0;
        if (sum >= targetSum) {
            count++;
        }
        
        for (int i = k; i < nums.length; i++) {
            sum += nums[i] - nums[i - k]; // Slide window
            if (sum >= targetSum) {
                count++;
            }
        }
        
        return count;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we perform a single linear sweep.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain why converting average conditions (`sum / k >= average`) to sum conditions (`sum >= average * k`) avoids float precision errors.
- Detail the sliding window transition update step.
- Highlight the linear time and constant space complexity profiles.

---

# 8. Find the Longest Substring with At Most K Distinct Characters

## Why It Works
- **Intuition**: We want to find the longest substring that contains at most $K$ unique characters. We can expand our window to the right and use a frequency map to track character counts.
- **Why the Optimal Approach Works**: If the size of the frequency map exceeds $K$, we shrink the window from the left by decrementing character counts. Once a character's count drops to 0, we remove it from the map.
- **Key Observations**: The map size represents the number of distinct characters in the current window.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `left = 0`, `maxLen = 0`.
  2. Initialize `Map<Character, Integer> counts`.
  3. Loop `right` from `0` to `S.length() - 1`.
     - Increment count of `S.charAt(right)` in map.
     - While `counts.size() > k`:
       - Decrement count of `S.charAt(left)`.
       - If its count reaches 0, remove it from `counts`.
       - Increment `left`.
     - Update `maxLen = Math.max(maxLen, right - left + 1)`.
  4. Return `maxLen`.
- **Pattern/Data Structure**: Hashing (frequency map) with variable sliding window.

## Java Solution
```java
import java.util.HashMap;
import java.util.Map;

public class LongestSubstringKDistinct {
    public static int findLength(String s, int k) {
        if (s == null || s.length() == 0 || k <= 0) {
            return 0;
        }
        
        Map<Character, Integer> counts = new HashMap<>();
        int maxLen = 0;
        int left = 0;
        
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            counts.put(ch, counts.getOrDefault(ch, 0) + 1);
            
            // Shrink the window if the distinct character count exceeds k
            while (counts.size() > k) {
                char leftCh = s.charAt(left);
                counts.put(leftCh, counts.get(leftCh) - 1);
                if (counts.get(leftCh) == 0) {
                    counts.remove(leftCh); // Remove key when count drops to zero
                }
                left++;
            }
            
            maxLen = Math.max(maxLen, right - left + 1);
        }
        
        return maxLen;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since the two pointers `left` and `right` traverse the string at most once.
- **Space Complexity**: $O(K)$ space to store counts in the map.

## Interview Summary
- Explain how the frequency map tracks the number of unique characters in the sliding window.
- Detail why removing keys when count drops to 0 is critical (otherwise `map.size()` would include characters with count 0).
- Highlight the $O(N)$ runtime.
- Mention that this requires $O(K)$ space.

---

# 9. Find All Anagrams of a Pattern in a String (Sliding Window + Hashing)

## Why It Works
- **Intuition**: An anagram of a pattern has the same characters with matching counts. We can slide a window of size equal to the pattern's length in the string and verify if the character counts match.
- **Why the Optimal Approach Works**: By maintaining count arrays for both the pattern and the current sliding window, we can check for equality in $O(1)$ time (since the alphabet size is constant, e.g., 26).
- **Key Observations**: Adjusting counts at each step avoids recalculating counts from scratch.

## Most Efficient Approach
- **Algorithm**:
  1. Build a count array `pCounts` of size 26 for the pattern.
  2. Build a count array `sCounts` of size 26 for the first window of size `p.length()`.
  3. If they match, add index 0 to `result`.
  4. Slide the window: increment count of entering character, decrement count of exiting character.
  5. Check for matches at each step.
  6. Return `result`.
- **Pattern/Data Structure**: Fixed sliding window with character frequency arrays.

## Java Solution
```java
import java.util.ArrayList;
import java.util.List;

public class FindAnagrams {
    public static List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s == null || p == null || s.length() < p.length()) {
            return result;
        }
        
        int[] pCounts = new int[26];
        int[] sCounts = new int[26];
        int pLen = p.length();
        
        // Count characters in pattern and the first window of string s
        for (int i = 0; i < pLen; i++) {
            pCounts[p.charAt(i) - 'a']++;
            sCounts[s.charAt(i) - 'a']++;
        }
        
        if (matches(pCounts, sCounts)) {
            result.add(0);
        }
        
        // Slide the window across string s
        for (int i = pLen; i < s.length(); i++) {
            sCounts[s.charAt(i) - 'a']++;          // Add entering element
            sCounts[s.charAt(i - pLen) - 'a']--;    // Remove exiting element
            
            if (matches(pCounts, sCounts)) {
                result.add(i - pLen + 1);
            }
        }
        
        return result;
    }
    
    private static boolean matches(int[] a1, int[] a2) {
        for (int i = 0; i < 26; i++) {
            if (a1[i] != a2[i]) {
                return false;
            }
        }
        return true;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ where $N$ is the length of string `s`, since comparing count arrays of size 26 takes $O(1)$ time.
- **Space Complexity**: $O(1)$ auxiliary space since count arrays are of fixed size 26.

## Interview Summary
- Explain why fixed-size arrays of size 26 are preferred over HashMaps for lowercase ASCII alphabets.
- Show how the matches lookup runs in $O(1)$ time because the alphabet bounds are constant.
- Detail the sliding window update logic.
- State the time complexity is $O(N)$ and the space complexity is $O(1)$.

---

# 10. Find the Maximum Number of Vowels in a Substring of Length K

## Why It Works
- **Intuition**: We want to find the window of size $K$ that contains the most vowels. We can track vowel counts dynamically.
- **Why the Optimal Approach Works**: By adjusting the vowel count as we slide the window, we evaluate each window in $O(1)$ time, yielding a linear runtime.
- **Key Observations**: Helper function simplifies vowel checks.

## Most Efficient Approach
- **Algorithm**:
  1. Count vowels in the first `k` characters. Set `maxVowels = currentVowels`.
  2. Slide the window from `i = k` to `N-1`.
  3. If entering character is a vowel, increment count.
  4. If exiting character is a vowel, decrement count.
  5. Update `maxVowels = Math.max(maxVowels, currentVowels)`.
  6. Return `maxVowels`.
- **Pattern/Data Structure**: Fixed sliding window vowel tracker.

## Java Solution
```java
public class MaxVowelsSubstring {
    public static int maxVowels(String s, int k) {
        if (s == null || s.length() < k || k <= 0) {
            return 0;
        }
        
        int currentVowels = 0;
        for (int i = 0; i < k; i++) {
            if (isVowel(s.charAt(i))) {
                currentVowels++;
            }
        }
        
        int maxVowels = currentVowels;
        for (int i = k; i < s.length(); i++) {
            if (isVowel(s.charAt(i))) {
                currentVowels++;
            }
            if (isVowel(s.charAt(i - k))) {
                currentVowels--;
            }
            maxVowels = Math.max(maxVowels, currentVowels);
        }
        
        return maxVowels;
    }
    
    private static boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
               ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U';
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we sweep through the string once.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Detail the fixed-size sliding window count transitions.
- Walk through the helper function checks for both uppercase and lowercase vowels.
- Explain why this scales to long input strings.
- Highlight the $O(1)$ space footprint.

---

# 11. Find the Length of the Longest Subarray with All Distinct Elements

## Why It Works
- **Intuition**: We want to find the longest subarray where all elements are unique. We can expand our window to the right and use a HashSet to track elements in the current window.
- **Why the Optimal Approach Works**: If we encounter a duplicate element, we shrink the window from the left by removing elements from our set until the duplicate element is removed.
- **Key Observations**: This guarantees that all elements in the window remain unique at all times.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `left = 0`, `maxLen = 0`.
  2. Create a `HashSet<Integer> set`.
  3. Loop `right` from `0` to `N - 1`.
     - While `set` contains `nums[right]`, remove `nums[left]` from `set` and increment `left`.
     - Add `nums[right]` to `set`.
     - Update `maxLen = Math.max(maxLen, right - left + 1)`.
  4. Return `maxLen`.
- **Pattern/Data Structure**: Variable sliding window with HashSet duplicate check.

## Java Solution
```java
import java.util.HashSet;
import java.util.Set;

public class LongestDistinctSubarray {
    public static int findMaxLength(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        Set<Integer> set = new HashSet<>();
        int maxLen = 0;
        int left = 0;
        
        for (int right = 0; right < nums.length; right++) {
            // Shrink the window from the left until the duplicate element is removed
            while (set.contains(nums[right])) {
                set.remove(nums[left]);
                left++;
            }
            
            set.add(nums[right]);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        
        return maxLen;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since the two pointers `left` and `right` traverse the array at most once.
- **Space Complexity**: $O(N)$ space to store unique elements in the set.

## Interview Summary
- Detail how the HashSet tracks unique elements in the current window.
- Explain the dynamic shrinking step using the while loop.
- Show why the runtime is $O(N)$ amortized because each element is added and removed from the set at most once.
- State the time complexity is $O(N)$ and the space complexity is $O(N)$.

---

# Topic 10: Two Pointers

# 1. Check if a Sorted Array Has a Pair with a Given Sum

## Why It Works
- **Intuition**: In a sorted array, if we place one pointer at the start (smallest value) and one at the end (largest value), we can compare their sum to the target.
- **Why the Optimal Approach Works**: If the sum is less than the target, moving the left pointer right increases the sum. If the sum is greater, moving the right pointer left decreases the sum. This eliminates half the search space at each step.
- **Key Observations**: The array must be sorted. This is why a sorted prerequisite unlocks the $O(N)$ Two Pointer approach.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `left = 0` and `right = nums.length - 1`.
  2. While `left < right`:
     - Calculate `sum = nums[left] + nums[right]`.
     - If `sum == target`, return `true`.
     - If `sum < target`, increment `left`.
     - Else, decrement `right`.
  3. Return `false`.
- **Pattern/Data Structure**: Two Pointers (converging).

## Java Solution
```java
public class SortedPairSum {
    public static boolean hasPair(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return false;
        }
        
        int left = 0;
        int right = nums.length - 1;
        
        while (left < right) {
            int sum = nums[left] + nums[right];
            
            if (sum == target) {
                return true;
            } else if (sum < target) {
                left++;  // Need a bigger sum, move left pointer right
            } else {
                right--; // Need a smaller sum, move right pointer left
            }
        }
        
        return false;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we traverse the array at most once.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- State the sorting prerequisite.
- Explain how the converging pointer technique exploits the sorted order.
- Compare with HashMap approach ($O(N)$ time, $O(N)$ space) vs. Two Pointer ($O(N)$ time, $O(1)$ space).
- Detail the three decision branches: equal (found), less than (advance left), greater than (retreat right).

---

# 2. Reverse an Array Using Two Pointers

## Why It Works
- **Intuition**: Reversing an array means swapping the element at index `i` with the element at index `N-1-i`. By using two pointers starting at both ends and converging, we achieve this in a single pass.
- **Why the Optimal Approach Works**: Each swap resolves two elements into their final reversed positions, requiring at most $N/2$ swaps.
- **Key Observations**: This is in-place with $O(1)$ auxiliary space.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `left = 0` and `right = nums.length - 1`.
  2. While `left < right`:
     - Swap `nums[left]` and `nums[right]`.
     - Increment `left`, decrement `right`.
- **Pattern/Data Structure**: Two Pointers (converging swap).

## Java Solution
```java
public class ReverseArray {
    public static void reverse(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        
        int left = 0;
        int right = nums.length - 1;
        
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

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we make $N/2$ swaps.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Highlight that in-place reversal requires only $O(1)$ extra space.
- Contrast with allocating a new array ($O(N)$ space).
- Mention that Java doesn't have a dedicated in-place reversal method for primitive arrays in `java.util.Arrays`, making this manually implemented Two Pointer approach the standard.
- State the time complexity is $O(N)$ and the space complexity is $O(1)$.

---

# 3. Remove Duplicates from a Sorted Array Using Two Pointers

## Why It Works
- **Intuition**: In a sorted array, duplicates are adjacent. We can use a "slow" pointer to track the position of the next unique element and a "fast" pointer to scan ahead.
- **Why the Optimal Approach Works**: When the fast pointer encounters a new unique value (different from the element at the slow pointer), we advance the slow pointer and copy the unique value into that position.
- **Key Observations**: Only the first `slow + 1` elements of the array are meaningful after the operation.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `slow = 0`.
  2. Loop `fast` from `1` to `N - 1`.
  3. If `nums[fast] != nums[slow]`, increment `slow` and set `nums[slow] = nums[fast]`.
  4. Return `slow + 1` (the count of unique elements).
- **Pattern/Data Structure**: Two Pointers (slow-fast / write pointer).

## Java Solution
```java
public class RemoveDuplicatesSorted {
     * Returns the count of unique elements.
    public static int removeDuplicates(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int slow = 0; // Points to the last confirmed unique element
        
        for (int fast = 1; fast < nums.length; fast++) {
            if (nums[fast] != nums[slow]) {
                slow++;
                nums[slow] = nums[fast]; // Write new unique element
            }
        }
        
        return slow + 1; // Length of the unique subarray
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since `fast` traverses the array once.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain the role of the slow pointer as a "write head" for unique values.
- Highlight that the array's sorted nature places duplicates adjacently, making comparison simple.
- Detail what `slow + 1` represents (the valid unique element count).
- Mention that the modified subarray `nums[0..slow]` holds all unique elements.

---

# 4. Merge Two Sorted Arrays Using Two Pointers

## Why It Works
- **Intuition**: Both arrays are sorted. By comparing the leading elements of each array, we can always pick the smaller one as the next element in the merged output.
- **Why the Optimal Approach Works**: Maintaining a pointer in each array and advancing the pointer of the consumed element yields a linear merge with no wasted comparisons.
- **Key Observations**: After one of the arrays is exhausted, the remaining elements of the other can be appended directly.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `i = 0`, `j = 0`, `k = 0`.
  2. While both pointers are in bounds:
     - If `arr1[i] <= arr2[j]`, write `arr1[i]` to `result[k]` and increment `i`.
     - Else, write `arr2[j]` to `result[k]` and increment `j`.
     - Increment `k`.
  3. Append remaining elements of `arr1` or `arr2`.
  4. Return `result`.
- **Pattern/Data Structure**: Two Pointers (parallel scan).

## Java Solution
```java
public class MergeSortedArrays {
    public static int[] merge(int[] arr1, int[] arr2) {
        if (arr1 == null) return arr2 != null ? arr2 : new int[0];
        if (arr2 == null) return arr1;
        
        int n = arr1.length;
        int m = arr2.length;
        int[] result = new int[n + m];
        
        int i = 0, j = 0, k = 0;
        
        while (i < n && j < m) {
            if (arr1[i] <= arr2[j]) {
                result[k++] = arr1[i++];
            } else {
                result[k++] = arr2[j++];
            }
        }
        
        // Append remaining elements
        while (i < n) result[k++] = arr1[i++];
        while (j < m) result[k++] = arr2[j++];
        
        return result;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N + M)$ where $N$ and $M$ are the sizes of the two arrays.
- **Space Complexity**: $O(N + M)$ to allocate the merged result array.

## Interview Summary
- Explain that this is the merge step of Merge Sort.
- Walk through how the pointer advancement strategy avoids unnecessary comparisons.
- Detail the tail-appending optimization for the exhausted array case.
- State the time complexity is $O(N + M)$ and the space complexity is $O(N + M)$.

---

# 5. Find If an Array Can Be Split into Two Parts with Equal Sum

## Why It Works
- **Intuition**: Placing two pointers at both ends and converging them while accumulating sums allows us to check whether a prefix and a suffix with equal sums exist.
- **Why the Optimal Approach Works**: If `leftSum < rightSum`, advance the left pointer to include a larger element. If `leftSum > rightSum`, advance the right pointer backward. If they match, we have found a split point.
- **Key Observations**: This works without precomputing a prefix sum array.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `left = 0`, `right = nums.length - 1`, `leftSum = nums[0]`, `rightSum = nums[right]`.
  2. While `left < right`:
     - If `leftSum == rightSum`, return `true`.
     - If `leftSum < rightSum`, increment `left` and add `nums[left]` to `leftSum`.
     - Else, decrement `right` and add `nums[right]` to `rightSum`.
  3. Return `false`.
- **Pattern/Data Structure**: Two Pointers (converging sum balance).

## Java Solution
```java
public class EqualSumSplitTwoPointers {
    public static boolean canSplit(int[] nums) {
        if (nums == null || nums.length < 2) {
            return false;
        }
        
        int left = 0;
        int right = nums.length - 1;
        long leftSum = nums[left];
        long rightSum = nums[right];
        
        while (left < right) {
            if (leftSum == rightSum) {
                return true; // Found equal partition
            }
            
            if (leftSum < rightSum) {
                left++;
                leftSum += nums[left];
            } else {
                right--;
                rightSum += nums[right];
            }
        }
        
        return false;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since each element is visited at most once.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain how the converging pointer balances the two sums dynamically.
- Highlight the $O(1)$ space advantage over the prefix sum approach.
- Detail the three cases: equal (found split), left smaller (advance left), right smaller (advance right).
- State the time complexity is $O(N)$ and the space complexity is $O(1)$.

---

# 6. Find the Pair with the Smallest Difference in Two Sorted Arrays

## Why It Works
- **Intuition**: By placing one pointer at the start of each sorted array and advancing the pointer pointing to the smaller element, we ensure we always compare the closest candidates from each array.
- **Why the Optimal Approach Works**: At each step, we record the absolute difference and advance the smaller-side pointer to reduce the gap. This guarantees we encounter the minimum difference pair.
- **Key Observations**: Both arrays must be sorted.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `i = 0`, `j = 0`, `minDiff = Integer.MAX_VALUE`, store best pair.
  2. While both pointers are in bounds:
     - Calculate `diff = Math.abs(arr1[i] - arr2[j])`.
     - Update `minDiff` and best pair if `diff < minDiff`.
     - If `arr1[i] < arr2[j]`, increment `i`. Else, increment `j`.
  3. Return the best pair.
- **Pattern/Data Structure**: Two Pointers (parallel scan on two arrays).

## Java Solution
```java
public class SmallestDiffPair {
    public static int[] findSmallestDiff(int[] arr1, int[] arr2) {
        if (arr1 == null || arr2 == null || arr1.length == 0 || arr2.length == 0) {
            return new int[0];
        }
        
        int i = 0, j = 0;
        int minDiff = Integer.MAX_VALUE;
        int[] result = new int[2];
        
        while (i < arr1.length && j < arr2.length) {
            int diff = Math.abs(arr1[i] - arr2[j]);
            
            if (diff < minDiff) {
                minDiff = diff;
                result[0] = arr1[i];
                result[1] = arr2[j];
            }
            
            // Advance the pointer with the smaller value to try to reduce the gap
            if (arr1[i] < arr2[j]) {
                i++;
            } else {
                j++;
            }
        }
        
        return result;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N + M)$ where $N$ and $M$ are the sizes of the two arrays.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Emphasize the prerequisite that both arrays must be sorted.
- Explain the greedy pointer-advancement decision: always advance the pointer pointing at the smaller value.
- Contrast this with the brute-force $O(N \cdot M)$ approach.
- State the time complexity is $O(N + M)$ and the space complexity is $O(1)$.

---

# 7. Move All Negative Numbers to One Side and Positive to the Other

## Why It Works
- **Intuition**: This is the partition step of Quick Sort applied to the sign of numbers. We want all negatives on one side and all positives on the other.
- **Why the Optimal Approach Works**: By placing two pointers at both ends and swapping misplaced elements (positive on the left side, negative on the right side), we resolve the partition in a single pass.
- **Key Observations**: This does not preserve the relative order of elements (unstable partition).

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `left = 0` and `right = nums.length - 1`.
  2. While `left < right`:
     - If `nums[left] < 0`, increment `left`.
     - Else if `nums[right] >= 0`, decrement `right`.
     - Else, swap `nums[left]` and `nums[right]`, increment `left`, decrement `right`.
- **Pattern/Data Structure**: Two Pointers (partition swap).

## Java Solution
```java
public class SegregateNegativePositive {
    public static void segregate(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        
        int left = 0;
        int right = nums.length - 1;
        
        while (left < right) {
            // Move left pointer past negative numbers
            if (nums[left] < 0) {
                left++;
            }
            // Move right pointer past positive numbers
            else if (nums[right] >= 0) {
                right--;
            }
            // Both are in wrong positions, swap them
            else {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
                right--;
            }
        }
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since both pointers sweep through the array once.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Compare this to the Dutch National Flag problem (3-way partition by value) vs. this 2-way partition by sign.
- Emphasize that this is unstable (does not preserve relative order).
- Explain the three-way branching pointer movement logic.
- State the time complexity is $O(N)$ and the space complexity is $O(1)$.

---

# 8. Find Three Numbers in an Array That Sum to Zero (3Sum, Basic Version)

## Why It Works
- **Intuition**: For each element `nums[i]`, the problem reduces to finding a pair in the remaining sorted subarray `nums[i+1..N-1]` that sums to `-nums[i]`.
- **Why the Optimal Approach Works**: By sorting the array and applying the Two Pointer pair-finding logic for each element, we avoid redundant pairs using skip conditions for duplicate values.
- **Key Observations**: Sorting first ($O(N \log N)$) enables the $O(N)$ Two Pointer scan per element, yielding $O(N^2)$ total time.

## Most Efficient Approach
- **Algorithm**:
  1. Sort the array.
  2. Loop `i` from `0` to `N - 3`:
     - Skip if `nums[i] == nums[i-1]` (duplicate anchor).
     - Set `left = i + 1`, `right = N - 1`.
     - While `left < right`:
       - Calculate `sum = nums[i] + nums[left] + nums[right]`.
       - If `sum == 0`, add triplet and advance pointers skipping duplicates.
       - If `sum < 0`, increment `left`.
       - Else, decrement `right`.
  3. Return result list.
- **Pattern/Data Structure**: Sort + Two Pointers.

## Java Solution
```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length < 3) {
            return result;
        }
        
        Arrays.sort(nums); // Sort first to enable two-pointer approach
        
        for (int i = 0; i < nums.length - 2; i++) {
            // Skip duplicate anchors
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            
            int left = i + 1;
            int right = nums.length - 1;
            
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    // Skip duplicates for left and right pointers
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        
        return result;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N^2)$ where the outer loop runs $O(N)$ times and the Two Pointer scan runs $O(N)$ for each iteration.
- **Space Complexity**: $O(\log N)$ to $O(N)$ due to sort's recursion stack.

## Interview Summary
- Break down the problem decomposition: fix one element, find pair in remaining subarray.
- Explain the duplicate-skipping conditions to avoid identical triplets.
- Highlight sorting as the enabler for the Two Pointer scan.
- State the time complexity is $O(N^2)$ and the space complexity is $O(1)$ excluding output.

---

# 9. Find the Container with the Most Water (Basic Two-Pointer Application)

## Why It Works
- **Intuition**: Two vertical lines at positions `left` and `right` form a container. The water volume is determined by `min(height[left], height[right]) * (right - left)`.
- **Why the Optimal Approach Works**: Moving the pointer with the smaller height gives us a chance to find a taller boundary line in the interior. Moving the pointer with the larger height cannot increase the water volume (width decreases and height is bounded by the smaller side).
- **Key Observations**: We always move the pointer pointing to the shorter boundary.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `left = 0`, `right = N - 1`, `maxWater = 0`.
  2. While `left < right`:
     - Calculate `water = Math.min(height[left], height[right]) * (right - left)`.
     - Update `maxWater = Math.max(maxWater, water)`.
     - If `height[left] <= height[right]`, increment `left`. Else, decrement `right`.
  3. Return `maxWater`.
- **Pattern/Data Structure**: Two Pointers (converging, greedy choice).

## Java Solution
```java
public class ContainerMostWater {
    public static int maxWater(int[] height) {
        if (height == null || height.length < 2) {
            return 0;
        }
        
        int left = 0;
        int right = height.length - 1;
        int maxWater = 0;
        
        while (left < right) {
            int h = Math.min(height[left], height[right]);
            int width = right - left;
            int water = h * width;
            maxWater = Math.max(maxWater, water);
            
            // Move the pointer with the shorter height
            if (height[left] <= height[right]) {
                left++;
            } else {
                right--;
            }
        }
        
        return maxWater;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since both pointers sweep the array once.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Explain the greedy argument: moving the taller-side pointer can only decrease the effective height or keep it constant, so moving the shorter-side pointer is always the better choice.
- Highlight that brute-force evaluates all $O(N^2)$ pairs.
- Emphasize the $O(N)$ time and $O(1)$ space optimality.
- Note that this is LeetCode Problem 11 (Container With Most Water), a classic interview problem.

---

# 10. Check if a String is a Palindrome Using Two Pointers

## Why It Works
- **Intuition**: A palindrome reads the same from both directions. By placing two pointers at opposite ends and comparing characters while converging, we can verify palindrome status.
- **Why the Optimal Approach Works**: If all corresponding character pairs from both ends match and the pointers meet in the middle, the string is a palindrome.
- **Key Observations**: We only need to check $N/2$ pairs, yielding linear time.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `left = 0` and `right = s.length() - 1`.
  2. While `left < right`:
     - If `s.charAt(left) != s.charAt(right)`, return `false`.
     - Increment `left`, decrement `right`.
  3. Return `true`.
- **Pattern/Data Structure**: Two Pointers (converging comparison).

## Java Solution
```java
public class PalindromeCheck {
    public static boolean isPalindrome(String s) {
        if (s == null) {
            return false;
        }
        
        int left = 0;
        int right = s.length() - 1;
        
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false; // Mismatch found, not a palindrome
            }
            left++;
            right--;
        }
        
        return true;
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N)$ since we compare $N/2$ pairs.
- **Space Complexity**: $O(1)$ auxiliary space.

## Interview Summary
- Contrast with the approach of reversing the string ($O(N)$ time, $O(N)$ space).
- Explain the early-exit optimization: the moment a mismatch is found, we return false immediately.
- Highlight the $O(1)$ space advantage of Two Pointers.
- Mention common extensions: alphanumeric palindrome check (skip non-alphanumeric characters), case-insensitive comparison.

---

# 11. Find the Intersection of Two Sorted Arrays Using Two Pointers

## Why It Works
- **Intuition**: Both arrays are sorted. By placing one pointer in each array and advancing the pointer pointing to the smaller element, we can find common elements efficiently.
- **Why the Optimal Approach Works**: When both pointers point to equal values, we have found an intersection element. We then advance both pointers and skip duplicates to avoid reporting the same intersection element multiple times.
- **Key Observations**: Both arrays must be sorted for the Two Pointer technique to work.

## Most Efficient Approach
- **Algorithm**:
  1. Initialize `i = 0`, `j = 0`.
  2. While both pointers are in bounds:
     - If `arr1[i] == arr2[j]`, add to result and advance both pointers (skipping duplicates).
     - If `arr1[i] < arr2[j]`, increment `i`.
     - Else, increment `j`.
  3. Return result list.
- **Pattern/Data Structure**: Two Pointers (parallel scan on two sorted arrays).

## Java Solution
```java
import java.util.ArrayList;
import java.util.List;

public class IntersectionSortedArrays {
    public static int[] findIntersection(int[] arr1, int[] arr2) {
        if (arr1 == null || arr2 == null) {
            return new int[0];
        }
        
        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;
        
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] == arr2[j]) {
                // Add only if it's a new unique intersection element
                if (result.isEmpty() || result.get(result.size() - 1) != arr1[i]) {
                    result.add(arr1[i]);
                }
                i++;
                j++;
            } else if (arr1[i] < arr2[j]) {
                i++; // arr1 is behind, advance it
            } else {
                j++; // arr2 is behind, advance it
            }
        }
        
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
```

## Complexity Analysis
- **Time Complexity**: $O(N + M)$ where $N$ and $M$ are the sizes of the two arrays.
- **Space Complexity**: $O(\min(N, M))$ to store the intersection in the result list.

## Interview Summary
- State the sorted array prerequisite for the Two Pointer approach.
- Explain the three decision branches: equal (intersection found), left smaller (advance left), right smaller (advance right).
- Detail the duplicate-skipping guard to avoid reporting the same element multiple times.
- Contrast with the HashSet approach ($O(N + M)$ time, $O(N)$ space) to highlight the $O(1)$ auxiliary space advantage.

---