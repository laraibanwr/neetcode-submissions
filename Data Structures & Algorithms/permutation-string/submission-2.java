class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s2.length();
        int m = s1.length();
        if(m > n) return false;
        int[] freq = new int[26];
        for(int k = 0; k < m; k++) {
            freq[s1.charAt(k) - 'a']++;
        }
        int i = 0, j = i + m - 1;
        while(j < n) {
            if(isPermutation(s1, s2, i, j, freq)) {
                return true;
            }
            i++;
            j++;
        }
        return false;
    }
    private boolean isPermutation(String s1, String s2, int i, int j, int[] freq) {
        int[] count = Arrays.copyOf(freq, freq.length);
        for(int l = i; l <= j; l++) {
            count[s2.charAt(l) - 'a']--;
        }
        for(int c : count) {
            if(c != 0) {
                return false;
            }
        }
        return true;
    }
}
