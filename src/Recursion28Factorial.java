import java.util.Scanner;
public class Recursion28Factorial {
    static int factorial(int n) { // n = 5
        //base case
        if (n == 1) return 1;
        //smaller problem - recursive work
        int smallAns = factorial(n - 1);
        // big problem - self work
        int ans = n * smallAns;
        //   return  n  * factorial(n-1);

return ans ;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            System.out.println("Enter n ");
        int n = sc.nextInt();
        System.out.println(factorial(n));
    }
}



