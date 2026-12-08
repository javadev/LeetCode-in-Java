package g4001_4100.s4061_minimum_queen_moves_to_reach_target;

// #Easy #Array #Math #Mid_Level #Biweekly_Contest_192
// #2026_12_08_Time_1_ms_(99.20%)_Space_43.68_MB_(49.92%)

public class Solution {
    public int minQueenMoves(int[] source, int[] target) {
        boolean sameX = source[0] == target[0];
        boolean sameY = source[1] == target[1];
        if (sameX && sameY) {
            return 0;
        }
        if (sameX || sameY) {
            return 1;
        }
        if (Math.abs(source[0] - target[0]) == Math.abs(source[1] - target[1])) {
            return 1;
        }
        return 2;
    }
}
