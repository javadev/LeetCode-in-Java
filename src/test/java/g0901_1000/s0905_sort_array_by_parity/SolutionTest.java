package g0901_1000.s0905_sort_array_by_parity;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void sortArrayByParity() {
        assertThat(
                new Solution().sortArrayByParity(new int[] {3, 1, 2, 4}),
                equalTo(new int[] {2, 4, 3, 1}));
    }

    @Test
    void sortArrayByParity2() {
        assertThat(new Solution().sortArrayByParity(new int[] {0}), equalTo(new int[] {0}));
    }
}
