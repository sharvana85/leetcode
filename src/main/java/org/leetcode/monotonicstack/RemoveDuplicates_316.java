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
        StringBuffer result= new StringBuffer();
        Set set = new HashSet();
        for(int i=0;i<s.length()-1;i++) {
            char c = s.charAt(i);
            //System.out.println("char: "+c+" op: "+result.indexOf(String.valueOf(c)));
            if(result.indexOf(String.valueOf(c))==-1){
                    result.append(c);
            }
        }
        return result.toString();
    }

}
