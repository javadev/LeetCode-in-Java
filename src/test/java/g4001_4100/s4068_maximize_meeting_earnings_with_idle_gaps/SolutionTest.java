package g4001_4100.s4068_maximize_meeting_earnings_with_idle_gaps;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void maxEarnings() {
        assertThat(new Solution().maxEarnings(new int[][] {{2, 5, 4}, {6, 8, 3}}), equalTo(8L));
    }

    @Test
    void maxEarnings2() {
        assertThat(
                new Solution().maxEarnings(new int[][] {{3, 5, 4}, {4, 7, 8}, {8, 10, 3}}),
                equalTo(12L));
    }

    @Test
    void maxEarnings3() {
        assertThat(
                new Solution().maxEarnings(new int[][] {{1, 2, 2}, {4, 5, 2}, {7, 9, 3}}),
                equalTo(11L));
    }
}
