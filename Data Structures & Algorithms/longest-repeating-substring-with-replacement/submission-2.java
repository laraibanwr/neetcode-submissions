class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int ans = 0;
        int[] count = new int[26];
        int maxCount = 0;
        for(int right = 0; right < s.length(); right++) {
            count[s.charAt(right) - 'A']++;
            maxCount = Math.max(maxCount, count[s.charAt(right) - 'A']);
            while(right - left + 1 - maxCount > k) {
                count[s.charAt(left) - 'A']--;
                left++;
            }
            int length = right - left + 1;
            ans = Math.max(ans, length);
        }
        return ans;
    }
}
