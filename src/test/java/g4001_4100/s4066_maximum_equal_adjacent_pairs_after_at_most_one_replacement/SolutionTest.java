package g4001_4100.s4066_maximum_equal_adjacent_pairs_after_at_most_one_replacement;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void maxEqualAdjacentPairs() {
        assertThat(new Solution().maxEqualAdjacentPairs(new int[] {1, 2, 3, 2}), equalTo(2));
    }

    @Test
    void maxEqualAdjacentPairs2() {
        assertThat(new Solution().maxEqualAdjacentPairs(new int[] {1, 2, 1, 2, 1}), equalTo(4));
    }

    @Test
    void maxEqualAdjacentPairs3() {
        assertThat(new Solution().maxEqualAdjacentPairs(new int[] {1, 1, 1}), equalTo(2));
    }
}
