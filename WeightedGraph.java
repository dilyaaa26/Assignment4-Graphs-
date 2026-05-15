import java.util.*;

public class WeightedGraph<V> {
    public List<Vertex<V>> vertices = new ArrayList<>();

    public void addVertex(Vertex<V> v) {
        vertices.add(v);
    }
}