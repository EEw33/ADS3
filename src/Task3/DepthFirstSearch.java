package Task3;

import java.util.ArrayList;
import java.util.List;

public class DepthFirstSearch {
    private Graph graph;
    private List<String> visitedOrder;

    public DepthFirstSearch(Graph graph) {
        this.graph = graph;
    }

    public void execute(String source) {
        visitedOrder = new ArrayList<>();
        dfsRecursive(source);
    }

    private void dfsRecursive(String current) {
        visitedOrder.add(current);

        for (String neighbor : graph.getNeighbors(current)) {
            if (!visitedOrder.contains(neighbor)) {
                dfsRecursive(neighbor);
            }
        }
    }

    public void printResult() {
        System.out.println("DFS Traversal Order: " + String.join(" -> ", visitedOrder));
    }
}