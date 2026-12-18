class Solution {
  public ArrayList<Integer>
  shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src,
               int dest) {
    int V = adj.size();

    // Distance array.
    int[] dist = new int[V + 1];
    Arrays.fill(dist, Integer.MAX_VALUE);

    // Min-heap storing {distance, node}.
    PriorityQueue<int[]> pq =
        new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

    dist[dest] = 0;
    pq.add(new int[] {0, dest});

    // Dijkstra from destination.
    while (!pq.isEmpty()) {
      int[] curr = pq.poll();
      int d = curr[0];
      int node = curr[1];

      // Skip outdated entry.
      if (d > dist[node])
        continue;

      // adj.get(node - 1) holds neighbors of node.
      for (ArrayList<Integer> edge : adj.get(node - 1)) {
        int adjNode = edge.get(0);
        int wt = edge.get(1);

        if (dist[node] + wt < dist[adjNode]) {
          dist[adjNode] = dist[node] + wt;
          pq.add(new int[] {dist[adjNode], adjNode});
        }
      }
    }

    ArrayList<Integer> path = new ArrayList<>();

    // No path exists.
    if (dist[src] == Integer.MAX_VALUE) {
      path.add(-1);
      return path;
    }

    // Construct lexicographically smallest shortest path.
    int node = src;
    path.add(node);

    while (node != dest) {
      int nextNode = -1;

      for (ArrayList<Integer> edge : adj.get(node - 1)) {
        int adjNode = edge.get(0);
        int wt = edge.get(1);

        // Check if this edge is on a shortest path.
        if (dist[adjNode] != Integer.MAX_VALUE &&
            dist[node] == dist[adjNode] + wt) {
          // Pick the smallest node.
          if (nextNode == -1 || adjNode < nextNode)
            nextNode = adjNode;
        }
      }

      node = nextNode;
      path.add(node);
    }

    return path;
  }
}