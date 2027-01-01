class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s2.length();
        int m = s1.length();
        int i = 0, j = i + m - 1;
        while(j < n) {
            if(isPermutation(s1, s2, i, j)) {
                return true;
            }
            i++;
            j++;
        }
        return false;
    }
    private boolean isPermutation(String s1, String s2, int i, int j) {
        int[] freq = new int[26];
        for(int k = 0; k < s1.length(); k++) {
            freq[s1.charAt(k) - 'a']++;
        }
        for(int l = i; l <= j; l++) {
            freq[s2.charAt(l) - 'a']--;
        }
        for(int f : freq) {
            if(f != 0) {
                return false;
            }
        }
        return true;
    }
}
