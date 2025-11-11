import java.util.*;

public class Buy_and_Sell_Stocks {
    public static int buyAndSellStock(int prices[]) {
        int buyingPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for(int i=0; i<prices.length; i++) {
            if(buyingPrice < prices[i]) {
                int profit = prices[i] - buyingPrice;
                maxProfit = Math.max(maxProfit, profit);
            }
            else {
                buyingPrice = prices[i];
            }
        }
        return maxProfit;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of days: ");
        int n = sc.nextInt();
        int prices[] = new int[n];
        System.out.print("Enter the price of each day: ");
        for(int i=0; i<n; i++) {
            prices[i] = sc.nextInt();
        }
        int profit = buyAndSellStock(prices);
        System.out.println("Maximum profit will be: " + profit);
    }
}
