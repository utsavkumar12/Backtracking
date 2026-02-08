class Backtracking {
    // public static void PrintPermutations(String str, String perm, int index) {
    //     if (str.length() == 0) {
    //         System.out.println(perm);
    //         return;
    //     }
        
    //     for (int i = 0; i < str.length(); i++) {
    //         char ch = str.charAt(i);
    //         String newStr = str.substring(0, i) + str.substring(i + 1);
    //         PrintPermutations(newStr, perm + ch, index + 1);
    //     }
    // }
    // public static void main(String[] args) {
    //     String str = "abc";
    //     PrintPermutations(str, "", 0);
    // }


    //  N_Queens Problem
    // This code solves the N-Queens problem using backtracking.
    // It places N queens on an N x N chessboard such that no two queens threaten each other.
    // The board is represented as a 2D array where 1 indicates a queen's
    // position and 0 indicates an empty cell.

    // public static boolean isSafe(int[][] board, int row, int col) {
    //     int n = board.length;

    //     // Check column
    //     for (int i = 0; i < row; i++) {
    //         if (board[i][col] == 1) {
    //             return false;
    //         }
    //     }

    //     // Check upper left diagonal
    //     for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
    //         if (board[i][j] == 1) {
    //             return false;
    //         }
    //     }

    //     // Check upper right diagonal
    //     for (int i = row, j = col; i >= 0 && j < n; i--, j++) {
    //         if (board[i][j] == 1) {
    //             return false;
    //         }
    //     }

    //     return true;
    // }
    // public static boolean solveNQueens(int[][] board, int row) {
    //     int n = board.length;
    //     if (row >= n) {
    //         return true; // All queens placed successfully
    //     }

    //     for (int col = 0; col < n; col++) {
    //         if (isSafe(board, row, col)) {
    //             board[row][col] = 1; // Place queen
    //             if (solveNQueens(board, row + 1)) {
    //                 return true; // Proceed to place next queen
    //             }
    //             board[row][col] = 0; // Backtrack
    //         }
    //     }
    //     return false; // No valid position found
    // }
    // public static void main(String[] args) {
    //     int n = 4; // Size of the chessboard
    //     int[][] board = new int[n][n];

    //     if (solveNQueens(board, 0)) {
    //         for (int[] row : board) {
    //             for (int cell : row) {
    //                 System.out.print(cell + " ");
    //             }
    //             System.out.println();
    //         }
    //     } else {
    //         System.out.println("No solution exists");
    //     }
    // }

    // Sudoku Solver
    public static boolean isSafe(int[][] board, int row, int col, int num) {
        // Check if the number is not in the current row
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == num) {
                return false;
            }
        }

        // Check if the number is not in the current column
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == num) {
                return false;
            }
        }

        // Check if the number is not in the current 3x3 subgrid
        int startRow = row - row % 3;
        int startCol = col - col % 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i + startRow][j + startCol] == num) {
                    return false;
                }
            }
        }

        return true;
    }
    public static boolean solveSudoku(int[][] board) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] == 0) { // Find an empty cell
                    for (int num = 1; num <= 9; num++) { // Try numbers 1-9
                        if (isSafe(board, row, col, num)) {
                            board[row][col] = num; // Place the number
                            if (solveSudoku(board)) { // Recur to solve the rest
                                return true;
                            }
                            board[row][col] = 0; // Backtrack
                        }
                    }
                    return false; // No valid number found
                }

            }
        }
        return true; // Sudoku solved
    }
    public static void main(String[] args) {
        int[][] board = {
           

        };

        if (solveSudoku(board)) {
            for (int[] row : board) {
                for (int cell : row) {
                    System.out.print(cell + "");
                }
                System.out.println();
            }
        } else {
            System.out.println("No solution exists");
        }
    }

}