package com.leetcode._2026_11;

import org.junit.Test;

import java.util.HashMap;


/**
 * 560. 和为 K 的子数组
 *
 * @author DHW
 * @date 2026/11/9 10:47
 * @Version 1.0
*/
public class ProblemsNo560 {

    @Test
    public void solution() {
        int[] nums = new int[]{2536,1613,3366,162};
        System.out.println("res = " + subarraySum(nums, 3));
    }

    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int s = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int ans = 0;
        for (int i = 0; i < n; i++) {
            s += nums[i];
            ans += map.getOrDefault(s - k, 0);
            map.merge(s, 1, Integer::sum);
        }
        return ans;
    }
}

