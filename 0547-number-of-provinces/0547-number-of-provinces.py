class Solution(object):
    def findCircleNum(self, isConnected):
        """
        :type isConnected: List[List[int]]
        :rtype: int
        """
        
        n = len(isConnected)
        visited = set()
        provinces = 0

        def dfs(node):
            visited.add(node)

            for neighbor in range(n):
                if isConnected[node][neighbor] == 1 and neighbor not in visited:
                    dfs(neighbor)

        for i in range(n):
            if i not in visited:
                provinces += 1
                dfs(i)

        return provinces