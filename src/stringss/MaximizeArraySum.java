package stringss;
//1005
import java.util.Arrays;

public class MaximizeArraySum {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        // Step 1: flip negative numbers
        for (int i = 0; i < nums.length && k > 0; i++) {

            if (nums[i] < 0) {
                nums[i] = -nums[i];
                k--;
            }
        }
        // Step 2: sort again
        Arrays.sort(nums);
        // Step 3: if k odd → flip smallest
        if (k % 2 == 1) {
            nums[0] = -nums[0];
        }
        // Step 4: sum
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        return sum;
    }


    public static void main(String[] args){
        int[] nums = {2,-3,-1,5,-4};
        int k = 2;

        MaximizeArraySum obj = new MaximizeArraySum();

        System.out.println(obj.largestSumAfterKNegations(nums, k));
    }
    }

