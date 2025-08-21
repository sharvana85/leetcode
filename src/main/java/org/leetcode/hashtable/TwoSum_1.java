package org.leetcode.hashtable;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum_1 {

    public static void main(String[] args) {

        TwoSum_1 twoSum1 = new TwoSum_1();
        int[] nums = {2,7,11,15};
        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("Output: "+ Arrays.toString(twoSum1.twoSum(nums,9)));

        System.out.println("--------------------");

        int[] nums2 = {3,2,4};
        System.out.println("Array: " + Arrays.toString(nums2));
        System.out.println("Output: "+ Arrays.toString(twoSum1.twoSum(nums2,6)));
        System.out.println("--------------------");

        int[] nums3 = {1,1};

        System.out.println("Array: " + Arrays.toString(nums3));
        System.out.println("Output: "+ Arrays.toString(twoSum1.twoSum(nums3,2)));
        System.out.println("--------------------");
    }

    public int[] twoSum(int[] nums, int target) {

        Map<Integer,Integer> map = new HashMap();
        int[] result = new int[2];
        for(int i=0;i<nums.length;i++){
            if(!map.containsKey(nums[i]))
                map.put( target-nums[i],i);
            else {
                result[1] = i;
                result[0] = map.get(nums[i]);
            }
        }
        System.out.println("map: "+map);
        return result;

    }
}
