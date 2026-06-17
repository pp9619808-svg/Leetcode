package Quastion;

import java.util.Arrays;
import java.util.Scanner;
//Given an integer array of size n containing distinct values in the range from 0 to n (inclusive),
// return the only number missing from the array within this range.
public class missingproblam {
    public static int missingNumber(int[] nums) {
//        Arrays.sort(nums);
//
//        for (int i = 0; i < nums.length; i++) {
//            if (nums[i] != i) return i;
//        }
//
//        return nums.length;
//    }
 int n = nums.length;
        int expected = n * (n + 1) / 2;
        int actual = 0;

        for (int num : nums) {
            actual += num;
        }

        return expected - actual;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


       int[]nums={3,4,0,1};
      System.out.println(missingNumber(nums));

//        // size input
//        System.out.print("Enter array size: ");
//        int n = sc.nextInt();
//
//       // int[] nums = new int[n];
//
//        // array elements input
//        System.out.println("Enter array elements:");
//        for (int i = 0; i < n; i++) {
//            nums[i] = sc.nextInt();
//        }
//
//        int missing = missingNumber(nums);
//
//        // output
//        System.out.println("Missing number is: " + missing);
//
    }
}
