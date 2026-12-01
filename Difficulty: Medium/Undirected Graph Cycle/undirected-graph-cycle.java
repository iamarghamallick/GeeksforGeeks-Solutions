class Solution {
  public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
    int n = adj.size();
    boolean[] visited = new boolean[n];

    for (int u = 0; u < n; u++) {
      if (!visited[u]) {
        if (bfs(u, adj, visited)) {
          return true;
        }
      }
    }

    return false;
  }

  private boolean bfs(int u, ArrayList<ArrayList<Integer>> adj,
                      boolean[] visited) {
    Queue<int[]> q = new LinkedList<>();

    q.offer(new int[] {u, -1});
    visited[u] = true;

    while (!q.isEmpty()) {
      int[] temp = q.poll();

      int v = temp[0];
      int parent = temp[1];

      for (int nei : adj.get(v)) {
        if (!visited[nei]) {
          q.offer(new int[] {nei, v});
          visited[nei] = true;
        } else if (nei != parent) {
          return true;
        }
      }
    }

    return false;
  }
}