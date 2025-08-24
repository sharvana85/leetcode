package org.leetcode.prefixsum;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestMinimumPenalty_2483 {
    MinimumPenalty_2483 minimumPenalty2483 ;

    @Before
    public void setUp() throws Exception {
         minimumPenalty2483 = new MinimumPenalty_2483();
    }

    @Test
    public void bestClosingTime_test1() {
        String s1= "YYNY";
        int expected =2;
        int actual = minimumPenalty2483.bestClosingTime(s1);
        assertEquals(expected, actual);
    }

    @Test
    public void bestClosingTime_test2() {
        String s1= "NNNNN";
        int expected =0;
        int actual = minimumPenalty2483.bestClosingTime(s1);
        assertEquals(expected, actual);
    }

    @Test
    public void bestClosingTime_test3() {
        String s1= "YYYY";
        int expected =4;
        int actual = minimumPenalty2483.bestClosingTime(s1);
        assertEquals(expected, actual);
    }
}