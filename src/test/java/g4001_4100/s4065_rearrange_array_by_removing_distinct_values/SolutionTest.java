package g4001_4100.s4065_rearrange_array_by_removing_distinct_values;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void rearrangeArray() {
        assertThat(
                new Solution().rearrangeArray(new int[] {3, 1, 3, 2, 1, 3}),
                equalTo(new int[] {1, 2, 3, 1, 3, 3}));
    }

    @Test
    void rearrangeArray2() {
        assertThat(
                new Solution().rearrangeArray(new int[] {7, 7, 4, 4, 4}),
                equalTo(new int[] {4, 7, 4, 7, 4}));
    }
}
