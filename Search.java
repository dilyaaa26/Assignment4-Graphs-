import java.util.*;

public class Search<V> {
    public Set<Vertex<V>> marked = new HashSet<>();
    public Map<Vertex<V>, Vertex<V>> edgeTo = new HashMap<>();
    public Vertex<V> source;

    public Search(Vertex<V> source) {
        this.source = source;
    }


    public List<Vertex<V>> pathTo(Vertex<V> target) {
        if (!marked.contains(target)) return null;
        List<Vertex<V>> path = new LinkedList<>();
        for (Vertex<V> v = target; v != null; v = edgeTo.get(v)) {
            path.add(0, v);
        }
        return path;
    }
}