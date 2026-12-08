class Solution {
  public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
    int n = adj.size();
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
    boolean[] visited = new boolean[n];
    int ans = 0;

    pq.offer(new int[] {0, 0}); // weight, vertex

    while (!pq.isEmpty()) {
      int[] top = pq.poll();
      int node = top[1];
      int weight = top[0];

      if (visited[node]) {
        continue;
      }

      visited[node] = true;
      ans += weight;

      for (ArrayList<Integer> nei : adj.get(node)) {
        int neiNode = nei.get(0);
        int neiWeight = nei.get(1);
        if (!visited[neiNode]) {
          pq.offer(new int[] {neiWeight, neiNode});
        }
      }
    }

    return ans;
  }
}