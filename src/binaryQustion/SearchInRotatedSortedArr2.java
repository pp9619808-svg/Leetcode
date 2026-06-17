package binaryQustion;

public class SearchInRotatedSortedArr2 {
    public boolean search(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return true;
            }

            // duplicates
            if (nums[left] == nums[mid] &&
                    nums[mid] == nums[right]) {

                left++;
                right--;
            }

            // left half sorted
            else if (nums[left] <= nums[mid]) {

                if (target >= nums[left] &&
                        target < nums[mid]) {

                    right = mid - 1;
                }

                else {
                    left = mid + 1;
                }
            }

            // right half sorted
            else {

                if (target > nums[mid] &&
                        target <= nums[right]) {

                    left = mid + 1;
                }

                else {
                    right = mid - 1;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        int[] nums = {2,5,6,0,0,1,2};

        int target = 0;

        SearchInRotatedSortedArr2 obj = new SearchInRotatedSortedArr2();

        System.out.println(obj.search(nums, target));
    }
}