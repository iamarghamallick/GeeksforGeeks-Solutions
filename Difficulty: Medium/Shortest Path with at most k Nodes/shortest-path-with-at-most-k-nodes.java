class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[src] = 0;

        for (int i = 0; i <= k; i++) {
            int[] temp = dist.clone();
            
            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                if (dist[u] != Integer.MAX_VALUE) {
                    temp[v] = Math.min(
                        temp[v],
                        dist[u] + wt
                    );
                }
            }
            
            dist = temp;
        }

        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }
}

// class Solution {
//   public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
//     if (src == dst) {
//       return 0;
//     }

//     List<List<int[]>> adj = buildAdjList(V, edges);

//     int[][] dist = new int[V][k + 2];

//     for (int[] row : dist) {
//       Arrays.fill(row, Integer.MAX_VALUE);
//     }

//     Queue<int[]> q = new LinkedList<>();

//     // node, cost, edgesUsed
//     q.offer(new int[] {src, 0, 0});
//     dist[src][0] = 0;

//     while (!q.isEmpty()) {

//       int[] curr = q.poll();

//       int node = curr[0];
//       int cost = curr[1];
//       int edgesUsed = curr[2];

//       if (edgesUsed == k + 1) {
//         continue;
//       }

//       for (int[] nei : adj.get(node)) {

//         int neiNode = nei[0];
//         int weight = nei[1];

//         int newCost = cost + weight;
//         int newEdges = edgesUsed + 1;

//         if (newCost < dist[neiNode][newEdges]) {
//           dist[neiNode][newEdges] = newCost;
//           q.offer(new int[] {neiNode, newCost, newEdges});
//         }
//       }
//     }

//     int ans = Integer.MAX_VALUE;

//     for (int i = 0; i <= k + 1; i++) {
//       ans = Math.min(ans, dist[dst][i]);
//     }

//     return ans == Integer.MAX_VALUE ? -1 : ans;
//   }

//   private static List<List<int[]>> buildAdjList(int V, int[][] edges) {

//     List<List<int[]>> adj = new ArrayList<>();

//     for (int i = 0; i < V; i++) {
//       adj.add(new ArrayList<>());
//     }

//     for (int[] edge : edges) {
//       int u = edge[0];
//       int v = edge[1];
//       int weight = edge[2];

//       adj.get(u).add(new int[] {v, weight});
//     }

//     return adj;
//   }
// }