package binaryQustion;

public class SearchA2DMatrixII {
    public boolean searchMatrix(int[][] matrix, int target) {
    int rows=matrix.length;
    int cols=matrix[0].length;
        int row=0;
int col=cols-1;
while (row<rows&& col>=0){
    int value=matrix[row][col];
    if (value==target){
        return true;
    }
    if (value<target){
        row++;
    }else {
        col--;
    }
}
  return false;

    }
    public static void main(String[] args){
        int[][]matrix={
                {1,4,7,11,15},
                {2,5,8,12,19},
                {3,6,9,16,22},
                {10,13,14,17,24},
                {18,21,23,26,30}
        };
        int trget=5;
        SearchA2DMatrixII obj=new SearchA2DMatrixII();
        System.out.println(obj.searchMatrix(matrix,trget));
        }

}
