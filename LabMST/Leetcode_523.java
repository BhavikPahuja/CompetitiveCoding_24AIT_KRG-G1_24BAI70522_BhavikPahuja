class Solution {
  public boolean checkSubarraySum(int a[], int k) {
    Map<Integer, Integer> map = new HashMap<>();
    map.put(0, -1);
    int sum = 0;
    for (int i=0; i<a.length; i++) {
      sum = (sum + a[i]) % k;
      if (sum < 0) sum += k;
      if (map.containsKey(sum)) if (i - map.get(sum) > 1) return true;
      else map.put(sum, i);
    }
    return false;
  }
}