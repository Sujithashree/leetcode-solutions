class Solution:
    def maxProfit(self, n, edges, score):
        pre = [0] * n
        
        # Build prerequisite mask
        for u, v in edges:
            pre[v] |= 1 << u
        
        size = 1 << n
        dp = [-1] * size
        dp[0] = 0
        
        for mask in range(size):
            if dp[mask] == -1:
                continue
            
            k = bin(mask).count("1")  # current position count
            
            for i in range(n):
                if (mask >> i) & 1:
                    continue
                # check if all prerequisites of i are satisfied
                if (pre[i] & mask) == pre[i]:
                    newMask = mask | (1 << i)
                    dp[newMask] = max(
                        dp[newMask],
                        dp[mask] + score[i] * (k + 1)
                    )
        
        return dp[size - 1]