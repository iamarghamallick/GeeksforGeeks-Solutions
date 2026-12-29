class Solution {
  public int minSubsets(int[] arr) {
    HashMap<Integer, Integer> map = new HashMap<>();
    int count = 0;

    for (int num : arr) {
      map.put(num, map.getOrDefault(num, 0) + 1);
      count = Math.max(count, map.get(num));
    }

    return count;
  }
}