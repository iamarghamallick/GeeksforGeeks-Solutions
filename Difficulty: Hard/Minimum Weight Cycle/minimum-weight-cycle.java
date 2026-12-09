class Solution {
  public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
    int V = adj.size();
    int minCycle = Integer.MAX_VALUE;

    for (int u = 0; u < V; u++) {
      for (ArrayList<Integer> edge : adj.get(u)) {
        int v = edge.get(0);
        int w = edge.get(1);

        // Process each undirected edge only once
        if (u < v) {
          int dist = shortestPath(V, adj, u, v);

          if (dist != Integer.MAX_VALUE)
            minCycle = Math.min(minCycle, dist + w);
        }
      }
    }

    return minCycle;
  }

  private int shortestPath(int V, ArrayList<ArrayList<ArrayList<Integer>>> adj,
                           int src, int dest) {

    int[] dist = new int[V];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[src] = 0;

    // Priority queue
    PriorityQueue<int[]> pq =
        new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

    pq.offer(new int[] {0, src});

    while (!pq.isEmpty()) {
      int[] top = pq.poll();

      int d = top[0];
      int u = top[1];

      if (d > dist[u])
        continue;

      for (ArrayList<Integer> neighbor : adj.get(u)) {
        int v = neighbor.get(0);
        int w = neighbor.get(1);

        // Skip the ignored edge
        if ((u == src && v == dest) || (u == dest && v == src))
          continue;

        if (dist[v] > dist[u] + w) {
          dist[v] = dist[u] + w;
          pq.offer(new int[] {dist[v], v});
        }
      }
    }

    return dist[dest];
  }
}