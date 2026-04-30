/*
Problem Statement:
Implement Breadth First Search (BFS) to solve the Missionaries and Cannibals problem.

Problem Description:
- 3 missionaries (M) and 3 cannibals (C) are on the left bank of a river.
- A boat can carry at most 2 people.
- Goal: Move all to the right bank safely.

Constraints:
- On either side, cannibals should never outnumber missionaries
  (unless missionaries are 0 on that side).

State Representation:
(leftM, leftC, boatPosition)
boatPosition = 1 → left side
boatPosition = 0 → right side

Explanation:
1. Use BFS to explore valid states level by level
2. Generate all valid moves:
   - 1M, 2M, 1C, 2C, 1M+1C
3. Check constraints for safety
4. Use visited set to avoid loops
5. Stop when (0,0,0) is reached
*/

import java.util.*;

class MCState {
    int m, c, boat;
    MCState parent;

    MCState(int m, int c, int boat, MCState parent) {
        this.m = m;
        this.c = c;
        this.boat = boat;
        this.parent = parent;
    }

    @Override
    public String toString() {
        return "(" + m + "M, " + c + "C, Boat:" + (boat == 1 ? "Left" : "Right") + ")";
    }
}

public class MissionariesCannibalsBFS {

    static boolean isValid(int m, int c) {
        int rightM = 3 - m;
        int rightC = 3 - c;

        // Check bounds
        if (m < 0 || c < 0 || m > 3 || c > 3) return false;

        // Left side safety
        if (m > 0 && c > m) return false;

        // Right side safety
        if (rightM > 0 && rightC > rightM) return false;

        return true;
    }

    static void printPath(MCState state) {
        List<MCState> path = new ArrayList<>();

        while (state != null) {
            path.add(state);
            state = state.parent;
        }

        Collections.reverse(path);

        System.out.println("Solution Path:");
        for (MCState s : path) {
            System.out.println(s);
        }
    }

    static void bfs() {
        Queue<MCState> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        MCState start = new MCState(3, 3, 1, null);
        queue.add(start);
        visited.add("3,3,1");

        int[][] moves = {
            {1, 0}, {2, 0}, {0, 1}, {0, 2}, {1, 1}
        };

        while (!queue.isEmpty()) {
            MCState curr = queue.poll();

            // Goal
            if (curr.m == 0 && curr.c == 0 && curr.boat == 0) {
                printPath(curr);
                return;
            }

            for (int[] move : moves) {
                int newM, newC, newBoat;

                if (curr.boat == 1) { // Left → Right
                    newM = curr.m - move[0];
                    newC = curr.c - move[1];
                    newBoat = 0;
                } else { // Right → Left
                    newM = curr.m + move[0];
                    newC = curr.c + move[1];
                    newBoat = 1;
                }

                if (isValid(newM, newC)) {
                    String key = newM + "," + newC + "," + newBoat;

                    if (!visited.contains(key)) {
                        visited.add(key);
                        queue.add(new MCState(newM, newC, newBoat, curr));
                    }
                }
            }
        }

        System.out.println("No solution found.");
    }

    public static void main(String[] args) {
        bfs();
    }
}

/*
Sample Output:

Solution Path:
(3M, 3C, Boat:Left)
(3M, 1C, Boat:Right)
(3M, 2C, Boat:Left)
(3M, 0C, Boat:Right)
(3M, 1C, Boat:Left)
(1M, 1C, Boat:Right)
(2M, 2C, Boat:Left)
(0M, 2C, Boat:Right)
(0M, 3C, Boat:Left)
(0M, 1C, Boat:Right)
(1M, 1C, Boat:Left)
(0M, 0C, Boat:Right)

(One valid shortest solution)
*/