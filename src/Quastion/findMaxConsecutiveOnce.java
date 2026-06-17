package Quastion;

public class findMaxConsecutiveOnce {
      static int Solution(int []nums){
        int max = 0;
        int current = 0;

        for (int num : nums) {
            if (num == 1) {
                current++;
                max = Math.max(max, current);
            } else {
                current = 0;
            }
        }
        return max;
    }
    public static void main(String[] args){
        int[] nums ={1,0,0,1,1,0,1,1,1};
       System.out.println(Solution(nums));
    }
}
