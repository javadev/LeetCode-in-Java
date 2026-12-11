package g1901_2000.s1968_array_with_elements_not_equal_to_average_of_neighbors;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void rearrangeArray() {
        assertThat(
                new Solution().rearrangeArray(new int[] {1, 2, 3, 4, 5}),
                equalTo(new int[] {1, 2, 4, 5, 3}));
    }

    @Test
    void rearrangeArray2() {
        assertThat(
                new Solution().rearrangeArray(new int[] {6, 2, 0, 9, 7}),
                equalTo(new int[] {6, 2, 0, 9, 7}));
    }
}
