package org.leetcode.monotonicstack;

import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class TestNextGreaterElem_496 {

    NextGreaterElem_496 nextGreaterElem496 ;

    @Before
    public void setup(){
         nextGreaterElem496 = new NextGreaterElem_496();
    }

    @Test
    public void nextGreaterElement_test1() {
        int[] nums1 = {4, 1, 2};
        int[] nums2 = {1, 3, 4, 2};
        int[] expected = {-1,3,-1};
        int[] result1 = nextGreaterElem496.nextGreaterElement1(nums1, nums2);
        assertArrayEquals(expected,result1);
    }
    @Test
    public void nextGreaterElement_test2() {
        int[] nums1 = {2,4};
        int[] nums2 = {1,2,3,4};
        int[] expected = {3,-1};
        int[] result1 = nextGreaterElem496.nextGreaterElement1(nums1, nums2);
        assertArrayEquals(expected,result1);
    }

}