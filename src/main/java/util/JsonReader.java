package util;

import com.google.gson.*;
import graph.Edge;
import graph.Graph;
import java.io.FileReader;
import java.util.*;

public class JsonReader {
    public static List<Graph> read(String path) throws Exception {
        JsonObject root = new Gson().fromJson(new FileReader(path), JsonObject.class);
        List<Graph> list = new ArrayList<>();
        for (JsonElement gEl : root.getAsJsonArray("graphs")) {
            JsonObject g = gEl.getAsJsonObject();
            List<String> nodes = new ArrayList<>();
            g.getAsJsonArray("nodes").forEach(v -> nodes.add(v.getAsString()));
            List<Edge> edges = new ArrayList<>();
            for (JsonElement eEl : g.getAsJsonArray("edges")) {
                JsonObject e = eEl.getAsJsonObject();
                edges.add(new Edge(e.get("from").getAsString(), e.get("to").getAsString(), e.get("weight").getAsInt()));
            }
            list.add(new Graph(nodes, edges));
        }
        return list;
    }
}
