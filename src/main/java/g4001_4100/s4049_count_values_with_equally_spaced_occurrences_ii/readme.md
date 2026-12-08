4049\. Count Values With Equally Spaced Occurrences II

Medium

You are given an integer array `nums`.

An integer `x` is called **special** if:

*   `x` appears **at least three** times in `nums`.
*   **All** occurrences of `x` are **equally spaced** in `nums`. In other words, if all occurrences of `x` are at indices <code>i<sub>1</sub> < i<sub>2</sub> < ... < i<sub>m</sub></code>, then <code>i<sub>2</sub> - i<sub>1</sub> = i<sub>3</sub> - i<sub>2</sub> = ... = i<sub>m</sub> - i<sub>m-1</sub></code>.

Return the number of **distinct** special integers in `nums`.

**Example 1:**

**Input:** nums = [1,8,1,5,1,5,8,5]

**Output:** 2

**Explanation:**

*   1 is special because it occurs at equally spaced indices 0, 2, and 4.
*   5 is special because it occurs at equally spaced indices 3, 5, and 7.
*   8 is not special because it occurs only twice.

Therefore, the answer is 2.

**Example 2:**

**Input:** nums = [8,8,8,8]

**Output:** 1

**Explanation:**

8 is special because it occurs at equally spaced indices 0, 1, 2, and 3. Therefore, the answer is 1.

**Example 3:**

**Input:** nums = [8,6,6,8,8]

**Output:** 0

**Explanation:**

8 occurs at indices 0, 3, and 4, which are not equally spaced. 6 occurs only twice. Therefore, no integer is special.

**Constraints:**

*   <code>3 <= nums.length <= 10<sup>5</sup></code>
*   <code>1 <= nums[i] <= 10<sup>9</sup></code>