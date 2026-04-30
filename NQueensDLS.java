/*
Problem Statement:
Implement Depth Limited Search (DLS) with depth = 3 to solve the N-Queens problem.

Description:
- Place N queens on an N×N board with no conflicts.
- Use a depth-limited backtracking search.

Goal:
- Attempt to find a valid placement within depth 3.

Explanation:
1. Each depth corresponds to a row placement.
2. Depth limit truncates search before a complete N-queen solution for N > 3.
3. Use safety checks for columns and diagonals.
*/

import java.util.*;

public class NQueensDLS {
    static int maxDepth = 3;
    static int[] board;

    static boolean isSafe(int row, int col) {
        for (int i = 0; i < row; i++) {
            if (board[i] == col) return false;
            if (Math.abs(board[i] - col) == Math.abs(i - row)) return false;
        }
        return true;
    }

    static boolean dls(int row, int n) {
        if (row == n) return true;
        if (row > maxDepth) return false;

        for (int col = 0; col < n; col++) {
            if (isSafe(row, col)) {
                board[row] = col;
                if (dls(row + 1, n)) return true;
            }
        }
        return false;
    }

    static void printBoard(int n) {
        System.out.println("Partial solution within depth " + maxDepth + ":");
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
        board = new int[n];

        if (dls(0, n)) {
            printBoard(n);
        } else {
            System.out.println("No solution found within depth " + maxDepth + ".");
        }
    }
}

/*
Sample Input:
8

Expected Output:
No solution found within depth 3.
*/