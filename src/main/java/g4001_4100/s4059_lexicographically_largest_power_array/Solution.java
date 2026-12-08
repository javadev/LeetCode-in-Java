package g4001_4100.s4059_lexicographically_largest_power_array;

// #Hard #Array #Greedy #Bit_Manipulation #Principal #Weekly_Contest_520
// #2026_12_08_Time_5_ms_(100.00%)_Space_82.02_MB_(69.57%)

public class Solution {
    public int[] largestPower(int[] nums) {
        int m = 0;
        for (int num : nums) {
            m = Math.max(m, num & 32767);
        }

        int[] counts = new int[m + 1];
        int[] output = new int[15];

        for (int num : nums) {
            counts[num & 32767]++;
        }

        int i = m;
        int j = m;

        while (i > 0) {
            if (counts[i] != 0) {
                if ((i & j) < i) {
                    counts[i & j] += counts[i];
                } else {
                    for (int k = 14; k >= 0; k--) {
                        if ((i & (1 << k)) > 0) {
                            output[14 - k] += counts[i];
                        }
                    }
                    j = i;
                }
            }
            i--;
        }

        return output;
    }
}
