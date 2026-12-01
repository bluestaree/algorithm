package com.leetcode._2026_11;

import org.junit.Test;


/**
 * 974. 和可被 K 整除的子数组
 *
 * @author DHW
 * @date 2026/11/11 8:47
 * @Version 1.0
*/
public class ProblemsNo974 {

    @Test
    public void solution() {
        int[] nums = new int[]{2536,1613,3366,162};
        System.out.println("res = " + subarraysDivByK(nums, 2));
    }

    public int subarraysDivByK(int[] nums, int k) {
        int[] cnt = new int[k];
        int ans = 0;
        int s = 0;
        for (int num : nums) {
            cnt[s]++;
            s =  (s + num % k + k) % k;
            ans += cnt[s];
        }
        return ans;
    }
}

