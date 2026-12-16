class Solution {
    public int splitArray(int[] nums, int k) {

        int left = 0;
        int right = 0;

        for (int i = 0; i < nums.length; i++) {
            left = Math.max(left, nums[i]);
            right += nums[i];
        }

        int ans = right;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (isPossible(nums, k, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }

    public boolean isPossible(int[] nums, int k, int maxSum) {

        int subarrays = 1;
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {

            if (sum + nums[i] <= maxSum) {
                sum += nums[i];
            } else {
                subarrays++;
                sum = nums[i];
            }

            if (subarrays > k) {
                return false;
            }
        }

        return true;
    }
}