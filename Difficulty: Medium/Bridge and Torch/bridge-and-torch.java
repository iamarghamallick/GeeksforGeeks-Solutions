class Solution {
  public int minTime(int[] times) {
    int n = times.length;
    Arrays.sort(times);
    int[] dp = new int[n + 1];
    Arrays.fill(dp, -1);
    return minCrossingTime(times, n, dp);
  }

  private int minCrossingTime(int[] times, int n, int[] dp) {
    if (n == 1) {
      return times[0];
    }
    if (n == 2) {
      return times[1];
    }
    if (n == 3) {
      return times[0] + times[1] + times[2];
    }

    if (dp[n] != -1) {
      return dp[n];
    }

    int op1 = times[1] + times[0] + times[n - 1] + times[1];
    int op2 = times[n - 1] + times[0] + times[n - 2] + times[0];

    return dp[n] = Math.min(op1 + minCrossingTime(times, n - 2, dp),
                            op2 + minCrossingTime(times, n - 2, dp));
  }
}