package g4001_4100.s4054_count_shadow_pairs_i;

// #Medium #Array #Stack #Monotonic_Stack #Staff #Weekly_Contest_519
// #2026_12_08_Time_11_ms_(100.00%)_Space_192.32_MB_(59.20%)

public class Solution {
    public long shadowPairs(int[] nums) {
        int[] stack = new int[nums.length];
        int[] equalRun = new int[nums.length];
        int size = 0;
        long pairs = 0;
        for (int x : nums) {
            while (size > 0 && stack[size - 1] > x) {
                size--;
            }
            int equalCount = 0;
            if (size > 0 && stack[size - 1] == x) {
                equalCount = equalRun[size - 1];
            }
            pairs += size - equalCount;
            stack[size] = x;
            equalRun[size] = equalCount + 1;
            size++;
        }
        return pairs;
    }
}
