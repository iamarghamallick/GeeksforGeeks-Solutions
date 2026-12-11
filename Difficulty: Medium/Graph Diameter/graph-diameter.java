class Solution {
  public int diameter(ArrayList<ArrayList<Integer>> adj) {
    int V = adj.size();
    int farthestNode = bfs(0, adj, V)[0];
    return bfs(farthestNode, adj, V)[1];
  }

  private int[] bfs(int node, ArrayList<ArrayList<Integer>> graph, int V) {
    Queue<Integer> q = new LinkedList<>();
    boolean visited[] = new boolean[V];
    int[] dist = new int[V];

    q.add(node);
    visited[node] = true;
    dist[node] = 0;

    while (!q.isEmpty()) {
      int temp = q.poll();

      for (int nei : graph.get(temp)) {
        if (!visited[nei]) {
          visited[nei] = true;
          q.add(nei);
          dist[nei] = dist[temp] + 1;
        }
      }
    }

    int maxDist = 0;
    int farthestNode = node;
    for (int i = 0; i < V; i++) {
      if (dist[i] > maxDist) {
        maxDist = dist[i];
        farthestNode = i;
      }
    }

    return new int[] {farthestNode, maxDist};
  }
}