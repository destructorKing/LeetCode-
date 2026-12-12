class Solution(object):
    def maxProduct(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        nums.sort(key=abs)

        return 100000 * abs(nums[-1]) * abs(nums[-2])