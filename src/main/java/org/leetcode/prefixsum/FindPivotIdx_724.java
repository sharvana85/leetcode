package org.leetcode.prefixsum;

public class FindPivotIdx_724 {

    public static void main(String[] args) {
        FindPivotIdx_724 solution = new FindPivotIdx_724();
        int[] nums = {7,2,1,5,4}; //19
        int pivotIndex = solution.pivotIndex(nums);
        System.out.println("Pivot Index: " + pivotIndex); // Output: 3
    }

    public int pivotIndex(int[] nums) {
        int defaultIndex = -1, totalSum = 0,lftSum = 0;
        for (int num : nums) {
            totalSum += num; // Calculate the total sum of the array
        }

        for(int i=0;i<nums.length;i++){
            if(i > 0) {
                lftSum = lftSum + nums[i-1];
            }
            totalSum = totalSum - nums[i];
            if(lftSum == totalSum) {
                defaultIndex = i;
                break; // Exit loop once equilibrium index is found
            }
        }
        return defaultIndex;
    }

}
