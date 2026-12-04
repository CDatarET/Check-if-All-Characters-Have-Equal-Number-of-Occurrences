class Solution {
public:
    bool areOccurrencesEqual(string s) {
        int map[26] = {0};
        for(int i = 0; i < s.size(); i++) map[(int)(s[i] - 'a')]++;

        int n = map[(int)(s[0] - 'a')];
        for(int i = 0; i < 26; i++){
            if(map[i] == 0) continue;
            if(map[i] != n) return false;
        }

        return true;
    }
};
