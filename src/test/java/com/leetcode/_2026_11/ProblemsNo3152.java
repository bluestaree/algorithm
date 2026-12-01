package com.leetcode._2026_11;

import org.junit.Test;


/**
 * 3152. 特殊数组 II
 *
 * @author DHW
 * @date 2026/11/4 9:05
 * @Version 1.0
*/
public class ProblemsNo3152 {

    @Test
    public void solution() {
        int[] nums = new int[]{2536,1613,3366,162};
        int[][] queries = new int[][]{new int[]{1,2}, new int[]{2,3}};
        System.out.println("res = " + isArraySpecial(nums, queries));
    }

    public boolean[] isArraySpecial(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] s = new int[n];
        for (int i = 1; i < n; i++) {
            s[i] = s[i - 1] + (nums[i] % 2 == nums[i - 1] % 2 ? 1 : 0);
        }
        int m = queries.length;
        boolean[] ans = new boolean[m];
        for (int i = 0; i < m; i++) {
            ans[i] = s[queries[i][0]] == s[queries[i][1]];
        }
        return ans;
    }
}
