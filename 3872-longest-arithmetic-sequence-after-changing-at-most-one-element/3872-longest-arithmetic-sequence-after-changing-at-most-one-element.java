class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        if (n <= 3) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        right[n - 1] = 1;

        for (int i = 1; i < n; i++) {
            if (i == 1 || nums[i] - nums[i - 1] ==
                          nums[i - 1] - nums[i - 2]) {
                left[i] = (i == 1) ? 2 : left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            if (i == n - 2 || nums[i + 1] - nums[i] ==
                              nums[i + 2] - nums[i + 1]) {
                right[i] = (i == n - 2) ? 2 : right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 2;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.min(n, left[i] + 1));
            ans = Math.max(ans, Math.min(n, right[i] + 1));
        }
        
        for (int i = 1; i < n - 1; i++) {

            long diff = (long) nums[i + 1] - nums[i - 1];

            if (diff % 2 == 0) {
                long d = diff / 2;

                int l = 1;
                int r = 1;

                if (i >= 2 &&
                    (long) nums[i - 1] - nums[i - 2] == d) {
                    l = left[i - 1];
                }

                if (i + 2 < n &&
                    (long) nums[i + 2] - nums[i + 1] == d) {
                    r = right[i + 1];
                }

                ans = Math.max(ans, l + 1 + r);
            }

            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);
        }

        return Math.min(ans, n);
    }
}