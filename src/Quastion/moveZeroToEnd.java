package Quastion;
//Given an integer array nums, move all the 0's to the end of the array. The relative order of the other elements must remain the same.

//This must be done in place, without making a copy of the array.
public class moveZeroToEnd {
    public static int Solution(int[]arr) {

        int j = 0; // position for next non-zero

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                // swap
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
     return j;
    }


        public static void moveZeroes(int[] nums) {
            int j = 0;

            // place non-zero elements
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] != 0) {
                    nums[j++] = nums[i];
                }
            }

            // fill remaining with 0
            while (j < nums.length) {
                nums[j++] = 0;
            }

    }


    public static void main(String[] args){
            int[]  arr = {0, 1, 0, 3, 12};
          //  Solution(arr);
             moveZeroes(arr);
            for (int num :arr) {
                System.out.print(num + " ");


    }
}}