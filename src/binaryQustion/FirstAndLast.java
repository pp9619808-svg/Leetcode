package binaryQustion;
//Given an array of integers nums sorted in non-decreasing order, find the starting and ending position of a given target
// value. If the target is not found in the array, return [-1, -1].

public class FirstAndLast {
    public int[]searchRange(int[]nums,int target){
        int[]result = {-1,-1};
        result[0]=findFirst(nums,target);
        result[1]=findLast(nums,target);
        return  result;
    }
    private int findFirst(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        int ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                ans = mid;
                high = mid - 1;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }

    private int findLast(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        int ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                ans = mid;
                low = mid + 1;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {

        int[] nums = {1,2,2,2,3,4};
        int target = 2;

        FirstAndLast obj = new FirstAndLast();
        int[] ans = obj.searchRange(nums, target);

        System.out.println(ans[0] + " " + ans[1]);
    }
}