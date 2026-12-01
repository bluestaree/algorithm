package com.leetcode._2026_11;

import org.junit.Test;


/**
 * 1685. 有序数组中差绝对值之和
 *
 * @author DHW
 * @date 2026/11/19 9:24
 * @Version 1.0
*/
public class ProblemsNo1685 {

    @Test
    public void solution() {
        int[] nums = new int[]{2536,1613,3366,162};
        System.out.println("res = " + getSumAbsoluteDifferences(nums));
    }

    public int[] getSumAbsoluteDifferences(int[] nums) {
        int n = nums.length;
        int rs = 0;
        for (int num : nums) {
            rs += num;
        }
        int ls = 0;
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            rs -= nums[i];
            ans[i] = i * nums[i] - ls + rs - (n - i - 1) * nums[i];
            ls += nums[i];
        }
        return ans;
    }
}

