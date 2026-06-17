import java.util.Scanner;
//given a number  num and a value k . print k multiples of num .
public class Recursion30Multiples {
    static  void  printMultiples(int n , int k){
        // base case
        if( k==0){
            return;
        }
        // recursive work
        printMultiples(n,k-1);
        // self woek
    System.out.println(n*k);
    }
public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n =  sc.nextInt();
        int k = sc.nextInt();
        printMultiples(n,k);
}
}
