package org.leetcode.monotonicstack;

import java.util.Arrays;
import java.util.Stack;

public class DailyTemperatures_739 {
    public static void main(String[] args) {

        DailyTemperatures_739 dailyTemperatures739 = new DailyTemperatures_739();
        int[] nums1 = {2, 1, 5, 6, 2, 3};
        int[] result1 = dailyTemperatures739.dailyTemperatures(nums1);
        System.out.println("Array: " + Arrays.toString(nums1));
        System.out.println("Next Greater Elements: " + Arrays.toString(result1)); // Expected: [5, 5, 6, -1, 3, -1]
        System.out.println("--------------------");

        int[] nums2 = {13, 7, 6, 12};
        int[] result2 = dailyTemperatures739.dailyTemperatures(nums2);
        System.out.println("Array: " + Arrays.toString(nums2));
        System.out.println("Next Greater Elements: " + Arrays.toString(result2)); // Expected: [-1, 12, 12, -1]
        System.out.println("--------------------");

        int[] nums3 = {1, 2, 3, 4, 5};
        int[] result3 = dailyTemperatures739.dailyTemperatures(nums3);
        System.out.println("Array: " + Arrays.toString(nums3));
        System.out.println("Next Greater Elements: " + Arrays.toString(result3)); // Expected: [2, 3, 4, 5, -1]
        System.out.println("--------------------");

        int[] nums4 = {5, 4, 3, 2, 1};
        int[] result4 = dailyTemperatures739.dailyTemperatures(nums4);
        System.out.println("Array: " + Arrays.toString(nums4));
        System.out.println("Next Greater Elements: " + Arrays.toString(result4)); // Expected: [-1, -1, -1, -1, -1]
    }




    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Arrays.fill(result,0);
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<temperatures.length;i++){
            while (!stack.isEmpty() && temperatures[stack.peek()]<temperatures[i]){
                int tmp = stack.pop();
                result[tmp] = i-tmp;
            }
            stack.push(i);
        }
        return result;
    }

}
