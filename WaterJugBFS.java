/*
Problem Statement:
Implement Breadth First Search (BFS) to solve the Water-Jug problem.

We are given:
- Two jugs with capacities X and Y
- Target amount Z

Allowed Operations:
1. Fill a jug completely
2. Empty a jug
3. Pour water from one jug to another

Goal:
Find the minimum steps to reach exactly Z liters using BFS.

Explanation:
1. Each state is represented as (x, y) → water in jug1 and jug2
2. Use BFS to explore all possible states level by level
3. Maintain a visited set to avoid loops
4. Stop when either jug has Z liters
5. BFS guarantees minimum number of steps
*/

import java.util.*;

class State {
    int x, y;
    State parent;

    State(int x, int y, State parent) {
        this.x = x;
        this.y = y;
        this.parent = parent;
    }
}

public class WaterJugBFS {

    static void printPath(State state) {
        List<State> path = new ArrayList<>();

        while (state != null) {
            path.add(state);
            state = state.parent;
        }

        Collections.reverse(path);

        System.out.println("Solution Path:");
        for (State s : path) {
            System.out.println("(" + s.x + ", " + s.y + ")");
        }
    }

    public static void bfs(int cap1, int cap2, int target) {
        Queue<State> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        State start = new State(0, 0, null);
        queue.add(start);
        visited.add("0,0");

        while (!queue.isEmpty()) {
            State curr = queue.poll();

            // Goal check
            if (curr.x == target || curr.y == target) {
                printPath(curr);
                return;
            }

            List<State> nextStates = new ArrayList<>();

            // Fill Jug1
            nextStates.add(new State(cap1, curr.y, curr));

            // Fill Jug2
            nextStates.add(new State(curr.x, cap2, curr));

            // Empty Jug1
            nextStates.add(new State(0, curr.y, curr));

            // Empty Jug2
            nextStates.add(new State(curr.x, 0, curr));

            // Pour Jug1 -> Jug2
            int pour1 = Math.min(curr.x, cap2 - curr.y);
            nextStates.add(new State(curr.x - pour1, curr.y + pour1, curr));

            // Pour Jug2 -> Jug1
            int pour2 = Math.min(curr.y, cap1 - curr.x);
            nextStates.add(new State(curr.x + pour2, curr.y - pour2, curr));

            for (State next : nextStates) {
                String key = next.x + "," + next.y;

                if (!visited.contains(key)) {
                    visited.add(key);
                    queue.add(next);
                }
            }
        }

        System.out.println("No solution found.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter capacity of Jug1: ");
        int cap1 = sc.nextInt();

        System.out.print("Enter capacity of Jug2: ");
        int cap2 = sc.nextInt();

        System.out.print("Enter target amount: ");
        int target = sc.nextInt();

        bfs(cap1, cap2, target);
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
(1, 3)
(1, 0)
(0, 1)
(4, 1)
(2, 3)

(One of the valid shortest paths)
*/