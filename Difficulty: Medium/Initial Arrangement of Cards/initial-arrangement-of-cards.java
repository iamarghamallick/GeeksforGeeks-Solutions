class Solution {
  // Find the (rank + 1)-th available position using
  // binary lifting.
  static int kth(int rank, int n, int LOG, int[] bit) {
    int pos = 0, rem = rank + 1;

    for (int b = LOG; b >= 0; b--) {
      int np = pos + (1 << b);

      if (np <= n && bit[np] < rem) {
        pos = np;
        rem -= bit[np];
      }
    }

    return pos + 1;
  }

  static public ArrayList<Integer> rotation(int n) {
    int[] bit = new int[n + 1];
    ArrayList<Integer> ans = new ArrayList<>();

    for (int i = 0; i < n; i++)
      ans.add(0);

    // Initialize the Fenwick Tree with all positions
    // available.
    for (int i = 1; i <= n; i++) {
      bit[i]++;
      int j = i + (i & -i);
      if (j <= n)
        bit[j] += bit[i];
    }

    int LOG = 1;
    while ((1L << LOG) <= n)
      LOG++;

    int s = n, cur = 0;

    // Assign cards in the order in which they must be
    // removed.
    for (int k = 1; k <= n; k++) {

      // Find the position that reaches the front
      // after k rotations.
      int r = (cur + k) % s;
      int p = kth(r, n, LOG, bit);

      ans.set(p - 1, k);

      // Remove the assigned position from the Fenwick
      // Tree.
      for (int i = p; i <= n; i += i & -i)
        bit[i]--;

      s--;

      // Update the rank of the new front card.
      if (s > 0)
        cur = r % s;
    }

    return ans;
  }
}