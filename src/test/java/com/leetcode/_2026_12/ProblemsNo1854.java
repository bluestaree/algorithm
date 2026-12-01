package com.leetcode._2026_12;

import org.junit.Test;


/**
 * 1854. 人口最多的年份
 *
 * @author DHW
 * @date 2026/12/1 8:47
 * @Version 1.0
*/
public class ProblemsNo1854 {

    @Test
    public void solution() {
        int[][] logs = new int[][]{new int[]{1,2}, new int[]{2,3}};
        System.out.println("res = " + maximumPopulation(logs));
    }

    public int maximumPopulation(int[][] logs) {
        int[] d = new int[102];
        for (int[] log : logs) {
            d[log[0] - 1950]++;
            d[log[1] - 1950]--;
        }
        int sum = 0;
        int ans = 0;
        int max = 0;
        for (int i = 0; i < d.length; i++) {
            sum += d[i];
            if (sum > max) {
                max = sum;
                ans = i;
            }
        }
        return ans + 1950;
    }
}
