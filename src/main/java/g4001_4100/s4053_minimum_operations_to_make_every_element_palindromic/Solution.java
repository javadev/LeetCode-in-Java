package g4001_4100.s4053_minimum_operations_to_make_every_element_palindromic;

// #Medium #Array #Binary_Search #Staff #Weekly_Contest_519
// #2026_12_08_Time_52_ms_(98.99%)_Space_110.17_MB_(90.91%)

public class Solution {
    static int[] ev = new int[110005];
    static int[] od = new int[110005];
    static int ec = 0;
    static int oc = 0;

    static {
        for (int len = 1; len <= 9; len++) {
            int hl = (len + 1) / 2;
            int start = hl == 1 ? 1 : (int) Math.pow(10, (double) hl - 1);
            int end = hl == 1 ? 9 : (int) Math.pow(10, hl) - 1;
            for (int h = start; h <= end; h++) {
                int x = h;
                int t = (len & 1) == 1 ? h / 10 : h;
                while (t > 0) {
                    x = x * 10 + t % 10;
                    t /= 10;
                }
                if ((x & 1) == 0) {
                    ev[ec++] = x;
                } else {
                    od[oc++] = x;
                }
            }
        }
        od[oc++] = 1000000001;
        ev[ec++] = 2000000002;
    }

    public long minOperations(int[] nums) {
        long res = 0;
        for (int x : nums) {
            int[] arr;
            int cnt;
            if ((x & 1) == 0) {
                arr = ev;
                cnt = ec;
            } else {
                arr = od;
                cnt = oc;
            }
            int lo = 0;
            int hi = cnt;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (arr[mid] >= x) {
                    hi = mid;
                } else {
                    lo = mid + 1;
                }
            }
            int best = Integer.MAX_VALUE;
            if (lo < cnt) {
                best = arr[lo] - x;
            }
            if (lo > 0) {
                int d = x - arr[lo - 1];
                if (d < best) {
                    best = d;
                }
            }
            res += best >> 1;
        }
        return res;
    }
}
