class Solution {
  public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
    int n = adj.size();
    Queue<int[]> q = new LinkedList<>();
    boolean[] visited = new boolean[n];
    int ans = Integer.MAX_VALUE;

    q.offer(new int[] {u, 0});
    visited[u] = true;

    while (!q.isEmpty()) {
      int[] temp = q.poll();

      int node = temp[0];
      int dist = temp[1];

      if (node == v) {
        ans = Math.min(ans, dist);
      }

      for (Integer nextNode : adj.get(node)) {
        if (!visited[nextNode]) {
          q.offer(new int[] {nextNode, dist + 1});
          visited[nextNode] = true;
        }
      }
    }

    return ans == Integer.MAX_VALUE ? -1 : ans;
  }
}