package g4001_4100.s4045_count_robot_groups;

// #Medium #Array #Stack #Monotonic_Stack #Staff #Weekly_Contest_518
// #2026_11_30_Time_2_ms_(100.00%)_Space_99.48_MB_(65.57%)

public class Solution {
    public int countGroups(int[] position, int[] speed, int distance) {
        int groups = 0;
        int leftPos = position[position.length - 1];
        int curSpeed = speed[speed.length - 1];
        for (int i = position.length - 1; i >= 0; i--) {
            if (leftPos - position[i] <= distance || curSpeed < speed[i]) {
                leftPos = position[i];
            } else {
                groups++;
                leftPos = position[i];
                curSpeed = speed[i];
            }
        }
        return groups + 1;
    }
}
