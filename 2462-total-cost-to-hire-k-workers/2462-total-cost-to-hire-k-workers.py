class Solution(object):
    def totalCost(self, costs, k, candidates):
        """
        :type costs: List[int]
        :type k: int
        :type candidates: int
        :rtype: int
        """
        left = []
        right = []

        n = len(costs)
        i, j = 0, n - 1

        # Fill the two heaps
        for _ in range(candidates):
            if i <= j:
                heapq.heappush(left, costs[i])
                i += 1

        for _ in range(candidates):
            if i <= j:
                heapq.heappush(right, costs[j])
                j -= 1

        ans = 0

        for _ in range(k):

            if not right or (left and left[0] <= right[0]):
                ans += heapq.heappop(left)

                if i <= j:
                    heapq.heappush(left, costs[i])
                    i += 1

            else:
                ans += heapq.heappop(right)

                if i <= j:
                    heapq.heappush(right, costs[j])
                    j -= 1

        return ans