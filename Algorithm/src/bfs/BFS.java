package bfs;

import java.util.*;

public class BFS {
    public void bfsTraversal(Graph graph, int startNode) {
        int vertices = graph.getVertices();
        LinkedList<Integer>[] adjList = graph.getAdjList();

        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[startNode] = true;
        queue.offer(startNode);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            for (int neighbor : adjList[current]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
    }
}
