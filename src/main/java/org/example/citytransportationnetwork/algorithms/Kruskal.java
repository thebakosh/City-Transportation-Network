package org.example.citytransportationnetwork.algorithms;

import org.example.citytransportationnetwork.model.Edge;

import java.util.*;

public class Kruskal {
    public static Map<String, Object> calculateMST(List<Edge> edges, List<String> nodes) {
        List<Edge> mst = new ArrayList<>();
        int operationsCount = 0;
        long startTime = System.nanoTime();

        edges.sort(Comparator.comparingInt(Edge::getWeight));
        operationsCount++;

        Map<String, Integer> nodeIndex = new HashMap<>();
        for (int i = 0; i < nodes.size(); i++) {
            nodeIndex.put(nodes.get(i), i);
        }

        int[] parent = new int[nodes.size()];
        Arrays.fill(parent, -1);

        for (Edge edge : edges) {
            int u = nodeIndex.get(edge.getFrom());
            int v = nodeIndex.get(edge.getTo());

            int rootU = find(parent, u);
            int rootV = find(parent, v);
            operationsCount += 2;

            if (rootU != rootV) {
                mst.add(edge);
                union(parent, u, v);
                operationsCount++;
            }
        }

        long endTime = System.nanoTime();
        long duration = (endTime - startTime) / 1000000;

        Map<String, Object> result = new HashMap<>();
        result.put("mst_edges", mst);
        result.put("total_cost", calculateTotalCost(mst));
        result.put("operations_count", operationsCount);
        result.put("execution_time_ms", duration);

        return result;
    }

    private static int find(int[] parent, int i) {
        if (parent[i] == -1) return i;
        return find(parent, parent[i]);
    }

    private static void union(int[] parent, int u, int v) {
        int uRoot = find(parent, u);
        int vRoot = find(parent, v);
        parent[uRoot] = vRoot;
    }

    private static int calculateTotalCost(List<Edge> mst) {
        int totalCost = 0;
        for (Edge edge : mst) {
            totalCost += edge.getWeight();
        }
        return totalCost;
    }
}
