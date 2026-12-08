package g4001_4100.s4056_number_of_intersecting_interval_pairs_i;

// #Easy #Array #Sorting #Binary_Search #Enumeration #Mid_Level #Weekly_Contest_520
// #2026_12_08_Time_2_ms_(99.81%)_Space_46.58_MB_(45.30%)

public class Solution {
    public int countIntersectingIntervals(int[][] intervals) {
        int n = intervals.length;
        var freq = new int[101];
        for (var interval : intervals) {
            ++freq[interval[1]];
        }
        var prefix = new int[101];
        for (int i = 0; i < 100; ++i) {
            prefix[i + 1] = prefix[i] + freq[i];
        }
        long disjoint = 0;
        for (var interval : intervals) {
            disjoint += prefix[interval[0]];
        }
        long total = (long) n * (n - 1) >>> 1;
        return (int) (total - disjoint);
    }
}
