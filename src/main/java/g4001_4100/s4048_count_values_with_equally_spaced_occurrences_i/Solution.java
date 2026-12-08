package g4001_4100.s4048_count_values_with_equally_spaced_occurrences_i;

// #Easy #Array #Hash_Table #Mid_Level #Biweekly_Contest_191
// #2026_12_08_Time_2_ms_(97.32%)_Space_45.84_MB_(81.77%)

public class Solution {
    public int countSpecialIntegers(int[] nums) {
        int n = nums.length;
        int r = 0;
        int[] freq = new int[100];
        for (int c : nums) {
            freq[c - 1]++;
        }
        for (int i = 0; i < n; i++) {
            int c = nums[i];
            if (freq[c - 1] != 3) {
                continue;
            }
            freq[c - 1] = -1;
            for (int distance = 1; i + (distance * 2) < n; distance++) {
                if (nums[i + distance] == c && nums[i + (distance * 2)] == c) {
                    r++;
                    break;
                }
            }
        }
        return r;
    }
}
