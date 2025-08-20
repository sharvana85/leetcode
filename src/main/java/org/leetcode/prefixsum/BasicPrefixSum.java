package org.leetcode.prefixsum;

public class BasicPrefixSum {
    public static void main(String[] args) {
        // Example usage of prefix sum
        int[] nums = {1, 5, 0 ,-2};
        BasicPrefixSum basicPrefixSum = new BasicPrefixSum();
        int[] prefixSum = basicPrefixSum.computePrefixSum(nums);
        for(int i = 0; i < prefixSum.length; i++) {
            System.out.print(prefixSum[i] + " ");
        }
    }

    public int[] computePrefixSum(int[] nums) {
        int[] newArr = null;
        if(nums !=null && nums.length>0)
        {
            newArr = new int[nums.length];
            newArr[0] = nums[0];
            for(int i=1;i<newArr.length;i++){
                newArr[i] =  newArr[i-1] + nums[i] ;
            }
        }
        return newArr;
    }

    public int getSum(int[] prefixSum, int start, int end) {
        if (start < 0 || end >= prefixSum.length || start > end) {
            throw new IllegalArgumentException("Invalid range");
        }
        return start == 0 ? prefixSum[end] : prefixSum[end] - prefixSum[start - 1];
    }


}
