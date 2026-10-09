# Last updated: 09/10/2026, 09:03:13
1class Solution(object):
2    def containsDuplicate(self, nums):
3        """
4        :type nums: List[int]
5        :rtype: bool
6        """
7        seen = set()
8        for num in nums:
9            if num in seen:
10                return True
11            seen.add(num)
12        return False