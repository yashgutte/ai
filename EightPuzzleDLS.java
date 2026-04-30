/*
Problem Statement:
Implement Depth Limited Search (DLS) with depth = 3 to solve the 8-Puzzle problem.

Description:
- A 3x3 grid with tiles 1-8 and blank 0.
- Move the blank up/down/left/right.

Goal:
- Find a path from the initial configuration to the goal within the depth limit.

Explanation:
1. Use DFS recursion with a depth bound.
2. Stop exploring when maximum depth is exceeded.
3. Use visited states to avoid cycles.
*/

import java.util.*;

public class EightPuzzleDLS {
    static String goal = "123456780";
    static Set<String> visited = new HashSet<>();
    static List<String> path = new ArrayList<>();
    static int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    static int maxDepth = 3;

    static boolean isValid(int x, int y) {
        return x >= 0 && y >= 0 && x < 3 && y < 3;
    }

    static boolean dls(String state, int depth) {
        if (state.equals(goal)) {
            path.add(state);
            return true;
        }
        if (depth >= maxDepth) return false;
        if (visited.contains(state)) return false;

        visited.add(state);
        path.add(state);

        int zeroIndex = state.indexOf('0');
        int x = zeroIndex / 3;
        int y = zeroIndex % 3;

        for (int[] d : directions) {
            int nx = x + d[0];
            int ny = y + d[1];
            if (isValid(nx, ny)) {
                char[] arr = state.toCharArray();
                int newIndex = nx * 3 + ny;
                arr[zeroIndex] = arr[newIndex];
                arr[newIndex] = '0';
                String next = new String(arr);
                if (dls(next, depth + 1)) {
                    return true;
                }
            }
        }

        path.remove(path.size() - 1);
        return false;
    }

    static void printPath() {
        System.out.println("Solution Path:");
        for (String state : path) {
            for (int i = 0; i < 9; i++) {
                System.out.print(state.charAt(i) + " ");
                if (i % 3 == 2) System.out.println();
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter initial state (9 digits, 0 for blank): ");
        String start = sc.next();

        if (dls(start, 0)) {
            printPath();
        } else {
            System.out.println("No solution found within depth " + maxDepth + ".");
        }
    }
}

/*
Sample Input:
123456708

Expected Output:
Solution Path:
1 2 3
4 5 6
7 0 8

1 2 3
4 5 6
7 8 0
*/