package util;

import com.google.gson.*;
import graph.Edge;
import graph.Result;
import java.io.FileWriter;
import java.util.*;

public class JsonWriter {
    public static void write(String path, List<Map<String, Object>> results) throws Exception {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter fw = new FileWriter(path)) {
            gson.toJson(results, fw);
        }
    }
}
