class Solution {
  public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
    int n = adj.size();
    boolean[] visited = new boolean[n];
    boolean[] path = new boolean[n];

    for (int u = 0; u < n; u++) {
      if (!visited[u] && dfs(u, adj, visited, path)) {
        return true;
      }
    }

    return false;
  }

  private boolean dfs(int u, ArrayList<ArrayList<Integer>> adj,
                      boolean[] visited, boolean[] path) {
    if (path[u]) {
      return true;
    }

    if (visited[u]) {
      return false;
    }

    visited[u] = true;
    path[u] = true;

    for (int nei : adj.get(u)) {
      if (dfs(nei, adj, visited, path)) {
        return true;
      }
    }

    path[u] = false;

    return false;
  }
}