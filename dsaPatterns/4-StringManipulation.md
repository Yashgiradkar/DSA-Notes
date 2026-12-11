XIV. String Manipulation Patterns

Pattern 86: Palindrome Check

# 9. Palindrome Number

## 1. Problem Understanding (Short)

Given an integer `x`, determine whether it reads the same forward and backward.

Examples:

```text
121    → true
-121   → false
10     → false
```

A palindrome number should remain identical when its digits are reversed.

---

## 2. Brute Force Approach (Summary)

### Idea

Convert the number into a string.

### Approach

* Convert integer to string.
* Use two pointers from both ends.
* Compare characters.

### Complexity

* Time: **O(d)** where `d` = number of digits
* Space: **O(d)**

### Limitation

Uses extra space and does not leverage number properties.

---

# 3. Most Efficient Approach

## Intuition

Instead of reversing the entire number, reverse only **half** of it.

Observations:

* Negative numbers can never be palindromes.
* Numbers ending with `0` (except `0` itself) cannot be palindromes.

Example:

```text
1221

Original Half : 12
Reversed Half : 12
```

For odd-length numbers:

```text
12321

12 == 123 / 10
```

The middle digit can be ignored.

### Java Code

```java

class Solution {
    public boolean isPalindrome(int x) {
        // Negative numbers and numbers ending in 0 are not palindromes
        if (x < 0 || (x != 0 && x % 10 == 0)) {
            return false;
        }
        int reversed = 0;

        // Reverse only the second half of the number
        while (x > reversed) {
            // Extract the last digit and add it to reversed
            int digit = x % 10;
            reversed = reversed * 10 + digit;

            // Remove the last digit from x
            x = x / 10;
        }
        // Even number of digits: both halves must be equal
        // Odd number of digits: ignore the middle digit in reversed
        return x == reversed || x == reversed / 10;
    }
}

```

### Time Complexity

```text
O(log10 n)
```

### Space Complexity

```text
O(1)
```

---

## 4. Algorithm

1. Handle negative numbers and trailing zero cases.
2. Reverse digits until half the number is processed.
3. Compare:

   * Even length → `x == reversedHalf`
   * Odd length → `x == reversedHalf / 10`
4. Return result.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Digit Manipulation / Reverse Half**

### Signals

* Integer palindrome check.
* Avoid string conversion.
* Constant space requirement.

### Memory Trick

> "You only need to reverse half the number, not the whole number."

---

## 6. Interview Explanation

> A straightforward solution would convert the number into a string and compare characters from both ends. However, we can solve it in constant space by reversing only half of the number. Negative numbers and numbers ending in zero cannot be palindromes. I repeatedly move digits from the right side into a reversed half until both halves have equal length. Finally, I compare the two halves, ignoring the middle digit for odd-length numbers. This gives O(log n) time and O(1) space.

---

# 125. Valid Palindrome

## 1. Problem Understanding (Short)

Given a string, determine whether it is a palindrome after:

* Removing all non-alphanumeric characters.
* Ignoring letter case.

Examples:

```text
"A man, a plan, a canal: Panama" → true

"race a car" → false
```

---

## 2. Brute Force Approach (Summary)

### Idea

Create a cleaned string.

### Approach

1. Remove non-alphanumeric characters.
2. Convert to lowercase.
3. Reverse the string.
4. Compare.

### Complexity

* Time: **O(n)**
* Space: **O(n)**

### Limitation

Requires additional string storage.

---

# 3. Most Efficient Approach

## Intuition

Use Two Pointers.

* Left pointer starts from beginning.
* Right pointer starts from end.
* Skip non-alphanumeric characters.
* Compare lowercase characters.

No extra string construction is required.

### Java Code

```java
class Solution {
    public boolean isPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            while (left < right &&
                   !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            while (left < right &&
                   !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            if (Character.toLowerCase(s.charAt(left))
                != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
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

1. Initialize two pointers.
2. Skip non-alphanumeric characters from both sides.
3. Compare lowercase versions.
4. If mismatch occurs, return false.
5. Continue until pointers cross.
6. Return true.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Two Pointers (Inward Traversal)**

### Signals

* Palindrome validation.
* Compare both ends.
* Ignoring certain characters.

### Memory Trick

> "Palindrome + string = Two pointers from both ends."

---

## 6. Interview Explanation

> Since a palindrome requires matching characters from both ends, a two-pointer approach is ideal. I start pointers at the beginning and end of the string, skipping any non-alphanumeric characters. Before comparison, I convert both characters to lowercase. If any mismatch occurs, the string is not a palindrome. Otherwise, I continue inward until the pointers cross. This gives O(n) time and O(1) extra space.

---

# 680. Valid Palindrome II

## 1. Problem Understanding (Short)

Given a string `s`, determine whether it can become a palindrome after deleting **at most one character**.

Examples:

```text
"aba"    → true
"abca"   → true
          remove 'c'

