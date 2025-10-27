package org.example.citytransportationnetwork;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.example.citytransportationnetwork.algorithms.Kruskal;
import org.example.citytransportationnetwork.algorithms.Prim;
import org.example.citytransportationnetwork.model.Graph;
import org.example.citytransportationnetwork.util.JsonUtils;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        JsonObject finalResult = new JsonObject();

        try {
            List<Graph> graphs = JsonUtils.readGraphsFromFile("src/main/resources/input_example.json");

            for (Graph graph : graphs) {
                System.out.println("Processing Graph: " + graph);

                Map<String, Object> primResult = Prim.calculateMST(graph.getEdges(), graph.getNodes());
                Map<String, Object> kruskalResult = Kruskal.calculateMST(graph.getEdges(), graph.getNodes());

                JsonObject result = new JsonObject();
                result.addProperty("graph_id", graph.getId());
                result.add("input_stats", new Gson().toJsonTree(Map.of(
                        "vertices", graph.getNodes().size(),
                        "edges", graph.getEdges().size()
                )));
                result.add("prim", new Gson().toJsonTree(primResult));
                result.add("kruskal", new Gson().toJsonTree(kruskalResult));

                finalResult.add("graph_" + graph.getId(), result);
            }

            JsonUtils.writeJsonResult("src/main/resources/output_example.json", finalResult);

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Error reading or writing JSON file.");
        }
    }
}
