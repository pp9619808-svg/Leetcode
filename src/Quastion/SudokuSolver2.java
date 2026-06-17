package Quastion;

import java.util.Arrays;

public class SudokuSolver2 {
    public char[][] solveSudoku(char[][] board) {
        solve(board);
        return board; // ✅ return input
    }

    private boolean solve(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                if (board[i][j] == '.') {

                    for (char c = '1'; c <= '9'; c++) {

                        if (isValid(board, i, j, c)) {
                            board[i][j] = c;

                            if (solve(board)) return true;

                            board[i][j] = '.'; // backtrack
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    private boolean isValid(char[][] board, int row, int col, char c) {
        for (int i = 0; i < 9; i++) {

            if (board[row][i] == c) return false;
            if (board[i][col] == c) return false;

            int r = 3 * (row / 3) + i / 3;
            int co = 3 * (col / 3) + i % 3;

            if (board[r][co] == c) return false;
        }
        return true;
    }
    public static void main(String[] args) {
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

        SudokuSolver2 obj = new SudokuSolver2();

        char[][] result = obj.solveSudoku(board);
        System.out.println(Arrays.deepToString(result));
    }
}
