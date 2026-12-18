class Solution:
    def minimumCost(self, nums: List[int], cost: List[int], k: int) -> int:
        n = len(nums)

        s = [0] * (n + 1)
        c = [0] * (n + 1)

        for i in range(n):
            s[i + 1] = s[i] + nums[i]
            c[i + 1] = c[i] + cost[i]

        total = c[n]

        # dp[i]: minimum transition cost ending at cut i
        dp = [0] * (n + 1)

        ans = 0

        for j in range(1, n + 1):
            best = 0

            for i in range(1, j):
                val = (
                    dp[i]
                    + (s[i] - s[j] - k) * c[i]
                    + k * total
                )

                best = min(best, val)

            dp[j] = best

        ans = 0

        for i in range(1, n):
            ans = min(
                ans,
                dp[i] + (s[i] - s[n] - k) * c[i] + k * total
            )

        return (s[n] + k) * total + ans