"abc"    → false
```

---

## 2. Brute Force Approach (Summary)

### Idea

Try deleting every character.

### Approach

* Remove one character at every index.
* Check whether the resulting string is a palindrome.

### Complexity

* Time: **O(n²)**
* Space: **O(n)**

### Limitation

Repeated palindrome checks are inefficient.

---

# 3. Most Efficient Approach

## Intuition

Use the palindrome two-pointer technique.

When a mismatch occurs:

```text
left character != right character
```

We are allowed one deletion.

Try both possibilities:

1. Skip left character.
2. Skip right character.

If either remaining substring is a palindrome, return true.

### Java Code

```java
class Solution {
    public boolean validPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {

                return isPalindrome(s, left + 1, right) || isPalindrome(s, left, right - 1);
            }
            left++;
            right--;
        }
        return true;
    }

    private boolean isPalindrome(String s,int left,int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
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

1. Use two pointers.
2. Compare characters from both ends.
3. If equal:

   * Move inward.
4. If mismatch:

   * Check palindrome after skipping left character.
   * Check palindrome after skipping right character.
5. If either succeeds, return true.
6. Otherwise return false.

---

## 5. Pattern to Identify and Remember Quickly

### Pattern

**Two Pointers + One Allowed Mistake**

### Signals

* Palindrome validation.
* One deletion/modification allowed.
* Need optimal linear solution.

### Memory Trick

> "At the first mismatch, spend your one deletion on either side and verify the rest."

---

## 6. Interview Explanation

> This problem is an extension of the classic palindrome check. Using two pointers, I compare characters from both ends. As long as they match, I continue inward. The first mismatch is the only place where a deletion may be necessary. Therefore, I try both possibilities: skipping the left character or skipping the right character. If either remaining substring forms a palindrome, the answer is true. Since the additional palindrome check is performed only once, the overall complexity remains O(n) with O(1) extra space.

---

# Pattern Connection Between All Three Problems

| Problem                  | Core Pattern                    |
| ------------------------ | ------------------------------- |
| 9. Palindrome Number     | Digit Reversal / Reverse Half   |
| 125. Valid Palindrome    | Two Pointers                    |
| 680. Valid Palindrome II | Two Pointers + One Allowed Skip |

### Quick Interview Heuristic

When you hear:

```text
Palindrome
Compare both ends
Ignore characters
One deletion allowed
```

Think:

```text
Two Pointers
```

When the input is an integer instead of a string:

```text
Use digit manipulation and reverse half of the number.
```

These are among the most frequently asked palindrome patterns in coding interviews.
----------------------------------------------------------------------------------------------


----------------------------------------------------------------------------------------------
Pattern 87: Anagram Check
----------------------------------------------------------------------------------------------
# 49. Group Anagrams

## 1. Problem Understanding

Given an array of strings, group all strings that are anagrams of each other and return them as separate groups.

Two strings are anagrams if they contain the same characters with the same frequencies, but the characters can be arranged in a different order.

### Example

```text id="8fk3n2"
Input: [
    "eat",
    "tea",
    "tan",
    "ate",
    "nat",
    "bat"
]

Output: [
    [
        "eat",
        "tea",
        "ate"
    ],
    [
        "tan",
        "nat"
    ],
    [
        "bat"
    ]
]
```

### Key Observation

All anagrams produce the same canonical representation. If we sort the characters of every string, all anagrams will generate the same sorted string.

```text id="cn3jf9"
eat -> aet
tea -> aet
ate -> aet
```

---

## 2. Brute Force Approach

### Idea

Compare every string with every other string and check whether they are anagrams.

### Steps

1. Pick a string.
2. Compare it with all remaining strings.
3. Check if they are anagrams by sorting or counting frequencies.
4. Group matching strings together.
5. Continue for all strings.

### Time Complexity

```text id="8jsl0x"
O(n² × k log k)
```

where:

* n = number of strings
* k = average string length

### Space Complexity

```text id="k2hf7a"
O(1) excluding output
```

### Why Inefficient?

Every string is compared with every other string, resulting in unnecessary repeated work.

---

## 3. Most Efficient Approach

### Intuition

If two strings are anagrams, their sorted versions will be identical.

Use:

* Key = sorted string
* Value = list of all strings producing that key

### Example

```text id="r8q4y1"
eat -> aet
tea -> aet
ate -> aet

Map:
aet -> [eat, tea, ate
]
```

---

## 4. Java Code (Optimal Solution)
```java
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {

            char[] chars = str.toCharArray();
            Arrays.sort(chars);

            String key = new String(chars);

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            map.get(key).add(str);
        }

        return new ArrayList<>(map.values());
    }
}
```
---

## 5. Algorithm

1. Create a HashMap<String, List<String>>.
2. Traverse every string.
3. Convert string into character array.
4. Sort the array.
5. Create a new string from sorted characters.
6. Use sorted string as key.
7. Add original string into corresponding list.
8. Return all values of HashMap.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**HashMap + Canonical Representation**

### Recognition Clues

Look for phrases like:

```text id="6hs1xw"
Group words
Same characters
Anagrams
Return groups
```

### Quick Memory Trick

```text id="7js9da"
Anagram + Grouping
=> Create a common key
=> HashMap
```

For strings, the common key is usually:

* Sorted string
* Character frequency count

---

## 7. Complexity Analysis

### Time Complexity

Sorting each string:

```text id="4h8dk3"
O(n × k log k)
```

### Space Complexity

```text id="7dn2m5"
O(n × k)
```

(HashMap storage)

---

## 8. Interview Explanation

> The straightforward solution is to compare each string with every other string and check whether they are anagrams, which leads to O(n²) comparisons.
>
> To optimize, I noticed that all anagrams share the same sorted character sequence. For example,
"eat",
"tea", and "ate" all become "aet" after sorting.
>
> Therefore, I use the sorted string as a unique key in a HashMap. While traversing the array, I sort each string, generate its key, and append the original string to the corresponding list in the map.
>
> Finally, the values of the HashMap represent all grouped anagrams.
>
> This reduces the complexity to O(n × k log k), where k is the average length of a string.

---

# 242. Valid Anagram

## 1. Problem Understanding

Given two strings `s` and `t`, determine whether `t` is an anagram of `s`.

Two strings are anagrams if:

* They contain exactly the same characters.
* Each character appears the same number of times.

### Example

```text id="g9m2k1"
s = "anagram"
t = "nagaram"

Output = true
```

```text id="s4n8e2"
s = "rat"
t = "car"

Output = false
```

---

## 2. Brute Force Approach

### Idea

Sort both strings and compare them.

### Steps

1. Convert both strings into character arrays.
2. Sort both arrays.
3. Compare the sorted strings.

### Time Complexity

```text id="f7w3c1"
O(n log n)
```

### Space Complexity

```text id="v8k1p6"
O(n)
```

---

## 3. Most Efficient Approach

### Intuition

Since the strings contain lowercase English letters, character frequencies are enough.

Use an array of size 26:

```text id="p3n8x5"
Increment for s
Decrement for t
```

If all frequencies become zero, the strings are anagrams.

---

## 4. Java Code (Optimal Solution)

```java id="u9m4a7"
class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }
        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }
}
```

---

## 5. Algorithm

1. If lengths differ, return false.
2. Create frequency array of size 26.
3. Traverse both strings simultaneously.
4. Increment frequency for characters in `s`.
5. Decrement frequency for characters in `t`.
6. Traverse frequency array.
7. If any value is not zero, return false.
8. Otherwise return true.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Frequency Counting / Hashing**

### Recognition Clues

Look for:

```text id="v2j5s8"
Same characters
Character counts
Anagram check
Lowercase letters
```

### Quick Memory Trick

```text id="m5r2k9"
Need only counts?
Use Frequency Array
```

When alphabet size is fixed:

```text id="x1h7q4"26 lowercase letters
=> int[
    26
]
```

instead of HashMap.

---

## 7. Complexity Analysis

### Time Complexity

```text id="b6t4n2"
O(n)
```

### Space Complexity

```text id="w9k3f7"
O(1)
```

The frequency array size is fixed at 26.

---

## 8. Interview Explanation

> My first observation is that two anagrams must have the same length, so if the lengths differ, I can immediately return false.
>
> A common solution is to sort both strings and compare them, which takes O(n log n) time.
>
> Since the problem only involves lowercase English letters, I can do better by counting character frequencies. I use an integer array of size 26. For each character in the first string, I increment its count, and for each character in the second string, I decrement its count.
>
> If the strings are anagrams, every frequency will return to zero by the end. Any non-zero value indicates a mismatch.
>
> This approach achieves O(n) time complexity with O(1) extra space.

---

## Pattern Connection Between 242 and 49

These two problems are closely related:

| Problem            | Goal                              | Pattern                     |
| ------------------ | --------------------------------- | --------------------------- |
| 242. Valid Anagram | Check if two strings are anagrams | Frequency Count             |
| 49. Group Anagrams | Group multiple anagrams together  | HashMap + Anagram Signature |

### Interview Insight

```text id="h8s4m1"242 -> Verify Anagram
49  -> Use Anagram Property for Grouping
```

If you master **242 (Valid Anagram)**, understanding **49 (Group Anagrams)** becomes much easier because both rely on the same core idea: **identical character frequencies imply anagrams**.
----------------------------------------------------------------------------------------------

----------------------------------------------------------------------------------------------
Pattern 88 Roman to Integer Conversion 
----------------------------------------------------------------------------------------------
# 13. Roman to Integer

## 1. Problem Understanding

Given a Roman numeral string, convert it into its corresponding integer value.

Roman numerals are represented using:

| Symbol | Value |
| ------ | ----- |
| I      | 1     |
| V      | 5     |
| X      | 10    |
| L      | 50    |
| C      | 100   |
| D      | 500   |
| M      | 1000  |

Normally symbols are added together:

```text id="rti1"
VIII = 5 + 1 + 1 + 1 = 8
```

However, when a smaller value appears before a larger value, it is subtracted:

```text id="rti2"
IV = 4
IX = 9
XL = 40
CM = 900
```

### Example

```text id="rti3"
Input: "MCMXCIV"

Output: 1994
```

---

## 2. Brute Force Approach

### Idea

Manually check every possible Roman combination:

```text id="rti4"
CM -> 900
CD -> 400
XC -> 90
XL -> 40
IX -> 9
IV -> 4
```

and parse the string accordingly.

### Time Complexity

```text id="rti5"
O(n)
```

### Space Complexity

```text id="rti6"
O(1)
```

### Why Not Preferred?

The logic becomes lengthy and harder to maintain due to many special cases.

---

## 3. Most Efficient Approach

### Intuition

Roman numerals follow a simple rule:

```text id="rti7"
Current Value < Next Value
=> Subtract

Current Value >= Next Value
=> Add
```

Example:

```text id="rti8"
MCMXCIV

M(1000) > C(100) => +1000
C(100) < M(1000) => -100
M(1000) > X(10) => +1000
X(10) < C(100) => -10
C(100) > I(1) => +100
I(1) < V(5) => -1
V(5) => +5

Result = 1994
```

This allows processing the string in one pass.

---

## 4. Java Code (Optimal Solution)

```java id="rti9"
class Solution {
    public int romanToInt(String s) {

        Map<Character, Integer> map = new HashMap<>();

        map.put('I',
        1);
        map.put('V',
        5);
        map.put('X',
        10);
        map.put('L',
        50);
        map.put('C',
        100);
        map.put('D',
        500);
        map.put('M',
        1000);

        int result = 0;

        for (int i = 0; i < s.length(); i++) {

            int current = map.get(s.charAt(i));

            if (i < s.length() - 1 &&
                current < map.get(s.charAt(i + 1))) {

                result -= current;
            } else {
                result += current;
            }
        }

        return result;
    }
}
```

---

## 5. Algorithm

1. Store Roman symbol values in a HashMap.
2. Initialize result = 0.
3. Traverse the string from left to right.
4. Get current symbol value.
5. If next symbol exists and is larger:

   * Subtract current value.
6. Otherwise:

   * Add current value.
7. Return result.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Simulation / String Traversal**

### Recognition Clues

Look for:

```text id="rti10"
Special symbol rules
Character processing
Current vs Next comparison
```

### Quick Memory Trick

```text id="rti11"
Smaller before larger?
Subtract

Otherwise?
Add
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="rti12"
O(n)
```

### Space Complexity

```text id="rti13"
O(1)
```

(Only fixed-size Roman symbol storage)

---

## 8. Interview Explanation

> The key observation is that Roman numerals follow a subtraction rule whenever a smaller numeral appears before a larger one. Instead of handling every special pair separately, I compare the current symbol with the next symbol.
>
> If the current value is smaller than the next value, I subtract it from the result; otherwise, I add it. This naturally handles cases such as IV, IX, XL, XC, CD, and CM.
>
> Since each character is processed once, the solution runs in O(n) time with constant extra space.

---

# 12. Integer to Roman

## 1. Problem Understanding

Given an integer, convert it into its Roman numeral representation.

### Example

```text id="itr1"
Input: 1994

Output: "MCMXCIV"
```

Roman numeral system includes both normal and subtractive values:

| Value | Symbol |
| ----- | ------ |
| 1000  | M      |
| 900   | CM     |
| 500   | D      |
| 400   | CD     |
| 100   | C      |
| 90    | XC     |
| 50    | L      |
| 40    | XL     |
| 10    | X      |
| 9     | IX     |
| 5     | V      |
| 4     | IV     |
| 1     | I      |

---

## 2. Brute Force Approach

### Idea

Build Roman numerals digit by digit:

```text id="itr2"
Thousands
Hundreds
Tens
Ones
```

using many if-else conditions.

### Drawback

Large amount of repetitive logic and harder implementation.

---

## 3. Most Efficient Approach

### Intuition

This is a Greedy problem.

Always choose the largest Roman value that does not exceed the current number.

Example:

```text id="itr3"1994

Take 1000 -> M
Remaining = 994

Take 900 -> CM
Remaining = 94

Take 90 -> XC
Remaining = 4

Take 4 -> IV

Answer = MCMXCIV
```

Since Roman numerals are built from largest to smallest values, the greedy choice is always correct.

---

## 4. Java Code (Optimal Solution)

```java id="itr4"
class Solution {
    public String intToRoman(int num) {

        int[] values = {
            1000,
            900,
            500,
            400,
            100,
            90,
            50,
            40,
            10,
            9,
            5,
            4,
            1
        };

        String[] romans = {
            "M",
            "CM",
            "D",
            "CD",
            "C",
            "XC",
            "L",
            "XL",
            "X",
            "IX",
            "V",
            "IV",
            "I"
        };

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < values.length; i++) {

            while (num >= values[i
            ]) {
                result.append(romans[i
                ]);
                num -= values[i
                ];
            }
        }

        return result.toString();
    }
}
```

---

## 5. Algorithm

1. Store Roman values in descending order.
2. Store corresponding Roman symbols.
3. Initialize StringBuilder.
4. Traverse values array.
5. While current value ≤ num:

   * Append Roman symbol.
   * Subtract value from num.
6. Continue until num becomes 0.
7. Return final string.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Greedy**

### Recognition Clues

Look for:

```text id="itr5"
Largest valid choice
Build answer incrementally
Always take maximum possible value
```

### Quick Memory Trick

```text id="itr6"
Roman Construction
=
Greedy Pick Largest Symbol
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="itr7"
O(1)
```

Reason:

* Roman values array contains only 13 elements.
* Maximum number constraint is limited (1–3999).

### Space Complexity

```text id="itr8"
O(1)
```

Ignoring output string.

---

## 8. Interview Explanation

> The Roman numeral system is naturally ordered from larger values to smaller values, making it suitable for a greedy approach.
>
> I maintain two arrays: one containing Roman values and another containing their corresponding symbols, including special subtractive cases such as 900 (CM),
400 (CD),
90 (XC), and 4 (IV).
>
> Starting from the largest value, I repeatedly append the corresponding Roman symbol while the number is greater than or equal to that value, then subtract the value from the number.
>
> This guarantees that the numeral is constructed correctly according to Roman numeral rules and produces the optimal representation.
>
> Since the list of Roman values is fixed, the solution effectively runs in constant time.

---

# Pattern Connection Between 13 and 12

| Problem              | Direction      | Pattern                       |
| -------------------- | -------------- | ----------------------------- |
| 13. Roman to Integer | Roman → Number | Simulation / String Traversal |
| 12. Integer to Roman | Number → Roman | Greedy                        |

### Interview Insight

```text id="combo1"
Roman to Integer
→ Read symbols and apply add/subtract rule

Integer to Roman
→ Build answer greedily from largest values
```

### Easy Memory Trick

```text id="combo2"
Read Roman?
Compare Current vs Next

Build Roman?
Pick Largest Possible Value
```

These two problems are often asked together because they test whether you understand Roman numeral rules in both directions.
----------------------------------------------------------------------------------------------

----------------------------------------------------------------------------------------------
Pattern 89: String to Integer (atoi)
----------------------------------------------------------------------------------------------

# 8. String to Integer (atoi)

## 1. Problem Understanding

Implement the `atoi()` function, which converts a string into a 32-bit signed integer.

The conversion follows these rules:

1. Ignore leading whitespace.
2. Check for an optional sign (`+` or `-`).
3. Read consecutive digits.
4. Stop when a non-digit character is encountered.
5. Clamp the result to the 32-bit integer range:

   * `[
    -2^31,
    2^31 - 1
]`
   * `[
    -2147483648,
    2147483647
]`

### Example

```text id="atoi1"
Input: "   -42"

Output: -42
```

```text id="atoi2"
Input: "4193 with words"

Output: 4193
```

```text id="atoi3"
Input: "words and 987"

Output: 0
```

---

## 2. Brute Force Approach

### Idea

Use built-in parsing methods such as:

```java id="atoi4"
Integer.parseInt()
```

and handle exceptions.

### Why Not Preferred?

* Interviewers expect manual implementation.
* Does not test understanding of parsing logic.
* Overflow handling is hidden internally.

---

## 3. Most Efficient Approach

### Intuition

This is a **String Parsing / Simulation** problem.

Process characters one by one:

1. Skip leading spaces.
2. Detect sign.
3. Build the number digit by digit.
4. Before adding a digit, check for overflow.
5. Return the final signed result.

### Key Observation

Overflow must be checked **before** multiplying by 10.

For positive overflow:

```text id="atoi5"
result > Integer.MAX_VALUE / 10

OR

result == Integer.MAX_VALUE / 10
and digit > 7
```

For negative overflow:

```text id="atoi6"
Return Integer.MIN_VALUE
```

---

## 4. Java Code (Optimal Solution)

```java id="atoi7"
class Solution {
    public int myAtoi(String s) {

        int i = 0;
        int n = s.length();

        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        int sign = 1;

        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            sign = s.charAt(i) == '-' ? -1 : 1;
            i++;
        }

        int result = 0;

        while (i < n && Character.isDigit(s.charAt(i))) {

            int digit = s.charAt(i) - '0';

            if (result > Integer.MAX_VALUE / 10 ||
                (result == Integer.MAX_VALUE / 10 &&
                 digit > 7)) {

                return sign == 1
                        ? Integer.MAX_VALUE
                        : Integer.MIN_VALUE;
            }

            result = result * 10 + digit;
            i++;
        }

        return result * sign;
    }
}
```

---

## 5. Algorithm

1. Skip leading spaces.
2. Determine sign (`+` or `-`).
3. Initialize result = 0.
4. Traverse digits.
5. Before updating result:

   * Check overflow.
6. Update:

```text id="atoi8"
result = result * 10 + digit
```

7. Stop when non-digit appears.
8. Return `result * sign`.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**String Parsing / Simulation**

### Recognition Clues

Look for:

```text id="atoi9"
Parse input
Convert string
Handle spaces
Handle sign
Handle overflow
```

### Quick Memory Trick

```text id="atoi10"
Skip Space
Read Sign
Read Digits
Check Overflow
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="atoi11"
O(n)
```

### Space Complexity

```text id="atoi12"
O(1)
```

---

## 8. Interview Explanation

> This problem requires implementing integer parsing manually while handling whitespace, optional signs, invalid characters, and overflow conditions.
>
> I first skip leading spaces and determine whether the number is positive or negative. Then I process consecutive digits and construct the number incrementally.
>
> Before adding each digit, I check whether multiplying the current result by 10 would exceed the 32-bit signed integer range. If so, I return the appropriate boundary value.
>
> Since every character is processed at most once, the solution runs in O(n) time with O(1) extra space.

---

# 65. Valid Number

## 1. Problem Understanding

Given a string `s`, determine whether it represents a valid number.

Valid examples:

```text id="vn1""2""0089""-0.1""+3.14""4.""-.9""2e10""-90E3""3e+7"
```

Invalid examples:

```text id="vn2""abc""1a""e3""99e2.5""--6""-+3"
```

The string may contain:

* Digits
* Sign (`+` or `-`)
* Decimal point (`.`)
* Exponent (`e` or `E`)

---

## 2. Brute Force Approach

### Idea

Try to manually enumerate every valid format:

```text id="vn3"
Integer
Decimal
Scientific Notation
```

using many conditions.

### Drawback

Becomes complicated and error-prone because of numerous valid combinations.

---

## 3. Most Efficient Approach

### Intuition

This is a **Finite State Validation / Parsing** problem.

Track four important conditions:

```text id="vn4"
digitSeen
dotSeen
eSeen
digitAfterE
```

### Rules

#### Digit

Always valid.

```text id="vn5"
digitSeen = true
```

---

#### Sign

Allowed only:

```text id="vn6"
At beginning

OR

Immediately after e/E
```

---

#### Decimal Point

Allowed only once.

Cannot appear after exponent.

```text id="vn7"
dotSeen == false
eSeen == false
```

---

#### Exponent

Allowed only once.

Must have a valid number before it.

```text id="vn8"
digitSeen == true
```

After exponent, at least one digit must appear.

---

## 4. Java Code (Optimal Solution)

```java id="vn9"
class Solution {
    public boolean isNumber(String s) {

        s = s.trim();

        boolean digitSeen = false;
        boolean dotSeen = false;
        boolean eSeen = false;
        boolean digitAfterE = true;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {

                digitSeen = true;

                if (eSeen) {
                    digitAfterE = true;
                }
            } else if (ch == '+' || ch == '-') {

                if (i != 0 &&
                    s.charAt(i - 1) != 'e' &&
                    s.charAt(i - 1) != 'E') {
                    return false;
                }
            } else if (ch == '.') {

                if (dotSeen || eSeen) {
                    return false;
                }

                dotSeen = true;
            } else if (ch == 'e' || ch == 'E') {

                if (eSeen || !digitSeen) {
                    return false;
                }

                eSeen = true;
                digitAfterE = false;
            } else {

                return false;
            }
        }

        return digitSeen && digitAfterE;
    }
}
```

---

## 5. Algorithm

1. Trim spaces.
2. Maintain:

   * digitSeen
   * dotSeen
   * eSeen
   * digitAfterE
3. Traverse each character.
4. Process based on type:

   * digit
   * sign
   * decimal point
   * exponent
5. Validate placement rules.
6. Return:

```text id="vn10"
digitSeen && digitAfterE
```

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**String Parsing / State Machine**

### Recognition Clues

Look for:

```text id="vn11"
Validate format
Scientific notation
Decimal number
Parsing rules
```

### Quick Memory Trick

Remember the four flags:

```text id="vn12"
Digit
Dot
Exponent
Digit After Exponent
```

Most interview solutions are built around these four states.

---

## 7. Complexity Analysis

### Time Complexity

```text id="vn13"
O(n)
```

### Space Complexity

```text id="vn14"
O(1)
```

---

## 8. Interview Explanation

> This problem is essentially a format validation problem. Instead of generating all valid number patterns, I validate the string while scanning it once.
>
> I maintain four state variables:
>
> * Whether a digit has been seen.
> * Whether a decimal point has been used.
> * Whether an exponent has been used.
> * Whether there is at least one digit after the exponent.
>
> While traversing the string, each character is validated according to these rules. A decimal point cannot appear after an exponent, an exponent must have digits before it, and signs are only valid at the start or immediately after an exponent.
>
> After processing all characters, the string is valid only if a digit exists and the exponent portion, if present, contains digits.
>
> This achieves O(n) time complexity with constant extra space.

---

# Pattern Connection Between 8 and 65

| Problem                     | Goal                      | Pattern                     |
| --------------------------- | ------------------------- | --------------------------- |
| 8. String to Integer (atoi) | Convert string to integer | String Parsing / Simulation |
| 65. Valid Number            | Validate numeric format   | State Machine / Parsing     |

### Interview Insight

```text id="comboA"
atoi
→ Parse and build value

Valid Number
→ Parse and validate structure
```

### Quick Memory Trick

```text id="comboB"
Need Number?
Parse Digits

Need Validation?
Track States
```

Both problems test a candidate's ability to process strings carefully, handle edge cases, and implement robust parsing logic without relying on built-in conversion utilities.


----------------------------------------------------------------------------------------------


----------------------------------------------------------------------------------------------
Pattern 90: Manual Simulation 
----------------------------------------------------------------------------------------------
# 43. Multiply Strings

## 1. Problem Understanding

Given two non-negative integers represented as strings, return their product as a string.

You are **not allowed** to use:

```text id="ms1"
BigInteger
Integer.parseInt()
Long.parseLong()
```

The numbers can be very large, so direct numeric conversion is not possible.

### Example

```text id="ms2"
Input:
num1 = "123"
num2 = "456"

Output: "56088"
```

### Key Observation

This problem is essentially asking us to simulate the multiplication method we learned in school.

---

## 2. Brute Force Approach

### Idea

Convert both strings into integers and multiply.

```java id="ms3"
int a = Integer.parseInt(num1);
int b = Integer.parseInt(num2);
return String.valueOf(a * b);
```

### Why Not Valid?

* Violates problem constraints.
* Large inputs may overflow.

### Time Complexity

```text id="ms4"
O(1)
```

(Not acceptable because of constraints.)

---

## 3. Most Efficient Approach

### Intuition

Use **Grade School Multiplication**.

Example:

```text id="ms5"123
   ×  456
   ------
      738
     615
    492
   ------
    56088
```

For digits at indices:

```text id="ms6"
i from num1
j from num2
```

their multiplication contributes to:

```text id="ms7"
position i + j + 1
```

Use an integer array to store intermediate results.

---

## 4. Java Code (Optimal Solution)

```java id="ms8"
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

                int mul = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');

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

---

## 5. Algorithm

1. Handle zero case.
2. Create result array of size `m + n`.
3. Traverse num1 from right to left.
4. Traverse num2 from right to left.
5. Multiply digits.
6. Add contribution into proper positions.
7. Handle carry.
8. Build final string.
9. Remove leading zeros.
10. Return answer.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Simulation / Mathematical String Processing**

### Recognition Clues

Look for:

```text id="ms9"
Multiply large numbers
String representation
No BigInteger allowed
```

### Quick Memory Trick

```text id="ms10"
Large Number + String
=> Simulate School Multiplication
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="ms11"
O(m × n)
```

### Space Complexity

```text id="ms12"
O(m + n)
```

---

## 8. Interview Explanation

> Since the input numbers can be larger than built-in numeric types, direct conversion is not possible. Therefore, I simulate the traditional multiplication process taught in school.
>
> For every pair of digits, I calculate their product and place the result into the appropriate positions inside an integer array. The array size is m + n because the product of two numbers with lengths m and n can contain at most m + n digits.
>
> After processing all digit pairs and handling carries, I convert the array into a string while skipping leading zeros.
>
> This approach runs in O(m × n) time and is the standard optimal solution.

---

# 415. Add Strings

## 1. Problem Understanding

Given two non-negative integers represented as strings, return their sum as a string.

You cannot directly convert the strings into integers.

### Example

```text id="as1"
Input:
num1 = "11"
num2 = "123"

Output: "134"
```

---

## 2. Brute Force Approach

### Idea

Convert both strings to integers and add them.

### Why Not Valid?

The numbers may exceed the range of built-in numeric types.

---

## 3. Most Efficient Approach

### Intuition

Perform addition exactly like manual arithmetic.

```text id="as2"123
+  11
-----
  134
```

Process digits from right to left.

Maintain:

```text id="as3"
carry
```

---

## 4. Java Code (Optimal Solution)

```java id="as4"
class Solution {
    public String addStrings(String num1, String num2) {

        int i = num1.length() - 1;
        int j = num2.length() - 1;

        int carry = 0;

        StringBuilder sb = new StringBuilder();

        while (i >= 0 || j >= 0 || carry > 0) {

            int digit1 = (i >= 0)
                    ? num1.charAt(i--) - '0'
                    : 0;

            int digit2 = (j >= 0)
                    ? num2.charAt(j--) - '0'
                    : 0;

            int sum = digit1 + digit2 + carry;

            sb.append(sum % 10);

            carry = sum / 10;
        }

        return sb.reverse().toString();
    }
}
```

---

## 5. Algorithm

1. Start from last index of both strings.
2. Initialize carry = 0.
3. Add corresponding digits.
4. Append unit digit.
5. Update carry.
6. Continue until all digits and carry are processed.
7. Reverse result.
8. Return answer.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Two Pointers from End + Simulation**

### Recognition Clues

Look for:

```text id="as5"
Add large numbers
String input
No integer conversion
```

### Quick Memory Trick

```text id="as6"
String Addition
=> Move Right to Left
=> Carry Forward
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="as7"
O(max(m, n))
```

### Space Complexity

```text id="as8"
O(max(m, n))
```

(Result string)

---

## 8. Interview Explanation

> Since the numbers may be larger than standard integer limits, I perform digit-by-digit addition manually.
>
> Starting from the least significant digits, I add corresponding digits along with any carry from the previous step. The unit digit becomes part of the answer, while the remaining value becomes the next carry.
>
> I continue until both strings are exhausted and no carry remains.
>
> This approach processes each digit once, resulting in O(max(m,n)) time complexity.

---

# 67. Add Binary

## 1. Problem Understanding

Given two binary strings, return their binary sum.

### Example

```text id="ab1"
Input:
a = "11"
b = "1"

Output: "100"
```

### Key Observation

This is identical to **Add Strings**, except the base is 2 instead of 10.

---

## 2. Brute Force Approach

### Idea

Convert binary strings into decimal integers.

```text id="ab2"
Binary -> Decimal
Add
Convert back
```

### Why Not Valid?

Large binary strings can exceed integer limits.

---

## 3. Most Efficient Approach

### Intuition

Use binary addition rules.

```text id="ab3"0 + 0 = 0
0 + 1 = 1
1 + 1 = 10
1 + 1 + 1 = 11
```

Maintain:

```text id="ab4"
carry
```

Process from right to left.

---

## 4. Java Code (Optimal Solution)

```java id="ab5"
class Solution {
    public String addBinary(String a, String b) {

        int i = a.length() - 1;
        int j = b.length() - 1;

        int carry = 0;

        StringBuilder sb = new StringBuilder();

        while (i >= 0 || j >= 0 || carry > 0) {

            int sum = carry;

            if (i >= 0) {
                sum += a.charAt(i--) - '0';
            }

            if (j >= 0) {
                sum += b.charAt(j--) - '0';
            }

            sb.append(sum % 2);

            carry = sum / 2;
        }

        return sb.reverse().toString();
    }
}
```

---

## 5. Algorithm

1. Initialize pointers at the end of both strings.
2. Maintain carry.
3. Add current binary digits.
4. Append:

```text id="ab6"
sum % 2
```

5. Update:

```text id="ab7"
carry = sum / 2
```

6. Continue until all digits are processed.
7. Reverse and return.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Two Pointers + Binary Simulation**

### Recognition Clues

Look for:

```text id="ab8"
Binary strings
Add binary
Large binary values
```

### Quick Memory Trick

```text id="ab9"
Same as Add Strings
But Base = 2
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="ab10"
O(max(m, n))
```

### Space Complexity

```text id="ab11"
O(max(m, n))
```

---

## 8. Interview Explanation

> This problem is essentially the binary version of string addition. Since the inputs may be very large, converting them into integers is not reliable.
>
> I process both strings from right to left while maintaining a carry. At each step, I add the current bits and the carry, append the resulting bit using sum % 2, and update the carry using sum / 2.
>
> After all digits have been processed, I reverse the constructed string and return it.
>
> The solution runs in O(max(m,n)) time and uses O(max(m,n)) space for the result.

---

# Pattern Connection Between 43,415, and 67

| Problem              | Core Idea               | Pattern                   |
| -------------------- | ----------------------- | ------------------------- |
| 415. Add Strings     | Manual decimal addition | Two Pointers + Simulation |
| 67. Add Binary       | Manual binary addition  | Two Pointers + Simulation |
| 43. Multiply Strings | Manual multiplication   | Mathematical Simulation   |

### Interview Progression

```text id="final1"
Add Strings
      ↓
Add Binary
      ↓
Multiply Strings
```

### Quick Memory Trick

```text id="final2"
String + Arithmetic

Addition?
→ Right-to-Left + Carry

Multiplication?
→ School Multiplication Simulation
```

These three questions belong to the same family: **"Perform arithmetic on very large numbers stored as strings without using built-in numeric conversion."** They are frequently asked together in interviews to test string manipulation, carry handling, and simulation skills.
----------------------------------------------------------------------------------------------


----------------------------------------------------------------------------------------------
Pattern 91: String Matching 
----------------------------------------------------------------------------------------------
# String Matching / KMP Pattern Family

The following problems are strongly connected because they revolve around:

```text id="kmp1"
Pattern Matching
Prefix-Suffix Relationships
Substring Search
KMP Algorithm
```

A common interview progression is:

```text id="kmp2"
28. Find First Occurrence
        ↓
686. Repeated String Match
        ↓
796. Rotate String
        ↓
214. Shortest Palindrome
        ↓
3008. Find Beautiful Indices II
```

---

# 28. Find the Index of the First Occurrence in a String

## 1. Problem Understanding

Given:

```java id="kmp3"
haystack
needle
```

Return the first index where `needle` appears in `haystack`.

If not found:

```java id="kmp4"
return -1;
```

### Example

```text id="kmp5"
haystack = "sadbutsad"
needle   = "sad"

Output = 0
```

---

## 2. Brute Force Approach

### Idea

Check every possible starting position.

```text id="kmp6"
haystack:
sadbutsad

needle:
sad
```

Compare character by character.

### Time Complexity

```text id="kmp7"
O((n-m+1) × m)
≈ O(nm)
```

### Space Complexity

```text id="kmp8"
O(1)
```

---

## 3. Most Efficient Approach

### Intuition

Use **KMP (Knuth-Morris-Pratt)**.

Instead of restarting comparisons after a mismatch:

```text id="kmp9"
Use previously matched prefix information.
```

KMP preprocesses pattern into:

```text id="kmp10"
LPS = Longest Prefix which is also Suffix
```

---

## 4. Java Code (Optimal)

```java id="kmp11"
class Solution {
    public int strStr(String haystack, String needle) {
        // Precompute prefix-suffix matches for efficient fallback
        int[] lps = buildLPS(needle);

        int i = 0; // Pointer for haystack
        int j = 0; // Pointer for needle

        while (i < haystack.length()) {
            // If characters match, advance both pointers
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
            }
            // Entire needle matched; return starting index
            if (j == needle.length()) {
                return i - j;
            }
            // On mismatch, reuse LPS to avoid restarting
            else if (i < haystack.length()
                    && haystack.charAt(i) != needle.charAt(j)) {

                if (j != 0) {
                    j = lps[j - 1]; // Fall back to the longest valid prefix
                } else {
                    i++; // No prefix matched; check next text character
                }
            }
        }
        return -1; // Needle not found
    }

    private int[] buildLPS(String pattern) {
        int[] lps = new int[pattern.length()];

        int len = 0; // Length of the current matching prefix-suffix
        int i = 1;   // Start from the second character

        while (i < pattern.length()) {
            // Matching characters extend the prefix-suffix
            if (pattern.charAt(i) == pattern.charAt(len)) {
                lps[i++] = ++len;
            } else {

                if (len != 0) {
                    // Try a shorter prefix without moving i
                    len = lps[len - 1];
                } else {
                    // No matching prefix-suffix exists
                    lps[i++] = 0;
                }
            }
        }
        return lps;
    }
}
```

---

## Pattern to Identify Quickly

```text id="kmp12"
Find substring
Pattern search
Repeated matching
Multiple searches
```

Think:

```text id="kmp13"
KMP
```

---

## Complexity

```text id="kmp14"
Time: O(n + m)

