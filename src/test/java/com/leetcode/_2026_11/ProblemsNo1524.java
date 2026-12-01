package com.leetcode._2026_11;

import org.junit.Test;


/**
 * 1524. 和为奇数的子数组数目
 *
 * @author DHW
 * @date 2026/11/10 8:47
 * @Version 1.0
*/
public class ProblemsNo1524 {

    @Test
    public void solution() {
        int[] nums = new int[]{2536,1613,3366,162};
        System.out.println("res = " + numOfSubarrays(nums));
    }

    public int numOfSubarrays(int[] arr) {
        int MOD = 1000000007;
        int[] d = new int[]{1,0};
        long ans = 0;
        int sum = 0;
        for (int i : arr) {
            sum = (sum + i) % 2;
            ans += d[sum^1];
            d[sum]++;
        }
        return (int) (ans % MOD);
    }
}

