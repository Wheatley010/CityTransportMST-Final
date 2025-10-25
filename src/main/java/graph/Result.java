package graph;

import java.util.List;

public class Result {
    public List<Edge> mst;
    public int totalCost, vertices, edges, operations;
    public double timeMs;
    public Result(List<Edge> mst, int totalCost, int vertices, int edges, int operations, double timeMs) {
        this.mst = mst; this.totalCost = totalCost; this.vertices = vertices;
        this.edges = edges; this.operations = operations; this.timeMs = timeMs;
    }
}
