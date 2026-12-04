class Solution:
    def areOccurrencesEqual(self, s: str) -> bool:
        c = Counter(s)
        n = c[s[0]]
        for x in c:
            if c[x] != n:
                return False
        
        return True
