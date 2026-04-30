/*
Problem Statement:
Implement an algorithm to solve the 8-Queens constraint satisfaction problem.

Description:
- Place 8 queens on an 8×8 chessboard.
- Queens cannot threaten each other.
- Treat the problem as a CSP with row variables.

Goal:
- Find one valid assignment of columns to each row.

Explanation:
1. Use backtracking with domain values 0..7 for each row.
2. Enforce binary constraints on columns and diagonals.
3. Print one valid solution.
*/

public class NQueensCSP {
    static int n = 8;
    static int[] board = new int[n];

    static boolean isConsistent(int row, int col) {
        for (int i = 0; i < row; i++) {
            if (board[i] == col) return false;
            if (Math.abs(board[i] - col) == Math.abs(i - row)) return false;
        }
        return true;
    }

    static boolean solve(int row) {
        if (row == n) return true;
        for (int col = 0; col < n; col++) {
            if (isConsistent(row, col)) {
                board[row] = col;
                if (solve(row + 1)) return true;
            }
        }
        return false;
    }

    static void printSolution() {
        System.out.println("8-Queens Solution:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(board[i] == j ? "Q " : ". ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        if (solve(0)) {
            printSolution();
        } else {
            System.out.println("No solution found.");
        }
    }
}

/*
Expected Output:
8-Queens Solution:
. Q . . . . . .
. . . . Q . . .
. . . . . . Q .
. . . . . . . Q
Q . . . . . . .
. . . Q . . . .
. . . . . Q . .
. . . Q . . . .
*/