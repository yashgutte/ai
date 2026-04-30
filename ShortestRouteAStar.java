/*
Problem Statement:
Implement A* Search to solve the shortest route-finding problem.

Description:
- Use a weighted graph and heuristic estimates.
- A* finds the lowest-cost path when heuristic is admissible.

Goal:
- Find the shortest route from start to destination.

Explanation:
1. Use f = g + h, where g = path cost and h = heuristic.
2. Maintain open and closed sets.
3. Reconstruct the final path from parent pointers.
*/

import java.util.*;

class RouteAStarNode implements Comparable<RouteAStarNode> {
    String city;
    int g;
    int f;
    RouteAStarNode parent;

    RouteAStarNode(String city, int g, int f, RouteAStarNode parent) {
        this.city = city;
        this.g = g;
        this.f = f;
        this.parent = parent;
    }

    @Override
    public int compareTo(RouteAStarNode other) {
        return Integer.compare(this.f, other.f);
    }
}

public class ShortestRouteAStar {
    static Map<String, List<Edge>> graph = new HashMap<>();
    static Map<String, Integer> heuristic = new HashMap<>();

    static class Edge {
        String to;
        int cost;
        Edge(String to, int cost) { this.to = to; this.cost = cost; }
    }

    static void initializeGraph() {
        graph.put("A", Arrays.asList(new Edge("B", 2), new Edge("C", 5)));
        graph.put("B", Arrays.asList(new Edge("D", 4), new Edge("E", 6)));
        graph.put("C", Arrays.asList(new Edge("F", 2)));
        graph.put("D", Arrays.asList(new Edge("G", 3)));
        graph.put("E", Arrays.asList(new Edge("G", 1)));
        graph.put("F", Arrays.asList(new Edge("G", 5)));
        graph.put("G", Collections.emptyList());

        heuristic.put("A", 7);
        heuristic.put("B", 5);
        heuristic.put("C", 4);
        heuristic.put("D", 2);
        heuristic.put("E", 1);
        heuristic.put("F", 3);
        heuristic.put("G", 0);
    }

    static void printPath(RouteAStarNode node) {
        List<String> path = new ArrayList<>();
        while (node != null) {
            path.add(node.city);
            node = node.parent;
        }
        Collections.reverse(path);
        System.out.println("Shortest path:");
        System.out.println(String.join(" -> ", path));
    }

    public static void main(String[] args) {
        initializeGraph();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter start city: ");
        String start = sc.next();
        System.out.print("Enter destination city: ");
        String goal = sc.next();

        PriorityQueue<RouteAStarNode> open = new PriorityQueue<>();
        Map<String, Integer> gScore = new HashMap<>();
        Set<String> closed = new HashSet<>();

        gScore.put(start, 0);
        open.add(new RouteAStarNode(start, 0, heuristic.getOrDefault(start, Integer.MAX_VALUE), null));

        while (!open.isEmpty()) {
            RouteAStarNode node = open.poll();
            if (closed.contains(node.city)) continue;
            closed.add(node.city);

            if (node.city.equals(goal)) {
                printPath(node);
                System.out.println("Total cost: " + node.g);
                return;
            }

            for (Edge edge : graph.getOrDefault(node.city, Collections.emptyList())) {
                int tentativeG = node.g + edge.cost;
                if (tentativeG < gScore.getOrDefault(edge.to, Integer.MAX_VALUE)) {
                    gScore.put(edge.to, tentativeG);
                    int f = tentativeG + heuristic.getOrDefault(edge.to, Integer.MAX_VALUE);
                    open.add(new RouteAStarNode(edge.to, tentativeG, f, node));
                }
            }
        }

        System.out.println("No route found.");
    }
}

/*
Sample Input:
A
G

Expected Output:
Shortest path:
A -> B -> E -> G
Total cost: 9
*/