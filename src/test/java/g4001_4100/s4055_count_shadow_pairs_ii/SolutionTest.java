package g4001_4100.s4055_count_shadow_pairs_ii;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void shadowPairs() {
        assertThat(new Solution().shadowPairs(new int[] {3, 1, 4, 2, 5}), equalTo(5));
    }

    @Test
    void shadowPairs2() {
        assertThat(new Solution().shadowPairs(new int[] {6, 7, 8, 9}), equalTo(3));
    }
}
