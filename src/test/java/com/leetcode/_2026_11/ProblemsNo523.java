package com.leetcode._2026_11;

import org.junit.Test;

import java.util.HashMap;
import java.util.Map;


/**
 * 523. 连续的子数组和
 *
 * @author DHW
 * @date 2026/11/12 8:47
 * @Version 1.0
*/
public class ProblemsNo523 {

    @Test
    public void solution() {
        int[] nums = new int[]{2536,1613,3366,162};
        System.out.println("res = " + checkSubarraySum(nums, 2));
    }

    public boolean checkSubarraySum(int[] nums, int k) {
        int s = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        for (int i = 0; i < nums.length; i++) {
            s = (s + nums[i]) % k;
            if (s < 0) {
                s += k;
            }
            if (map.containsKey(s)) {
                if (i - map.get(s) >= 2) {
                    return true;
                }
            } else {
                map.put(s, i);
            }
        }
        return false;
    }
}

