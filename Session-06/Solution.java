import java.util.*;

class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int i = 0, j = 0;
        int n = nums.length;
        long sum = 0;
        long ans = Integer.MIN_VALUE;
        while (j - i < k) {
            int ele = nums[j];
            sum += ele;
            map.put(ele, map.getOrDefault(ele, 0) + 1);
            j++;
        }
        if (map.size() == k) {
            ans = Math.max(ans, sum);
        }
        while (j < n) {
            System.out.println(j);
            sum += nums[j];
            map.put(nums[j], map.getOrDefault(nums[j], 0) + 1);
            sum -= nums[i];
            map.put(nums[i], map.get(nums[i]) - 1);
            if (map.get(nums[i]) <= 0) {
                map.remove(nums[i]);
            }
            if (map.size() == k) {
                ans = Math.max(ans, sum);
            }
            i++;
            j++;
        }
        return ans == Integer.MIN_VALUE ? 0 : ans;
    }
}