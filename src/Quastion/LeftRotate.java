package Quastion;

import java.util.Scanner;

public class LeftRotate {
   static void  rotateLeft(int[]nums){
       // store first element
       int temp=nums[0];
       //shift element left
       for(int i =0;i<nums.length-1;i++){
           nums[i]=nums[i+1];
       }
       //placr first element at last
       nums[nums.length-1]=temp;
   }
   public static void main(String[] args){
       int [] nums = {1,2,3,4,5};
       rotateLeft(nums);
       //print modified array
       for (int num:nums){
           System.out.print(num+" ");
       }
   }
}
