class Solution {
  public int minDecreasingSub(ArrayList<Integer> arr) {
    int n = arr.size();

    ArrayList<Integer> list = new ArrayList<>();

    for (int num : arr) {
      int l = 0, h = list.size();

      while (l < h) {
        int m = l + (h - l) / 2;

        if (list.get(m) <= num) {
          l = m + 1;
        } else {
          h = m;
        }
      }

      if (l == list.size()) {
        list.add(num);
      } else {
        list.set(l, num);
      }
    }

    return list.size();
  }
}