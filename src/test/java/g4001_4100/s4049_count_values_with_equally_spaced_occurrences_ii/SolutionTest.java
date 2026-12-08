package g4001_4100.s4049_count_values_with_equally_spaced_occurrences_ii;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void countSpecialIntegers() {
        assertThat(
                new Solution().countSpecialIntegers(new int[] {1, 8, 1, 5, 1, 5, 8, 5}),
                equalTo(2));
    }

    @Test
    void countSpecialIntegers2() {
        assertThat(new Solution().countSpecialIntegers(new int[] {8, 8, 8, 8}), equalTo(1));
    }

    @Test
    void countSpecialIntegers3() {
        assertThat(new Solution().countSpecialIntegers(new int[] {8, 6, 6, 8, 8}), equalTo(0));
    }
}
