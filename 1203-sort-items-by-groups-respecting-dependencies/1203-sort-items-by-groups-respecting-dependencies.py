class Solution(object):
    def sortItems(self, n, m, group, beforeItems):
        """
        :type n: int
        :type m: int
        :type group: List[int]
        :type beforeItems: List[List[int]]
        :rtype: List[int]
        """
        for i in range(n):
            if group[i] == -1:
                group[i] = m
                m += 1

        itemGraph = [[] for _ in range(n)]
        groupGraph = [[] for _ in range(m)]

        itemIndegree = [0] * n
        groupIndegree = [0] * m

        for i in range(n):
            for prev in beforeItems[i]:

                itemGraph[prev].append(i)
                itemIndegree[i] += 1

                if group[prev] != group[i]:
                    groupGraph[group[prev]].append(group[i])
                    groupIndegree[group[i]] += 1

        # Topological sort function
        def topoSort(graph, indegree):
            q = deque(
                i for i in range(len(indegree))
                if indegree[i] == 0
            )

            result = []

            while q:
                node = q.popleft()
                result.append(node)

                for nei in graph[node]:
                    indegree[nei] -= 1

                    if indegree[nei] == 0:
                        q.append(nei)

            return result if len(result) == len(indegree) else []

        sortedGroups = topoSort(groupGraph, groupIndegree)

        if not sortedGroups:
            return []

        sortedItems = topoSort(itemGraph, itemIndegree)

        if not sortedItems:
            return []

        groupedItems = defaultdict(list)

        for item in sortedItems:
            groupedItems[group[item]].append(item)

        ans = []

        for g in sortedGroups:
            ans.extend(groupedItems[g])

        return ans