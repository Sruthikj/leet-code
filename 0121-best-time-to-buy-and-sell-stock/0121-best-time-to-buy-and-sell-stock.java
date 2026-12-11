class Solution {
    public int maxProfit(int[] prices) 
    {
        int mini = prices[0];
        int profit = 0;

        for(int i=0;i<prices.length;i++)
        {
            int cost = prices[i];
            int sell = cost - mini;
            if(sell>profit)
            {
                profit = sell;
            }
            if(cost<mini)
            {
                mini = cost;
            }
        }
        return profit;
    }
}