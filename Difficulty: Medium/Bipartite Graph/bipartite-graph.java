class Solution {
  public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
    int V = adj.size();

    // Vector to store colors of vertices.
    // Initialize all as -1 (uncolored)
    int[] color = new int[V];
    Arrays.fill(color, -1);

    // Queue for BFS
    Queue<Integer> q = new LinkedList<>();

    // Iterate through all vertices to handle disconnected graphs
    for (int i = 0; i < V; i++) {
      // If the vertex is uncolored, start BFS from it
      if (color[i] == -1) {
        // Assign first color (0) to the starting vertex
        color[i] = 0;
        q.add(i);

        // Perform BFS
        while (!q.isEmpty()) {
          int u = q.poll();

          // Traverse all adjacent vertices
          for (int v : adj.get(u)) {
            // If the adjacent vertex is uncolored,
            // assign alternate color
            if (color[v] == -1) {
              color[v] = 1 - color[u];
              q.add(v);
            }

            // If the adjacent vertex has the same color,
            // graph is not bipartite
            else if (color[v] == color[u]) {
              return false;
            }
          }
        }
      }
    }

    // If no conflicts in coloring, graph is bipartite
    return true;
  }
}