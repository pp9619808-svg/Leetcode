package stringss;
//976
import java.util.Arrays;

public class LargestPerimeter {
    public static int largestperimeter(int[]nums){
        Arrays.sort(nums);
        for (int i=nums.length-1;i>=2;i--){

            int a = nums[i - 2];
            int b = nums[i - 1];
            int c = nums[i];

            // triangle condition
            if (a + b > c) {
                return a + b + c;
            }
        }
        return 0;
    }
    public static void main(String[] args){
        int []nums={2,1,2};
        LargestPerimeter obj=new LargestPerimeter();
        System.out.println(obj.largestperimeter(nums));
    }
}
