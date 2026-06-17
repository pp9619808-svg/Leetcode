package Quastion;


import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class IntersectionTwoArray1 {


        public int[] intersection(int[] nums1, int[] nums2) {
            Set<Integer> s1 = new HashSet<>();
            Set<Integer> s2 = new HashSet<>();

            for (int num : nums1) {
                s1.add(num);
            }

            for (int num : nums2) {
                s2.add(num);
            }

            // convert list to array
            int []res=new int[s1.size()];
            int k=0;
            for(int num: s1){
                if(s2.contains(num)){
                    res[k]=num; k=k+1; }
            }
            return Arrays.copyOfRange(res,0,k);
        }


        public static void main(String[] args) {

            IntersectionTwoArray1 obj = new IntersectionTwoArray1();

            int[] nums1 = {1, 2, 2, 1};
            int[] nums2 = {2, 2};

            int[] result = obj.intersection(nums1, nums2);

            System.out.println(Arrays.toString(result)); // Output: [2]
        }
    }