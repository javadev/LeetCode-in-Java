package g4001_4100.s4057_number_of_intersecting_interval_pairs_ii;

// #Medium #Array #Sorting #Binary_Search #Staff #Weekly_Contest_520
// #2026_12_08_Time_31_ms_(85.59%)_Space_223.79_MB_(51.97%)

import java.util.Arrays;

public class Solution {
    public long countIntersectingIntervals(int[][] in) {
        int n = in.length;
        int[] st = new int[n];
        int[] en = new int[n];
        for (int i = 0; i < n; i++) {
            st[i] = in[i][0];
            en[i] = in[i][1];
        }
        Arrays.sort(st);
        Arrays.sort(en);
        long ans = 0;
        int idx = 0;
        for (int i = 0; i < n; i++) {
            while (en[idx] < st[i]) {
                idx++;
            }
            ans += i - idx;
        }
        return ans;
    }
}
