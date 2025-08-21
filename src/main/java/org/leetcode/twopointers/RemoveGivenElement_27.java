package org.leetcode.twopointers;

import java.util.Arrays;

public class RemoveGivenElement_27 {
    public static void main(String[] args) {

        RemoveGivenElement_27 removeGivenElement27= new RemoveGivenElement_27();

        int[] nums = {1,1,2};
        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("Output: "+removeGivenElement27.removeElement(nums,1));
        System.out.println("Next Greater Elements: " + Arrays.toString(nums)); // Expected: [5, 5, 6, -1, 3, -1]
        System.out.println("--------------------");

        int[] nums2 = {3, 2, 2, 3};
        System.out.println("Array: " + Arrays.toString(nums2));
        System.out.println("Output: " + removeGivenElement27.removeElement(nums2, 3));
        System.out.println("Next Greater Elements: " + Arrays.toString(nums2)); // Expected: [5, 5, 6, -1, 3, -1]
        System.out.println("--------------------");

        int[] nums3 = {0, 1, 2, 2, 3, 0, 4, 2};

        System.out.println("Array: " + Arrays.toString(nums3));
        System.out.println("Output: " + removeGivenElement27.removeElement(nums3, 2));
        System.out.println("Next Greater Elements: " + Arrays.toString(nums3)); // Expected: [5, 5, 6, -1, 3, -1]
        System.out.println("--------------------");
    }
    public int removeElement(int[] nums, int val) {

        int idx=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]!=val){
                nums[idx]= nums[i];
                idx++;
            }
        }
        return idx;
    }

}
