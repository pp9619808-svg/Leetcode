package Quastion;

public class SingleNumberII {
            public static int singleNumber(int[] nums) {
            int ones = 0, twos = 0;

            for (int num : nums) {
                ones = (ones ^ num) & ~twos;
                twos = (twos ^ num) & ~ones;
            }

            return ones;
        }
    public static void main(String[] args){
        int[]arr={5,5,5,3};
        SingleNumberII obj = new SingleNumberII();
        System.out.println(obj.singleNumber(arr));}


    }

