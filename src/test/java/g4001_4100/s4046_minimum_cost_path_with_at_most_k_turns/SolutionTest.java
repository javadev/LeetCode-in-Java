package g4001_4100.s4046_minimum_cost_path_with_at_most_k_turns;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void minCost() {
        assertThat(new Solution().minCost(new int[][] {{2, 7, 3}, {1, 4, 5}}, 1), equalTo(12));
    }

    @Test
    void minCost2() {
        assertThat(
                new Solution().minCost(new int[][] {{4, 1, 9}, {3, 2, 5}, {4, 8, 6}}, 2),
                equalTo(20));
    }

    @Test
    void minCost3() {
        assertThat(new Solution().minCost(new int[][] {{1, 9}, {3, 4}}, 0), equalTo(-1));
    }

    @Test
    void minCost4() {
        assertThat(new Solution().minCost(new int[][] {{1}}, 0), equalTo(1));
    }
}
