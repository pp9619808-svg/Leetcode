package Quastion;

import java.util.ArrayList;
import java.util.List;

public class SummaryRanges {
    public static List<String> summaryRanges(int[] nums) {
        List<String> result=new ArrayList<>();
        int i=0;
        while (i<nums.length){
            int start=nums[i];
            //move while consecutve
            while (i+1<nums.length&& nums[i]+1==nums[i+1]){
                i++;
            }
            int end=nums[i];
            //build result
            if(start==end){
                result.add(String.valueOf(start));
            }else {
                result.add(start +"->" + end);
            }
            i++;
        }
        return result;

    }
    public static void main(String[] args){
        int []nums={0,1,2,4,6,7,9};
        System.out.println(summaryRanges(nums));
    }

}