Space: O(m)
```

---

## Interview Explanation

> A brute force solution compares the pattern from every position, leading to O(nm) complexity. KMP optimizes this by precomputing an LPS array that stores prefix-suffix information. When a mismatch occurs, instead of restarting from the beginning, we jump to the next valid matching position using the LPS values. This guarantees O(n + m) time complexity.

---

# 214. Shortest Palindrome

## 1. Problem Understanding

Add characters only at the front of the string to make it a palindrome.

Return the shortest possible palindrome.

### Example

```text id="sp1"
Input: "aacecaaa"

Output: "aaacecaaa"
```

---

## 2. Brute Force Approach

### Idea

Find the longest palindrome prefix.

Check every prefix.

```text id="sp2"
O(n²)
```

---

## 3. Most Efficient Approach

### Intuition

Create:

```text id="sp3"
s + "#" + reverse(s)
```

Example:

```text id="sp4"
abcd#dcba
```

Compute LPS.

The last LPS value tells us:

```text id="sp5"
Longest Palindromic Prefix
```

Everything after that must be added in reverse.

---

## 4. Java Code (Optimal)

```java id="sp6"
class Solution {

    public String shortestPalindrome(String s) {

        String rev =
                new StringBuilder(s).reverse().toString();

        String combined =
                s + "#" + rev;

        int[] lps = buildLPS(combined);

        int palindromeLength =
                lps[lps.length - 1
        ];

        String suffix =
                s.substring(palindromeLength);

        return new StringBuilder(suffix)
                .reverse()
                .toString() + s;
    }

