class Solution {
  public int[] bitonicArray(int n, int l, int r) {
    if (n > (r - l) * 2 + 1) {
      return new int[] {-1};
    }

    // Count of decreasing values, starting from r
    int decreasingCount = Math.min(n - 1, r - l + 1);
    int increasingCount = n - 1 - decreasingCount;

    ArrayList<Integer> resList = new ArrayList<>();

    // Insert increasing values.
    while (increasingCount > 0) {
      resList.add(r - 1 - increasingCount);
      increasingCount--;
    }

    // Maximum value before peak.
    resList.add(r - 1);

    // Insert decreasing values.
    for (int i = r; i >= l && decreasingCount > 0; i--) {
      resList.add(i);
      decreasingCount--;
    }

    // Convert ArrayList to array
    int[] res = new int[resList.size()];
    for (int i = 0; i < resList.size(); i++) {
      res[i] = resList.get(i);
    }
    return res;
  }
}