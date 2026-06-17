package Quastion;

import java.util.Scanner;

public class LaegestElement {
    static int element(int[] nums) {

        int max = nums[0];   // assume first element is largest

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }

        return max;
    }

    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
        System.out.print("enter array size ");
        int n = sc.nextInt();
        int []nums=new int [n];
        System.out.print("enter " + n + "elements");
        for(int i = 0;i<n;i++){
            nums[i] = sc.nextInt();}
        System.out.println(" first  maximum element : " +element(nums));
    }

}