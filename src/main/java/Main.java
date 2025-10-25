import graph.*;
import util.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        List<Graph> graphs = JsonReader.read("ass_3_input.json");
        List<Map<String, Object>> out = new ArrayList<>();
        int id = 1;
        for (Graph g : graphs) {
            Result prim = Prim.run(g);
            Result kruskal = Kruskal.run(g);
            Map<String, Object> record = new LinkedHashMap<>();
            record.put("graph_id", id++);
            record.put("input_stats", Map.of("vertices", g.vertices.size(), "edges", g.edges.size()));
            record.put("prim", pack(prim));
            record.put("kruskal", pack(kruskal));
            out.add(record);
        }
        JsonWriter.write("ass_3_output.json", out);
        System.out.println("✅ Results written to ass_3_output.json");
    }

    private static Map<String, Object> pack(Result r) {
        List<Map<String, Object>> e = new ArrayList<>();
        for (Edge ed : r.mst) e.add(Map.of("from", ed.from, "to", ed.to, "weight", ed.weight));
        return Map.of("mst_edges", e, "total_cost", r.totalCost, "operations_count", r.operations, "execution_time_ms", r.timeMs);
    }
}
