package binaryQustion;

public class TwoSumIINputArrayIsSorted {

        public int[] twoSum(int[] numbers, int target) {
            int left = 0;
            int right = numbers.length - 1;

            while (left < right) {

                int sum = numbers[left] + numbers[right];

                if (sum == target) {

                    return new int[]{left + 1, right + 1};
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }

            return new int[]{};
        }

        public static void main(String[] args) {

            int[] numbers = {2, 7, 11, 15};

            int target = 9;

            TwoSumIINputArrayIsSorted obj = new TwoSumIINputArrayIsSorted();

            int[] ans = obj.twoSum(numbers, target);

            System.out.println(ans[0] + " " + ans[1]);
        }
    }