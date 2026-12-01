package com.leetcode._2026_11;

import org.junit.Test;


/**
 * 2243. 计算字符串的数字和
 *
 * @author DHW
 * @date 2026/11/16 9:16
 * @Version 1.0
 */
public class ProblemsNo2243 {

    @Test
    public void solution() {
        String s = "11111222223";
        System.out.println("res = " + digitSum(s, 3));
    }

    public String digitSum(String s, int k) {
        while (s.length() > k) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = s.toCharArray();
            for (int i = 0; i < charArray.length; i += k) {
                int sum = 0;
                int maxLen = Math.min(i + k, charArray.length);
                for (int j = i; j < maxLen; j++) {
                    int num = charArray[j] - '0';
                    sum += num;
                }
                sb.append(sum);
            }
            s = sb.toString();
        }
        return s;
    }
}

