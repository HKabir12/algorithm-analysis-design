package bfs;

import java.util.*;

public class Graph {

    private int vertices;
    private LinkedList<Integer>[] adjList;

    public Graph(int v) {
        this.vertices = v;
        adjList = new LinkedList[v];
        for (int i = 0; i < v; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    public void addEdge(int src, int dest) {
        adjList[src].add(dest);
    }

    public LinkedList<Integer>[] getAdjList() {
        return adjList;
    }

    public int getVertices() {
        return vertices;
    }
}
