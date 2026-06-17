package stringss;
//922
public class SortArrayByParityII {

    public int[] sortArrayByParityII(int[] nums) {

        int even = 0;
        int odd = 1;

        while (even < nums.length && odd < nums.length) {

            // correct even
            if (nums[even] % 2 == 0) {
                even += 2;
            }

            // correct odd
            else if (nums[odd] % 2 == 1) {
                odd += 2;
            }

            // swap wrong positions
            else {
                int temp = nums[even];
                nums[even] = nums[odd];
                nums[odd] = temp;

                even += 2;
                odd += 2;
            }
        }

        return nums;
    }

    public static void main(String[] args) {

        int[] nums = {4, 2, 5, 7};

        SortArrayByParityII obj = new SortArrayByParityII();

        int[] ans = obj.sortArrayByParityII(nums);

        for (int x : ans) {
            System.out.print(x + " ");
        }
    }
}