import java.util.Scanner;

public class Recursion28Fibonacci {
    static int fib(int n){
        // base case
        if(n==0||n==1){
            return n;
        }
       // return fib(n-1)+fib(n-2);
        // subproblem - recursive work
        int prev= fib(n-1);
        int prevPrev=fib(n-2);

        // self work
        return  prev+prevPrev;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter n ");
        int n= sc.nextInt();
        for(int i=0;i<=n;i++){
            System.out.println(fib(i));
        }
    }
}
