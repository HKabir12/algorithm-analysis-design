package dfs;
import java.util.LinkedList;
public class DFS {
    public void dfsTraversal(Graph graph, int startNode) {
        boolean[] visited = new boolean[graph.getVertices()];
        dfsRecursive(graph.getAdjList(), startNode, visited);
    }

    private void dfsRecursive(LinkedList<Integer>[] adjList, int node, boolean[] visited) {
        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : adjList[node]) {
            if (!visited[neighbor]) {
                dfsRecursive(adjList, neighbor, visited);
            }
        }
    }
}
