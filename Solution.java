class Solution {
    public boolean areOccurrencesEqual(String s) {
        int[] map = new int[26];
        for(int i = 0; i < s.length(); i++){
            map[(int)(s.charAt(i) - 'a')]++;
        }

        int n = map[(int)(s.charAt(0) - 'a')];
        for(int i = 0; i < 26; i++){
            if(map[i] == 0){
                continue;
            }

            if(map[i] != n){
                return false;
            }
        }

        return true;
    }
}
