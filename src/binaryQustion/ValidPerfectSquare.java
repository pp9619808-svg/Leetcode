package binaryQustion;

public class ValidPerfectSquare {
    public static boolean isPerfectSquare(int num) {
        int low = 1, high = num;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (mid == num / mid && num % mid == 0)
                return true;

            if (mid < num / mid) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int num = 16;
        System.out.println(isPerfectSquare(num));
    }
}