    private int[] buildLPS(String str) {

        int[] lps = new int[str.length()
        ];

        int len = 0;
        int i = 1;

        while (i < str.length()) {

            if (str.charAt(i) == str.charAt(len)) {
                lps[i++
                ] = ++len;
            } else {

                if (len != 0) {
                    len = lps[len - 1
                    ];
                } else {
                    lps[i++
                    ] = 0;
                }
            }
        }

        return lps;
    }
}
```

---

## Pattern

```text id="sp7"
Longest Prefix
Longest Suffix
Palindrome Prefix
```

Think:

```text id="sp8"
KMP LPS Trick
```

---

## Complexity

```text id="sp9"
Time: O(n)

Space: O(n)
```

---

## Interview Explanation

> The key observation is that we need the longest prefix that is already a palindrome. Using KMP, I combine the string and its reverse and compute the LPS array. The final LPS value gives the longest palindromic prefix length. The remaining suffix is reversed and added to the front to construct the shortest palindrome in linear time.

---

# 686. Repeated String Match

## 1. Problem Understanding

Find the minimum number of repetitions of string `a` such that `b` becomes its substring.

### Example

```text id="rsm1"
a = "abcd"
b = "cdabcdab"

Output = 3
```

---

## 2. Brute Force Approach

Keep repeating:

```text id="rsm2"
abcd
abcdabcd
abcdabcdabcd
```

Check substring each time.

---

## 3. Most Efficient Approach

### Intuition

Repeat until length becomes:

```text id="rsm3"
>= b.length()
```

Then check:

```text id="rsm4"
repeat
repeat + one extra copy
```

using KMP or contains().

---

## Java Code

```java id="rsm5"
class Solution {

