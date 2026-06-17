package Quastion;

public class SearchRotatedSorted {
    public static int search(int[]nums,int target){
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==target){
                return i;
            }
        }
        return -1;
    }

     public static int Search(int[]nums,int target) {
     int l=0;
     int r=nums.length-1;
     while (l<=r){
         int mid=(l+r)/2;
         if (nums[mid]==target)return mid;
         //left half sort
         if (nums[l]<=nums[mid]){
             if (target>=nums[l]&&target<nums[mid]){
                 r=mid-1;
             }else {
                 l=mid+1;
             }
         }
         //right half sort
         else {
             if (target>nums[mid]&& target<=nums[r]){
                 l=mid+1;
             }else {
                 r=mid-1;
             }
         }
     }
     return -1;
     }
    public static void main(String[] args){
        int[]nums={4,5,6,7,0,1,2};
        int target=0;
     //   System.out.println(search(nums,target));
        System.out.println(Search(nums,target));
    }
}
