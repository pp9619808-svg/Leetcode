package binaryQustion;

public class RotatedSearch {
    public int search(int[]nums, int target){
        int low=0,high=nums.length-1;
        while (low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                return mid;
            }
            // Check if left half is sorted
            if(nums[low]<=nums[mid]){
                if(target>=nums[low]&& target<nums[mid]){
                    high=mid-1;// target in left
                }else {
                    low=mid+1; // target in right
                }
            }
            // Right half is sorted
            else {
                if(target>nums[mid]&& target<=nums[high]){
                    low=mid+1;// target in right
                }else {
                    high=mid-1;// target in left
                }
            }
        }
        return -1;// target not found
    }
    public static void main(String[] args) {
        RotatedSearch obj = new RotatedSearch();

        int[] nums = {4,5,6,7,0,1,2};
        int target = 0;

        int index = obj.search(nums, target);
        System.out.println("Index of " + target + " is: " + index);
    }

}
