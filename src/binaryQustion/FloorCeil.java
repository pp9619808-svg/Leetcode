package binaryQustion;

public class FloorCeil {
    static  int[]findFloorCeil(int[]nums,int x){
        int n=nums.length;
        int st=0;
       int  end=n-1;
       int floor=-1;
       int ceil=-1;
       while (st<=end){
           int mid = st+(end-st)/2;
           if (nums[mid]==x){
               floor=nums[mid];
               ceil=nums[mid];
               return new int []{floor,ceil};
           }
           if(nums[mid]<x){
               floor=nums[mid];
               st=mid+1;
           }else {
               ceil=nums[mid];
               end=mid-1;
           }
       }
       return new int[]{floor,ceil};
    }
    public static void main(String[] args){
        int[] nums={1,2,4,6,10};
        int x=5;
        int[]ans=findFloorCeil(nums,x);
        System.out.println("floor= "+ans[0]+ " ceil= "+ans[1]);
    }
}
