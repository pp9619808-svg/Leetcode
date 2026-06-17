package binaryQustion;

public class UpperBound {
    static int upperBounnd(int[]nums,int x) {
        int n = nums.length;
        int st = 0, end = n - 1;
        int ans = n;
        while (st <= end) {
            int mid = st + (end - st) / 2;
            if (nums[mid] > x) {
                ans = mid;
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }
        return ans;
    }
    public static void main(String[] args){
        int[]nums={3,5,8,15,19};
        int x=9;
        System.out.println(upperBounnd(nums,x));
    }
}
