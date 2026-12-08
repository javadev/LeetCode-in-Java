package g4001_4100.s4067_longest_subarray_with_restricted_pair_sums;

// #Medium #Array #Hash_Table #Sliding_Window #Staff #Weekly_Contest_521
// #2026_12_08_Time_19_ms_(89.57%)_Space_45.76_MB_(92.64%)

public class Solution {
    public int maxSubarray(int[] nums) {
        int n = nums.length;
        int[] count = new int[505];
        long[] mask = new long[8];
        int ans = 0;
        int l = 0;
        for (int r = 0; r < n; r++) {
            int x = nums[r];
            while (hasConflict(x, count, mask)) {
                int remove = nums[l++];
                count[remove]--;
                if (count[remove] == 0) {
                    mask[remove >> 6] &= ~(1L << (remove & 63));
                }
            }
            count[x]++;
            if (count[x] == 1) {
                mask[x >> 6] |= (1L << (x & 63));
            }
            ans = Math.max(ans, r - l + 1);
        }
        return ans;
    }

    private boolean hasConflict(int x, int[] count, long[] mask) {
        int wordShift = x >> 6;
        int bitShift = x & 63;
        for (int i = 0; i < 8; i++) {
            int src1 = i + wordShift;
            if (src1 >= 8) {
                break;
            }
            long shifted = mask[src1] >>> bitShift;
            if (bitShift > 0 && src1 + 1 < 8) {
                shifted |= (mask[src1 + 1] << (64 - bitShift));
            }
            if ((mask[i] & shifted) != 0L) {
                return true;
            }
        }
        for (int i = 1; i <= x / 2; i++) {
            int comp = x - i;
            if (i == comp) {
                if (count[i] >= 2) {
                    return true;
                }
            } else {
                boolean hasI = (mask[i >> 6] & (1L << (i & 63))) != 0L;
                boolean hasComp = (mask[comp >> 6] & (1L << (comp & 63))) != 0L;
                if (hasI && hasComp) {
                    return true;
                }
            }
        }
        return false;
    }
}
