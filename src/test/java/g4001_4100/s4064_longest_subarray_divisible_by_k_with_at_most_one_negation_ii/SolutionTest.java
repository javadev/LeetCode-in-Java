package g4001_4100.s4064_longest_subarray_divisible_by_k_with_at_most_one_negation_ii;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void longestSubarray() {
        assertThat(new Solution().longestSubarray(new int[] {4, 1, 2}, 3), equalTo(3));
    }

    @Test
    void longestSubarray2() {
        assertThat(new Solution().longestSubarray(new int[] {5, 3, 4}, 7), equalTo(2));
    }

    @Test
    void longestSubarray3() {
        assertThat(new Solution().longestSubarray(new int[] {2, 2, 5}, 6), equalTo(2));
    }
}
