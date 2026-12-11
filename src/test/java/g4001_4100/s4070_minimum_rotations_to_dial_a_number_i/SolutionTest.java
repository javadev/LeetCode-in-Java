package g4001_4100.s4070_minimum_rotations_to_dial_a_number_i;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void minRotations() {
        assertThat(new Solution().minRotations("0192837465"), equalTo(25));
    }

    @Test
    void minRotations2() {
        assertThat(new Solution().minRotations("1200210200"), equalTo(12));
    }
}
