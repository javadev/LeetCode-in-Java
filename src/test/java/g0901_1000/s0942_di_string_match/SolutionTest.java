package g0901_1000.s0942_di_string_match;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void diStringMatch() {
        assertThat(new Solution().diStringMatch("IDID"), equalTo(new int[] {0, 4, 1, 3, 2}));
    }

    @Test
    void diStringMatch2() {
        assertThat(new Solution().diStringMatch("III"), equalTo(new int[] {0, 1, 2, 3}));
    }

    @Test
    void diStringMatch3() {
        assertThat(new Solution().diStringMatch("DDI"), equalTo(new int[] {3, 2, 0, 1}));
    }
}
