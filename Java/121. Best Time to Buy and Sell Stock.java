class Solution {
    public int maxProfit(int[] prices) {
       int maxProfit=0;
       int min_price=prices[0];
       for(int i=1;i<prices.length;i++){
        int  Profit=prices[i]-min_price;
         if(Profit>maxProfit){
            maxProfit=Profit;
         }
        if(prices[i]<min_price){
          min_price = prices[i];   
        }
       } 
        return maxProfit;
    }
}