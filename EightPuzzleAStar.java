/*
Problem Statement:
Implement A* Search to solve the 8-Puzzle problem.

Description:
- Use both path cost and heuristic.
- The heuristic is Manhattan distance.

Goal:
- Find a solution path from the initial state to the goal state.

Explanation:
1. Use a priority queue ordered by f = g + h.
2. g = cost so far, h = estimated remaining cost.
3. Track parent nodes for path reconstruction.
*/

import java.util.*;

class AStarNode implements Comparable<AStarNode> {
    String state;
    int g;
    int f;
    AStarNode parent;

    AStarNode(String state, int g, int f, AStarNode parent) {
        this.state = state;
        this.g = g;
        this.f = f;
        this.parent = parent;
    }

    @Override
    public int compareTo(AStarNode other) {
        return Integer.compare(this.f, other.f);
    }
}

public class EightPuzzleAStar {
    static String goal = "123456780";
    static int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};

    static int manhattan(String state) {
        int sum = 0;
        for (int i = 0; i < 9; i++) {
            char c = state.charAt(i);
            if (c == '0') continue;
            int val = c - '1';
            int gx = val / 3;
            int gy = val % 3;
            int x = i / 3;
            int y = i % 3;
            sum += Math.abs(x - gx) + Math.abs(y - gy);
        }
        return sum;
    }

    static void printPath(AStarNode node) {
        List<String> moves = new ArrayList<>();
        while (node != null) {
            moves.add(node.state);
            node = node.parent;
        }
        Collections.reverse(moves);
        System.out.println("Solution Path:");
        for (String state : moves) {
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

        PriorityQueue<AStarNode> open = new PriorityQueue<>();
        Map<String, Integer> gScore = new HashMap<>();
        Set<String> closed = new HashSet<>();

        open.add(new AStarNode(start, 0, manhattan(start), null));
        gScore.put(start, 0);

        while (!open.isEmpty()) {
            AStarNode node = open.poll();
            if (node.state.equals(goal)) {
                printPath(node);
                return;
            }
            if (closed.contains(node.state)) continue;
            closed.add(node.state);

            int zero = node.state.indexOf('0');
            int x = zero / 3;
            int y = zero % 3;

            for (int[] d : directions) {
                int nx = x + d[0];
                int ny = y + d[1];
                if (nx < 0 || ny < 0 || nx >= 3 || ny >= 3) continue;
                int newIndex = nx * 3 + ny;
                char[] chars = node.state.toCharArray();
                chars[zero] = chars[newIndex];
                chars[newIndex] = '0';
                String child = new String(chars);
                int tentativeG = node.g + 1;

                if (tentativeG < gScore.getOrDefault(child, Integer.MAX_VALUE)) {
                    gScore.put(child, tentativeG);
                    open.add(new AStarNode(child, tentativeG, tentativeG + manhattan(child), node));
                }
            }
        }

        System.out.println("No solution found.");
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