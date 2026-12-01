package com.leetcode._2026_11;

import org.junit.Test;

import java.util.HashMap;


/**
 * 4063. 至多一次取反能被 K 整除的最长子数组 I
 *
 * @author DHW
 * @date 2026/11/17 8:44
 * @Version 1.0
*/
public class ProblemsNo4063 {

    @Test
    public void solution() {
        int[] nums = new int[]{2536,1613,3366,162};
        System.out.println("res = " + longestSubarray(nums, 2));
    }

    public int longestSubarray(int[] nums, int k) {
        int ans = subarraysDivByK(nums, k);
        for (int i = 0; i < nums.length; i++) {
            nums[i] *= -1;
            ans = Math.max(ans, subarraysDivByK(nums, k));
            nums[i] *= -1;
        }
        return ans;

    }

    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int ans = 0;
        int s = 0;
        for (int i = 0; i < nums.length; i++) {
            s =  (s + nums[i] % k + k) % k;
            if(map.containsKey(s)) {
                ans = Math.max(ans, i - map.get(s));
            } else {
                map.put(s, i);
            }
        }
        return ans;
    }
}

