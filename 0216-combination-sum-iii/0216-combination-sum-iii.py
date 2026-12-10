class Solution(object):
    def combinationSum3(self, k, n):
        """
        :type k: int
        :type n: int
        :rtype: List[List[int]]
        """
        res = []
        path = []

        def backtrack(start, total):

            if len(path) == k:
                if total == n:
                    res.append(path[:])
                return

            for i in range(start, 10):

                if total + i > n:
                    break

                path.append(i)

                backtrack(i + 1, total + i)

                path.pop()

        backtrack(1, 0)

        return res