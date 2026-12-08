package g4001_4100.s4058_maximum_pulse_value_after_one_subarray_rotation;

// #Medium #Array #Dynamic_Programming #Prefix_Sum #Staff #Weekly_Contest_520
// #2026_12_08_Time_5_ms_(82.35%)_Space_120.54_MB_(49.02%)

public class Solution {
    public long maxValue(int[] nums) {
        int n = nums.length;
        long pulse = 0;
        for (int i = 0; i < n; i++) {
            pulse += (i & 1) > 0 ? -nums[i] : nums[i];
        }
        long kadane = 0;
        for (int p = 0; p <= 1; p++) {
            long cur = 0;
            for (int i = p; i < n - 1; i += 2) {
                long d = (long) nums[i + 1] - nums[i];
                if (p > 0) {
                    d = -d;
                }
                cur = Math.max(d, cur + d);
                kadane = Math.max(kadane, 2 * cur);
            }
        }
        return Math.max(pulse, pulse + kadane);
    }
}
