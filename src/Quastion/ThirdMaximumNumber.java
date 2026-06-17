package Quastion;

import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class ThirdMaximumNumber {
//    public class MaxNumbers {
//
//        public static int firstMax(int[] nums) {
//            int max = Integer.MIN_VALUE;
//            for (int num : nums) {
//                if (num > max) {
//                    max = num;
//                }
//            }
//            return max;
//        }
//        public static int secondMax(int[] nums) {
//            int max = firstMax(nums);
//            int second = Integer.MIN_VALUE;
//
//            for (int num : nums) {
//                if (num != max && num > second) {
//                    second = num;
//                }
//            }
//            return second;
//        }
//        public static int thirdMax(int[] nums) {
//            int max = firstMax(nums);
//            int second = secondMax(nums);
//            int third = Integer.MIN_VALUE;
//
//            for (int num : nums) {
//                if (num != max && num != second && num > third) {
//                    third = num;
//                }
//            }
//            return third;
//        }
//    }

    public int thirdMax(int[] nums)  {
        long v1 = Long.MIN_VALUE;
        long v2 = Long.MIN_VALUE;
        long v3 = Long.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i]==v1||nums[i]==v2||nums[i]==v3){
                continue;
            }
            if (nums[i] > v1) {
                v3 = v2;
                v2 = v1;
                v1 = nums[i];
            } else if (nums[i] > v2) {
                v3 = v2;
                v2 = nums[i];

            } else if (nums[i] > v3) {
                v3 = nums[i];
            }
        }
            if (v3==Long.MIN_VALUE)return (int)v1;
            else return (int) v3;

    }
    public int ThirdMax(int[] nums) {

        PriorityQueue<Integer>pq=new PriorityQueue ();
        Set<Integer>set=new HashSet();

        for (int i=0;i<nums.length;i++){
            if (set.contains(nums[i])){
                continue;
            }
          if (pq.size()<3){
              pq.add(nums[i]);
              set.add(nums[i]);
          }
          else {
              if (nums[i]>pq.peek()){
                  set.remove(pq.poll());
                  pq.add(nums[i]);
                  set.add(nums[i]);
              }
          }
        }
        if (pq.size()!=2)return pq.peek();

        pq.poll();
        return pq.peek();

    }

    public static void main(String[] args) {
            int[] nums = {1, 2, 3, 4};
            System.out.println(new ThirdMaximumNumber().thirdMax(nums));
        System.out.println(new ThirdMaximumNumber().ThirdMax(nums));
//            System.out.println("First max: " + MaxNumbers.firstMax(nums));
//            System.out.println("Second max: " + MaxNumbers.secondMax(nums));
//            System.out.println("Third max: " + MaxNumbers.thirdMax(nums));


    }
}
