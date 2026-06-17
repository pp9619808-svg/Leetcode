package Quastion;

public class RotateMatrix {
    static void  rotate(int[][]matrix){
        int n=matrix.length;
        //step1 transpose
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }//step2 reverse each roe

        for(int i=0;i<n;i++){
            int st=0,end=n-1;
        while (st<end){
            int temp=matrix[i][st];
            matrix[i][st]=matrix[i][end];
            matrix[i][end]=temp;
            st++;
            end--;
        }
        }
    }
    static void print(int[][]matrix){
        for (int[]row:matrix){
            for (int val:row){
                System.out.print(val+"");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        int[][]matrix={
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        rotate(matrix);
        print(matrix);
    }
}
