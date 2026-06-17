import java. util.Scanner;
public class Array16findUniqueNumber {
    // find the nuique  number in a given Array where all the elements are
    // 9/being repeated twice with one value being unique
    static int findunique(int[]arr){
        int n = arr.length;
        for(int i =0;i<n;i++){
            for(int j = i +1;j<n;j++){
                if(arr[i]==arr[j]){
                    arr[i]=-1;
                    arr[j]=-1;

                }}}
     int ans=-1;
    for(int i=0;i<n;i++){
        if(arr[i]>0){
            ans=arr[i];
        }
    }
        return ans;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter arry size ");
        int n =sc.nextInt();
        int []arr=new int [n];
        System.out.print("enter " + n + " elements");
        for(int i = 0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("unique element : " + findunique(arr) );
    }
}
