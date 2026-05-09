package Task5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DijkstraAlgorithm {
    private WeightedGraph graph;

    public DijkstraAlgorithm(WeightedGraph graph) {
        this.graph = graph;
    }

    public void findShortestPath(String source, String destination) {
        Map<String, Integer> shortestDistances = new HashMap<>();
        Map<String, String> predecessors = new HashMap<>();

        // Use our custom data structure
        CustomMinHeap minHeap = new CustomMinHeap(graph.getVertexCount() * 2);

        // Initialize distances to maximum possible value
        for (String city : graph.getVertices()) {
            shortestDistances.put(city, Integer.MAX_VALUE);
        }

        shortestDistances.put(source, 0);
        minHeap.insert(new PathNode(source, 0));

        while (!minHeap.isEmpty()) {
            PathNode current = minHeap.extractMin();
            String currentNode = current.getNodeName();

            if (currentNode.equals(destination)) {
                break; // Target found
            }

            // Skip processing if a shorter path was already found
            if (current.getDistance() > shortestDistances.get(currentNode)) {
                continue;
            }

            for (Edge edge : graph.getEdges(currentNode)) {
                int newDistance = shortestDistances.get(currentNode) + edge.getWeight();

                if (newDistance < shortestDistances.get(edge.getTargetNode())) {
                    shortestDistances.put(edge.getTargetNode(), newDistance);
                    predecessors.put(edge.getTargetNode(), currentNode);
                    minHeap.insert(new PathNode(edge.getTargetNode(), newDistance));
                }
            }
        }

        printResult(shortestDistances, predecessors, source, destination);
    }

    private void printResult(Map<String, Integer> distances, Map<String, String> predecessors, String source, String destination) {
        if (distances.get(destination) == Integer.MAX_VALUE) {
            System.out.println("No path exists between " + source + " and " + destination);
            return;
        }

        List<String> path = new ArrayList<>();
        String step = destination;

        while (step != null) {
            path.add(step);
            step = predecessors.get(step);
        }
        Collections.reverse(path);

        System.out.println("Shortest Path from " + source + " to " + destination + ":");
        System.out.println(String.join(" -> ", path));
        System.out.println("Total Cost (Distance): " + distances.get(destination));
    }
}