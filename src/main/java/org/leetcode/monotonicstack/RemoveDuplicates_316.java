package org.leetcode.monotonicstack;

import java.util.*;

public class RemoveDuplicates_316 {
    public static void main(String[] args) {
        RemoveDuplicates_316 removeDuplicates316 = new RemoveDuplicates_316();
        String s = "cbacdcbc";
        String result = removeDuplicates316.removeDuplicateLetters(s);
        System.out.println("input: " + s);
        System.out.println("output: " + result);


    }
    public String removeDuplicateLetters(String s) {
        String result= new String();
        Stack stack = new Stack();
        for(int i=s.length()-1; i>=0;i--)
        {
            char t = s.charAt(i);
            while(!stack.isEmpty() && s.contains(t) ){

            }
            stack.push(i);
        }
        System.out.println("stack: "+stack);
        return result;
    }
    public String removeDuplicateLetters1(String s) {
        return null;
    }
}
