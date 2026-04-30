/*
Problem Statement:
Implement Breadth First Search (BFS) to solve a Maze problem.

Maze:
- Represented as a 2D grid
- 0 → path (walkable)
- 1 → wall (blocked)

Goal:
Find the shortest path from source (start cell) to destination using BFS.

Explanation:
1. Each cell (i, j) is a node in a graph
2. From each cell, we can move:
   - Up, Down, Left, Right
3. Use BFS to ensure shortest path
4. Maintain:
   - Queue → for traversal
   - Visited array → avoid revisiting
   - Parent → to reconstruct path
5. Stop when destination is reached
*/

import java.util.*;

class Cell {
    int x, y;
    Cell parent;

    Cell(int x, int y, Cell parent) {
        this.x = x;
        this.y = y;
        this.parent = parent;
    }
}

public class MazeBFS {

    static int[][] directions = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    static boolean isValid(int x, int y, int[][] maze, boolean[][] visited) {
        return x >= 0 && y >= 0 &&
               x < maze.length && y < maze[0].length &&
               maze[x][y] == 0 && !visited[x][y];
    }

    static void printPath(Cell dest) {
        List<Cell> path = new ArrayList<>();

        while (dest != null) {
            path.add(dest);
            dest = dest.parent;
        }

        Collections.reverse(path);

        System.out.println("Shortest Path:");
        for (Cell c : path) {
            System.out.println("(" + c.x + ", " + c.y + ")");
        }
    }

    static void bfs(int[][] maze, int sx, int sy, int dx, int dy) {
        int n = maze.length;
        int m = maze[0].length;

        boolean[][] visited = new boolean[n][m];
        Queue<Cell> queue = new LinkedList<>();

        queue.add(new Cell(sx, sy, null));
        visited[sx][sy] = true;

        while (!queue.isEmpty()) {
            Cell curr = queue.poll();

            // Destination reached
            if (curr.x == dx && curr.y == dy) {
                printPath(curr);
                return;
            }

            for (int[] d : directions) {
                int nx = curr.x + d[0];
                int ny = curr.y + d[1];

                if (isValid(nx, ny, maze, visited)) {
                    visited[nx][ny] = true;
                    queue.add(new Cell(nx, ny, curr));
                }
            }
        }

        System.out.println("No path found.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] maze = new int[n][m];

        System.out.println("Enter maze (0 = path, 1 = wall):");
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

        bfs(maze, sx, sy, dx, dy);
    }
}

/*
Sample Input:
Enter rows and columns:
4 4

Enter maze:
0 1 0 0
0 0 0 1
1 0 1 0
0 0 0 0

Enter start coordinates:
0 0

Enter destination coordinates:
3 3

Expected Output:
Shortest Path:
(0, 0)
(1, 0)
(1, 1)
(1, 2)
(2, 1)
(3, 1)
(3, 2)
(3, 3)
*/