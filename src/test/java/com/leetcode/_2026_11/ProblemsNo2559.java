package com.leetcode._2026_11;

import org.junit.Test;
import sun.font.FontRunIterator;

import java.util.HashSet;


/**
 * 2559. 统计范围内的元音字符串数
 *
 * @author DHW
 * @date 2023/6/2 9:17
 * @Version 1.0
*/
public class ProblemsNo2559 {

    @Test
    public void solution() {
        String[] words = new String[]{"aba","bcb","ece","aa","e"};
        int[][] queries = new int[][]{new int[]{0,2}, new int[]{1,4}, new int[]{1,1}};
        System.out.println("res = " + vowelStrings(words, queries));
    }

    public int[] vowelStrings(String[] words, int[][] queries) {
        String characters = "aeiou";
        int n = queries.length;
        int[] ans = new int[n];
        int m = words.length;
        int[] sums = new int[m+1];
        for (int i = 0; i < m; i++) {
            int num = 0;
            if(characters.indexOf(words[i].charAt(0)) != -1 && characters.indexOf(words[i].charAt(words[i].length()-1)) != -1) {
                num = 1;
            }
            sums[i+1] = sums[i] + num;
        }

        for (int i = 0; i < queries.length; i++) {
            int[] query = queries[i];
            int s = query[0];
            int e = query[1];
            ans[i] = sums[e+1] - sums[s];
        }
        return ans;
    }
}
