class Solution {
    public int maxProfit(int[] prices) {
        int best = 0;

        int l = 0;
        int r = l + 1;

        while(r < prices.length){

            if(prices[l] > prices[r]){
                
                l = r;
            }
            else{
                best = Math.max(prices[r] - prices[l], best);
            }
            r++;
            
        }

        return best;
    }
}
