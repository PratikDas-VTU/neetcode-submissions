class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        
        int max = prices[0];
        int min = prices[0];
        int result = 0;
        for(int i = 1;i<n;i++){
            if(prices[i] < prices[i - 1]){
                result += max - min;
                max=prices[i];
                min = prices[i];
            }else{
                max = prices[i];
            }
        }
        result += max - min;
        return result;
    }
}