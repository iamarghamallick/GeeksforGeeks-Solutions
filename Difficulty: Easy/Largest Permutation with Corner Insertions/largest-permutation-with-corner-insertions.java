class Solution {
  public ArrayList<Integer> largestPermutation(int[] arr) {
    int n = arr.length;

    Deque<Integer> dq = new ArrayDeque<>();
    dq.addLast(arr[0]);

    for (int i = 1; i < n; i++) {
      if (arr[i] >= dq.peekFirst()) {
        dq.addFirst(arr[i]);
      } else {
        dq.addLast(arr[i]);
      }
    }

    ArrayList<Integer> res = new ArrayList<>(dq);

    return res;
  }
}