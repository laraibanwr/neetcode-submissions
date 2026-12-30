class Solution {
    public int characterReplacement(String s, int k) {
        int i = 0, j = 0;
        int ans = 0;
        int[] count = new int[26];
        while(j < s.length()) {
            count[s.charAt(j) - 'A']++;
            while(j - i + 1 - getMaxFreq(count) > k) {
                count[s.charAt(i) - 'A']--;
                i++;
            }
            int length = j - i + 1;
            ans = Math.max(ans, length);
            j++;
        }
        return ans;
    }
    private int getMaxFreq(int[] count) {
        int max = 0;
        for(int c : count) {
            if(c > max) {
                max = c;
            }
        }
        return max;
    }
}
