package binaryQustion;

public class FindTheDuplicateNumber {
    public static int findDuplicate(int[] nums) {
        int n = nums.length;
        int st = 0;
        int end = n - 1;
        while (st < end) {
            int mid = st + (end - st) / 2;
            int cnt = 0;
            for (int i = 0; i < n; i++) {
                if (nums[i] <= mid) {
                    cnt++;
                }
            }
                if (cnt <= mid) {
                    st= mid + 1;
                } else end = mid;
            }
            return st;
        }

   public static void main(String[] args){
       int []nums={1,3,4,2,2};
       System.out.println(findDuplicate(nums));
   }


}
