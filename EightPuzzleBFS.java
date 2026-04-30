/*
Problem Statement:
Implement Breadth First Search (BFS) to solve the 8-Puzzle problem.

8-Puzzle:
- A 3x3 grid with numbers 1–8 and one empty space (0)
- Goal: Reach a target configuration from a given initial state

Allowed Moves:
- Move blank (0) up, down, left, right

Explanation:
1. Represent each state as a string (e.g., "123456780")
2. Use BFS to explore all states level by level
3. Use a queue to store states
4. Use a visited set to avoid repeated states
5. Track parent to reconstruct the solution path
6. BFS guarantees shortest path (minimum moves)
*/

import java.util.*;

class Node {
    String state;
    Node parent;

    Node(String state, Node parent) {
        this.state = state;
        this.parent = parent;
    }
}

public class EightPuzzleBFS {

    static String goal = "123456780";

    // Possible moves: up, down, left, right
    static int[][] directions = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    static void printPath(Node node) {
        List<String> path = new ArrayList<>();

        while (node != null) {
            path.add(node.state);
            node = node.parent;
        }

        Collections.reverse(path);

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

    static boolean isValid(int x, int y) {
        return x >= 0 && y >= 0 && x < 3 && y < 3;
    }

    static void bfs(String start) {
        Queue<Node> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(new Node(start, null));
        visited.add(start);

        while (!queue.isEmpty()) {
            Node curr = queue.poll();

            if (curr.state.equals(goal)) {
                printPath(curr);
                return;
            }

            int zeroIndex = curr.state.indexOf('0');
            int x = zeroIndex / 3;
            int y = zeroIndex % 3;

            for (int[] d : directions) {
                int nx = x + d[0];
                int ny = y + d[1];

                if (isValid(nx, ny)) {
                    int newIndex = nx * 3 + ny;

                    char[] arr = curr.state.toCharArray();

                    // Swap
                    arr[zeroIndex] = arr[newIndex];
                    arr[newIndex] = '0';

                    String newState = new String(arr);

                    if (!visited.contains(newState)) {
                        visited.add(newState);
                        queue.add(new Node(newState, curr));
                    }
                }
            }
        }

        System.out.println("No solution found.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter initial state (use 0 for blank):");
        String start = sc.next();

        bfs(start);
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