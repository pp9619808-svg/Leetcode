package Backtracking;

import java.util.Arrays;

public class Leetcode {
    public static int minDays(int[] bloomDay, int m, int k) {

        int l=1;
        int r= Arrays.stream(bloomDay).max().getAsInt();
        int day=Integer.MAX_VALUE;
        while(l<r){

            int mid=l+(r-l)/2;
            int bouquets=possible(bloomDay,mid,k);
            if(bouquets>=m){
                r=mid-1;
                day=Math.min(day,mid);
            }
            else {
                l=mid+1;
            }

        }
        return day;
    }
    public static int possible(int[]bloomDay,int day,int k){

        int bouquets=0;
        int adj=0;
        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i]<=day){
                adj++;

            }else{
                bouquets+=adj/k;
                adj=0;
            }
        }
        return bouquets+adj/k;
    }
    public static void main(String[] args){
        int []bloomDay = {1,10,3,10,2};
        int m = 3, k = 1;
        float i = 1;
        System.out.println((int)Math.ceil(i/5));

    }
}
