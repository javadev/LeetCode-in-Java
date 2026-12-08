package g4001_4100.s4051_count_subarrays_with_distant_sums;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void distantSubarrays() {
        assertThat(new Solution().distantSubarrays(new int[] {1, 2, 1}, 4L, 1), equalTo(5L));
    }

    @Test
    void distantSubarrays2() {
        assertThat(new Solution().distantSubarrays(new int[] {2, -1, 3}, 2L, 2), equalTo(2L));
    }

    @Test
    void distantSubarrays3() {
        assertThat(new Solution().distantSubarrays(new int[] {-3, 1, 2}, 0L, 3), equalTo(2L));
    }
}
