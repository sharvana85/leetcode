package org.leetcode.prefixsum;

public class MaxScoreStringSplit_1422 {
    public static void main(String[] args) {
        String s = "1111";
        MaxScoreStringSplit_1422 solution = new MaxScoreStringSplit_1422();
        int maxScore = solution.maxScore(s);
        System.out.println("Max Score: " + maxScore); // Output: 5
    }
    public int maxScore(String s) {
        int maxScore = 0, countOnesRight = 0, countZerosLeft = 0;

        for (char c : s.toCharArray()) {
            if (c == '1')
                countOnesRight += 1;
        }

        for (int i = 0; i < s.length() -1; i++) {
            countZerosLeft += s.charAt(i) == '0' ? 1 : 0;
            countOnesRight -= s.charAt(i) == '1' ? 1 : 0;
            maxScore = Math.max(maxScore, countZerosLeft + countOnesRight);
        }


        return maxScore;

    }
}
