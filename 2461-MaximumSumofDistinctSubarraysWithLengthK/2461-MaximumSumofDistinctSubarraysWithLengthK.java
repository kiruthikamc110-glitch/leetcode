// Last updated: 30/12/2026, 09:34:01
1class Solution {
2    public long maximumSubarraySum(int[] nums, int k) {
3        long sum = 0;
4        long maxSum = 0;
5
6        HashSet<Integer> set = new HashSet<>();
7
8        int left = 0;
9
10        for (int right = 0; right < nums.length; right++) {
11
12            while (set.contains(nums[right])) {
13                sum -= nums[left];
14                set.remove(nums[left]);
15                left++;
16            }
17
18            set.add(nums[right]);
19            sum += nums[right];
20
21            if (right - left + 1 > k) {
22                sum -= nums[left];
23                set.remove(nums[left]);
24                left++;
25            }
26
27            if (right - left + 1 == k) {
28                maxSum = Math.max(maxSum, sum);
29            }
30        }
31
32        return maxSum;
33    }
34}