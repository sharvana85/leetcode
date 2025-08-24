package org.leetcode.prefixsum;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestHighestAltitude_1732 {
    HighestAltitude_1732 solution ;

    @Before
    public void setUp() throws Exception {
        solution = new HighestAltitude_1732();
    }

    @Test
    public void largestAltitude_test1() {
        int[] nums = {-5,1,5,0,-7};
        int expected = 1;
        int actual = solution.largestAltitude(nums);
        assertEquals(expected, actual);

    }
    @Test
    public void largestAltitude_test2() {
        int[] nums = {-4,-3,-2,-1,4,3,2};
        int expected =0;
        int actual = solution.largestAltitude(nums);
        assertEquals(expected, actual);

    }
    @Test
    public void largestAltitude_test3() {
        int[] nums = {5,1,-2,5,0,-7};
        int expected = 9;
        int actual = solution.largestAltitude(nums);
        assertEquals(expected, actual);
    }
}