package org.leetcode.monotonicstack;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class NextGreaterElem_496 {
    public static void main(String[] args) {
        NextGreaterElem_496 nextGreaterElem496 = new NextGreaterElem_496();
        int[] nums1 = {4, 1, 2};
        int[] nums2 = {1, 3, 4, 2};
        int[] result1 = nextGreaterElem496.nextGreaterElement1(nums1, nums2);
        System.out.println("Array1: " + Arrays.toString(nums1));
        System.out.println("Array2: " + Arrays.toString(nums2));
        System.out.println("Next Greater Elements: " + Arrays.toString(result1)); // Expected: [-1,3,-1]
        System.out.println("--------------------");

    }
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length];
        Arrays.fill(result,-1);

        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums2.length;i++){
            map.put(nums2[i],i);
        }

        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<nums1.length;i++){
            while (!stack.isEmpty() && nums1[stack.peek()]<nums2[map.get(nums1[i])]){
                int tmp = stack.pop();
                result[tmp] = i-tmp;
            }
            stack.push(i);
        }


        for(int i=0;i<nums1.length;i++){
            int t = map.get(nums1[i]);
            for(int j=t;j<nums2.length;j++){
                if(nums1[i]  < nums2 [j])
                {
                    result[i] = nums2[j];
                    break;
                }
            }
        }
        return result;

    }

    public int[] nextGreaterElement1(int[] nums1, int[] nums2) {
        int[] res = new int[nums1.length];
        Stack<Integer> stack = new Stack<>();
        HashMap<Integer,Integer> map = new HashMap();

        for(int i =0 ; i < nums2.length; i++){
            while (!stack.isEmpty() &&  nums2[stack.peek()] < nums2[i]){
                map.put(nums2[stack.pop()], nums2[i]);
            }
            stack.push(i);
            System.out.println("stack: "+stack);
        }
        System.out.println("map: "+map);

        for(int i=0; i<nums1.length;i++)
            res[i] = map.getOrDefault(nums1[i],-1);

        return res;
    }
}
