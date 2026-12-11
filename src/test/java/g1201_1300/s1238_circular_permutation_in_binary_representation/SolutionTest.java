package g1201_1300.s1238_circular_permutation_in_binary_representation;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void circularPermutation() {
        List<Integer> actual = new Solution().circularPermutation(2, 3);
        assertThat(actual, equalTo(Arrays.asList(3, 2, 0, 1)));
    }

    @Test
    void circularPermutation2() {
        List<Integer> actual = new Solution().circularPermutation(3, 2);
        assertThat(actual, equalTo(Arrays.asList(2, 6, 7, 5, 4, 0, 1, 3)));
    }
}
