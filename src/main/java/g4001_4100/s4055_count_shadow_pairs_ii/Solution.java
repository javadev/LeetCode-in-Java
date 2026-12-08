package g4001_4100.s4055_count_shadow_pairs_ii;

// #Hard #Array #Sorting #Binary_Search #Stack #Monotonic_Stack #Divide_and_Conquer #Segment_Tree
// #Binary_Indexed_Tree #Senior_Staff #Weekly_Contest_519
// #2026_12_08_Time_75_ms_(98.00%)_Space_56.87_MB_(90.00%)

import java.util.Arrays;

public class Solution {
    private int[] vals;
    private int[] temp;
    private int[] sidx;
    private int[] lidx;

    private int solve(int left, int right, int lval, int hval) {
        if (right - left <= 1 || hval - lval <= 1) {
            return 0;
        }
        int midValue = lval + (hval - lval) / 2;
        int smallTop = 0;
        int largeTop = 0;
        int smallCount = 0;
        int ans = 0;
        for (int i = left; i < right; ++i) {
            if (vals[i] < midValue) {
                while (smallTop > 0 && vals[sidx[smallTop - 1]] < vals[i]) {
                    smallTop--;
                }
                sidx[smallTop++] = i;
                smallCount++;
            } else {
                while (largeTop > 0 && vals[lidx[largeTop - 1]] >= vals[i]) {
                    largeTop--;
                }
                int blockerIdx = (largeTop > 0) ? lidx[largeTop - 1] : left - 1;
                int low = 0;
                int high = smallTop;
                while (low < high) {
                    int mid = low + (high - low) / 2;
                    if (sidx[mid] <= blockerIdx) {
                        low = mid + 1;
                    } else {
                        high = mid;
                    }
                }
                ans += (smallTop - low);
                lidx[largeTop++] = i;
            }
        }
        int p = left;
        int q = left + smallCount;
        for (int i = left; i < right; ++i) {
            if (vals[i] < midValue) {
                temp[p++] = vals[i];
            } else {
                temp[q++] = vals[i];
            }
        }
        System.arraycopy(temp, left, vals, left, right - left);
        ans += solve(left, left + smallCount, lval, midValue);
        ans += solve(left + smallCount, right, midValue, hval);
        return ans;
    }

    public int shadowPairs(int[] nums) {
        int n = nums.length;
        int[] sortedNums = nums.clone();
        Arrays.sort(sortedNums);
        int uniqueCount = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sortedNums[i] != sortedNums[i - 1]) {
                sortedNums[uniqueCount++] = sortedNums[i];
            }
        }
        vals = new int[n];
        temp = new int[n];
        sidx = new int[n];
        lidx = new int[n];
        for (int i = 0; i < n; ++i) {
            vals[i] = Arrays.binarySearch(sortedNums, 0, uniqueCount, nums[i]);
        }
        return solve(0, n, 0, uniqueCount);
    }
}
