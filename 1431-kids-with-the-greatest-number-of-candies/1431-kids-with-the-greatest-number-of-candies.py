class Solution:
    def kidsWithCandies(self, candies: list[int], extraCandies: int) -> list[bool]:
        maxCand = max(candies)
        ans = []
        for i in candies:
            if((i+extraCandies)>=maxCand):
                ans.append(True)
            else:
                ans.append(False)
        return ans