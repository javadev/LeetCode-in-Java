package g4001_4100.s4050_minimum_days_to_score_exactly_n_points;

// #Medium #Dynamic_Programming #Math #Staff #Biweekly_Contest_191
// #2026_12_08_Time_39_ms_(98.92%)_Space_45.36_MB_(75.81%)

import java.util.Arrays;

public class Solution {
    public int minDays(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, 1000000000);
        dp[0] = 0;
        int v = 1;
        int k = 1;
        while (v <= n) {
            dp[v] = k;
            for (int i = v + 1; i <= Math.min(n, v + v); i++) {
                dp[i] = Math.min(dp[i], dp[i - v] + k + 1);
            }
            k++;
            v += k;
        }
        return dp[n];
    }
}
