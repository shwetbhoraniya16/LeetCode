class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        count = Counter(s).most_common()
        ans = 0
        for item,c in count:
            if k>0:
                k -= 1
            else:
                ans += c
        return ans