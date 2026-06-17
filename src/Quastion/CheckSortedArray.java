package Quastion;

import java.util.Scanner;
//Given an array nums of n integers, return true if the array nums is sorted in non-decreasing order or else false.
public class CheckSortedArray {
    static boolean sortedArray(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter array size ");
        int n = sc.nextInt();
        int []nums=new int [n];
        System.out.print("enter " + n + "elements");
        for(int i = 0;i<n;i++){
            nums[i] = sc.nextInt();}
        System.out.println(" Check if the Array is Sorted : " +sortedArray(nums));
    }

    }
