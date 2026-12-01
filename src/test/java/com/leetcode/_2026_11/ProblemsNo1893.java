package com.leetcode._2026_11;

import org.junit.Test;


/**
 * 1893. 检查是否区域内所有整数都被覆盖
 *
 * @author DHW
 * @date 2026/11/30 9:17
 * @Version 1.0
*/
public class ProblemsNo1893 {

    @Test
    public void solution() {
        int[][] ranges = new int[][]{new int[]{1,2}, new int[]{2,3}};
        System.out.println("res = " + isCovered(ranges, 2, 5));
    }

    public boolean isCovered(int[][] ranges, int left, int right) {
        int[] d = new int[52];

        for (int[] range : ranges) {
            d[range[0]]++;
            d[range[1] + 1]--;
        }

        int sum = 0;
        for (int i = 0; i < d.length; i++) {
            sum += d[i];
            d[i] = sum;
        }

        for (int i = left; i <= right; i++) {
            if (d[i] == 0) {
                return false;
            }
        }
        return true;
    }
}
