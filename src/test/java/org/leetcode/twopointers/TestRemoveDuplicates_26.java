package org.leetcode.twopointers;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestRemoveDuplicates_26 {

    RemoveDuplicates_26 removeDuplicates26;
    @Before
    public void setUp() throws Exception {
        removeDuplicates26= new RemoveDuplicates_26();
    }

    @Test
    public void removeDuplicates_test1() {

        int[] nums = {1,1,2}; // Input array
        int[] expectedNums = {1,2}; // The expected answer with correct length

        int expected = 2;
        int actuals = removeDuplicates26.removeDuplicates(nums); // Calls your implementation

        assertEquals(expected,actuals);

        for (int i = 0; i < actuals; i++) {
            assert nums[i] == expectedNums[i];
        }

    }

    @Test
    public void removeDuplicates_test2() {
        int[] nums = {0,0,1,1,1,2,2,3,3,4}; // Input array
        int[] expectedNums = {0,1,2,3,4};

        int expected = 5;
        int actuals = removeDuplicates26.removeDuplicates(nums); // Calls your implementation

        assert expected == actuals;

        for (int i = 0; i < actuals; i++) {
            assert nums[i] == expectedNums[i];
        }
    }

    @Test
    public void removeDuplicates_test3() {
        int[] nums = {0,1,1,2}; // Input array
        int[] expectedNums = {0,1,2};

        int expected = 3;
        int actuals = removeDuplicates26.removeDuplicates(nums); // Calls your implementation

        assert expected == actuals;

        for (int i = 0; i < actuals; i++) {
            assert nums[i] == expectedNums[i];
        }
    }

}