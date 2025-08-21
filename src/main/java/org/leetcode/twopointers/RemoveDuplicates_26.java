package org.leetcode.twopointers;

import java.util.Arrays;


public class RemoveDuplicates_26 {
    public static void main(String[] args) {
        int[] nums = {1,1,2};
        RemoveDuplicates_26 removeDuplicates26= new RemoveDuplicates_26();
        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("Output: "+removeDuplicates26.removeDuplicates(nums));
        System.out.println("Next Greater Elements: " + Arrays.toString(nums)); // Expected: [5, 5, 6, -1, 3, -1]
        System.out.println("--------------------");

        int[] nums2 = {0,0,1,1,1,2,2,3,3,4};
        System.out.println("Array: " + Arrays.toString(nums2));
        System.out.println("Output: "+removeDuplicates26.removeDuplicates(nums2));
        System.out.println("Next Greater Elements: " + Arrays.toString(nums2)); // Expected: [5, 5, 6, -1, 3, -1]
        System.out.println("--------------------");

        int[] nums3 = {0,1,1};

        System.out.println("Array: " + Arrays.toString(nums3));
        System.out.println("Output: "+removeDuplicates26.removeDuplicates(nums3));
        System.out.println("Next Greater Elements: " + Arrays.toString(nums3)); // Expected: [5, 5, 6, -1, 3, -1]
        System.out.println("--------------------");

    }

    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int left=0, right=1;
        while(right < n ){
            if(nums[left] == nums[right])
                right++;
            else
                nums[++left] = nums[right++];
        }

        return ++left;
    }
}
