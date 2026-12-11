package g4001_4100.s4070_minimum_rotations_to_dial_a_number_i;

// #Easy #Mid_Level #Weekly_Contest_522 #2026_12_11_Time_2_ms_(84.80%)_Space_42.77_MB_(96.34%)

public class Solution {
    private int dist(char a, char b) {
        int x = Math.abs((a - '0') - (b - '0'));
        return Math.min(x, 10 - x);
    }

    public int minRotations(String s) {
        int total = 0;
        char last = '0';
        for (char c : s.toCharArray()) {
            total += dist(last, c);
            last = c;
        }
        return total;
    }
}
