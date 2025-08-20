package org.leetcode.prefixsum;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestMaxScoreStringSplit_1422 {
    @Test
        public void maxScoreWithValidString() {
            MaxScoreStringSplit_1422 solution = new MaxScoreStringSplit_1422();
            String s = "011101";
            int result = solution.maxScore(s);
            assertEquals(5, result);
        }

        @Test
        public void maxScoreWithAllZeros() {
            MaxScoreStringSplit_1422 solution = new MaxScoreStringSplit_1422();
            String s = "00111";
            int result = solution.maxScore(s);
            assertEquals(5, result);
        }

        @Test
        public void maxScoreWithAllOnes() {
            MaxScoreStringSplit_1422 solution = new MaxScoreStringSplit_1422();
            String s = "1111";
            int result = solution.maxScore(s);
            assertEquals(3, result);
        }

        @Test
        public void maxScoreWithSingleCharacterZero() {
            MaxScoreStringSplit_1422 solution = new MaxScoreStringSplit_1422();
            String s = "00";
            int result = solution.maxScore(s);
            assertEquals(1, result);
        }

        @Test
        public void maxScoreWithSingleCharacterOne() {
            MaxScoreStringSplit_1422 solution = new MaxScoreStringSplit_1422();
            String s = "1";
            int result = solution.maxScore(s);
            assertEquals(0, result);
        }

        @Test
        public void maxScoreWithEmptyString() {
            MaxScoreStringSplit_1422 solution = new MaxScoreStringSplit_1422();
            String s = "";
            int result = solution.maxScore(s);
            assertEquals(0, result);
        }
}
