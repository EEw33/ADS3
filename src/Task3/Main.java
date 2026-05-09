package Task3;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();

        String[] nodes = {"A", "B", "C", "D", "E", "F", "G"};
        for (String node : nodes) {
            graph.addVertex(node);
        }

        graph.addDirectedEdge("A", "C"); graph.addDirectedEdge("A", "B"); graph.addDirectedEdge("A", "D");
        graph.addDirectedEdge("B", "A"); graph.addDirectedEdge("B", "C"); graph.addDirectedEdge("B", "E"); graph.addDirectedEdge("B", "G");
        graph.addDirectedEdge("C", "A"); graph.addDirectedEdge("C", "B"); graph.addDirectedEdge("C", "D");
        graph.addDirectedEdge("D", "C"); graph.addDirectedEdge("D", "A");
        graph.addDirectedEdge("E", "G"); graph.addDirectedEdge("E", "F"); graph.addDirectedEdge("E", "B");
        graph.addDirectedEdge("F", "G"); graph.addDirectedEdge("F", "E");
        graph.addDirectedEdge("G", "F"); graph.addDirectedEdge("G", "B");

        System.out.println("--- Task 3 Output ---");

        DepthFirstSearch dfs = new DepthFirstSearch(graph);
        dfs.execute("A");
        dfs.printResult();

        BreadthFirstSearch bfs = new BreadthFirstSearch(graph);
        bfs.execute("A");
        bfs.printResult();
    }
}