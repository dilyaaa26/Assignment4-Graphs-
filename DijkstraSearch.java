import java.util.*;

public class DijkstraSearch<V> extends Search<V> {
    public Map<Vertex<V>, Double> distTo = new HashMap<>();

    public DijkstraSearch(WeightedGraph<V> graph, Vertex<V> source) {
        super(source);
        for (Vertex<V> v : graph.vertices) {
            distTo.put(v, Double.MAX_VALUE);
        }
        distTo.put(source, 0.0);
        PriorityQueue<Vertex<V>> pq = new PriorityQueue<>(Comparator.comparing(distTo::get));
        pq.add(source);

        while (!pq.isEmpty()) {
            Vertex<V> v = pq.poll();
            marked.add(v);

            for (Map.Entry<Vertex<V>, Double> entry : v.adjacentVertices.entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();

                if (distTo.get(neighbor) > distTo.get(v) + weight) {
                    distTo.put(neighbor, distTo.get(v) + weight);
                    edgeTo.put(neighbor, v);
                    pq.add(neighbor);
                }
            }
        }
    }
}