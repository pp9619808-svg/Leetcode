package binaryQustion;

public class search {
   static int Search(int[]nums,int target){
       int left=0;
       int right=nums.length-1;
       while(left<=right){
           int mid=left+(right-left)/2;
           if(nums[mid]==target) return mid;
           else if(nums[mid]<target)
               left=mid+1;
           else right=mid-1;
       }
       return -1;
   }
   public static void main(String[] args){
       int[]nums={3,4,5,6,2,1,7};
       int target=6;
       System.out.println(Search(nums,target));
   }
}
