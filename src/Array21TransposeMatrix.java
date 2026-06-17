import java.util.Scanner;
public class Array21TransposeMatrix {
    static void printMatrix(int[][]matrix){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    static int[][] findTranspose(int[][]matrix,int r,int c){
        int [][]ans = new int[c][r];
        for(int i=0;i<c;i++){
            for(int j=0;j<r;j++){
                ans [i][j]= matrix[j][i];

            }
        }
        return ans;
    }
    static void transposeInplace(int[][]matrix,int r,int c) {
        for (int i = 0; i < c; i++) {//  only squear matrix
            for (int j = i; j < r; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

    }
    static void reverseArray(int[]arr){
        int i =0,j=arr.length-1;
        while (i<j){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
    static void rotate(int[][]matrix , int  n){
        //transpose
transposeInplace(matrix,n,n);
//revers each row of transpose matrix
for(int i=0;i<n;i++){
    reverseArray(matrix[i]);
}
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of rows and columns of matrix");
   int r=sc.nextInt();
   int c=sc.nextInt();
   int [][]matrix = new int[r][c];
   int totalElements = r*c;
   System.out.println("enter " + totalElements + "elements ");
   for(int i=0;i<r;i++){
       for(int j=0;j<c;j++){
           matrix[i][j]=sc.nextInt();

       }
   }
   System.out.println("inter matrix ");
   printMatrix(matrix);
   rotate(matrix,r);

       System.out.println("rotation of matrix ");
        printMatrix(matrix);
   // System.out.println("transpose of matrix");
    transposeInplace(matrix,r,c);
    //printMatrix(matrix);


}}
