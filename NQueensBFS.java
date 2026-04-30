/*
Problem Statement:
Implement Breadth First Search (BFS) to solve the N-Queens problem.

Problem Description:
- Place N queens on an N×N chessboard
- No two queens should attack each other

Constraints:
- No same column
- No same diagonal

Explanation:
1. Represent board as an array:
   index = row, value = column
2. BFS approach:
   - Place queens row by row
   - Each state stores partial placement
3. Generate next states by placing queen in next row
4. Check validity before adding to queue
5. When N queens are placed → solution found
*/

import java.util.*;

class QueenState {
    int[] board;
    int row;

    QueenState(int[] board, int row) {
        this.board = board.clone();
        this.row = row;
    }
}

public class NQueensBFS {

    static boolean isSafe(int[] board, int row, int col) {
        for (int i = 0; i < row; i++) {
            // Same column
            if (board[i] == col) return false;

            // Diagonal check
            if (Math.abs(board[i] - col) == Math.abs(i - row)) return false;
        }
        return true;
    }

    static void printBoard(int[] board, int n) {
        System.out.println("Solution:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i] == j) System.out.print("Q ");
                else System.out.print(". ");
            }
            System.out.println();
        }
    }

    static void bfs(int n) {
        Queue<QueenState> queue = new LinkedList<>();

        queue.add(new QueenState(new int[n], 0));

        while (!queue.isEmpty()) {
            QueenState curr = queue.poll();

            if (curr.row == n) {
                printBoard(curr.board, n);
                return;
            }

            for (int col = 0; col < n; col++) {
                if (isSafe(curr.board, curr.row, col)) {
                    curr.board[curr.row] = col;
                    queue.add(new QueenState(curr.board, curr.row + 1));
                }
            }
        }

        System.out.println("No solution found.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of N: ");
        int n = sc.nextInt();

        bfs(n);
    }
}

/*
Sample Input:
Enter value of N:
4

Expected Output:
Solution:
. Q . .
. . . Q
Q . . .
. . Q .

(One valid solution for N=4)
*/