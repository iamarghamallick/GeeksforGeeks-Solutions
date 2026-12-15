class Solution {
  public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
    int V = adj.size();
    boolean[] visited = new boolean[V];
    Queue<int[]> q = new LinkedList<>();

    q.offer(new int[] {0, 0}); // node, level
    visited[0] = true;

    while (!q.isEmpty()) {
      int[] top = q.poll();
      int node = top[0];
      int level = top[1];

      if (node == x) {
        return level;
      }

      for (int nei : adj.get(node)) {
        if (!visited[nei]) {
          q.offer(new int[] {nei, level + 1});
          visited[nei] = true;
        }
      }
    }

    return -1;
  }
}