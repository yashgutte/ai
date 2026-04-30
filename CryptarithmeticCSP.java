/*
Problem Statement:
Implement an algorithm to solve any Cryptarithmetic constraint satisfaction problem.

Example:
  SEND
+ MORE
------
 MONEY

Description:
- Each letter represents a unique digit.
- Leading letters cannot be zero.
- The arithmetic sum must hold.

Goal:
- Find a valid digit assignment for the letters.

Explanation:
1. Use backtracking over letters.
2. Enforce uniqueness and leading-digit constraints.
3. Check the full arithmetic equation when all letters are assigned.
*/

import java.util.*;

public class CryptarithmeticCSP {
    static String[] letters = {"S","E","N","D","M","O","R","Y"};
    static int[] assignment = new int[letters.length];
    static boolean[] used = new boolean[10];

    static boolean isValid() {
        int S = assignment[0];
        int E = assignment[1];
        int N = assignment[2];
        int D = assignment[3];
        int M = assignment[4];
        int O = assignment[5];
        int R = assignment[6];
        int Y = assignment[7];

        if (S == 0 || M == 0) return false;

        int send = S * 1000 + E * 100 + N * 10 + D;
        int more = M * 1000 + O * 100 + R * 10 + E;
        int money = M * 10000 + O * 1000 + N * 100 + E * 10 + Y;

        return send + more == money;
    }

    static boolean backtrack(int index) {
        if (index == letters.length) {
            return isValid();
        }

        for (int digit = 0; digit <= 9; digit++) {
            if (!used[digit]) {
                used[digit] = true;
                assignment[index] = digit;
                if (backtrack(index + 1)) {
                    return true;
                }
                used[digit] = false;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        if (backtrack(0)) {
            System.out.println("Solution for SEND + MORE = MONEY:");
            for (int i = 0; i < letters.length; i++) {
                System.out.println(letters[i] + " = " + assignment[i]);
            }
        } else {
            System.out.println("No solution found.");
        }
    }
}

/*
Expected Output:
Solution for SEND + MORE = MONEY:
S = 9
E = 5
N = 6
D = 7
M = 1
O = 0
R = 8
Y = 2
*/