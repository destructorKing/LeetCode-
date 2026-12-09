class Solution(object):
    def calcEquation(self, equations, values, queries):
        """
        :type equations: List[List[str]]
        :type values: List[float]
        :type queries: List[List[str]]
        :rtype: List[float]
        """
        graph = defaultdict(dict)

        for (a, b), val in zip(equations, values):
            graph[a][b] = val
            graph[b][a] = 1.0 / val

        def dfs(src, dest, visited):

            if src == dest:
                return 1.0

            visited.add(src)

            for neighbor, weight in graph[src].items():

                if neighbor not in visited:

                    result = dfs(neighbor, dest, visited)

                    if result != -1.0:
                        return weight * result

            return -1.0

        ans = []

        for a, b in queries:

            if a not in graph or b not in graph:
                ans.append(-1.0)
            else:
                ans.append(dfs(a, b, set()))

        return ans