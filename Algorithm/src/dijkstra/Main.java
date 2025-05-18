package dijkstra;

public class Main {

    public static void main(String[] args) {
        Graph g = new Graph(6);

        g.addEdge(0, 1, 4);
        g.addEdge(0, 2, 3);
        g.addEdge(1, 3, 2);
        g.addEdge(2, 3, 5);
        g.addEdge(3, 4, 1);
        g.addEdge(4, 5, 6);

        Dijkstra dijkstra = new Dijkstra();
        dijkstra.dijkstra(g, 0);
    }
}
