package com.leetcode._2026_11;

import org.junit.Test;

import java.util.Arrays;
import java.util.HashMap;


/**
 * 面试题 17.05. 字母与数字
 *
 * @author DHW
 * @date 2026/11/16 9:32
 * @Version 1.0
*/
public class ProblemsNo1705 {

    @Test
    public void solution() {
        String[] array = new String[]{"42","10","O","t","y","p","g","B","96","H","5","v","P","52","25","96","b","L","Y","z","d","52","3","v","71","J","A","0","v","51","E","k","H","96","21","W","59","I","V","s","59","w","X","33","29","H","32","51","f","i","58","56","66","90","F","10","93","53","85","28","78","d","67","81","T","K","S","l","L","Z","j","5","R","b","44","R","h","B","30","63","z","75","60","m","61","a","5","S","Z","D","2","A","W","k","84","44","96","96","y","M"};
        System.out.println("res = " + findLongestSubarray(array));
    }

    public String[] findLongestSubarray(String[] array) {
        int n = array.length, begin = 0, end = 0, s = n;
        int[] first = new int[n * 2 + 1];
        Arrays.fill(first, -1);
        first[s] = 0;
        for (int i = 1; i <= n; ++i) {
            s += (array[i - 1].charAt(0) >> 6 & 1) * 2 - 1;
            int j = first[s];
            if (j < 0)
                first[s] = i;
            else if (i - j > end - begin) {
                begin = j;
                end = i;
            }
        }
        String[] sub = new String[end - begin];
        System.arraycopy(array, begin, sub, 0, sub.length);
        return sub;
    }
}
