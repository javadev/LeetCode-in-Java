package g4001_4100.s4062_transform_array_using_pair_operations;

// #Medium #Array #Brainteaser #Senior #Biweekly_Contest_192
// #2026_12_08_Time_2_ms_(76.92%)_Space_174.69_MB_(84.62%)

public class Solution {
    public boolean canTransform(int[] source, int[] target) {
        return sum(source) == sum(target);
    }

    private long sum(int[] arr) {
        long sum = 0;
        for (int x : arr) {
            sum += x;
        }
        return sum;
    }
}
