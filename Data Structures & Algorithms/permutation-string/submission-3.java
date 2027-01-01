class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        if(n > m) {
            return false;
        }
        int[] freq = new int[26];
        for(int i = 0; i < n; i++) {
            freq[s1.charAt(i) - 'a']++;
            freq[s2.charAt(i) - 'a']--;
        }
        if(isMatch(freq)) {
            return true;
        }
        for(int i = n; i < m; i++) {
            freq[s2.charAt(i - n) - 'a']++;
            freq[s2.charAt(i) - 'a']--;
            if(isMatch(freq)) {
                return true;
            }
        }
        return false;
    }
    private boolean isMatch(int[] freq) {
        for(int f : freq) {
            if(f != 0) {
                return false;
            }
        }
        return true;
    }
}
