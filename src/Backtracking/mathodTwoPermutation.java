package Backtracking;
import java.util.*;
public class mathodTwoPermutation {
    public void helper(int[]nums,int idx,List<List<Integer>>ans){
        int n= nums.length;
        if(idx==n-1){
            List<Integer>l =new ArrayList<>();
            for(int i =0 ;i<n;i++){
                l.add(nums[i]);
            }
            ans.add(l);
            return;
        }
        for(int i =idx;i<n;i++){
       swap(i,idx,nums);
       helper(nums,idx+1,ans);
            swap(i,idx,nums);
        }
    }
    public void  swap(int i ,int j, int[]nums){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
       // List<Integer>ds = new ArrayList<>();
       // boolean[] isValid = new boolean[nums.length];
        helper(nums,0,ans);
        return ans;
    }
    public static void main(String[] args) {
        mathodTwoPermutation obj = new mathodTwoPermutation();
        int[] nums = {1, 2, 3};
        System.out.println(obj.permute(nums));
    }
}
// i hev no idya   of class in of  classs


