package org.leetcode.monotonicstack;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestRemoveDuplicates_316 {
    RemoveDuplicates_316 removeDuplicates316 ;

    @Before
    public void setUp() throws Exception {
         removeDuplicates316 = new RemoveDuplicates_316();
    }

    @Test
    public void removeDuplicateLetters_test1() {
        String s = "bcabc";
        String result = removeDuplicates316.removeDuplicateLetters(s);
        String expected = "abc";
        assertEquals(expected,result);
    }
    @Test
    public void removeDuplicateLetters_test2() {
        String s = "cbacdcbc";
        String result = removeDuplicates316.removeDuplicateLetters(s);
        String expected = "acdb";
        assertEquals(expected,result);
    }
}