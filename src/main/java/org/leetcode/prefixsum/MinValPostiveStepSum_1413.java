package org.leetcode.prefixsum;

public class MinValPostiveStepSum_1413 {
    public static void main(String[] args) {
        int[] nums = {-3,2,-3,4,2};
        MinValPostiveStepSum_1413 solution = new MinValPostiveStepSum_1413();
        int minStartValue = solution.minStartValue(nums);
        System.out.println("Minimum Start Value: " + minStartValue); // Output: 1
    }
    public int minStartValue(int[] nums) {

        int  totalSum = 0, minPrefixSum = 0;
        for (int num : nums) {
            totalSum += num; // Calculate the total sum of the array
            minPrefixSum = Math.min(minPrefixSum, totalSum); // Track the minimum prefix sum
        }
        System.out.println("MinPrefixSum: " +minPrefixSum);
        //return (minPrefixSum < 1) ? Math.abs(minPrefixSum) + 1 : 1;
        return 1-minPrefixSum;
    }
}
