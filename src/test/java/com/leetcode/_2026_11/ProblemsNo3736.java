package com.leetcode._2026_11;

import org.junit.Test;

import java.util.concurrent.locks.ReentrantLock;


/**
 * 3736. 最小操作次数使数组元素相等 III
 *
 * @author DHW
 * @date 2026/11/3 8:34
 * @Version 1.0
*/
public class ProblemsNo3736 {

    @Test
    public void solution() {
        int[] nums = new int[]{2536,1613,3366,162};
        System.out.println("res = " + minMoves(nums));
    }

    public int minMoves(int[] nums) {
        int n = nums.length;
        int sum = 0;
        int max = nums[0];
        for (int num : nums) {
            sum += num;
            max = Math.max(max, num);
        }
        return max * n - sum;
    }
}

