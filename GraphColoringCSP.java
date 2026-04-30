/*
Problem Statement:
Implement an algorithm to solve any Graph Coloring constraint satisfaction problem.

Description:
- Color graph vertices using at most M colors.
- No adjacent vertices may share the same color.

Goal:
- Find one valid coloring assignment.

Explanation:
1. Use backtracking over vertices.
2. Enforce adjacency constraints.
3. Return a valid coloring if one exists.
*/

import java.util.*;

public class GraphColoringCSP {
    static int V = 4;
    static int M = 3;
    static int[] color = new int[V];
    static boolean[][] graph = {
        {false, true, true, false},
        {true, false, true, true},
        {true, true, false, true},
        {false, true, true, false}
    };

    static boolean canColor(int vertex, int c) {
        for (int i = 0; i < V; i++) {
            if (graph[vertex][i] && color[i] == c) {
                return false;
            }
        }
        return true;
    }

    static boolean solve(int vertex) {
        if (vertex == V) return true;
        for (int c = 1; c <= M; c++) {
            if (canColor(vertex, c)) {
                color[vertex] = c;
                if (solve(vertex + 1)) return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        if (solve(0)) {
            System.out.println("Graph coloring found:");
            for (int i = 0; i < V; i++) {
                System.out.println("Vertex " + i + " -> Color " + color[i]);
            }
        } else {
            System.out.println("No valid coloring found with " + M + " colors.");
        }
    }
}

/*
Expected Output:
Graph coloring found:
Vertex 0 -> Color 1
Vertex 1 -> Color 2
Vertex 2 -> Color 3
Vertex 3 -> Color 1
*/