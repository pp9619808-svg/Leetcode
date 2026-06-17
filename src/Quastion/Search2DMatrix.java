package Quastion;

public class Search2DMatrix {
    static boolean searchMatrix(int[][] mat,int target){
        int n=mat.length;
        int m= mat[0].length;
        int low=0;
        int high=n*m-1;
        while (low<=high){
            int mid = low+(high-low)/2;
            int row=mid/m;
            int col=mid%m;
            if(mat[row][col]==target){
                return true;
            }
            else if(mat[row][col]<target){
                low=mid+1;
            }else {
                high=mid-1;
            }
        }
        return false;
    }
    public static void main(String[] args){
        int[][]mat={
                {1,3,5,7},
                {10,11,16,20},
                {23,30,34,65}
        };
        int target=16;
        System.out.println(searchMatrix(mat,target));
    }
}
