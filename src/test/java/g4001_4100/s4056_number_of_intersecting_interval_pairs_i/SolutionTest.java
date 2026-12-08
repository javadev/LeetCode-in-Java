package g4001_4100.s4056_number_of_intersecting_interval_pairs_i;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void countIntersectingIntervals() {
        assertThat(
                new Solution().countIntersectingIntervals(new int[][] {{1, 2}, {2, 3}, {3, 4}}),
                equalTo(2));
    }

    @Test
    void countIntersectingIntervals2() {
        assertThat(
                new Solution().countIntersectingIntervals(new int[][] {{1, 5}, {2, 4}, {3, 6}}),
                equalTo(3));
    }

    @Test
    void countIntersectingIntervals3() {
        assertThat(
                new Solution().countIntersectingIntervals(new int[][] {{1, 2}, {3, 4}, {5, 6}}),
                equalTo(0));
    }
}
