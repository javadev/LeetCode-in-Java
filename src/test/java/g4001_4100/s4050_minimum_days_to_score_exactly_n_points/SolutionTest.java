package g4001_4100.s4050_minimum_days_to_score_exactly_n_points;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void minDays() {
        assertThat(new Solution().minDays(2), equalTo(3));
    }

    @Test
    void minDays2() {
        assertThat(new Solution().minDays(9), equalTo(6));
    }

    @Test
    void minDays3() {
        assertThat(new Solution().minDays(12), equalTo(7));
    }
}
