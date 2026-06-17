import java.io.FilterOutputStream;
import java.util.Scanner;
// given an array 'a' consisting of integers. return the first value that is
// repeating in this array . if no value is being repeated , return -1.


public class Array16FirstRepeatingNumber {
    static int firstRepeatingNumber(int []arr){
        int n = arr.length;
        for(int i = 0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    return arr[i];
                }
            }
        }
        return -1;

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter arr size ");
        int n =sc.nextInt();
        int[]arr = new int [n];
        System.out.print("enter "+ n + " element");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("first repeating number : " +firstRepeatingNumber(arr));
    }
}
