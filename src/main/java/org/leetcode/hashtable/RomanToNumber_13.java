package org.leetcode.hashtable;

import java.util.HashMap;
import java.util.Map;

public class RomanToNumber_13 {
    public static void main(String[] args) {
        RomanToNumber_13 romanToNumber13 = new RomanToNumber_13();
        String s1="IV";
        System.out.println("O/p: "+romanToNumber13.romanToInt(s1));
        String s2="LVIII";
        System.out.println("O/p: "+romanToNumber13.romanToInt(s2));
        String s3="MCMXCIV";
        System.out.println("O/p: "+romanToNumber13.romanToInt(s3));


    }
    public int romanToInt(String s) {

        System.out.println("Roman: "+s);
        Map<Character,Integer> map = new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

        int result=0, val=0;
        char c;
        for(int i=s.length()-1;i>=0;i--){
            c = s.charAt(i);
            val = map.get(c);
            if(i==s.length()-1)
                result+= val;
            else if(val<map.get(s.charAt(i+1)))
                result-= val;
            else
                result+= val;
            System.out.println(i + " : " + c + " : " +val + " res: "+ result);
        }

        return result;
    }
}
