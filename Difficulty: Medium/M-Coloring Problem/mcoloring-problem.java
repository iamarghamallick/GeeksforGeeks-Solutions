class Solution {
  public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
    int n = adj.size();
    int[] color = new int[n];
    Arrays.fill(color, -1);
    return solve(0, color, adj, m);
  }

  private boolean solve(int node, int[] color,
                        ArrayList<ArrayList<Integer>> adj, int m) {
    int n = adj.size();

    if (node == n) {
      return true;
    }

    for (int i = 0; i < m; i++) {
      if (isSafe(node, color, adj, i)) {
        color[node] = i;

        if (solve(node + 1, color, adj, m)) {
          return true;
        }

        color[node] = -1;
      }
    }

    return false;
  }

  private boolean isSafe(int node, int[] color,
                         ArrayList<ArrayList<Integer>> adj, int col) {
    int n = adj.size();

    for (int i : adj.get(node)) {
      if (color[i] != -1 && col == color[i])
        return false;
    }

    return true;
  }
}
