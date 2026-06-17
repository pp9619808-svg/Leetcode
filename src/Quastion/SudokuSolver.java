package Quastion;


import java.util.Arrays;

public class SudokuSolver {
    public boolean isValidSudoku(char[][] board) {
        return check(board);
    }

    private boolean check(char[][] board) {

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                if (board[i][j] == '.') {

                    for (char c = '1'; c <= '9'; c++) {

                        if (isSafe(board, i, j, c)) {
                            board[i][j] = c;

                            if (check(board)) return true;

                            // 🔙 backtrack
                            board[i][j] = '.';
                        }
                    }
                    return false; // no valid number found
                }
            }
        }
        return true; // all filled correctly
    }

    private boolean isSafe(char[][] board, int row, int col, char c) {

        for (int i = 0; i < 9; i++) {

            // row
            if (board[row][i] == c) return false;

            // column
            if (board[i][col] == c) return false;

            // 3x3 box
            int r = 3 * (row / 3) + i / 3;
            int co = 3 * (col / 3) + i % 3;

            if (board[r][co] == c) return false;
        }
        return true;
    }


public static void main(String[] args){
    char[][] board = {
            {'5','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','9','8','.','.','.','.','6','.'},
            {'8','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','3','.','.','1'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
    };
    SudokuSolver obj=new SudokuSolver();
    System.out.println(obj.isValidSudoku(board));



}
}
