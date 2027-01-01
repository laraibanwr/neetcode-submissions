class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s2.length();
        int m = s1.length();
        int i = 0, j = i + m - 1;
        while(j < n) {
            String window = s2.substring(i, j + 1);
            if(isPermutation(s1, window)) {
                return true;
            }
            i++;
            j++;
        }
        return false;
    }
    private boolean isPermutation(String s1, String window) {
        int[] freq = new int[26];
        for(int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
            freq[window.charAt(i) - 'a']--;
        }
        for(int f : freq) {
            if(f != 0) {
                return false;
            }
        }
        return true;
    }
}
