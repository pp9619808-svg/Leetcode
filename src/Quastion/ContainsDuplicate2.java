package Quastion;

import java.util.*;
//Given an integer array nums and an integer k, return true if there are two distinct
// indices i and j in the array such that nums[i] == nums[j] and abs(i - j) <= k.
//
//
public class ContainsDuplicate2 {
    static boolean containsNearbyDuplicate(int[] nums, int k) {
   Map<Integer,Integer> map=new HashMap();
   int idx=0;
   for(int i :nums) {
       if (map.containsKey(i) && Math.abs(idx - map.get(i)) <= k) {
           return true;
       }else {
           map.put(i,idx);
   }
       idx++;

   }return false;
    }
    public static void main(String[] args){
        int[]nums={2,3,1,2,4};
        int k = 4;

       // System.out.println(Arrays.toString(nums));
        System.out.println("Result: " + containsNearbyDuplicate(nums, k));

    }
}
