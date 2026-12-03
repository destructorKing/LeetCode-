class Solution(object):
    def suggestedProducts(self, products, searchWord):
        """
        :type products: List[str]
        :type searchWord: str
        :rtype: List[List[str]]
        """
        products.sort()

        ans = []
        prefix = ""

        for ch in searchWord:
            prefix += ch

            i = bisect_left(products, prefix)

            suggestions = []

            for j in range(i, min(i + 3, len(products))):
                if products[j].startswith(prefix):
                    suggestions.append(products[j])
                else:
                    break

            ans.append(suggestions)

        return ans