    public int repeatedStringMatch(String a, String b) {

        StringBuilder sb = new StringBuilder(a);

        int count = 1;

        while (sb.length() < b.length()) {
            sb.append(a);
            count++;
        }

        if (sb.indexOf(b) != -1)
            return count;

        sb.append(a);

        if (sb.indexOf(b) != -1)
            return count + 1;

        return -1;
    }
}
```

---

## Pattern

```text id="rsm6"
Repeated pattern
Substring after repetitions
```

Think:

```text id="rsm7"
Build + KMP
```

---

## Complexity

```text id="rsm8"
Time: O(n + m)

Space: O(n)
```

---

## Interview Explanation

> Since b can only start near the end of one repetition and continue into the next, checking up to one extra repetition beyond the minimum required length is sufficient. After constructing the repeated string, I perform substring matching. If found, I return the repetition count; otherwise, the answer is -1.

---

# 796. Rotate String

## 1. Problem Understanding

Determine whether `goal` can be obtained by rotating `s`.

### Example

```text id="rot1"
s = "abcde"

goal = "cdeab"

Output = true
```

---

## 2. Brute Force Approach

Generate all rotations.

```text id="rot2"
abcde
bcdea
cdeab
...
```

Compare.

---

## 3. Most Efficient Approach

### Observation

All rotations of a string appear inside:

```text id="rot3"
s + s
```

Example:

```text id="rot4"
abcdeabcde
```

Contains:

```text id="rot5"
bcdea
cdeab
deabc
```

---

## 4. Java Code

```java id="rot6"
class Solution {

