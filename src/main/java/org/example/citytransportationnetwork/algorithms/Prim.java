package org.example.citytransportationnetwork.algorithms;

import org.example.citytransportationnetwork.model.Edge;

import java.util.*;

public class Prim {
    public static Map<String, Object> calculateMST(List<Edge> edges, List<String> nodes) {
        List<Edge> mst = new ArrayList<>();
        int operationsCount = 0;
        long startTime = System.nanoTime();

        // Очередь с приоритетом для рёбер по возрастанию веса
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(Edge::getWeight));
        Set<String> inMST = new HashSet<>();

        // Начинаем с первого ребра, добавляем первую вершину в MST
        inMST.add(nodes.get(0));
        operationsCount++; // Операция добавления вершины в MST

        // Добавляем все рёбра, исходящие от первой вершины в очередь
        for (Edge edge : edges) {
            if (edge.getFrom().equals(nodes.get(0)) || edge.getTo().equals(nodes.get(0))) {
                pq.add(edge);
                operationsCount++; // Операция добавления в очередь
            }
        }

        // Алгоритм Прима: добавляем рёбра в MST
        while (!pq.isEmpty()) {
            Edge edge = pq.poll();
            String u = edge.getFrom();
            String v = edge.getTo();

            // Извлечение ребра из очереди
            operationsCount++; // Операция извлечения из очереди

            // Если хотя бы одна вершина не в MST, добавляем это ребро
            if (inMST.contains(u) && !inMST.contains(v)) {
                inMST.add(v);
                mst.add(edge);
                operationsCount++; // Операция добавления вершины в MST
            } else if (inMST.contains(v) && !inMST.contains(u)) {
                inMST.add(u);
                mst.add(edge);
                operationsCount++; // Операция добавления вершины в MST
            }

            // Добавляем новые рёбра, исходящие из недавно добавленной вершины
            for (Edge e : edges) {
                if ((inMST.contains(e.getFrom()) && !inMST.contains(e.getTo())) ||
                        (inMST.contains(e.getTo()) && !inMST.contains(e.getFrom()))) {
                    pq.add(e);
                    operationsCount++; // Операция добавления в очередь
                }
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

    private static int calculateTotalCost(List<Edge> mst) {
        int totalCost = 0;
        for (Edge edge : mst) {
            totalCost += edge.getWeight();
        }
        return totalCost;
    }
}
