package dijkstra;

import java.util.*;

public class Graph {
    private int vertices;
    private List<List<Node>> adjList;

    public Graph(int v) {
        this.vertices = v;
        adjList = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    public void addEdge(int src, int dest, int weight) {
        adjList.get(src).add(new Node(dest, weight));
    }

    public List<List<Node>> getAdjList() {
        return adjList;
    }

    public int getVertices() {
        return vertices;
    }
}

class Node {
    int vertex;
    int weight;

    Node(int v, int w) {
        this.vertex = v;
        this.weight = w;
    }
}
