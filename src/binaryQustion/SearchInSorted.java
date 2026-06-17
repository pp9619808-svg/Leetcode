package binaryQustion;

public class SearchInSorted {
    static boolean search(int[]nums,int k ){
        int left = 0;
        int right =nums.length-1;
        while (left<=right){
            int mid= left+(right-left)/2;
            //in found
            if(nums[mid]==k){
                return true ;
            }
            //in dup;icates block decision
            if(nums[left]==nums[mid]&& nums[mid]==nums[right]){
                left++;
                right--;
            }
            //left half in shorted
            else if(nums[left]<=nums[mid]){
                if(nums[mid]<=k&& k<nums[mid]){
                    right=mid-1;
                }else {
                    left=mid+1;
                }
            }
            //right haf in sorted
            else {
                if(nums[mid]<k && k<=nums[right]){
                    left=mid+1;
                }else {
                    right=mid-1;
                }
            }
        }
        return false;
    }
    public static void main(String[] args){
        int[]nums={2,5,6,0,0,1,2};
        int k =1;
        System.out.println(search(nums,k));
    }
}
