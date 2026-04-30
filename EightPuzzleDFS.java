/*
Problem Statement:
Implement Depth First Search (DFS) to solve the 8-Puzzle problem.

8-Puzzle:
- A 3x3 grid with numbers 1–8 and one blank (0)
- Goal: Reach target configuration

Allowed Moves:
- Move blank (0) up, down, left, right

Explanation:
1. Represent state as a string (e.g., "123456780")
2. Use DFS (recursion) to explore states deeply
3. Maintain visited set to avoid cycles
4. Track parent/path using a list
5. DFS may not give shortest path (unlike BFS)
*/

import java.util.*;

public class EightPuzzleDFS {

    static String goal = "123456780";
    static Set<String> visited = new HashSet<>();
    static List<String> path = new ArrayList<>();

    static int[][] directions = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    static boolean isValid(int x, int y) {
        return x >= 0 && y >= 0 && x < 3 && y < 3;
    }

    static boolean dfs(String state) {

        if (state.equals(goal)) {
            path.add(state);
            return true;
        }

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
                int newIndex = nx * 3 + ny;

                char[] arr = state.toCharArray();

                // Swap blank
                arr[zeroIndex] = arr[newIndex];
                arr[newIndex] = '0';

                String newState = new String(arr);

                if (dfs(newState)) return true;
            }
        }

        // Backtrack
        path.remove(path.size() - 1);
        return false;
    }

    static void printPath() {
        System.out.println("Solution Path:");
        for (String s : path) {
            printBoard(s);
            System.out.println();
        }
    }

    static void printBoard(String state) {
        for (int i = 0; i < 9; i++) {
            System.out.print(state.charAt(i) + " ");
            if (i % 3 == 2) System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter initial state (use 0 for blank):");
        String start = sc.next();

        if (dfs(start)) {
            printPath();
        } else {
            System.out.println("No solution found.");
        }
    }
}

/*
Sample Input:
Enter initial state:
123456708

Expected Output:
Solution Path:

1 2 3
4 5 6
7 0 8

↓

1 2 3
4 5 6
7 8 0
*/