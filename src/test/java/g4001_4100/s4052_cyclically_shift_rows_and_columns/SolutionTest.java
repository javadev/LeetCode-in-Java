package g4001_4100.s4052_cyclically_shift_rows_and_columns;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void cyclicShift() {
        assertThat(
                new Solution()
                        .cyclicShift(
                                2,
                                new int[][] {{1, 2}, {3, 4}},
                                new int[] {1, 0},
                                new int[] {0, 1}),
                equalTo(new int[][] {{2, 4}, {3, 1}}));
    }

    @Test
    void cyclicShift2() {
        assertThat(
                new Solution()
                        .cyclicShift(
                                3,
                                new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}},
                                new int[] {1, 2, 0},
                                new int[] {2, 2, 1}),
                equalTo(new int[][] {{7, 8, 5}, {2, 3, 9}, {6, 4, 1}}));
    }
}
