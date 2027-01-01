class Solution {
    public boolean isAnagram(String s, String t) {
        int[] map = new int[26];
        for(int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';
            map[index]++;
        }
        for(int i = 0; i < t.length(); i++) {
            int index = t.charAt(i) - 'a';
            map[index]--;
        }
        for(int x : map) {
            if(x != 0) return false;
        }
        return true;
    }
}
