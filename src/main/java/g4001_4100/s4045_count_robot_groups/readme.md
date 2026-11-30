4045\. Count Robot Groups

Medium

You are given a strictly increasing integer array `position`, where `position[i]` is the initial position of the <code>i<sup>th</sup></code> robot at time `t = 0`.

You are also given an integer array `speed`, where `speed[i]` is the constant speed of the <code>i<sup>th</sup></code> robot in units per second, and an integer `distance`.

Time is **continuous** and measured in seconds. A robot or group with speed `v` moves `v * t` units to the right over any interval of `t` seconds.

Whenever the distance between two robots or groups becomes at most `distance`, they merge into a single group.

If multiple robots or groups satisfy the merging condition at the same time, all merges happen **simultaneously**. In particular, every connected collection of robots or groups whose consecutive positions differ by at most `distance` merges into one group.

After a merge, the resulting group takes the current position and speed of the **rightmost robot** in that group. Once merged, robots never separate.

Return the number of groups remaining after all possible merges have occurred.

**Example 1:**

**Input:** position = [1,5,6,20], speed = [4,3,2,3], distance = 1

**Output:** 2

**Explanation:**

**![](https://assets.leetcode.com/uploads/2026/08/09/c4drawio.png)**

*   Initially, the groups are {R<sub>1</sub>}, {R<sub>2</sub>}, {R<sub>3</sub>}, and {R<sub>4</sub>}.
*   At `t = 0`, the robots R<sub>2</sub> and R<sub>3</sub> at positions 5 and 6, respectively, merge because they are 1 unit apart. The resulting group moves with the position and speed of the rightmost robot R<sub>3</sub>. The groups are now {R<sub>1</sub>}, {R<sub>2</sub>, R<sub>3</sub>}, and {R<sub>4</sub>}.
*   Later at `t = 2`, the robot R<sub>1</sub> catches up to the group {R<sub>2</sub>, R<sub>3</sub>} and merges with it. The groups are now {R<sub>1</sub>, R<sub>2</sub>, R<sub>3</sub>} and {R<sub>4</sub>}.

Thus, the answer is 2.

**Example 2:**

**Input:** position = [1,5,9], speed = [3,2,2], distance = 2

**Output:** 2

**Explanation:**

**![](https://assets.leetcode.com/uploads/2026/08/09/c5.png)**

*   Initially, the groups are {R<sub>1</sub>}, {R<sub>2</sub>}, and {R<sub>3</sub>}.
*   At `t = 2`, the robot R<sub>1</sub> catches up to the robot R<sub>2</sub> and merges with it. The resulting group moves with the position and speed of the rightmost robot R<sub>2</sub>. The groups are now {R<sub>1</sub>, R<sub>2</sub>} and {R<sub>3</sub>}.

Thus, the answer is 2.

**Example 3:**

**Input:** position = [9], speed = [8], distance = 5

**Output:** 1

**Explanation:**

Initially, there is only one group. Therefore, the answer is 1.

**Constraints:**

*   <code>1 <= position.length == speed.length <= 10<sup>5</sup></code>
*   <code>1 <= position[i], speed[i], distance <= 10<sup>9</sup></code>
*   `position` is strictly increasing.