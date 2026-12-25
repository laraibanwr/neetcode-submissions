class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }
        int n = s.length();
        int[] freq = new int[26];

        for(int i = 0; i < n; i++) {
            char cs = s.charAt(i);
            char ct = t.charAt(i);

            freq[cs - 'a']++;
            freq[ct - 'a']--;
        }

        for(int f: freq) {
            if(f != 0) {
                return false;
            }
        }
        return true;
    }
}
