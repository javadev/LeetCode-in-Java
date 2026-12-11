package g4001_4100.s4071_minimum_rotations_to_dial_a_number_ii;

// #Medium #Senior #Weekly_Contest_522 #2026_12_11_Time_9_ms_(100.00%)_Space_47.37_MB_(80.30%)

public class Solution {
    public int minRotations(int n, String s) {
        int[][] cnt = new int[10][10];
        int prev = 0;
        for (char c : s.toCharArray()) {
            cnt[prev][c - '0']++;
            prev = c - '0';
        }
        int last = s.charAt(n - 1) - '0';
        int base = 0;
        int gain = Integer.MIN_VALUE;
        for (int a = 0; a < 10; a++) {
            for (int b = 0; b < 10; b++) {
                if (cnt[a][b] > 0) {
                    base += dist(a, b) * cnt[a][b];
                    gain = Math.max(gain, dist(a, b) - dist(a, last));
                }
            }
        }
        return base - gain;
    }

    private int dist(int a, int b) {
        int d = (a - b + 10) % 10;
        return Math.min(d, 10 - d);
    }
}
