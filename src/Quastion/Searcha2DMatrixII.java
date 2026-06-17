package Quastion;

public class Searcha2DMatrixII {

    public static boolean SearchMatrix(int[][] matrix, int target) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        int row = 0;
        int col = cols - 1;

        while (row < rows && col >= 0) {
            int value = matrix[row][col];

            if (value == target) {
                return true;
            }

            if (value < target) {
                row++;
            } else {
                col--;
            }
        }

        return false;
    }
 
    public static void main(String[] args) {
        int[][] mat = {
                {1,4,7,11,15},
                {2,5,8,12,19},
                {3,6,9,16,22},
                {10,13,14,17,24},
                {18,21,23,26,30}
        };

        int target = 5;

        System.out.println(SearchMatrix(mat, target));
    }
}      //ui  i ahn nho id  i have no idya in this give