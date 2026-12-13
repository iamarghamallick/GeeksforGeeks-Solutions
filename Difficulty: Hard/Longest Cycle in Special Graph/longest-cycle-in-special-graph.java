class Solution {
  public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
    int V = adj.size();
    boolean[] visited = new boolean[V];
    int[] dist = new int[V];
    int ans = -1;

    for (int i = 0; i < V; i++)
      dist[i] = -1;

    // Traverse each node
    for (int i = 0; i < V; i++) {
      if (!visited[i]) {
        dist[i] = 0;
        ans = Math.max(ans, dfs(i, adj, visited, dist));
      }
    }
    return ans;
  }

  private int dfs(int node, ArrayList<ArrayList<Integer>> adj,
                  boolean[] visited, int[] dist) {
    visited[node] = true;
    int tempAns = -1;

    // Continue DFS for all neighbors
    for (int nbr : adj.get(node)) {

      // If not visited, assign distance and continue
      // DFS
      if (!visited[nbr]) {
        dist[nbr] = dist[node] + 1;
        tempAns = Math.max(tempAns, dfs(nbr, adj, visited, dist));
      }

      // If already in current recursion path → cycle
      // found
      else if (dist[nbr] != -1) {
        tempAns = Math.max(tempAns, dist[node] - dist[nbr] + 1);
      }
    }

    // Remove from recursion stack
    dist[node] = -1;
    return tempAns;
  }
}