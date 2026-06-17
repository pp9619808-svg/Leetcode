package stringss;
//105
public class SortArrayByParityI {
    public static int[] sortArrayByParity(int[]nums){
        int left=0;
        int right=nums.length-1;
        while (left<right){
            if (nums[left]%2==0){
                left++;
            }else if (nums[right]%2==1){
                    right--;
                }
            else {
                int temp=nums[left];
                nums[left]=nums[right];
                nums[right]=temp;
                left++;
                right--;
            }
        }
        return nums;
    }
    public static void main(String[] args){
        int[]nums={3,1,2,4};
        SortArrayByParityI obj=new SortArrayByParityI();
        int[]ans=obj.sortArrayByParity(nums);
        for (int x:ans){
            System.out.print( x + " ");
        }
    }
}
