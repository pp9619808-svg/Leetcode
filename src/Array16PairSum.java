import java.util.Scanner;
/// find the total number of pairs in the array whose sum is equal to the given value x
public class Array16PairSum {
    static int pairSum(int []arr, int target){
        int n = arr.length;
        int ans=0;
        for(int i =0;i<n;i++){
            for(int j = i+1;j<n;j++){
                if(arr[i]+arr[j]==target){
                    ans++;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter arry size ");
        int n = sc.nextInt();
        int[]arr=new int[n];
        System.out.print("enter " + n + "  element ");
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("enter target sum  ");
        int targat = sc.nextInt();
        System.out.print("pair number  : ");
            System.out.println(pairSum(arr,targat));
    }
}
