class Solution {
  public int longestEqualK(int[] arr, int k) {
    int left = 0, maxLength = 0;
    long sum = 0;

    Deque<Integer> dq = new ArrayDeque<>();

    for (int right = 0; right < arr.length; right++) {
      sum += arr[right];

      while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[right])
        dq.pollLast();

      dq.offerLast(right);

      while ((long)arr[dq.peekFirst()] * (right - left + 1) - sum > k) {
        sum -= arr[left];

        if (dq.peekFirst() == left)
          dq.pollFirst();

        left++;
      }

      maxLength = Math.max(maxLength, right - left + 1);
    }

    return maxLength;
  }
}