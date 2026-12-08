package g4001_4100.s4053_minimum_operations_to_make_every_element_palindromic;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void minOperations() {
        assertThat(new Solution().minOperations(new int[] {10, 12, 14, 16}), equalTo(9L));
    }

    @Test
    void minOperations2() {
        assertThat(new Solution().minOperations(new int[] {9, 10, 11, 10}), equalTo(2L));
    }

    @Test
    void minOperations3() {
        assertThat(new Solution().minOperations(new int[] {125}), equalTo(2L));
    }
}
