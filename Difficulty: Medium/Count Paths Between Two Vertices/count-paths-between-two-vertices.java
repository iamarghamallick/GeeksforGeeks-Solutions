class Solution {
  public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
    int n = adj.size();
    boolean[] visited = new boolean[n];
    int[] dp = new int[n];
    Arrays.fill(dp, -1);
    return dfs(u, v, adj, visited, dp);
  }

  private int dfs(int u, int v, ArrayList<ArrayList<Integer>> adj,
                  boolean[] visited, int[] dp) {
    if (u == v) {
      return 1;
    }

    if (dp[u] != -1) {
      return dp[u];
    }

    visited[u] = true;

    int paths = 0;

    for (Integer node : adj.get(u)) {
      if (!visited[node]) {
        paths = (paths + dfs(node, v, adj, visited, dp)) % 1000000007;
      }
    }

    visited[u] = false;

    return dp[u] = paths;
  }
}