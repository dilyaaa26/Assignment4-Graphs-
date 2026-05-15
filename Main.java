public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>();

        Vertex<String> a = new Vertex<>("Astana");
        Vertex<String> b = new Vertex<>("Almaty");
        Vertex<String> c = new Vertex<>("Shymkent");

        graph.addVertex(a);
        graph.addVertex(b);
        graph.addVertex(c);

        // Setting up connections
        a.addAdjacentVertex(b, 10.0);
        b.addAdjacentVertex(c, 15.0);
        a.addAdjacentVertex(c, 100.0); // Long direct path

        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, a);
        System.out.println("Dijkstra Path: " + dijkstra.pathTo(c));
        System.out.println("Total Distance: " + dijkstra.distTo.get(c));
    }
}