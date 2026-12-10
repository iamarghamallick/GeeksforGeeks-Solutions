class Solution {
  public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
    int V = adj.size();

    int ans = Integer.MAX_VALUE;

    for (int start = 0; start < V; start++) {
      Queue<Integer> q = new LinkedList<>();
      boolean[] visited = new boolean[V];
      int[] dist = new int[V];
      q.add(start);
      dist[start] = 0;
      visited[start] = true;

      while (!q.isEmpty()) {
        int node = q.poll();
        for (int nei : adj.get(node)) {
          if (!visited[nei]) {
            q.add(nei);
            dist[nei] = dist[node] + 1;
            visited[nei] = true;
          } else if (dist[nei] >= dist[node]) {
            ans = Math.min(ans, dist[node] + dist[nei] + 1);
          }
        }
      }
    }

    return ans == Integer.MAX_VALUE ? -1 : ans;
  }
}