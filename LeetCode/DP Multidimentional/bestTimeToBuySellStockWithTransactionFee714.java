// Input: prices = [1,3,2,8,4,9], fee = 2
// Output: 8
// Explanation: The maximum profit can be achieved by:
// - Buying at prices[0] = 1
// - Selling at prices[3] = 8
// - Buying at prices[4] = 4
// - Selling at prices[5] = 9
// The total profit is ((8 - 1) - 2) + ((9 - 4) - 2) = 8.

public class bestTimeToBuySellStockWithTransactionFee714 {
    public int Solution(int [] prices, int fee){
        int cash = 0;
        int hold = -prices[0];
        for(int i=1;i<prices.length;i++){
            int prevCash = cash;
            cash = Math.max(cash,hold+prices[i]-fee);
            hold = Math.max(hold,prevCash-prices[i]);
        }
        return cash;
    }
    public static void main(String[] args) {
        int [] prices = {1,3,2,8,4,9};
        int fee = 2;
        bestTimeToBuySellStockWithTransactionFee714 obj = new bestTimeToBuySellStockWithTransactionFee714();
        int ans = obj.Solution(prices, fee);
        System.out.println(ans);

    }
}