    public boolean rotateString(String s,
                                String goal) {

        if (s.length() != goal.length())
            return false;

        return (s + s).contains(goal);
    }
}
```

---

## Pattern

```text id="rot7"
Rotation
Circular String
```

Think:

```text id="rot8"
s+s
```

---

## Complexity

```text id="rot9"
Time: O(n)

Space: O(n)
```

---

## Interview Explanation

> A rotated string is always a substring of the original string concatenated with itself. Therefore, after confirming both strings have equal length, I simply check whether goal exists inside s+s. This avoids generating all rotations and yields a linear-time solution.

---

# 3008. Find Beautiful Indices in the Given Array II

## 1. Problem Understanding

Find all indices where:

```text id="bi1"
a occurs at index i

AND

there exists an occurrence of b
within distance k
```

---

## 2. Brute Force Approach

Find all occurrences of `a`.

For each occurrence:

```text id="bi2"
Check every occurrence of b
```

### Complexity

```text id="bi3"
O(A × B)
```

Too slow.

---

## 3. Most Efficient Approach

### Intuition

1. Use KMP to find all occurrences of:

```text id="bi4"
a
b
```

2. Store indices.

3. For each occurrence of `a`:

```text id="bi5"
Binary Search nearest occurrence of b
```

Check if:

```text id="bi6"
|i - j| <= k
```

---

## Pattern

```text id="bi7"
Multiple Pattern Matching
Nearest Occurrence
```

Think:

```text id="bi8"
KMP + Binary Search
```

---

## Complexity

```text id="bi9"
KMP: O(n)

