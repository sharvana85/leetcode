package org.leetcode.prefixsum;

public class FindIdxEquilibrium {

    public static void main(String[] args) {
        // Example usage of prefix sum
        int[] nums = {7,2,1,5, 3};
        BasicPrefixSum basicPrefixSum = new BasicPrefixSum();
        int[] prefixSum = basicPrefixSum.computePrefixSum(nums);
        FindIdxEquilibrium findIdxEquilibrium = new FindIdxEquilibrium();
        boolean equilibriumIdx = findIdxEquilibrium.findIdxEquilibrium(nums,prefixSum);
        System.out.println("Equilibrium State: " + equilibriumIdx);
    }

    public boolean findIdxEquilibrium(int[] nums, int[] prefixSum) {
        boolean state = false;
        if((nums !=null && nums.length>0) && (prefixSum!=null && prefixSum.length>0))
        {
            int rgtSum=0, lftSum=0;
            for(int i=1;i<nums.length;i++){
                lftSum = prefixSum[i-1];
                rgtSum = prefixSum[prefixSum.length-1] - prefixSum[i];
                if(lftSum == rgtSum) {
                    System.out.println("Equilibrium index found at: " + i);
                    state = true;
                    break; // Exit loop once equilibrium index is found
                }
            }
        }
        return state;
    }
}
