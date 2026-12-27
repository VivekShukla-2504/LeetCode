class Solution:
    def subtractProductAndSum(self, n: int) -> int:
        temp =n
        pro = 1
        sum_ = 0
        while temp > 0:
            r = temp%10
            temp//=10
            sum_ = sum_+r
            pro = pro*r
        return pro - sum_
