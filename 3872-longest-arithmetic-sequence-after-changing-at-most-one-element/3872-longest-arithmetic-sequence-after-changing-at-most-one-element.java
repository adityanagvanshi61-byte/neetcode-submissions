class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }
        int[] leftDiff = new int[n];
        leftDiff[0] = 1;
        leftDiff[1] = 2;
        for (int i = 2; i < n; i++) {
            long d1 = (long) nums[i] - nums[i - 1];
            long d0 = (long) nums[i - 1] - nums[i - 2];
            leftDiff[i] = (d1 == d0) ? leftDiff[i - 1] + 1 : 2;
        }
        int[] rightDiff = new int[n];
        rightDiff[n - 1] = 1;
        rightDiff[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            long d1 = (long) nums[i + 1] - nums[i];
            long d2 = (long) nums[i + 2] - nums[i + 1];
            rightDiff[i] = (d1 == d2) ? rightDiff[i + 1] + 1 : 2;
        }

        int ans = 2;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, leftDiff[i]);
            ans = Math.max(ans, rightDiff[i]);
            if (i + 1 < n) {
                ans = Math.max(ans, rightDiff[i + 1] + 1);
            }
            if (i - 1 >= 0) {
                ans = Math.max(ans, leftDiff[i - 1] + 1);
            }
            if (i > 0 && i + 1 < n) {
                long span = (long) nums[i + 1] - nums[i - 1];
                if (span % 2 == 0) {
                    long d = span / 2;

                    int leftLen = 1;
                    if (i - 2 >= 0 && (long) nums[i - 1] - nums[i - 2] == d) {
                        leftLen = leftDiff[i - 1];
                    }

                    int rightLen = 1;
                    if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) {
                        rightLen = rightDiff[i + 1];
                    }

                    ans = Math.max(ans, leftLen + 1 + rightLen);
                }
            }
        }

        return ans;
    }
}