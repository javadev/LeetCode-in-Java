package g4001_4100.s4059_lexicographically_largest_power_array;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void largestPower() {
        assertThat(
                new Solution().largestPower(new int[] {7, 5}),
                equalTo(new int[] {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 1, 2}));
    }

    @Test
    void largestPower2() {
        assertThat(
                new Solution().largestPower(new int[] {3, 1, 7}),
                equalTo(new int[] {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3}));
    }
}
