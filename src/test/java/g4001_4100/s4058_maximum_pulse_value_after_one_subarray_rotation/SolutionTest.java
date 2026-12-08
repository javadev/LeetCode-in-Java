package g4001_4100.s4058_maximum_pulse_value_after_one_subarray_rotation;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void maxValue() {
        assertThat(new Solution().maxValue(new int[] {1, 5, 2}), equalTo(6L));
    }

    @Test
    void maxValue2() {
        assertThat(new Solution().maxValue(new int[] {6, 4, 3}), equalTo(7L));
    }

    @Test
    void maxValue3() {
        assertThat(new Solution().maxValue(new int[] {9, 7}), equalTo(2L));
    }
}
