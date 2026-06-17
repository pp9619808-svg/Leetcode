package binaryQustion;
//Given a sorted array of nums and an integer x, write a program to find the lower bound of x.
//The lower bound algorithm finds the first and smallest index in a sorted array where the value at that index is greater than or equal to a given key i.e. x.
//If no such index is found, return the size of the array.
public class LowerBound {
    static int lowerBound(int[]arr,int x) {
        int left = 0;
        int right = arr.length - 1;
        int ans = arr.length; //default if not found
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] >= x) {
                ans = mid;  // store possible answer
                right = mid -1; //search left sid
            } else {
                left = mid + 1;
            }
        }
        return  ans;
    }
    public static void main(String[] args){
        int[] arr={1,2,4,4,5,7};
        System.out.println(lowerBound(arr,3));
    }
}
