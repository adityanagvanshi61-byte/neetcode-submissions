class Solution {
    public int splitArray(int[] nums, int k) {
        int low = 0, high = 0;

        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (count(nums, mid) <= k) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    public int count(int[] nums, int mid) {
        int cnt = 1, sum = 0;

        for (int num : nums) {
            if (sum + num > mid) {
                cnt++;
                sum = num;
            } else {
                sum += num;
            }
        }

        return cnt;
    }
}