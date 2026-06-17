package Quastion;

public class SearchInsert {
    public static int SearchInsertPosiyion(int[]nums,int target) {
        int n=nums.length;
        int left = 0, rihjt = n - 1;
        while (left <= rihjt) {
            int mid = left + (rihjt - left) / 2;
                if (nums[mid] == target) {
                    return mid;
                } else if (nums[mid] < target) {
                    left = mid + 1;
                } else {
                   rihjt = mid - 1;
                }
            }

        return left;
    }
    public static void main(String[] args){
        int[]num={1,3,4,5,6};

        System.out.println(SearchInsertPosiyion(num,2));

    }
}
