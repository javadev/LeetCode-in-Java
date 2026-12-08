package g4001_4100.s4066_maximum_equal_adjacent_pairs_after_at_most_one_replacement;

// #Medium #Array #Hash_Table #Counting #Staff #Weekly_Contest_521
// #2026_12_08_Time_109_ms_(98.45%)_Space_135.12_MB_(99.07%)

import java.util.HashMap;
import java.util.Map;

public class Solution {
    public int maxEqualAdjacentPairs(int[] nums) {
        int n = nums.length;
        int basePairs = 0;
        int maxGain = 0;
        Map<Long, Integer> pairCount = new HashMap<>();
        for (int i = 0; i < n - 1; i++) {
            int u = nums[i];
            int v = nums[i + 1];
            if (u == v) {
                basePairs++;
            } else {
                long key = Math.min(u, v) * 1000000001L + Math.max(u, v);
                int count = pairCount.getOrDefault(key, 0) + 1;
                pairCount.put(key, count);
                maxGain = Math.max(maxGain, count);
            }
        }
        return basePairs + maxGain;
    }
}
