package binaryQustion;
//Given an integer array nums, sorted in ascending order (with distinct values) and a target value k.The array is
// rotated at some pivot point that is unknown. Find the index at which k is present and if k is not present return -1.
public class RotaationCount {
    static int findRotationCount(int [] nums){
        int left=0;
        int right=nums.length-1;
        while (left<right){
            //if array is already sorted
            if(nums[left]<=nums[right]){
                return  left;
            }
            int mid=left+(right-left)/2;
            if(nums[mid]>nums[right]){
                //minimum is in right half
                left=mid+1;
            }else {
                //minimum is in left half including mid
                right=mid;
            }
        }
        return left;//index of milium element
    }
    public static void main(String[] args){
        int [] nums={5,6,7,1,2,3,4};
        System.out.println(findRotationCount(nums));
    }

}
