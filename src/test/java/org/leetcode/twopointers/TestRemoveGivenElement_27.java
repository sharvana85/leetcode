package org.leetcode.twopointers;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestRemoveGivenElement_27 {
    RemoveGivenElement_27 removeGivenElement27;

    @Before
    public void setUp() throws Exception {
        removeGivenElement27 = new RemoveGivenElement_27();
    }

    @Test
    public void removeElement_test1() {
        int[] nums = {1,1,2}; // Input array
        int val = 1;
        int[] expectedNums = {2}; // The expected answer with correct length

        int expected = 1;
        int actuals = removeGivenElement27.removeElement(nums, val); // Calls your implementation

        assertEquals(expected,actuals);

        for (int i = 0; i < actuals; i++) {
            assert nums[i] == expectedNums[i];
        }
    }
    @Test
    public void removeElement_test2() {
        int[] nums = {3,2,2,3}; // Input array
        int val = 3;
        int[] expectedNums = {2,2}; // The expected answer with correct length

        int expected = 2;
        int actuals = removeGivenElement27.removeElement(nums, val); // Calls your implementation

        assertEquals(expected,actuals);

        for (int i = 0; i < actuals; i++) {
            assert nums[i] == expectedNums[i];
        }
    }
    @Test
    public void removeElement_test3() {
        int[] nums = {0,1,2,2,3,0,4,2}; // Input array
        int val = 2;
        int[] expectedNums = {0,1,3,0,4}; // The expected answer with correct length

        int expected = 5;
        int actuals = removeGivenElement27.removeElement(nums, val); // Calls your implementation

        assertEquals(expected,actuals);

        for (int i = 0; i < actuals; i++) {
            assert nums[i] == expectedNums[i];
        }
    }
}