package Quastion;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ContainsDuplicate {
    static  boolean containDuplicate(int []nums){
        Arrays.sort(nums);
       int n=nums.length;
        for(int i=1;i<n;i++) {
            if (nums[i] == nums[i - 1]) {
                return true;
            }
        }return false;

    }
    public static void main(String[] args){
        int []nums={1,2,1,3};
        System.out.println(containDuplicate(nums));
    }
}
