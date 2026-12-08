package g4001_4100.s4064_longest_subarray_divisible_by_k_with_at_most_one_negation_ii;

// #Hard #Array #Hash_Table #Binary_Search #Prefix_Sum #Senior_Staff #Biweekly_Contest_192
// #2026_12_08_Time_31_ms_(96.00%)_Space_126.27_MB_(36.00%)

import java.util.Arrays;
import java.util.stream.IntStream;

public class Solution {
    public int longestSubarray(int[] nums, int k) {
        int n = nums.length;
        int[] prefix = new int[n + 1];
        int[] doubled = new int[n];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = Math.floorMod(prefix[i] + nums[i], k);
            doubled[i] = Math.floorMod(2 * nums[i], k);
        }
        int total = prefix[n];
        if (total == 0 || Arrays.stream(doubled).anyMatch(v -> v == total)) {
            return n;
        }
        int[] last = new int[2 * k];
        Arrays.fill(last, -1);
        for (int i = 0; i <= n; i++) {
            last[prefix[i]] = last[prefix[i] + k] = i;
        }
        int[] nxt = new int[k];
        int[] after = new int[n];
        Arrays.fill(nxt, n);
        for (int i = n - 1; i >= 0; i--) {
            after[i] = nxt[doubled[i]];
            nxt[doubled[i]] = i;
        }
        int[] values = IntStream.range(0, k).filter(v -> nxt[v] < n).toArray();
        int best = 0;
        boolean[] seen = new boolean[k];
        for (int start = 0; start < n && n - start > best; start++) {
            int c = prefix[start];
            if (!seen[c]) {
                seen[c] = true;
                best = Math.max(best, last[c] - start);
                for (int v : values) {
                    if (nxt[v] < last[c + v]) {
                        best = Math.max(best, last[c + v] - start);
                    }
                }
            }
            nxt[doubled[start]] = after[start];
        }
        return best;
    }
}
