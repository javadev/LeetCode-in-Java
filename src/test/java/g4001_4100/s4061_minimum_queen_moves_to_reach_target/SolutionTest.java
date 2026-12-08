package g4001_4100.s4061_minimum_queen_moves_to_reach_target;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void minQueenMoves() {
        assertThat(new Solution().minQueenMoves(new int[] {8, 1}, new int[] {1, 8}), equalTo(1));
    }

    @Test
    void minQueenMoves2() {
        assertThat(new Solution().minQueenMoves(new int[] {4, 2}, new int[] {1, 3}), equalTo(2));
    }

    @Test
    void minQueenMoves3() {
        assertThat(new Solution().minQueenMoves(new int[] {1, 1}, new int[] {1, 1}), equalTo(0));
    }
}
