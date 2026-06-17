package Quastion;

import java.util.Scanner;

public class LinearSearch {
    static int SearchElement(int[]nums,int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                return i;   // smallest index
        }
        }

        return -1; // target not found
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter array size ");
        int n = sc.nextInt();
        int []nums=new int [n];
        System.out.print("enter " + n + "elements");
        for(int i = 0;i<n;i++){
            nums[i] = sc.nextInt();}
        // take target input
        System.out.print("Enter target: ");
        int target = sc.nextInt();

        // call function
        int result = SearchElement(nums, target);

        System.out.println("Index = " + result);

    }
    }



