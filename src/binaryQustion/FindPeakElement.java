package binaryQustion;
//Given an array arr of integers. A peak element is defined as an element greater than both of its neighbors.
//Formally, if arr[i] is the peak element, arr[i - 1] < arr[i] and arr[i + 1] < arr[i].
//Find the index(0-based) of a peak element in the array. If there are multiple peak numbers, return the index of any peak number.
public class  FindPeakElement {
    static int find(int[]a){
        int n=a.length;
        int st=0,end=n-1;
        while (st<=end){
            int mid = st+(end-st)/2;
            if((mid==0||a[mid]>a[mid-1])&&(mid==n-1||a[mid]>a[mid+1])){
                return  mid;
            }if(a[mid]<a[mid+1]){//unhill/ascending
                st=mid+1;
            }else {
                end=mid-1;
            }
        }
        return -1;
    }
    static int findPeak(int[]a){
      int st=0;
      int end= a.length;
      while (st<end){
          int mid=st+(end-st)/2;
          if(a[mid]<a[mid+1]){
              st=mid+1;
          }else {
              end=mid;
          }
      }
      return st;

    }
    public static void main(String[] args){
        int []a= {1,2,3,1};
        System.out.println(find(a));
        System.out.println(findPeak(a));
    }
}
