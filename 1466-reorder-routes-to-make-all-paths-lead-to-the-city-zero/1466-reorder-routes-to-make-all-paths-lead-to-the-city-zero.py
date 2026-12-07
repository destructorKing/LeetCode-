class Solution(object):
    def minReorder(self, n, connections):
        """
        :type n: int
        :type connections: List[List[int]]
        :rtype: int
        """
        graph = [[] for _ in range(n)]

        for a, b in connections:
            graph[a].append((b, 1))
            graph[b].append((a, 0))

        visited = set()

        def dfs(node):
            visited.add(node)
            changes = 0

            for nei, cost in graph[node]:
                if nei not in visited:
                    changes += cost
                    changes += dfs(nei)

            return changes

        return dfs(0)