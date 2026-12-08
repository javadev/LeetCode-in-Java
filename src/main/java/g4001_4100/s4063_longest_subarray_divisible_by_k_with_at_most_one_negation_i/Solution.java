package g4001_4100.s4063_longest_subarray_divisible_by_k_with_at_most_one_negation_i;

// #Medium #Array #Hash_Table #Prefix_Sum #Staff #Biweekly_Contest_192
// #2026_12_08_Time_28_ms_(97.27%)_Space_46.32_MB_(86.34%)

import java.util.Arrays;

public class Solution {
    public int longestSubarray(int[] nums, int k) {
        int n = nums.length;
        int best = 0;
        int[] seenAt = new int[k];
        Arrays.fill(seenAt, -1);
        for (int l = 0; l < n && n - l > best; l++) {
            long total = 0;
            for (int r = l; r < n; r++) {
                total += nums[r];
                seenAt[Math.floorMod(2 * nums[r], k)] = l;
                int s = (int) Math.floorMod(total, (long) k);
                if (s == 0 || seenAt[s] == l) {
                    best = Math.max(best, r - l + 1);
                }
            }
        }
        return best;
    }
}
