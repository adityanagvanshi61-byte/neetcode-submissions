class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        if (isSubsequence(s, t)) {
            return true;
        }

        int[] prefixEnd = new int[n];
        int p = 0;
        for (int i = 0; i < n; i++) {
            while (p < m && t.charAt(p) != s.charAt(i)) {
                p++;
            }
            if (p < m) {
                prefixEnd[i] = p;
                p++;
            } else {
                prefixEnd[i] = m;
            }
        }

        int[] suffixStart = new int[n];
        int q = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (q >= 0 && t.charAt(q) != s.charAt(i)) {
                q--;
            }
            if (q >= 0) {
                suffixStart[i] = q;
                q--;
            } else {
                suffixStart[i] = -1;
            }
        }

        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : prefixEnd[i - 1];
            int right = (i == n - 1) ? m : suffixStart[i + 1];
            if (left == m || right == -1) {
                continue;
            }
            if (right - left >= 2) {
                return true;
            }
        }

        return false;
    }

    private boolean isSubsequence(String s, String t) {
        int i = 0;
        int j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == s.length();
    }
}