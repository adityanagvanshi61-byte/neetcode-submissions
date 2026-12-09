import java.util.*;

class Solution {
    private static final int MOD = 1_000_000_007;
    private long[][] comb;

    public int numOfWays(int[] nums) {
        int n = nums.length;
        buildPascalTriangle(n);

        List<Integer> list = new ArrayList<>(n);
        for (int num : nums) {
            list.add(num);
        }
        long totalWays = (countWays(list) - 1 + MOD) % MOD;
        return (int) totalWays;
    }

    private long countWays(List<Integer> nums) {
        int n = nums.size();
        if (n <= 2) {
            return 1L;
        }

        int root = nums.get(0);
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();

        for (int i = 1; i < n; i++) {
            int val = nums.get(i);
            if (val < root) {
                left.add(val);
            } else {
                right.add(val);
            }
        }

        long leftWays = countWays(left);
        long rightWays = countWays(right);
        long ways = comb[left.size() + right.size()][left.size()];
        ways = (ways * leftWays) % MOD;
        ways = (ways * rightWays) % MOD;

        return ways;
    }

    private void buildPascalTriangle(int n) {
        comb = new long[n + 1][n + 1];
        for (int i = 0; i <= n; i++) {
            comb[i][0] = 1L;
            comb[i][i] = 1L;
            for (int j = 1; j < i; j++) {
                comb[i][j] = (comb[i - 1][j - 1] + comb[i - 1][j]) % MOD;
            }
        }
    }
}