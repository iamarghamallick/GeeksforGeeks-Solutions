class Solution {
  public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
    int V = adj.size();

    if (V <= 2) {
      ArrayList<Integer> result = new ArrayList<>();
      for (int i = 0; i < V; i++) {
        result.add(i);
      }
      return result;
    }

    int[] degree = new int[V];
    Queue<Integer> q = new LinkedList<>();

    // Calculate degrees and identify initial leaves
    for (int i = 0; i < V; i++) {
      degree[i] = adj.get(i).size();

      if (degree[i] == 1) {
        q.offer(i);
      }
    }

    // Remove leaves layer by layer
    while (V > 2) {
      int size = q.size();
      V -= size;

      for (int i = 0; i < size; i++) {
        int u = q.poll();

        for (int v : adj.get(u)) {
          degree[v]--;

          if (degree[v] == 1) {
            q.offer(v);
          }
        }
      }
    }

    return new ArrayList<>(q);
  }
}
