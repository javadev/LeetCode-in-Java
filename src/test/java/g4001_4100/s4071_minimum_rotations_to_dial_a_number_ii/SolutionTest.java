package g4001_4100.s4071_minimum_rotations_to_dial_a_number_ii;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void minRotations() {
        assertThat(new Solution().minRotations(4, "1502"), equalTo(9));
    }

    @Test
    void minRotations2() {
        assertThat(new Solution().minRotations(4, "2916"), equalTo(12));
    }

    @Test
    void minRotations3() {
        assertThat(new Solution().minRotations(4, "4219"), equalTo(6));
    }
}
