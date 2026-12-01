package com.leetcode._2026_11;

import org.junit.Test;

import java.util.HashMap;


/**
 * 525. 连续数组
 *
 * @author DHW
 * @date 2026/11/13 10:29
 * @Version 1.0
*/
public class ProblemsNo525 {

    @Test
    public void solution() {
        int[] nums = new int[]{2536,1613,3366,162};
        System.out.println("res = " + findMaxLength(nums));
    }

    public int findMaxLength(int[] nums) {
        int s = 0;
        int ans = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        for (int i = 0; i < nums.length; i++) {
            s += nums[i] == 0 ? -1 : 1;
            if (map.containsKey(s)) {
                ans = Math.max(ans, i - map.get(s));
            } else {
                map.put(s, i);
            }
        }
        return ans;
    }
}

