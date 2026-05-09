package Task5;

public class PathNode {
    private String nodeName;
    private int distance;

    public PathNode(String nodeName, int distance) {
        this.nodeName = nodeName;
        this.distance = distance;
    }

    public String getNodeName() { return nodeName; }
    public int getDistance() { return distance; }
    public void setDistance(int distance) { this.distance = distance; }
}