package Task3;

import java.util.ArrayList;
import java.util.List;

public class BreadthFirstSearch {
    private Graph graph;
    private List<String> visitedOrder;

    public BreadthFirstSearch(Graph graph) {
        this.graph = graph;
    }

    public void execute(String source) {
        visitedOrder = new ArrayList<>();
        CustomStringQueue queue = new CustomStringQueue();

        visitedOrder.add(source);
        queue.enqueue(source);

        while (!queue.isEmpty()) {
            String current = queue.dequeue();

            for (String neighbor : graph.getNeighbors(current)) {
                if (!visitedOrder.contains(neighbor)) {
                    visitedOrder.add(neighbor);
                    queue.enqueue(neighbor);
                }
            }
        }
    }

    public void printResult() {
        System.out.println("BFS Traversal Order: " + String.join(" -> ", visitedOrder));
    }
}