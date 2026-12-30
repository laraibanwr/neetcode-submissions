class Solution {
    public int maxProfit(int[] prices) {
        int buy = Integer.MAX_VALUE;
        int ans = 0;
        for(int price: prices) {
            if(price > buy) {
                int profit = price - buy;
                ans = Math.max(profit, ans);
            }
            else {
                buy = price;
            }
        }
        return ans;
    }
}
