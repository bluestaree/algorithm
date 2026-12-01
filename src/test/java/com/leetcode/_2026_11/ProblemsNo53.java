package com.leetcode._2026_11;

import org.junit.Test;


/**
 * 53. 最大子数组和
 *
 * @author DHW
 * @date 2026/11/6 10:29
 * @Version 1.0
*/
public class ProblemsNo53 {

    @Test
    public void solution() {
        int[] nums = new int[]{2536,1613,3366,162};
        System.out.println("res = " + maxSubArray(nums));
    }

    public int maxSubArray(int[] nums) {
        int ans = Integer.MIN_VALUE;
        int sum = 0;
        int preMin = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            ans = Math.max(ans, sum - preMin);
            preMin = Math.min(sum, preMin);
        }
        return ans;
    }
}

