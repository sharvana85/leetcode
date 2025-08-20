package org.leetcode.prefixsum;

public class RangeSumQryImmutable_303 {
    public static void main(String[] args) {
        // Example usage of NumArray
        int[] nums = {1, 3, 5};
        NumArray numArray = new NumArray(nums);
        System.out.println(numArray.sumRange(0, 2)); // Output: 9
        System.out.println(numArray.sumRange(1, 2)); // Output: 8
    }
}

class NumArray {

    int [] prefixSum;
    public NumArray(int[] nums) {
        if(nums !=null && nums.length>0)
        {
            prefixSum = nums  ;
            for(int i=1;i<nums.length;++i){
                prefixSum[i] +=  prefixSum[i-1] ;
            }
        }
    }

    public int sumRange(int left, int right) {
        if(left == 0) {
            return prefixSum[right];
        } else {
            return prefixSum[right] - prefixSum[left - 1];
        }
    }
}

class NumArray1 {

    int [] nums;
    public NumArray1(int[] nums) {
        this.nums = nums;
    }

    public int sumRange(int left, int right) {
        int prefixSum=0;
        if(nums !=null && nums.length>0)
        {
            for(int i=left;i<=right;i++){
                prefixSum =  prefixSum + nums[i] ;
            }
        }
        return prefixSum;
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */
