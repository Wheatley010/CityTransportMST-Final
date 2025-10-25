package graph;

import java.util.*;

public class Kruskal {
    public static Result run(Graph g) {
        long start = System.nanoTime();
        List<Edge> edges = new ArrayList<>(g.edges);
        Collections.sort(edges);
        List<Edge> mst = new ArrayList<>();
        Map<String, String> parent = new HashMap<>();
        for (String v : g.vertices) parent.put(v, v);
        int ops = 0;
        for (Edge e : edges) {
            String a = find(parent, e.from);
            String b = find(parent, e.to);
            ops++;
            if (!a.equals(b)) {
                mst.add(e);
                parent.put(a, b);
            }
        }
        int total = mst.stream().mapToInt(ed -> ed.weight).sum();
        double time = (System.nanoTime() - start) / 1_000_000.0;
        return new Result(mst, total, g.vertices.size(), g.edges.size(), ops, time);
    }

    private static String find(Map<String, String> p, String v) {
        if (!p.get(v).equals(v)) p.put(v, find(p, p.get(v)));
        return p.get(v);
    }
}
