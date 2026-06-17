package binaryQustion;

public class ArrangingCoins {
    public static int arrangeCoins(int n){
        long low=1,high=n;
        while (low<=high){
            long mid=low+(high-low)/2;
            long Coins=mid*(mid+1)/2;

            if (Coins==n) return (int) mid;
            else if (Coins<n)low=mid+1;
            else high=mid-1;
        }
        return (int) high;
    }
    public static void main(String[] args){
        int n=10 ;
        System.out.println(arrangeCoins(n));
    }


}
