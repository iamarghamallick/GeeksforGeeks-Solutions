class Solution {
    
  static final int MOD = 1000000007;
  
  public int findNthTerm(int n, int[] arr) {
    int k = arr.length;

    // Initialize deque with the first k terms
    LinkedList<Long> dq = new LinkedList<>();

    for (int val : arr)
      dq.addLast((long)val);

    // Count of remaining suffix products
    int old = 0;

    // Product of newly generated terms
    long pre = 1;

    for (int i = k; i <= n; i++) {

      // Rebuild suffix products when old entries are
      // exhausted
      if (old == 0) {
        ListIterator<Long> it = dq.listIterator(k);
        long suffix = 1;

        while (it.hasPrevious()) {
          suffix = (suffix * it.previous()) % MOD;
          it.set(suffix);
        }

        old = k;
        pre = 1;
      }

      // Calculate the next term
      long term = (dq.getFirst() * pre) % MOD;

      // Remove the oldest entry
      dq.removeFirst();
      old--;

      // Insert the newly generated term
      dq.addLast(term);

      // Update the running product
      pre = (pre * term) % MOD;
    }

    return dq.getLast().intValue();
  }
}