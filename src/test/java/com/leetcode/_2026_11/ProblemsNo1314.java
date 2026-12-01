package com.leetcode._2026_11;

import org.junit.Test;


/**
 * 1314. 矩阵区域和
 *
 * @author DHW
 * @date 2026/11/24 9:48
 * @Version 1.0
 */
public class ProblemsNo1314 {

    @Test
    public void solution() {
        int[][] mat = new int[][]{new int[]{1, 3, 5, 7, 9},
                new int[]{2, 4, 6, 8, 10},
                new int[]{11, 13, 15, 17, 19},
                new int[]{12, 14, 16, 18, 20},
                new int[]{21, 22, 23, 24, 25}};
        System.out.println("res = " + matrixBlockSum(mat, 2));
    }

    public int[][] matrixBlockSum(int[][] mat, int k) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] sum = new int[m + 1][n + 1];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                sum[i + 1][j + 1] = sum[i + 1][j] + sum[i][j + 1] - sum[i][j] + mat[i][j];
            }
        }
        int[][] ans = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int x1 = Math.max(0, i - k);
                int y1 = Math.max(0, j - k);
                int x2 = Math.min(m - 1, i + k);
                int y2 = Math.min(n - 1, j + k);
                ans[i][j] = sum[x2 + 1][y2 + 1] - sum[x2 + 1][y1] - sum[x1][y2 + 1] + sum[x1][y1];
            }
        }
        return ans;
    }

}
