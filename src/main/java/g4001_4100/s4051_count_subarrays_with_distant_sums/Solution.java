package g4001_4100.s4051_count_subarrays_with_distant_sums;

// #Hard #Array #Binary_Search #Prefix_Sum #Segment_Tree #Binary_Indexed_Tree #Senior_Staff
// #Biweekly_Contest_191 #2026_12_08_Time_40_ms_(100.00%)_Space_92.50_MB_(45.28%)

public class Solution {
    public long distantSubarrays(int[] nums, long goal, int k) {
        long totalSubarrays = (long) nums.length * (nums.length + 1) / 2;
        if (k == 0) {
            return totalSubarrays;
        }
        long[] prefixSum = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefixSum[i + 1] = prefixSum[i] + nums[i];
        }
        long rangeFloor = goal - k + 1;
        long rangeCeil = goal + k - 1;
        return totalSubarrays
                - this.mergeSort(
                        prefixSum,
                        0,
                        prefixSum.length,
                        rangeFloor,
                        rangeCeil,
                        new long[prefixSum.length]);
    }

    private long mergeSort(
            long[] prefixSum, int from, int to, long rangeFloor, long rangeCeil, long[] buffer) {
        if (from + 1 == to) {
            return 0;
        }
        int mid = from + (to - from) / 2;
        long count =
                this.mergeSort(prefixSum, from, mid, rangeFloor, rangeCeil, buffer)
                        + this.mergeSort(prefixSum, mid, to, rangeFloor, rangeCeil, buffer)
                        + this.countSubarrays(prefixSum, from, mid, to, rangeFloor, rangeCeil);
        if (prefixSum[mid - 1] <= prefixSum[mid]) {
            return count;
        }
        int i = from;
        int j = mid;
        int k = from;
        while (i < mid && j < to) {
            buffer[k++] = prefixSum[i] < prefixSum[j] ? prefixSum[i++] : prefixSum[j++];
        }
        while (i < mid) {
            buffer[k++] = prefixSum[i++];
        }
        System.arraycopy(buffer, from, prefixSum, from, k - from);
        return count;
    }

    private long countSubarrays(
            long[] prefixSum, int from, int mid, int to, long rangeFloor, long rangeCeil) {
        int i = mid;
        int j = mid;
        long count = 0;
        while (from < mid) {
            long sumCeil = rangeCeil + prefixSum[from];
            long sumFloor = rangeFloor + prefixSum[from++];
            while (i < to && prefixSum[i] < sumFloor) {
                i++;
            }
            while (j < to && prefixSum[j] <= sumCeil) {
                j++;
            }
            count += j - i;
        }
        return count;
    }
}
