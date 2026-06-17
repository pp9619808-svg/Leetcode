package binaryQustion;

import java.util.HashSet;

public class KthMissingPositiveNumber {
    public int findKthPositive(int[] arr, int k) {
        int left=0;
        int right=arr.length-1;
        while (left<=right){
            int mid=left+(right-left)/2;
            // Missing numbers before arr[mid]
            int missing=arr[mid]-(mid+1);
            if (missing<k){
                left=mid+1;
            }else {
                right=mid-1;
            }
        }
        return left+k;
    }

//learen search
    public int FindKthPositive(int[] arr, int k) {
int num=1;
int n=arr.length;
int i=0;
while (i<n&& k>0){
    if(arr[i]==num){
        i++;
    }else {
        k--;
    }
    num++;
}
while (k>0){
    num++;
    k--;
}

return num-1;

    }
    public static void main(String[] args){
        int[]arr={2,3,4,7,11};
        int k=5;
        KthMissingPositiveNumber obj=new KthMissingPositiveNumber();
        System.out.println(obj.FindKthPositive(arr,k));
     }
}
