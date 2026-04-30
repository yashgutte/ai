/*
Problem Statement:
Implement Best First Search to solve the shortest route-finding problem.

Description:
- A weighted graph of cities.
- A heuristic estimates the remaining distance to the destination.
- Best-first chooses the node with smallest heuristic.

Goal:
- Find a route from start to destination guided by heuristic values.

Explanation:
1. Use a priority queue ordered by heuristic.
2. Track parent links for path reconstruction.
3. The algorithm is greedy and may not produce the shortest path.
*/

import java.util.*;

class RouteNode implements Comparable<RouteNode> {
    String city;
    int heuristic;
    RouteNode parent;

    RouteNode(String city, int heuristic, RouteNode parent) {
        this.city = city;
        this.heuristic = heuristic;
        this.parent = parent;
    }

    @Override
    public int compareTo(RouteNode other) {
        return Integer.compare(this.heuristic, other.heuristic);
    }
}

public class ShortestRouteBestFS {
    static Map<String, List<String>> graph = new HashMap<>();
    static Map<String, Integer> heuristic = new HashMap<>();

    static void initializeGraph() {
        graph.put("A", Arrays.asList("B", "C"));
        graph.put("B", Arrays.asList("D", "E"));
        graph.put("C", Arrays.asList("F"));
        graph.put("D", Arrays.asList("G"));
        graph.put("E", Arrays.asList("G"));
        graph.put("F", Arrays.asList("G"));
        graph.put("G", Collections.emptyList());

        heuristic.put("A", 6);
        heuristic.put("B", 4);
        heuristic.put("C", 3);
        heuristic.put("D", 2);
        heuristic.put("E", 2);
        heuristic.put("F", 1);
        heuristic.put("G", 0);
    }

    static void printPath(RouteNode node) {
        List<String> path = new ArrayList<>();
        while (node != null) {
            path.add(node.city);
            node = node.parent;
        }
        Collections.reverse(path);
        System.out.println("Route:");
        System.out.println(String.join(" -> ", path));
    }

    public static void main(String[] args) {
        initializeGraph();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter start city: ");
        String start = sc.next();
        System.out.print("Enter destination city: ");
        String goal = sc.next();

        PriorityQueue<RouteNode> open = new PriorityQueue<>();
        Set<String> closed = new HashSet<>();
        open.add(new RouteNode(start, heuristic.getOrDefault(start, Integer.MAX_VALUE), null));

        while (!open.isEmpty()) {
            RouteNode node = open.poll();
            if (closed.contains(node.city)) continue;
            closed.add(node.city);

            if (node.city.equals(goal)) {
                printPath(node);
                return;
            }

            for (String neighbor : graph.getOrDefault(node.city, Collections.emptyList())) {
                if (!closed.contains(neighbor)) {
                    open.add(new RouteNode(neighbor, heuristic.getOrDefault(neighbor, Integer.MAX_VALUE), node));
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
Route:
A -> C -> F -> G
*/