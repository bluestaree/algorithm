package com.leetcode._2026_11;

import org.junit.Test;


/**
 * 1310. 子数组异或查询
 *
 * @author DHW
 * @date 2026/11/4 8:45
 * @Version 1.0
*/
public class ProblemsNo1310 {

    @Test
    public void solution() {
        int[] arr = new int[]{2536,1613,3366,162};
        int[][] grid = new int[][]{new int[]{1,2}, new int[]{2,3}};
        System.out.println("res = " + xorQueries(arr, grid));
    }

    public int[] xorQueries(int[] arr, int[][] queries) {
        int n = arr.length;
        int[] sums = new int[n + 1];
        for (int i = 0; i < arr.length; i++) {
            sums[i+1] = sums[i] ^ arr[i];
        }

        int m = queries.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; i++) {
            int s = queries[i][0];
            int e = queries[i][1];
            ans[i] = sums[e+1] ^ sums[s];
        }

        return ans;
    }
}
