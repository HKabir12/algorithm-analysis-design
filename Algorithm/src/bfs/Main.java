package bfs;

public class Main {

    public static void main(String[] args) {
        Graph g = new Graph(6);
        
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);
        g.addEdge(3, 5);
        g.addEdge(4, 5);

        System.out.println("BFS Traversal starting from node 0:");

        BFS bfs = new BFS();
        bfs.bfsTraversal(g, 0);
    }

    public Main() {
    }
}
