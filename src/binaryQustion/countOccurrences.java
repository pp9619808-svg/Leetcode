package binaryQustion;
import java.util.*;
//You are given a sorted array of integers arr and an integer target. Your task is to determine how many times target appears in arr.
//Return the count of occurrences of target in the array.
public class countOccurrences {
        static int firstOccurrence(int[] arr, int target) {
            int st = 0, end = arr.length - 1;
            int ans = -1;

            while (st <= end) {
                int mid = st + (end - st) / 2;

                if (arr[mid] == target) {
                    ans = mid;
                    end = mid - 1;   // move left
                }
                else if (arr[mid] < target) {
                    st = mid + 1;
                }
                else {
                    end = mid - 1;
                }
            }
            return ans;
        }

        static int lastOccurrence(int[] arr, int target) {
                int st = 0, end = arr.length - 1;
                int ans = -1;

                while (st <= end) {
                    int mid = st + (end - st) / 2;

                    if (arr[mid] == target) {
                        ans = mid;
                        st = mid + 1;   // move right
                    }
                    else if (arr[mid] < target) {
                        st = mid + 1;
                    }
                    else {
                        end = mid - 1;
                    }
                }
                return ans;
        }

        static int countOccurrences(int[] arr, int target) {

            int first = firstOccurrence(arr, target);

            if (first == -1) return 0;

            int last = lastOccurrence(arr, target);

            return last - first + 1;
        }

        public static void main(String[] args) {

            int[] arr = {1,2,7,2,6,3,4,5};
            int target = 2;
System.out.println(firstOccurrence(arr,target));
System.out.println(lastOccurrence(arr,target));
            System.out.println(countOccurrences(arr, target));
        }

}



