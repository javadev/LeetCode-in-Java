package g4001_4100.s4046_minimum_cost_path_with_at_most_k_turns;

// #Hard #Array #Matrix #Heap_Priority_Queue #Shortest_Path #Graph_Theory #Senior_Staff
// #Weekly_Contest_518 #2026_11_30_Time_13_ms_(100.00%)_Space_46.43_MB_(97.54%)

import java.util.Arrays;

public class Solution {
    private static final long INF = (long) 1e15;

    public int minCost(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        if (m == 1 && n == 1) {
            return grid[0][0];
        }
        long[][] entry = new long[m][n];
        for (long[] row : entry) {
            Arrays.fill(row, INF);
        }
        entry[0][0] = grid[0][0];
        for (int t = 0; t <= k; t++) {
            long[][] next = new long[m][n];
            for (long[] row : next) {
                Arrays.fill(row, INF);
            }
            for (int i = 0; i < m; i++) {
                long run = INF;
                for (int j = 1; j < n; j++) {
                    run = Math.min(run, entry[i][j - 1]) + grid[i][j];
                    next[i][j] = Math.min(next[i][j], run);
                }
            }
            for (int i = 0; i < m; i++) {
                long run = INF;
                for (int j = n - 2; j >= 0; j--) {
                    run = Math.min(run, entry[i][j + 1]) + grid[i][j];
                    next[i][j] = Math.min(next[i][j], run);
                }
            }
            for (int j = 0; j < n; j++) {
                long run = INF;
                for (int i = 1; i < m; i++) {
                    run = Math.min(run, entry[i - 1][j]) + grid[i][j];
                    next[i][j] = Math.min(next[i][j], run);
                }
            }
            for (int j = 0; j < n; j++) {
                long run = INF;
                for (int i = m - 2; i >= 0; i--) {
                    run = Math.min(run, entry[i + 1][j]) + grid[i][j];
                    next[i][j] = Math.min(next[i][j], run);
                }
            }
            entry = next;
        }
        return entry[m - 1][n - 1] >= INF ? -1 : (int) entry[m - 1][n - 1];
    }
}
