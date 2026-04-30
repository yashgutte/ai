/*
Problem Statement:
Implement Depth Limited Search (DLS) with depth = 3 to solve the Water-Jug problem.

Description:
- Two jugs with capacities cap1 and cap2.
- Target amount in either jug.
- Allowed actions: fill, empty, transfer.

Goal:
- Search depth-limited to depth 3 and report if a solution is found.

Explanation:
1. Use DFS recursion with a depth bound.
2. Stop exploring a branch when depth exceeds the limit.
3. Maintain visited states per path to avoid loops.
*/

import java.util.*;

public class WaterJugDLS {
    static class State {
        int x, y;
        State(int x, int y) { this.x = x; this.y = y; }
    }

    static List<State> path = new ArrayList<>();
    static Set<String> visited = new HashSet<>();
    static int maxDepth = 3;

    static boolean dls(int x, int y, int cap1, int cap2, int target, int depth) {
        if (depth > maxDepth) return false;
        if (x == target || y == target) {
            path.add(new State(x, y));
            return true;
        }

        String key = x + "," + y + "," + depth;
        if (visited.contains(key)) return false;

        visited.add(key);
        path.add(new State(x, y));

        if (dls(cap1, y, cap1, cap2, target, depth + 1)) return true;
        if (dls(x, cap2, cap1, cap2, target, depth + 1)) return true;
        if (dls(0, y, cap1, cap2, target, depth + 1)) return true;
        if (dls(x, 0, cap1, cap2, target, depth + 1)) return true;

        int pour1 = Math.min(x, cap2 - y);
        if (dls(x - pour1, y + pour1, cap1, cap2, target, depth + 1)) return true;

        int pour2 = Math.min(y, cap1 - x);
        if (dls(x + pour2, y - pour2, cap1, cap2, target, depth + 1)) return true;

        path.remove(path.size() - 1);
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter capacity of Jug1: ");
        int cap1 = sc.nextInt();
        System.out.print("Enter capacity of Jug2: ");
        int cap2 = sc.nextInt();
        System.out.print("Enter target amount: ");
        int target = sc.nextInt();

        if (dls(0, 0, cap1, cap2, target, 0)) {
            System.out.println("Solution found within depth " + maxDepth + ":");
            for (State state : path) {
                System.out.println("(" + state.x + ", " + state.y + ")");
            }
        } else {
            System.out.println("No solution found within depth " + maxDepth + ".");
        }
    }
}

/*
Sample Input:
4
3
2

Expected Output:
No solution found within depth 3.
*/