Binary Search:
O(A log B)

Total:
O(n + A log B)
```

---

## Interview Explanation

> The challenge is efficiently finding all occurrences of two patterns within a large string. I first use KMP to obtain every occurrence of a and b in linear time. Then, for each occurrence of a, I use binary search on the sorted list of b occurrences to locate the closest valid index. This avoids quadratic comparisons and reduces the complexity to O(n + A log B).

---

# Pattern Summary (Most Important Interview Takeaway)

| Problem                    | Core Pattern                  |
| -------------------------- | ----------------------------- |
| 28. Find First Occurrence  | KMP                           |
| 214. Shortest Palindrome   | KMP + LPS                     |
| 686. Repeated String Match | KMP / Substring Matching      |
| 796. Rotate String         | String Rotation Trick (`s+s`) |
| 3008. Beautiful Indices II | KMP + Binary Search           |

### Quick Recognition Guide

```text id="summary1"
Substring Search?
→ KMP

Longest Prefix = Suffix?
→ LPS

Rotation?
→ s + s

Find All Occurrences?
→ KMP

Occurrences + Distance Constraint?
→ KMP + Binary Search
```

### Interview Memory Trick

```text id="summary2"
KMP solves:

Search Pattern
Repeated Pattern
Prefix/Suffix Pattern
Multiple Occurrence Pattern
```

If a problem mentions **substring search, pattern matching, prefix-suffix relationships, or repeated patterns**, KMP should immediately be considered as one of the primary approaches.
----------------------------------------------------------------------------------------------


----------------------------------------------------------------------------------------------
# Pattern 92: Repeated Substring Pattern Detection

This pattern is commonly used when a string is formed by repeating a smaller substring multiple times.

Typical interview signals:

```text id="rsp1"
Repeated pattern
Repeated substring
Periodic string
Repeated occurrences
String constructed multiple times
```

The most important problems in this pattern are:

1. **459. Repeated Substring Pattern**
2. **28. Find the Index of the First Occurrence in a String**
3. **686. Repeated String Match**

The underlying concepts are:

```text id="rsp2"
KMP
LPS Array
Pattern Matching
Prefix-Suffix Relationship
```

---

# 459. Repeated Substring Pattern

## 1. Problem Understanding

Given a string `s`, determine whether it can be constructed by taking a substring and repeating it multiple times.

### Example

```text id="rsp3"
Input: "abab"

Output: true

Explanation: "ab" repeated twice
```

```text id="rsp4"
Input: "aba"

Output: false
```

```text id="rsp5"
Input: "abcabcabcabc"

Output: true

Explanation: "abc" repeated 4 times
```

---

## 2. Brute Force Approach

### Idea

Try every possible substring length.

For each candidate substring:

1. Extract substring.
2. Repeat it enough times.
3. Compare with original string.

### Example

```text id="rsp6"
s = "abcabcabc"

Try: "a""ab""abc" ✓
"abca"
...
```

### Time Complexity

```text id="rsp7"
O(n²)
```

### Space Complexity

```text id="rsp8"
O(n)
```

---

## 3. Most Efficient Approach

### Intuition (KMP / LPS)

If a string is formed by repeating a substring:

```text id="rsp9"
Prefix = Suffix
```

Use KMP's LPS array.

Example:

```text id="rsp10"
abab

LPS: 0 0 1 2
```

Last LPS value:

```text id="rsp11"2
```

means:

```text id="rsp12"
Longest Prefix-Suffix Length = 2
```

If:

```text id="rsp13"
lpsLast > 0

AND

n % (n - lpsLast) == 0
```

then the string is formed by repeating a substring.

---

## 4. Java Code (Optimal)

```java id="rsp14"
class Solution {

    public boolean repeatedSubstringPattern(String s) {

        int n = s.length();

        int[] lps = buildLPS(s);

        int len = lps[n - 1
        ];

        return len > 0 &&
               n % (n - len) == 0;
    }

