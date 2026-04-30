/*
Problem Statement:
Implement Depth First Search (DFS) to solve the Water-Jug problem.

We are given:
- Two jugs with capacities X and Y
- Target amount Z

Allowed Operations:
1. Fill a jug completely
2. Empty a jug
3. Pour water from one jug to another

Goal:
Find a sequence of steps to reach exactly Z liters using DFS.

Explanation:
1. Each state is represented as (x, y)
2. DFS explores one path completely before backtracking
3. Use recursion for DFS
4. Maintain visited set to avoid infinite loops
5. Stop when either jug has Z liters
*/

import java.util.*;

public class WaterJugDFS {

    static class State {
        int x, y;

        State(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static Set<String> visited = new HashSet<>();
    static List<State> path = new ArrayList<>();

    static boolean dfs(int x, int y, int cap1, int cap2, int target) {

        // Goal check
        if (x == target || y == target) {
            path.add(new State(x, y));
            return true;
        }

        String key = x + "," + y;

        if (visited.contains(key)) return false;

        visited.add(key);
        path.add(new State(x, y));

        // Generate all possible moves

        // Fill Jug1
        if (dfs(cap1, y, cap1, cap2, target)) return true;

        // Fill Jug2
        if (dfs(x, cap2, cap1, cap2, target)) return true;

        // Empty Jug1
        if (dfs(0, y, cap1, cap2, target)) return true;

        // Empty Jug2
        if (dfs(x, 0, cap1, cap2, target)) return true;

        // Pour Jug1 → Jug2
        int pour1 = Math.min(x, cap2 - y);
        if (dfs(x - pour1, y + pour1, cap1, cap2, target)) return true;

        // Pour Jug2 → Jug1
        int pour2 = Math.min(y, cap1 - x);
        if (dfs(x + pour2, y - pour2, cap1, cap2, target)) return true;

        // Backtrack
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

        if (dfs(0, 0, cap1, cap2, target)) {
            System.out.println("Solution Path:");
            for (State s : path) {
                System.out.println("(" + s.x + ", " + s.y + ")");
            }
        } else {
            System.out.println("No solution found.");
        }
    }
}

/*
Sample Input:
Enter capacity of Jug1: 4
Enter capacity of Jug2: 3
Enter target amount: 2

Expected Output:
Solution Path:
(0, 0)
(4, 0)
(4, 3)
(0, 3)
(3, 0)
(3, 3)
(4, 2)

(Note: DFS may give a different valid path than BFS)
*/