package Quastion;

import java.util.Scanner;

public class RemoveDuplicate {
    static int Solution(int[] arr) {
        int n = arr.length;
        if (n == 0) return 0;
        int k = 1;
        for (int i = 0; i < n; i++) {
            if (arr[i] != arr[k - 1]) {
                arr[k] = arr[i];
                k++;
            }
        }
        return k;
    }

    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        // Array size input
//        System.out.print("enter array size ");
//        int n = sc.nextInt();
//        int[] arr = new int[n];
//        // Array elements input
//        System.out.println("enter  element ");
//        for (int i = 0; i < n; i++) {
//            arr[i] = sc.nextInt();
//        }
//        int k = Solution(arr);
//
//        // Output
//        System.out.println("k = " + k);
//        for (int i = 0; i < k; i++) {
//            System.out.print(arr[i] + " ");
//    }

        int []arr={1,1,2,2,3};
        RemoveDuplicate onj=new RemoveDuplicate();
        System.out.println(Solution(arr));
}}