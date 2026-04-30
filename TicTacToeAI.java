/*
Problem Statement:
Implement non-AI and AI technique to design any two-player game.

We implement Tic-Tac-Toe:
- Non-AI: Human vs Human
- AI: Human vs Computer (Minimax Algorithm)

Explanation:
1. The board is a 3x3 grid.
2. Players take turns marking X or O.
3. AI uses Minimax algorithm:
   - Maximizes its score
   - Minimizes opponent's score
4. Game ends when:
   - A player wins OR
   - Board is full (Draw)
*/

import java.util.*;

public class TicTacToeAI {
    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        initializeBoard();

        System.out.println("Choose Mode:");
        System.out.println("1. Human vs Human");
        System.out.println("2. Human vs AI");

        int choice = sc.nextInt();

        if (choice == 1) {
            playHumanVsHuman(sc);
        } else {
            playHumanVsAI(sc);
        }
    }

    static void initializeBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = '-';
    }

    static void printBoard() {
        for (char[] row : board) {
            for (char c : row) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }

    static boolean isMovesLeft() {
        for (char[] row : board)
            for (char c : row)
                if (c == '-') return true;
        return false;
    }

    static int evaluate() {
        // Rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                if (board[i][0] == 'X') return +10;
                if (board[i][0] == 'O') return -10;
            }
        }

        // Columns
        for (int i = 0; i < 3; i++) {
            if (board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                if (board[0][i] == 'X') return +10;
                if (board[0][i] == 'O') return -10;
            }
        }

        // Diagonals
        if (board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            if (board[0][0] == 'X') return +10;
            if (board[0][0] == 'O') return -10;
        }

        if (board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            if (board[0][2] == 'X') return +10;
            if (board[0][2] == 'O') return -10;
        }

        return 0;
    }

    static int minimax(int depth, boolean isMax) {
        int score = evaluate();

        if (score == 10 || score == -10) return score;
        if (!isMovesLeft()) return 0;

        if (isMax) {
            int best = -1000;

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == '-') {
                        board[i][j] = 'X';
                        best = Math.max(best, minimax(depth + 1, false));
                        board[i][j] = '-';
                    }
                }
            }
            return best;
        } else {
            int best = 1000;

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == '-') {
                        board[i][j] = 'O';
                        best = Math.min(best, minimax(depth + 1, true));
                        board[i][j] = '-';
                    }
                }
            }
            return best;
        }
    }

    static int[] findBestMove() {
        int bestVal = -1000;
        int[] bestMove = {-1, -1};

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    board[i][j] = 'X';
                    int moveVal = minimax(0, false);
                    board[i][j] = '-';

                    if (moveVal > bestVal) {
                        bestMove[0] = i;
                        bestMove[1] = j;
                        bestVal = moveVal;
                    }
                }
            }
        }
        return bestMove;
    }

    static void playHumanVsAI(Scanner sc) {
        while (true) {
            printBoard();

            System.out.println("Enter row and column (0-2) for O:");
            int r = sc.nextInt();
            int c = sc.nextInt();

            board[r][c] = 'O';

            if (evaluate() == -10) {
                printBoard();
                System.out.println("Human Wins!");
                return;
            }

            if (!isMovesLeft()) break;

            int[] move = findBestMove();
            board[move[0]][move[1]] = 'X';

            if (evaluate() == 10) {
                printBoard();
                System.out.println("AI Wins!");
                return;
            }
        }

        printBoard();
        System.out.println("Draw!");
    }

    static void playHumanVsHuman(Scanner sc) {
        char player = 'X';

        while (true) {
            printBoard();

            System.out.println("Player " + player + " move:");
            int r = sc.nextInt();
            int c = sc.nextInt();

            board[r][c] = player;

            int score = evaluate();
            if (score == 10 || score == -10) {
                printBoard();
                System.out.println("Player " + player + " Wins!");
                return;
            }

            if (!isMovesLeft()) break;

            player = (player == 'X') ? 'O' : 'X';
        }

        printBoard();
        System.out.println("Draw!");
    }
}

/*
Sample Input:
2
0 0
1 1
0 1
2 2
...

Expected Output:
(Board updates each move)
AI Wins OR Human Wins OR Draw
*/