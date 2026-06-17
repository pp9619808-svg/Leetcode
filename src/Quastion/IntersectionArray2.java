package Quastion;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class IntersectionArray2 {
    public int[] intersect(int[] nums1, int[] nums2) {
        int l1=nums1.length;
        int l2=nums2.length;
        int i=0,j=0,k=0;
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        while (i<l1&& j<l2){
           if (nums1[i]<nums2[j]){
               i++;
           }
          else if(nums1[i]>nums2[j]){
               j++;
           }
          else {
              nums1[k++]=nums1[i++];
              j++;
           }
        }
return Arrays.copyOfRange(nums1,0,k);


    }
    public static void  main(String[] args){
        IntersectionArray2 obj = new IntersectionArray2();

            int[] nums1 = {4,9,5};
            int[] nums2 = {9,4,9,8,4};

            int[] result = obj.intersect(nums1, nums2);

            System.out.println(Arrays.toString(result)); // Output: [2]
        }


}
