class Solution(object):
    def validArrangement(self, pairs):
        """
        :type pairs: List[List[int]]
        :rtype: List[List[int]]
        """
        
        adj = defaultdict(list)
        indegree = defaultdict(int)
        outdegree = defaultdict(int)

        for u, v in pairs:
            adj[u].append(v)
            outdegree[u] += 1
            indegree[v] += 1

        start = pairs[0][0]

        for node in outdegree:
            if outdegree[node] - indegree[node] == 1:
                start = node
                break

        ans = []

        def dfs(u):
            while adj[u]:
                v = adj[u].pop()
                dfs(v)

            ans.append(u)

        dfs(start)
        ans.reverse()

        return [[ans[i], ans[i + 1]]
                for i in range(len(ans) - 1)]