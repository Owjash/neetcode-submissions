class Solution {
    public int maxProfit(int[] prices) {
        int buy =0;
        int sell = 1;
        int maxp = 0;
        while(sell < prices.length){
            if(prices[buy] < prices[sell]){
                int profit = prices[sell] - prices[buy];
                maxp = Math.max(maxp, profit );
            }
            else{
                buy =sell;
            }
            sell++;
        }
        return maxp;

        



    }
}
