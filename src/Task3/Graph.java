package Task3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph {
    private Map<String, List<String>> adjacencyList;

    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    public void addVertex(String label) {
        adjacencyList.putIfAbsent(label, new ArrayList<>());
    }

    public void addDirectedEdge(String source, String destination) {
        if (adjacencyList.containsKey(source)) {
            adjacencyList.get(source).add(destination);
        }
    }

    public List<String> getNeighbors(String vertex) {
        return adjacencyList.getOrDefault(vertex, new ArrayList<>());
    }

    public Iterable<String> getVertices() {
        return adjacencyList.keySet();
    }
}