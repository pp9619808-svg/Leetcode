import java.util.Scanner;
public class Recursion27Main {
    static void printDecreasing(int n){
        // base case
        if (n == 1) {
            System.out.println(1);
            return;
        }
        // salf work
        System.out.println(n);
        // recursive work
        printDecreasing(n-1);
    }
    static void printIncreasing(int n){
        // base case
        if(n==1){
            System.out.println(n);
            return;
        }
      //   recursive work;
       printIncreasing(n-1);
      //  self work
        System.out.println(n);
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println(" Enter n ");
        int n = sc.nextInt();
       // System.out.println(" Decreasing number ");
        //printDecreasing(n);
        System.out.println("Increasing number ");
       printIncreasing(n);
    }
}