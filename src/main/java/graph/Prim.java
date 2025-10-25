package graph;

import java.util.*;

public class Prim {
    public static Result run(Graph g) {
        long start = System.nanoTime();
        List<Edge> mst = new ArrayList<>();
        Map<String, List<Edge>> adj = g.getAdjList();
        Set<String> visited = new HashSet<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        String startV = g.vertices.get(0);
        visited.add(startV);
        pq.addAll(adj.get(startV));
        int ops = 0;
        while (!pq.isEmpty() && mst.size() < g.vertices.size() - 1) {
            Edge e = pq.poll();
            ops++;
            if (visited.contains(e.to)) continue;
            visited.add(e.to);
            mst.add(e);
            pq.addAll(adj.get(e.to));
        }
        int total = mst.stream().mapToInt(ed -> ed.weight).sum();
        double time = (System.nanoTime() - start) / 1_000_000.0;
        return new Result(mst, total, g.vertices.size(), g.edges.size(), ops, time);
    }
}
