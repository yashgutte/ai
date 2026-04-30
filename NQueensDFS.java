/*
Problem Statement:
Implement Depth First Search (DFS) to solve the N-Queens problem.

Description:
- Place N queens on an N×N chessboard.
- No two queens may share the same row, column, or diagonal.

Goal:
- Find one valid arrangement of N queens.

Explanation:
1. Use DFS/backtracking row by row.
2. Check safety before placing a queen.
3. Recursively place queens until all rows are filled.
*/

import java.util.*;

public class NQueensDFS {
    static boolean isSafe(int[] board, int row, int col) {
        for (int i = 0; i < row; i++) {
            if (board[i] == col) return false;
            if (Math.abs(board[i] - col) == Math.abs(i - row)) return false;
        }
        return true;
    }

    static boolean dfs(int[] board, int row, int n) {
        if (row == n) {
            return true;
        }

        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col)) {
                board[row] = col;
                if (dfs(board, row + 1, n)) {
                    return true;
                }
            }
        }
        return false;
    }

    static void printBoard(int[] board) {
        System.out.println("Solution:");
        int n = board.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(board[i] == j ? "Q " : ". ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of N: ");
        int n = sc.nextInt();
        int[] board = new int[n];

        if (dfs(board, 0, n)) {
            printBoard(board);
        } else {
            System.out.println("No solution found.");
        }
    }
}

/*
Sample Input:
4

Expected Output:
Solution:
. Q . .
. . . Q
Q . . .
. . Q .
*/