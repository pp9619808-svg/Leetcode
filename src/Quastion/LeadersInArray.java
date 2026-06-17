package Quastion;
import java.util.*;
public class  LeadersInArray {
    static List<Integer> leaders(int[]nums){
        List<Integer>ans=new  ArrayList<>();
        int n=nums.length;
        int maxRight=nums[n-1];
        ans.add(maxRight);
        for(int i=n-1;i>=0;i--){
            if(nums[i]>maxRight){
                ans.add(nums[i]);
                maxRight=nums[i];
            }
        }
        Collections.reverse(ans);
        return ans;
    }
    public static void main(String[] args){
        int[]nums={16,17,4,3,5,2};
        System.out.println(leaders(nums));
    }



}
