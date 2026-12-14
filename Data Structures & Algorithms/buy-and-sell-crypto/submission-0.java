class Solution {
    public int maxProfit(int[] prices) {
        int min = prices[0];
        int max = 0;

        for(int i:prices){
            if(i <= min){
                min = i;
            }else{
                max = Math.max(max, i-min);
            }
        }

        return max;
    }
}
