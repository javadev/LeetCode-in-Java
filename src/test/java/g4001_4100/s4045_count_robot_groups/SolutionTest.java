package g4001_4100.s4045_count_robot_groups;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void countGroups() {
        assertThat(
                new Solution().countGroups(new int[] {1, 5, 6, 20}, new int[] {4, 3, 2, 3}, 1),
                equalTo(2));
    }

    @Test
    void countGroups2() {
        assertThat(
                new Solution().countGroups(new int[] {1, 5, 9}, new int[] {3, 2, 2}, 2),
                equalTo(2));
    }

    @Test
    void countGroups3() {
        assertThat(new Solution().countGroups(new int[] {9}, new int[] {8}, 5), equalTo(1));
    }
}
