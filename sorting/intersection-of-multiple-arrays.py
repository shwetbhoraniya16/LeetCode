class Solution:
    def intersection(self, nums: list[list[int]]) -> list[int]:
        s = set(nums[0])
        for i in range(1, len(nums)):
            s = s.intersection(set(nums[i]))
        return sorted(list(s))