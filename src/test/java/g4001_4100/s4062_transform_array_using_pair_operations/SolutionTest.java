package g4001_4100.s4062_transform_array_using_pair_operations;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void canTransform() {
        assertThat(
                new Solution().canTransform(new int[] {1, 2, 3}, new int[] {0, 2, 4}),
                equalTo(true));
    }

    @Test
    void canTransform2() {
        assertThat(
                new Solution().canTransform(new int[] {-5, -5}, new int[] {-15, 5}), equalTo(true));
    }

    @Test
    void canTransform3() {
        assertThat(
                new Solution().canTransform(new int[] {1, 2, 1}, new int[] {0, 2, 5}),
                equalTo(false));
    }
}
