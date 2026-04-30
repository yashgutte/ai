/*
Problem Statement:
Implement Depth First Search (DFS) to solve a Maze problem.

Maze:
- Represented as a 2D grid
- 0 → open path
- 1 → wall

Goal:
- Find a path from the start cell to the destination cell using DFS.

Explanation:
1. Use DFS recursion to explore neighbors deeply.
2. Maintain a visited matrix to avoid cycles.
3. Record the path as the recursion unwinds.
4. DFS may not return the shortest path, but it finds a valid route.
*/

import java.util.*;

class MazeCell {
    int x, y;
    MazeCell(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

public class MazeDFS {
    static int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    static boolean[][] visited;
    static List<MazeCell> path = new ArrayList<>();

    static boolean isValid(int x, int y, int[][] maze) {
        return x >= 0 && y >= 0 && x < maze.length && y < maze[0].length &&
               maze[x][y] == 0 && !visited[x][y];
    }

    static boolean dfs(int[][] maze, int x, int y, int dx, int dy) {
        if (!isValid(x, y, maze)) return false;
        visited[x][y] = true;
        path.add(new MazeCell(x, y));

        if (x == dx && y == dy) {
            return true;
        }

        for (int[] dir : directions) {
            int nx = x + dir[0];
            int ny = y + dir[1];

            if (dfs(maze, nx, ny, dx, dy)) {
                return true;
            }
        }

        path.remove(path.size() - 1);
        return false;
    }

    static void printPath() {
        System.out.println("Path found by DFS:");
        for (MazeCell cell : path) {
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

        if (dfs(maze, sx, sy, dx, dy)) {
            printPath();
        } else {
            System.out.println("No path found.");
        }
    }
}

/*
Sample Input:
4 4
0 1 0 0
0 0 0 1
1 0 1 0
0 0 0 0
0 0
3 3

Expected Output:
Path found by DFS:
(0, 0)
(1, 0)
(1, 1)
(1, 2)
(2, 2)
(3, 2)
(3, 3)
*/