    private int[] buildLPS(String pattern) {

        int[] lps = new int[pattern.length()
        ];

        int len = 0;
        int i = 1;

        while (i < pattern.length()) {

            if (pattern.charAt(i) == pattern.charAt(len)) {

                lps[i++
                ] = ++len;
            } else {

                if (len != 0) {
                    len = lps[len - 1
                    ];
                } else {
                    lps[i++
                    ] = 0;
                }
            }
        }

        return lps;
    }
}
```

---

## 5. Algorithm

1. Build LPS array for the string.
2. Let:

```text id="rsp15"
len = lps[n-1
]
```

3. If:

```text id="rsp16"
len == 0
```

return false.

4. Check:

```text id="rsp17"
n % (n - len) == 0
```

5. If true, repeated substring exists.
6. Otherwise return false.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**KMP + Prefix-Suffix Detection**

### Recognition Clues

Look for:

```text id="rsp18"
Repeated substring
Periodic string
Pattern repeated multiple times
```

### Quick Memory Trick

```text id="rsp19"
Repeated Pattern
=
Last LPS > 0
AND
n % (n-LPS) == 0
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="rsp20"
O(n)
```

### Space Complexity

```text id="rsp21"
O(n)
```

---

## 8. Interview Explanation

> The key observation is that if a string is made by repeating a smaller substring, then part of the string must appear both as a prefix and as a suffix. KMP's LPS array helps identify the longest prefix that is also a suffix.
>
> If the last LPS value is greater than zero, it indicates repetition. The repeating unit length becomes `n - lps[n-1
]`. If the string length is divisible by this unit length, then the string is composed entirely of repeated copies of that substring.
>
> This gives an O(n) solution.

---

# 28. Find the Index of the First Occurrence in a String

## 1. Problem Understanding

Given:

```java id="fo1"
haystack
needle
```

Find the first index where `needle` occurs in `haystack`.

Return:

```java id="fo2"-1
```

if not found.

---

## 2. Brute Force Approach

Compare pattern from every possible position.

### Time Complexity

```text id="fo3"
O(n × m)
```

### Space Complexity

```text id="fo4"
O(1)
```

---

## 3. Most Efficient Approach

### Intuition

Use **KMP**.

Instead of restarting after mismatch:

```text id="fo5"
Reuse previously matched prefix information.
```

LPS array tells us where to continue matching.

---

## 4. Java Code (Optimal)

```java id="fo6"
class Solution {

    public int strStr(String haystack, String needle) {

        int[] lps = buildLPS(needle);

        int i = 0;
        int j = 0;

        while (i < haystack.length()) {

            if (haystack.charAt(i) ==
                needle.charAt(j)) {

                i++;
                j++;
            }

            if (j == needle.length()) {
                return i - j;
            }

            else if (i < haystack.length() &&
                     haystack.charAt(i)
                     != needle.charAt(j)) {

                if (j != 0)
                    j = lps[j - 1
                ];
                else
                    i++;
            }
        }

        return -1;
    }

    private int[] buildLPS(String p) {

        int[] lps = new int[p.length()
        ];

        int len = 0;
        int i = 1;

        while (i < p.length()) {

            if (p.charAt(i) == p.charAt(len)) {
                lps[i++
                ] = ++len;
            } else {

                if (len != 0)
                    len = lps[len - 1
                ];
                else
                    lps[i++
                ] = 0;
            }
        }

        return lps;
    }
}
```

---

## 5. Algorithm

1. Build LPS for pattern.
2. Compare text and pattern.
3. On match:

   * Move both pointers.
4. On mismatch:

   * Jump using LPS.
5. Return first occurrence index.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**KMP Pattern Matching**

### Recognition Clues

```text id="fo7"
Substring search
Pattern search
Search in text
```

Think:

```text id="fo8"
KMP
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="fo9"
O(n + m)
```

### Space Complexity

```text id="fo10"
O(m)
```

---

## 8. Interview Explanation

> A brute force approach restarts matching after every mismatch, leading to O(nm) complexity. KMP improves this by preprocessing the pattern into an LPS array. When a mismatch occurs, the LPS array tells us the next valid position to continue matching, eliminating redundant comparisons and achieving O(n + m) time complexity.

---

# 686. Repeated String Match

## 1. Problem Understanding

Given strings:

```java id="rsm1"
a
b
```

Return the minimum number of repetitions of `a` such that `b` becomes a substring.

### Example

```text id="rsm2"
a = "abcd"

b = "cdabcdab"

Output = 3
```

---

## 2. Brute Force Approach

Keep appending `a`.

After each append:

```text id="rsm3"
Check if b exists.
```

### Time Complexity

Potentially:

```text id="rsm4"
O(n²)
```

depending on substring matching.

---

## 3. Most Efficient Approach

### Intuition

Repeat `a` until length becomes:

```text id="rsm5"
>= b.length()
```

Then check:

```text id="rsm6"
current string
current string + one extra copy
```

Why one extra copy?

Because `b` may start near the end of one repetition and continue into the next.

Use KMP (or efficient substring search).

---

## 4. Java Code (Optimal)

```java id="rsm7"
class Solution {

    public int repeatedStringMatch(String a,
                                   String b) {

        StringBuilder sb =
                new StringBuilder(a);

        int count = 1;

        while (sb.length() < b.length()) {

            sb.append(a);
            count++;
        }

        if (sb.indexOf(b) != -1)
            return count;

        sb.append(a);

        if (sb.indexOf(b) != -1)
            return count + 1;

        return -1;
    }
}
```

---

## 5. Algorithm

1. Start with one copy of `a`.
2. Repeat until length ≥ `b.length()`.
3. Check whether `b` exists.
4. If not found:

   * Add one more copy.
5. Check again.
6. Return count or -1.

---

## 6. Pattern to Identify & Remember Quickly

### Pattern

**Repeated Pattern Matching**

### Recognition Clues

```text id="rsm8"
Repeated string
Substring after repetition
Minimum repetitions
```

### Quick Memory Trick

```text id="rsm9"
Repeat Until Length >= Target
Then Check Once More
```

---

## 7. Complexity Analysis

### Time Complexity

```text id="rsm10"
O(n + m)
```

(using efficient matching/KMP)

### Space Complexity

```text id="rsm11"
O(n + m)
```

---

## 8. Interview Explanation

> The important observation is that once the repeated string length reaches or exceeds the target string length, only one additional repetition is needed to cover overlap cases. After constructing the repeated string, I perform substring matching. If the target is found, I return the repetition count; otherwise, I check one more repetition before concluding that it is impossible.

---

# Pattern Summary: Repeated Substring Detection

| Problem                         | Core Idea               | Pattern               |
| ------------------------------- | ----------------------- | --------------------- |
| 459. Repeated Substring Pattern | Detect periodic string  | KMP + LPS             |
| 28. Find First Occurrence       | Search pattern in text  | KMP                   |
| 686. Repeated String Match      | Repeated pattern search | KMP / String Matching |

---

# Interview Recognition Guide

### If the question says:

```text id="final1"
Repeated substring
Repeated pattern
Periodic string
Prefix = Suffix
```

Think:

```text id="final2"
LPS Array
KMP
```

### If the question says:

```text id="final3"
Find pattern
Find occurrence
Substring search
```

Think:

```text id="final4"
KMP
```

### If the question says:

```text id="final5"
Repeat string until another string appears
```

Think:

```text id="final6"
Build Repetitions
+
KMP Search
```

---

## Ultimate Memory Formula

```text id="final7"
KMP Family

Search Pattern
→ 28

Repeated Substring
→ 459

Repeated String Matching
→ 686
```

All three problems rely on the same interview concept:

```text id="final8"
Longest Prefix = Suffix
Efficient Pattern Matching
Avoid Rechecking Characters
```

Mastering the **LPS array** and **KMP algorithm** makes this entire pattern family significantly easier to solve and explain during interviews.

----------------------------------------------------------------------------------------------