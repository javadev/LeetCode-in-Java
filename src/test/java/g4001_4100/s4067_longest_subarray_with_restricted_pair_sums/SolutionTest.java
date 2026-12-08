package g4001_4100.s4067_longest_subarray_with_restricted_pair_sums;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void maxSubarray() {
        assertThat(new Solution().maxSubarray(new int[] {2, 3, 5, 3, 2, 1}), equalTo(3));
    }

    @Test
    void maxSubarray2() {
        assertThat(new Solution().maxSubarray(new int[] {3, 4, 5, 6}), equalTo(4));
    }
}
