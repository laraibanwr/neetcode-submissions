class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int i = 0, j = n - 1;
        int ans = 0;
        while(i < j) {
            int height = Math.min(heights[i], heights[j]);
            int length = j - i;
            int area = height * length;
            ans = Math.max(area, ans);
            if(heights[i] > heights[j]) {
                j--;
            }
            else {
                i++;
            }
        }
        return ans;
    }
}
