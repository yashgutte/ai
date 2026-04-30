/*
Problem Statement:
Implement Depth Limited Search (DLS) with depth = 3 to solve a Maze problem.

Description:
- Maze represented by a 2D grid.
- 0 = path, 1 = wall.
- Start and destination cells are given.

Goal:
- Find a path from start to destination within the depth limit.

Explanation:
1. Use DFS recursion with a depth limit.
2. Backtrack when depth exceeds the limit.
3. Track the visited path and state.
*/

import java.util.*;

class MazeCellDLS {
    int x, y;
    MazeCellDLS(int x, int y) { this.x = x; this.y = y; }
}

public class MazeDLS {
    static int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    static boolean[][] visited;
    static List<MazeCellDLS> path = new ArrayList<>();
    static int maxDepth = 3;

    static boolean isValid(int x, int y, int[][] maze) {
        return x >= 0 && y >= 0 && x < maze.length && y < maze[0].length &&
               maze[x][y] == 0 && !visited[x][y];
    }

    static boolean dls(int[][] maze, int x, int y, int dx, int dy, int depth) {
        if (depth > maxDepth) return false;
        if (!isValid(x, y, maze)) return false;

        visited[x][y] = true;
        path.add(new MazeCellDLS(x, y));

        if (x == dx && y == dy) {
            return true;
        }

        for (int[] dir : directions) {
            if (dls(maze, x + dir[0], y + dir[1], dx, dy, depth + 1)) {
                return true;
            }
        }

        visited[x][y] = false;
        path.remove(path.size() - 1);
        return false;
    }

    static void printPath() {
        System.out.println("Path found within depth " + maxDepth + ":");
        for (MazeCellDLS cell : path) {
            System.out.println("(" + cell.x + ", " + cell.y + ")");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows and columns: ");
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] maze = new int[n][m];

        System.out.println("Enter maze grid (0 = path, 1 = wall):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                maze[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter start coordinates: ");
        int sx = sc.nextInt();
        int sy = sc.nextInt();
        System.out.print("Enter destination coordinates: ");
        int dx = sc.nextInt();
        int dy = sc.nextInt();

        visited = new boolean[n][m];

        if (dls(maze, sx, sy, dx, dy, 0)) {
            printPath();
        } else {
            System.out.println("No path found within depth " + maxDepth + ".");
        }
    }
}

/*
Sample Input:
4 4
0 0 0 0
0 1 1 0
0 0 0 1
0 1 0 0
0 0
3 3

Expected Output:
Path found within depth 3:
(0, 0)
(0, 1)
(0, 2)
(0, 3)
(1, 3)
(2, 3)
(3, 3)
*/