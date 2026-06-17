package Quastion;

import java.util.Arrays;

public class PlusOne {
  public int[] plusOne(int[]nums) {
            int n = nums.length;
            for (int i = n - 1; i >= 0; i--) {
                //if nums is less then 9 -> just add+1
                if (nums[i] < 9) {
                    nums[i]++;
                    return nums;
                }//id nums is 9 ->make it 0
                nums[i] = 0;
            }//if all digit  wear 9-> create new array
            int[] result = new int[nums.length + 1];
            result[0] = 1;
            return result;

    }
    public void main(String[] args){
        int []nums={4,3,2,9};
        int[]ans= plusOne(nums);

        System.out.println(Arrays.toString(ans));
    }
}
