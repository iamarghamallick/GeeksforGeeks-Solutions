class Solution {
  public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
    int V = adj.size();

    // Graph must be connected.
    if (!isConnected(adj))
      return 0;

    int odd = 0;

    // Count the vertices having odd degree.
    for (int i = 0; i < V; i++) {
      if ((adj.get(i).size() & 1) == 1)
        odd++;
    }

    // More than two odd-degree vertices.
    if (odd > 2)
      return 0;

    // Return 2 for Euler Circuit and 1 for Euler Path.
    return odd > 0 ? 1 : 2;
  }

  boolean isConnected(ArrayList<ArrayList<Integer>> adj) {
    int V = adj.size();
    boolean[] vis = new boolean[V];

    // Find the first vertex having a non-zero degree.
    int i;
    for (i = 0; i < V; i++) {
      if (adj.get(i).size() > 0)
        break;
    }

    // Graph has no edges.
    if (i == V)
      return true;

    // Traverse all reachable vertices.
    dfsUtil(i, vis, adj);

    // Check whether all non-zero degree vertices are visited.
    for (i = 0; i < V; i++) {
      if (!vis[i] && adj.get(i).size() > 0)
        return false;
    }

    return true;
  }

  void dfsUtil(int u, boolean[] vis, ArrayList<ArrayList<Integer>> adj) {
    vis[u] = true;

    for (int v : adj.get(u)) {
      if (!vis[v])
        dfsUtil(v, vis, adj);
    }
  }
}