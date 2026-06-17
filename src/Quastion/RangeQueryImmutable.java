package Quastion;
import java.util.*;
public class RangeQueryImmutable {
    private int[] prefix;

    public RangeQueryImmutable(int[] nums) {
        prefix = new int[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
    }

    public int sumRange(int left, int right) {
        return prefix[right + 1] - prefix[left];
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};

        RangeQueryImmutable obj = new RangeQueryImmutable(nums);

        System.out.println(obj.sumRange(0, 2)); // Output: 6
        System.out.println(obj.sumRange(1, 3)); // Output: 9
    }
}
