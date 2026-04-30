/*
Problem Statement:
Implement Depth Limited Search (DLS) with depth = 3 to solve the Missionaries and Cannibals problem.

Description:
- Same problem as MissionariesCannibalsDFS.
- Limit search to depth 3.

Goal:
- Demonstrate DLS by attempting to find a solution within the depth bound.

Explanation:
1. Use DFS with a depth counter.
2. Stop exploring when depth exceeds the maximum.
3. Report if no solution is found within the bound.
*/

import java.util.*;

class MCStateDLS {
    int m, c, boat;
    MCStateDLS(int m, int c, int boat) { this.m = m; this.c = c; this.boat = boat; }

    @Override
    public String toString() {
        return "(" + m + "M, " + c + "C, Boat:" + (boat == 1 ? "Left" : "Right") + ")";
    }
}

public class MissionariesCannibalsDLS {
    static List<MCStateDLS> path = new ArrayList<>();
    static Set<String> visited = new HashSet<>();
    static int maxDepth = 3;
    static int[][] moves = {{1,0}, {2,0}, {0,1}, {0,2}, {1,1}};

    static boolean valid(int m, int c) {
        int rm = 3 - m;
        int rc = 3 - c;
        if (m < 0 || c < 0 || m > 3 || c > 3) return false;
        if (m > 0 && c > m) return false;
        if (rm > 0 && rc > rm) return false;
        return true;
    }

    static boolean dls(int m, int c, int boat, int depth) {
        if (depth > maxDepth) return false;
        String key = m + "," + c + "," + boat + "," + depth;
        if (visited.contains(key)) return false;

        visited.add(key);
        path.add(new MCStateDLS(m, c, boat));

        if (m == 0 && c == 0 && boat == 0) {
            return true;
        }

        for (int[] move : moves) {
            int nm, nc, nextBoat = (boat == 1 ? 0 : 1);
            if (boat == 1) {
                nm = m - move[0];
                nc = c - move[1];
            } else {
                nm = m + move[0];
                nc = c + move[1];
            }
            if (valid(nm, nc) && dls(nm, nc, nextBoat, depth + 1)) {
                return true;
            }
        }

        path.remove(path.size() - 1);
        return false;
    }

    public static void main(String[] args) {
        if (dls(3, 3, 1, 0)) {
            System.out.println("Solution found within depth " + maxDepth + ":");
            for (MCStateDLS state : path) {
                System.out.println(state);
            }
        } else {
            System.out.println("No solution found within depth " + maxDepth + ".");
        }
    }
}

/*
Expected Output:
No solution found within depth 3.
*/