package Quastion;

import java.util.Arrays;
import java.util.HashMap;

public class NextGreaterElement {
    public static int[]nextGreaterElement(int[]nums1,int[]nums2){
        int[]res=new int[nums1.length];
        for (int i=0;i<nums1.length;i++){
            boolean found=false;
            for (int j=0;j<nums2.length;j++){
            if (nums1[i]==nums2[j]){
                found=true;
            }
            if(found&&nums2[j]>nums1[i]){
                res[i]=nums2[j];
                break;
            }
        }}
        for (int i=0;i<nums1.length;i++){
            if (res[i]==0){
                res[i]=-1;
            }
        }
        return res;
    }




    public static int[]nextgreaterElement(int[]nums1,int[]nums2){
        int[]res=new int[nums1.length];
        for (int i=0;i<nums1.length;i++){
            boolean found=false;
            for (int j=0;j<nums2.length;j++){
                if (nums1[i]==nums2[j]){
                    found=true;
                }
                if(found&&nums2[j]>nums1[i]){
                    res[i]=nums2[j];
                    break;
                }
            }}
        for (int i=0;i<nums1.length;i++){
            if (res[i]==0){
                res[i]=-1;
            }
        }
        return res;
    }
    public static void main(String[] args){
        int []nums1={4,1,2};
        int[]nums2={1,3,4,2};
        int[]res=nextGreaterElement(nums1,nums2);
        System.out.println(Arrays.toString(res));
    }
}
