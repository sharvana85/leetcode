package org.leetcode.prefixsum;

public class HighestAltitude_1732 {
    public static void main(String[] args) {

        HighestAltitude_1732 solution = new HighestAltitude_1732();

        int[] nums = {-5,1,5,0,-7};
        System.out.println("Highest Altitude: " + solution.largestAltitude(nums));

        int[] nums1= {-4,-3,-2,-1,4,3,2};
        System.out.println("Highest Altitude: " + solution.largestAltitude(nums1));

    }

    public int largestAltitude(int[] gain) {
        int result=0;
        //int[] altitudes = new int[gain.length+1];
        int altDiff = 0;
        for(int i=0;i<gain.length;i++){
            altDiff =  altDiff + gain[i];
            //altitudes[i+1] = altDiff;
            result = Math.max(result , altDiff);
        }
        return result;
    }

}
