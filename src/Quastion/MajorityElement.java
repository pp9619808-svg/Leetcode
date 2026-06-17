package Quastion;
import java.util.*;

public class MajorityElement {
    //opptimige approch  o(nlogn)
    public static int majorityelement(int[] nums) {
   int n=nums.length;
   //sort
        Arrays.sort(nums);
        //freq count
        int freq=1,ans=nums[0];
        for (int i=1;i<n;i++){
            if (nums[i]==nums[i-1]){
                freq++;
            }else {
                freq=1;

                ans=nums[i];
            }
            if (freq>n/2){
                return ans;
            }

        }
        return ans;

        }


    //bruteforce approch o(n*n)
        public static int majorityElement(int[] nums) {
            int n = nums.length;
            for (int val : nums) {
                int freq = 0;

                for (int el : nums) {
                    if (el == val) {
                        freq++;
                    }
                }
                if (freq > n / 2) {
                    return val;
                }
            }
            return -1;
        }
        /// moore's o(n)
        public static int Majoritylement(int[] nums) {
            int n=nums.length;
            int freq=0,ans=0;
            for(int i=0;i<n;i++) {
                if (freq == 0) {
                    ans = nums[i];
                }
                if (ans == nums[i]) {
                    freq++;
                } else {
                    freq--;

                }}
                return ans;

        }


        public static void main(String[] args){
            int[]nums={8,6,7,8,8};

           System.out.println("Majority Element: " + majorityElement(nums));
            System.out.println("Majority Element: " + majorityelement(nums));

            System.out.println("Majority Element: " + Majoritylement(nums));
        }
    }