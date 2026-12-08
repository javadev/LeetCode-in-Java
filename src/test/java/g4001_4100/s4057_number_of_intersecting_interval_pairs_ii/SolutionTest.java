package g4001_4100.s4057_number_of_intersecting_interval_pairs_ii;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void countIntersectingIntervals() {
        assertThat(
                new Solution().countIntersectingIntervals(new int[][] {{1, 2}, {2, 3}, {3, 4}}),
                equalTo(2L));
    }

    @Test
    void countIntersectingIntervals2() {
        assertThat(
                new Solution().countIntersectingIntervals(new int[][] {{1, 5}, {2, 4}, {3, 6}}),
                equalTo(3L));
    }

    @Test
    void countIntersectingIntervals3() {
        assertThat(
                new Solution().countIntersectingIntervals(new int[][] {{1, 2}, {3, 4}, {5, 6}}),
                equalTo(0L));
    }
}
