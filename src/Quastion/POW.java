package Quastion;

import java.util.Scanner;

public class POW {

    static double pow(double x,int n){
// Base case
        if( n==0){
            return 1.0;
        }
        // Handle negative exponent
        if(n<0) {
            return 1.0/pow(x,-n);
        }
        // Recursive step
        double smallPow =  pow(x,n/2);
        if( n%2 ==0){
            return smallPow*smallPow;
        }else {
            return x * smallPow * smallPow;
        }
    }

    public static void main(String[] args){
        System.out.println(pow(2,5));

//        Scanner sc = new Scanner(System.in);
//        double x = sc.nextInt();
//        int n = sc.nextInt();
//        double result = pow(x,n);
//        // print  result with 4 decimal places
//        System.out.printf("%.4f",result);
    }
}
