/*
Problem Statement:
Implement Depth First Search (DFS) to solve the Missionaries and Cannibals problem.

Description:
- 3 missionaries and 3 cannibals start on the left bank.
- Boat carries up to 2 people.
- Never allow cannibals to outnumber missionaries on either bank.

Goal:
- Move all missionaries and cannibals safely to the right bank.

Explanation:
1. Use DFS recursion to explore valid moves.
2. Use a visited set to avoid repeated states.
3. Track the path from start to goal.
4. DFS may find one valid solution without guaranteeing minimum crossings.
*/

import java.util.*;

class MCStateDFS {
    int m, c, boat;

    MCStateDFS(int m, int c, int boat) {
        this.m = m;
        this.c = c;
        this.boat = boat;
    }

    @Override
    public String toString() {
        return "(" + m + "M, " + c + "C, Boat:" + (boat == 1 ? "Left" : "Right") + ")";
    }
}

public class MissionariesCannibalsDFS {
    static List<MCStateDFS> path = new ArrayList<>();
    static Set<String> visited = new HashSet<>();
    static int[][] moves = {{1,0}, {2,0}, {0,1}, {0,2}, {1,1}};

    static boolean valid(int m, int c) {
        int rm = 3 - m;
        int rc = 3 - c;

        if (m < 0 || c < 0 || m > 3 || c > 3) return false;
        if (m > 0 && c > m) return false;
        if (rm > 0 && rc > rm) return false;
        return true;
    }

    static boolean dfs(int m, int c, int boat) {
        String key = m + "," + c + "," + boat;
        if (visited.contains(key)) return false;

        visited.add(key);
        path.add(new MCStateDFS(m, c, boat));

        if (m == 0 && c == 0 && boat == 0) {
            return true;
        }

        for (int[] move : moves) {
            int nm = m;
            int nc = c;
            int nextBoat = (boat == 1 ? 0 : 1);

            if (boat == 1) {
                nm = m - move[0];
                nc = c - move[1];
            } else {
                nm = m + move[0];
                nc = c + move[1];
            }

            if (valid(nm, nc)) {
                if (dfs(nm, nc, nextBoat)) {
                    return true;
                }
            }
        }

        path.remove(path.size() - 1);
        return false;
    }

    public static void main(String[] args) {
        if (dfs(3, 3, 1)) {
            System.out.println("Solution Path:");
            for (MCStateDFS state : path) {
                System.out.println(state);
            }
        } else {
            System.out.println("No solution found.");
        }
    }
}

/*
Expected Output:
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
*/