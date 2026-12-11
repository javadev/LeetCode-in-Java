package g0901_1000.s0936_stamping_the_sequence;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void movesToStamp() {
        assertThat(new Solution().movesToStamp("abc", "ababc"), equalTo(new int[] {0, 2}));
    }

    @Test
    void movesToStamp2() {
        assertThat(new Solution().movesToStamp("abca", "aabcaca"), equalTo(new int[] {3, 0, 1}));
    }
}
