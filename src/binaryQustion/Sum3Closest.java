package binaryQustion;

import java.util.Arrays;

//16
public class Sum3Closest {
    static  int threesumClosest(int[]nums,int target){
        Arrays.sort(nums);
        int closest=nums[0]+nums[1]+nums[2];
        for(int i=0;i<nums.length-2;i++){
            int l=i+1;int r=nums.length-1;
            while (l<r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (Math.abs(target - sum) < Math.abs(target - closest)) {
                    closest = sum;
                }
                if (sum < target) l++;
                else if (sum > target) r--;
                else {
                    return sum;
                }

            }
            }
            return closest;


    }
    public static void main(String[] args){
        int []nums={-1,2,1,3};
        int target=1;
        System.out.println(threesumClosest(nums,target));
    }
}
