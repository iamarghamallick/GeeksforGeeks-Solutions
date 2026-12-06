class Solution {
  public ArrayList<ArrayList<Integer>>
  findAncestors(ArrayList<ArrayList<Integer>> adj) {

    int n = adj.size();

    ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>();

    for (int i = 0; i < n; i++) {
      revAdj.add(new ArrayList<>());
    }

    for (int i = 0; i < n; i++) {
      for (int j = 0; j < adj.get(i).size(); j++) {
        revAdj.get(adj.get(i).get(j)).add(i);
      }
    }

    ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

    for (int i = 0; i < n; i++) {
      boolean[] visited = new boolean[n];
      dfs(i, revAdj, visited);
      ArrayList<Integer> list = new ArrayList<>();

      for (int j = 0; j < n; j++) {
        if (visited[j] && i != j) {
          list.add(j);
        }
      }

      ans.add(list);
    }

    return ans;
  }

  private void dfs(int node, ArrayList<ArrayList<Integer>> adj,
                   boolean[] visited) {
    visited[node] = true;

    for (int nei : adj.get(node)) {
      if (!visited[nei]) {
        dfs(nei, adj, visited);
      }
    }
  }
}