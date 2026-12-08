package g4001_4100.s4068_maximize_meeting_earnings_with_idle_gaps;

// #Hard #Array #Dynamic_Programming #Sorting #Binary_Search #Senior_Staff #Weekly_Contest_521
// #2026_12_08_Time_34_ms_(89.26%)_Space_213.62_MB_(44.63%)

import java.util.Arrays;
import java.util.Comparator;

public class Solution {
    public long maxEarnings(int[][] meetings) {
        Arrays.sort(meetings, Comparator.comparingInt(a -> a[1]));
        long[] ends = new long[meetings.length + 1];
        long[] best = new long[meetings.length + 1];
        ends[0] = -1;
        best[0] = Long.MIN_VALUE / 2;
        int size = 1;
        long ans = 0;
        for (int[] m : meetings) {
            long s = m[0];
            long e = m[1];
            long r = m[2];
            int lo = 0;
            int hi = size;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (ends[mid] <= s) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            long prev = s + best[lo - 1];
            if (prev > 0) {
                r += prev;
            }
            ans = Math.max(ans, r);
            if (r - e > best[size - 1]) {
                ends[size] = e;
                best[size++] = r - e;
            }
        }
        return ans;
    }
}
