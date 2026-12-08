package g4001_4100.s4054_count_shadow_pairs_i;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void shadowPairs() {
        assertThat(new Solution().shadowPairs(new int[] {3, 1, 4, 1, 5}), equalTo(3L));
    }

    @Test
    void shadowPairs2() {
        assertThat(new Solution().shadowPairs(new int[] {6, 7, 6, 6, 7}), equalTo(4L));
    }

    @Test
    void shadowPairs3() {
        assertThat(new Solution().shadowPairs(new int[] {1, 2, 3, 4}), equalTo(6L));
    }
}
