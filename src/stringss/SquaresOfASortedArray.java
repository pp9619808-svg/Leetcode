package stringss;

import java.util.Arrays;
//977
public class SquaresOfASortedArray {
public static int[]sort(int[]nums){
    for(int i=0;i<nums.length;i++){
        nums[i]=nums[i]*nums[i];
    }
    Arrays.sort(nums);
    return nums;
}
public static int[]sortSquares(int[]nums){
    int n=nums.length;
    int[]ans=new int[n];
    int start=0,end=n-1;
    for(int i=n-1;i>=0;i--){
        if(Math.abs(nums[start])>=Math.abs(nums[end])){
            ans[i]=nums[start]*nums[start];
            start++;
        }else {
            ans[i]=nums[end]*nums[end];
            end--;
        }
    }
    return ans;
}

    public static int[] sortsquares(int[] nums) {

        int n = nums.length;

        int[] result = new int[n];

        int left = 0;
        int right = n - 1;

        int index = n - 1;

        while (left <= right) {

            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            if (leftSquare > rightSquare) {
                result[index] = leftSquare;
                left++;
            } else {
                result[index] = rightSquare;
                right--;
            }

            index--;
        }

        return result;
    }
    public static void main(String[] args){
        int []nums={-4,-1,0,3,10};
        SquaresOfASortedArray obj= new SquaresOfASortedArray();
      //  int []ans=obj.sort(nums);
      //  int []ans=obj.sortSquares(nums);
        int []ans=obj.sortsquares(nums);
        for (int x:ans){
            System.out.print(x + " ");

        }


    }



}
