class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int total = 1 << n;

        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        long[] dp = new long[total];

        Arrays.fill(dp, Long.MIN_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {

                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                if ((pre[v] & mask) != pre[v]) {
                    continue;
                }

                int newMask = mask | (1 << v);

                long profit = dp[mask] + (long) score[v] * pos;

                dp[newMask] = Math.max(dp[newMask], profit);
            }
        }

        return (int)dp[total - 1];
    }
}