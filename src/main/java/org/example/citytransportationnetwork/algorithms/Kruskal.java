package org.example.citytransportationnetwork.algorithms;

import org.example.citytransportationnetwork.model.Edge;

import java.util.*;

public class Kruskal {
    public static Map<String, Object> calculateMST(List<Edge> edges, List<String> nodes) {
        List<Edge> mst = new ArrayList<>();
        int operationsCount = 0; // Счётчик операций
        long startTime = System.nanoTime();

        // Сортировка рёбер по весу
        edges.sort(Comparator.comparingInt(Edge::getWeight));
        operationsCount++;  // Операция сортировки

        // Создаём маппинг от строки-вершины к индексу
        Map<String, Integer> nodeIndex = new HashMap<>();
        for (int i = 0; i < nodes.size(); i++) {
            nodeIndex.put(nodes.get(i), i);
        }

        // Инициализация массива родительских вершин для поиска (Union-Find)
        int[] parent = new int[nodes.size()];
        Arrays.fill(parent, -1);

        for (Edge edge : edges) {
            int u = nodeIndex.get(edge.getFrom());
            int v = nodeIndex.get(edge.getTo());

            // Операция поиска корня для обеих вершин
            int rootU = find(parent, u);
            int rootV = find(parent, v);
            operationsCount += 2; // Считаем две операции find

            // Если вершины не в одной компоненте, то объединяем их
            if (rootU != rootV) {
                mst.add(edge);
                union(parent, u, v);
                operationsCount++; // Считаем операцию union
            }
        }

        long endTime = System.nanoTime();
        long duration = (endTime - startTime) / 1000000; // Время выполнения в миллисекундах

        Map<String, Object> result = new HashMap<>();
        result.put("mst_edges", mst);
        result.put("total_cost", calculateTotalCost(mst));
        result.put("operations_count", operationsCount);
        result.put("execution_time_ms", duration);

        return result;
    }

    // Поиск с путём сжатия
    private static int find(int[] parent, int i) {
        if (parent[i] == -1) return i;
        return find(parent, parent[i]);
    }

    // Операция слияния
    private static void union(int[] parent, int u, int v) {
        int uRoot = find(parent, u);
        int vRoot = find(parent, v);
        parent[uRoot] = vRoot;
    }

    // Вычисление общей стоимости MST
    private static int calculateTotalCost(List<Edge> mst) {
        int totalCost = 0;
        for (Edge edge : mst) {
            totalCost += edge.getWeight();
        }
        return totalCost;
    }
}
