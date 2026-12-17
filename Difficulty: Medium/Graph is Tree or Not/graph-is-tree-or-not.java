class Solution {
  public boolean isTree(int V, int[][] edges) {
    int n = edges.length;

    if (n != V - 1) {
      return false;
    }

    ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

    for (int i = 0; i < V; i++) {
      adj.add(new ArrayList<>());
    }

    for (int[] edge : edges) {
      int u = edge[0];
      int v = edge[1];
      adj.get(u).add(v);
      adj.get(v).add(u);
    }

    boolean[] visited = new boolean[V];

    Queue<Integer> q = new LinkedList<>();

    q.offer(0);
    visited[0] = true;

    while (!q.isEmpty()) {
      int node = q.poll();
      for (int nei : adj.get(node)) {
        if (!visited[nei]) {
          q.offer(nei);
          visited[nei] = true;
        }
      }
    }

    for (int i = 0; i < V; i++) {
      if (!visited[i]) {
        return false;
      }
    }

    return true;
  }
}