class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        // Prefix: earliest matching positions
        int[] prefix = new int[n + 1];
        int j = 0;

        prefix[0] = -1;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            prefix[i + 1] = j;

            if (j < m) j++;
        }

        // Already a subsequence
        if (prefix[n] < m) return true;

        // Suffix: latest matching positions
        int[] suffix = new int[n + 1];
        j = m - 1;
        suffix[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            suffix[i] = j;

            if (j >= 0) j--;
        }

        // Check whether one character can be replaced
        for (int i = 0; i < n; i++) {
            int left = prefix[i];
            int right = suffix[i + 1];

            if (left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}