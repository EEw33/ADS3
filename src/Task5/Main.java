package Task5;

public class Main {
    public static void main(String[] args) {
        WeightedGraph graph = new WeightedGraph();

        String[] cities = {"Glasgow", "Stirling", "Edinburgh", "Perth", "Dundee"};
        for (String city : cities) {
            graph.addVertex(city);
        }

        graph.addUndirectedEdge("Glasgow", "Stirling", 50);
        graph.addUndirectedEdge("Glasgow", "Edinburgh", 70);
        graph.addUndirectedEdge("Stirling", "Perth", 40);
        graph.addUndirectedEdge("Stirling", "Edinburgh", 50);
        graph.addUndirectedEdge("Edinburgh", "Perth", 100);
        graph.addUndirectedEdge("Perth", "Dundee", 60);

        System.out.println("--- Task 5 Output ---");
        DijkstraAlgorithm dijkstra = new DijkstraAlgorithm(graph);
        dijkstra.findShortestPath("Edinburgh", "Dundee");
    }
}