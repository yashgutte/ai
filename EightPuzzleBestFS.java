/*
Problem Statement:
Implement Best First Search to solve the 8-Puzzle problem.

Description:
- Use a heuristic to guide the search.
- Explore states with the lowest heuristic value first.

Goal:
- Reach the goal configuration using a best-first strategy.

Explanation:
1. Use a priority queue ordered by heuristic.
2. Heuristic: Manhattan distance of tiles to their goal positions.
3. Track visited states to avoid revisiting.
4. Best-first is greedy and may not always find the shortest path.
*/

import java.util.*;

class PuzzleNode implements Comparable<PuzzleNode> {
    String state;
    int heuristic;
    PuzzleNode parent;

    PuzzleNode(String state, int heuristic, PuzzleNode parent) {
        this.state = state;
        this.heuristic = heuristic;
        this.parent = parent;
    }

    @Override
    public int compareTo(PuzzleNode other) {
        return Integer.compare(this.heuristic, other.heuristic);
    }
}

public class EightPuzzleBestFS {
    static String goal = "123456780";
    static int[][] pos = {{0,0},{0,1},{0,2},{1,0},{1,1},{1,2},{2,0},{2,1},{2,2}};
    static int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};

    static int heuristic(String state) {
        int h = 0;
        for (int i = 0; i < 9; i++) {
            char c = state.charAt(i);
            if (c == '0') continue;
            int val = c - '1';
            int targetX = val / 3;
            int targetY = val % 3;
            int x = i / 3;
            int y = i % 3;
            h += Math.abs(x - targetX) + Math.abs(y - targetY);
        }
        return h;
    }

    static void printPath(PuzzleNode node) {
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

        PriorityQueue<PuzzleNode> open = new PriorityQueue<>();
        Set<String> closed = new HashSet<>();

        open.add(new PuzzleNode(start, heuristic(start), null));

        while (!open.isEmpty()) {
            PuzzleNode node = open.poll();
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
                if (!closed.contains(child)) {
                    open.add(new PuzzleNode(child, heuristic(child), node));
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