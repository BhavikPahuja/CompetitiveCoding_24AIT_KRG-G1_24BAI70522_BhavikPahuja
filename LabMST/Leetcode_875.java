class Solution {
  public int perHour(int arr[], int rate) {
    int totalHours = 0;
    for (int i = 0; i < arr.length; i++) totalHours += (int) Math.ceil((double) arr[i] / rate);
    return totalHours;
  }
  public int minEatingSpeed(int[] piles, int h) {
    int n = piles.length;
    int max = -1;
    for (int i=0; i<n; i++) if (piles[i] > max) max = piles[i];
    int low = 1, high = max;
    int ans = max;
    while (low < high) {
      int mid = low + (high - low) / 2;
      int hours = perHour (piles, mid);
      if (hours <= h) {
        ans = mid;
        high = mid;
      }
      else low = mid+1;
    }
    return ans;
  }
}