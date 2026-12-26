package step_8_recursion.hard;

import java.util.ArrayList;
import java.util.List;

public class n_queen {
    List<List<String>> ans = new ArrayList<>();

    public List<List<String>> solveNQueens(int n) {
        boolean[][] board = new boolean[n][n];
        queens(board, 0);
        return ans;
    }

    int queens(boolean[][] board, int row) {

        if(row == board.length) {
            ans.add(display(board));
            return 1;
        }

        int count = 0;

        for(int col = 0; col < board.length; col++) {

            if(isSafe(board, row, col)) {

                board[row][col] = true;

                count += queens(board, row + 1);

                board[row][col] = false;
            }
        }

        return count;
    }

    private boolean isSafe(boolean[][] board, int row, int col) {

        // Check column
        for(int i = 0; i < row; i++) {
            if(board[i][col]) {
                return false;
            }
        }

        // Left diagonal
        int maxLeft = Math.min(row, col);

        for(int i = 1; i <= maxLeft; i++) {
            if(board[row-i][col-i]) {
                return false;
            }
        }

        // Right diagonal
        int maxRight = Math.min(row, board.length - col - 1);

        for(int i = 1; i <= maxRight; i++) {
            if(board[row-i][col+i]) {
                return false;
            }
        }

        return true;
    }

    private List<String> display(boolean[][] board) {

        List<String> result = new ArrayList<>();

        for(boolean[] row : board) {

            StringBuilder s = new StringBuilder();

            for(boolean element : row) {

                if(element) {
                    s.append("Q");
                } else {
                    s.append(".");
                }
            }

            result.add(s.toString());
        }

        return result;
    }

    public static void main(String[] args) {
        n_queen obj = new n_queen();
        int n = 4;
        List<List<String>> solutions = obj.solveNQueens(n);
        for (List<String> solution : solutions) {
            for (String row : solution) {
                System.out.println(row);
            }
            System.out.println();
        }
    }
}
