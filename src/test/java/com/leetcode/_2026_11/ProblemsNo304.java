package com.leetcode._2026_11;

import org.junit.Test;


/**
 * 304. 二维区域和检索 - 矩阵不可变
 *
 * @author DHW
 * @date 2026/11/24 9:48
 * @Version 1.0
*/
public class ProblemsNo304 {

    @Test
    public void solution() {
        int[][] matrix = new int[][]{new int[]{1, 3, 5, 7, 9},
                                     new int[]{2, 4, 6, 8, 10},
                                     new int[]{11,13,15,17,19},
                                     new int[]{12,14,16,18,20},
                                     new int[]{21,22,23,24,25}};
        NumMatrix obj = new NumMatrix(matrix);
        int param_1 = obj.sumRegion(2,1,3,4);
        System.out.println("res = " + param_1);
    }

    class NumMatrix {
        int[][] sum;
        int rows;
        int cols;

        public NumMatrix(int[][] matrix) {
            rows = matrix.length;
            cols = matrix[0].length;
            sum = new int[rows+1][cols+1];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    sum[i+1][j+1] = sum[i+1][j] + sum[i][j+1] - sum[i][j] + matrix[i][j];
                }
            }
        }

        public int sumRegion(int row1, int col1, int row2, int col2) {
            return sum[row2+1][col2+1] - sum[row1][col2+1] - sum[row2+1][col1] + sum[row1][col1];
        }
    }

}
